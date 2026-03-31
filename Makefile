.PHONY: all reflector react java referee record replay build test clean

# Lance tout en parallele (chaque composant dans son propre terminal)
all:
	$(MAKE) reflector &
	sleep 1
	$(MAKE) java &
	sleep 1
	$(MAKE) referee &
	sleep 1
	$(MAKE) react

reflector:
	./reflector

react:
	cd jsreact && PORT=3001 npm start

java:
	cd java && mvn -q exec:java -Dexec.mainClass="network.TestConnection" -Dexec.args="bot2 react-viewer"

referee:
	cd haskell && ghc -o referee Rules.hs Referee.hs && ./referee

# Outils Python
record:
	python3 python/record.py ws://localhost:3000

replay:
	@if [ -z "$(FILE)" ]; then echo "usage: make replay FILE=python/test.txt"; exit 1; fi
	python3 python/replay.py ws://localhost:3000 $(FILE)

# Compilation et tests Java
build:
	cd java && mvn package -q

test:
	cd java && mvn test

clean:
	cd java && mvn clean -q
