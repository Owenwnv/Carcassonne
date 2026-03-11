# l3s6-projet-g2-4

# Equipe

- Wassim Meghari
- Zakaria Ait Lachguer
- Abderazak Kassa Beghdouche
- Wanaverbecque Owen

# Sujet :

[Le sujet 2026](https://gitlab.univ-lille.fr/fil-l3-projet/portail/-/raw/public/l3s6-projet-carcassonne.pdf)

# semaine 1

Pour la première semaine, nous allons nous répartir les tâches.  
Cependant, avant cela, nous allons décider des langages à utiliser et analyser les points forts et les points faibles de chacun afin de pouvoir travailler efficacement.

# semaine 2

Pour la deuxième semaine, nous nous sommes penchés sur les divers langages à utiliser pour le projet. Nous avons en premier lieu créer 2 clients, le recorder et le replay. Nous avons aussi étudié le fonctionnement du reflector pour bien comprendre comment l'utiliser par la suite. Pour le recorder et le replay nous les avons créé en python et en java car on estimait que c'était les meilleurs langages à utiliser pour ces derniers.
Nous nous sommes aussi attardé sur d'autres langages à utiliser pour les autres aspects du projet à coder. Dans un premier lieu nous avons pensé à créer le "monde" en java. C'est à dire créer le plateau, les tuiles, les joueurs ect... en java ainsi que l'interface graphique. Puis nous avons beaucoup discuté à propos du langage haskell notamment pour l'arbitre et l'ia. Nous avons pensé à ce langage du à sa "resistance" aux effets de bords.
faire les signatures des classes a finir

java : base jeu + interface graphique
python : record + replay + websocket
haskell : arbitre + IA + regles

# semaine 3

Cette semaine nous avons encore discuté de l'organisation du projet et des logiciels comme par exemple comment coder les règles et avec quel langage. Après concertation on a décidé d'utiliser haskell car on estime que la programmation fonctionnelle facilite l'implémentation de cette tache et nous evite de faire du code long ainsi que plusieurs fichiers. On s'est divisé en 2 groupes aujourd'hui, l'un complétant la base du jeu en java avec la signature des classes ainsi que le début de certaines méthodes. L'autre groupe s'est penché sur les règles du jeu carcassone. On a établi un premier squelette de règles permettant de comprendre comment le jeu fonctionne avec aussi des indications et des idées d'implémentations des règles ainsi que de l'arbitre. Comme par exemple l'utilisation des parser pour les tuiles ou l'usage d'une boucle (ou méthode recursive) pour l'arbitre permettant la continuité ou la fin du jeu.
Pour la semaine prochaine, idéalement continuer et finir les classes et la base du jeu en java comme avec les tuiles et commencer à coder les règles en haskell. Puis discuter du websocket.

# semaine 4

Cette semaine nous avons beaucoup discuté notamment sur la structure global du projet comme la refonte du dépot git ainsi que la définition de l'uml sur le projet global. Nous avons appuyé nos décisions sur les choix de langages. Nous avons choisi java pour le board et la base du jeu ainsi que l'interface graphique du jeu. Nous avons choisi ce langage car nous sommes assez confortable sur la programmation objet en java et c'est le langage avec lequele nous avons le plus d'expérience grâce aux anciens projets effectué. Nous avons choisi le python pour le coté protocole et réseaux. Nous avons choisi python pour sa facilité à utiliser la librairie websocket car nous sommes moins à l'aise avec la partie réseaux en java. C'est pour cela que nous nous sommes orientés vers python pour sa facilité. Nous avons choisi le haskell pour les règles et l'arbitre car si nous les avons implémenté en java ou python les méthodes seraient trop longues et complexes. Le haskell va nous permettre de simplifier ces parties du projet. En effet avec le haskell nous aurons des méthodes simples, clairs et structurés. De plus nous réduisons considérablement le nombre de fichiers.
Nous avons aussi beaucoup avancé sur la partie java, plus précisemment sur le board et les tuiles ainsi que sur la partie protocole et reseaux avec le client ainsi qu'une redefinition du record.
Pour le travail qui reste à faire maintenant que les règles et la structure du projet et clair, il faut avancer sur le code notamment la partie haskell et python.

# semaine 5

Tests pour Tile, Board et Position, réorganisation des dossiers java pour l'implémentation de maven afin de compiler et exécuter les tests facilement et écrivant `mvn test`
Cette semaine, on a presque terminé tout le module Rules.hs en Haskell. La gestion du plateau avec Map, la vérification des placements et la liste des coups possibles sont opérationnelles. On a commencé à regarder l'Arbitre et l'IA, mais on a décidé que ce n'était pas prioritaire pour l'instant : on préfère d'abord avoir une logique de jeu (règles et scoring) parfaitement stable. Enfin comme objectif il faut continuer ce que nous avons déja commencé puis aussi commencer la partie interface graphique.

# semaine 6

# semaine 7

# semaine 8
Cette semaine, nous avons implémenté le WebSocket côté client en Java ainsi qu'avancé significativement sur le moteur de jeu en Haskell, notamment sur la partie scoring. Nous rencontrons quelques difficultés mais le travail progresse. Il reste à finaliser le scoring, développer l'interface graphique et implémenter le referee.

# semaine 9

# semaine 10

# semaine 11

# semaine 12
