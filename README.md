# Shortest-Route-Finder
Java Swing application demonstrating graph-based shortest-path search (Dijkstra) across real-world city nodes — interactive GUI to query routes and distances.

# Shortest Route Finder (Java Swing)

A small Java Swing application that finds the shortest route between cities using a Graph data structure. The GUI lets you enter an origin and a destination, then computes and displays the route and distance. This README was created from the provided GUI.java file and assumes the project uses the Main package with classes such as GUI, Graph, City, and AdjacencyList.

## Features
- Simple Swing-based UI for entering origin and destination cities
- Displays the computed shortest path and total distance
- Includes a "Registered Cities" view that lists all cities currently in the graph
- Graph is built programmatically in GUI.createGraph()

## Project structure (expected)
- src/
  - Main/
    - GUI.java           (Swing GUI and graph construction)
    - Graph.java         (graph implementation, shortest path algorithm)
    - City.java          (city data model)
    - AdjacencyList.java (route / adjacency representation)

If your repository differs, adjust paths below accordingly.

## Prerequisites
- Java JDK (8+ recommended; 11+ preferred)
- (Optional) An IDE such as IntelliJ IDEA, Eclipse, or NetBeans

## Build and run (simple javac/java)
From your project root, assuming sources are in src/ and package `Main`:

```bash
# compile all Java files
javac -d out $(find src -name "*.java")

# run the GUI
java -cp out Main.GUI
```

Alternatively, if your files are at the top level (no src directory) and you run from the folder containing the `Main` directory:

```bash
javac Main/*.java
java Main.GUI
```

## Run in an IDE
- Import the project as a Java project into IntelliJ/Eclipse/NetBeans.
- Ensure the source root includes the `Main` package.
- Set the run configuration / main class to `Main.GUI`.
- Run the configuration.

## Usage
1. Launch the application.
2. Type an existing city name into the "Origin" field (case-sensitive depending on Graph.findCityByName implementation).
3. Type an existing city name into the "Destination" field.
4. Click "Search Route" to compute and display the shortest path in the text area.
5. Click "Registered Cities" to list all cities currently added to the graph.

Note: City names come from the graph constructed in GUI.createGraph() — make sure you use exact names (e.g., "Kuching", "Miri", "Sibu").

## How it works (implementation notes)
- GUI.createGraph() constructs City instances and inserts them into the Graph, then adds weighted edges using graph.insertEdge(...).
- When "Search Route" is clicked, the GUI finds City objects by name and calls graph.shortestDistance(origin, destination), which returns an AdjacencyList representing the route. The route is printed to the UI text area.
- To add or edit cities/edges, update GUI.createGraph() or modify Graph's persistence/initialization code if you prefer external data.

## Tips & common edits
- Make city lookup case-insensitive: change GUI to normalize input (e.g., .trim().toLowerCase()) and adapt Graph.findCityByName.
- Externalize graph data: move city/edge definitions to a CSV/JSON and load them at startup for easier editing.
- Persist results, or export routes to a file, by adding simple file I/O in GUI action handlers.
- If the graph algorithms are slow for larger graphs, consider optimizing Graph (use priority queues for Dijkstra).

## Testing
- Manual: run the GUI and test several origin/destination combinations.
- Unit tests: add JUnit tests for Graph methods (insertEdge, shortestDistance, findCityByName) and City equality/hashCode.

## Contact
Maintainer: blackcontractor90 (https://www.linkedin.com/in/farid-morsidi-372083141/)


