import asyncio
import sys
import websockets


async def main():
    if len(sys.argv) < 3:
        print("usage: python replay.py ws://localhost:3000 fichier [vitesse]", file=sys.stderr)
        return
    
    adress, filename = sys.argv[1], sys.argv[2]
    
    async with websockets.connect(adress) as web:
        with open(filename, "r") as f:
            for line in f:
                line = line.strip()
                if line and not line.startswith("#"):
                    await web.send(line)

asyncio.run(main())

