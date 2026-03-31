# Directed Graph Acyclicity Checker

This project implements an efficient algorithm to determine whether a directed graph is acyclic. The solution is based on an optimized version of the sink elimination technique using adjacency lists and degree tracking.

## Project Description

A directed graph is considered acyclic if it does not contain any cycles. This program reads multiple graph inputs from benchmark files and checks each graph step by step. It also prints intermediate results, such as the sinks being removed, to clearly show how the final answer is obtained.

## Key Features

- Efficient graph representation using adjacency lists
- Optimized sink elimination with out-degree tracking
- Step-by-step output showing sink removal process
- Batch processing of benchmark files (5 at a time)
- Interactive controls to continue, switch folders, or stop execution
- Automatically processes graphs from both acyclic and cyclic datasets
- Displays final result as:
  - **YES** → Graph is acyclic  
  - **NO** → Graph contains a cycle  

## Project Structure

## Input Format

Each benchmark file follows this format:

Example:

This represents a directed graph with edges:
0 → 1, 1 → 2, 2 → 3

## How the Algorithm Works

The algorithm is based on the idea that an acyclic directed graph always contains at least one sink (a vertex with no outgoing edges).

The process is as follows:

- Identify all sink vertices (out-degree = 0)
- Remove sinks one by one
- Update the out-degree of connected vertices
- Repeat until no vertices remain or no sinks can be found

If all vertices are removed, the graph is acyclic.  
If some vertices remain, a cycle exists.

## How to Run

1. Compile the project:

2. Run the program:

## Output

For each benchmark file, the program will:

- Display the file name
- Show the sequence of sink removals
- Print the final result:
  - YES → Acyclic graph
  - NO → Cyclic graph

It also processes files in batches and shows progress like:

## Complexity

- Time Complexity: O(V + E)
- Space Complexity: O(V + E)

This makes the implementation efficient and suitable for large graphs.

## Author

Kevin Denishan
