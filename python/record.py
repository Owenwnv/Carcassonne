
import asyncio
import sys
import websockets

async def record(uri: str):
    try:
        async with websockets.connect(uri) as websocket:
            print(f"[record] connecté à {uri}", file=sys.stderr)

            async for message in websocket:
                print(message)

    except websockets.exceptions.ConnectionClosed as e:
        print("[record] connexion fermée", file=sys.stderr)


def main():
    if len(sys.argv) != 2:
        print("usage : python monitor.py ws://localhost:3000", file=sys.stderr)
        sys.exit(1)

    uri = sys.argv[1]
    asyncio.run(record(uri))


if __name__ == "__main__":
    main()
