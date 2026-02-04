import asyncio 
import sys 
import websockets

async def monitor(uri: str):
    try:
        async with websockets.connect(uri) as websocket:
            print(f"[monitor] connecte a {uri}", file= sys.stderr)

            async for message in websocket:
                print(message)
    
    except websockets.exceptions.ConnectionClosed as e:
        print("[monitor] connection fermée", file=sys.stderr)
    
    def main():
        if len(sys.argv) != 2:
            print("usage : error ")
            sys.exit(1)
        
        uri = sys.argv[1]
        asyncio.run(monitor(uri))
    

    if __name__ == "__main__":
        main()