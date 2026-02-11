import asyncio
import sys
import websockets

async def main():
    if len(sys.argv) != 2:
        print("usage : python record.py ws://localhost:3000", file=sys.stderr)
        sys.exit(1)
        
    adress = sys.argv[1]
    
    try:
        async with websockets.connect(adress) as web:
            print(f"[record] connecté à {adress}", file=sys.stderr)
            async for message in web:
                print(message)
    except websockets.exceptions.ConnectionClosed:
        print("[record] connexion fermée", file=sys.stderr)
    except Exception as e:
        print(f"[record] erreur: {e}", file=sys.stderr)
        sys.exit(1)

asyncio.run(main())