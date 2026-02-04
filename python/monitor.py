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