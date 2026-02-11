import asyncio
import sys
import websockets


async def main():
    if len(sys.argv) < 3:
        print("usage: python replay.py ws://localhost:3000 fichier [vitesse]", file=sys.stderr)
        return


asyncio.run(main())
