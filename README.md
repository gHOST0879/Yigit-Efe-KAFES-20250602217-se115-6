# Yiğit Efe KAFES 20250602217 se115-6
# Relic Expedition

SE115 console game developed in Java (JDK 21). The player explores a randomly generated 2D grid map (5x5 to 12x12), collects relics, avoids hazards, uses the supply cache, and reaches the exit while managing energy. Game results are saved to `data/results.txt`.

## Project Structure
- `src/Main.java`: Console interaction, menu, game loop, and saving/loading results
- `src/Expedition.java`: Map generation, game state, movement, energy, and scoring logic
- `src/ResultStore.java`: UTF-8 file I/O for appending, loading (first 50 valid records), and finding the highest winning score
- `docs/`: Milestone notes, one-page final report, repository details, and assistance records (if applicable)

## Requirements
- JDK 21 (no external libraries or preview features)

## How to Compile, Build JAR, and Run

From the project root directory:

1. Compile the source files:
   javac -d out src/Main.java src/Expedition.java src/ResultStore.java

2. Build the executable JAR:
   jar cfe RelicExpedition.jar Main -C out .

3. Run the application:
   java -jar RelicExpedition.jar

(Or run directly without JAR: `java -cp out Main`)

## Controls
- `W`, `S`, `A`, `D`: Move up, down, left, or right
## Important note
Result.txt file has to be in the data folder (in relative path data//result.txt.)

