import asyncio
import websockets

async def testClient(uri: str):
    async with websockets.connect(uri) as websocket:
        print(f"[testClient] connecté à {uri}")

        await websocket.send("player1 ENTERS")
        await asyncio.sleep(1)

        for i in range(1, 6):
            await websocket.send(f"player1 PLACES tile-B-B-B-B player1")
            await asyncio.sleep(1)

        await websocket.send("player1 LEAVES")
        print("[testClient] terminé")

asyncio.run(testClient("ws://localhost:3000"))
