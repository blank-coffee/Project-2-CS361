# Project-2-CS361
Due: May 5th, 2026.
Dijkstra's algorithm applied and measured using various tests. 

Analysis Document: https://unmm-my.sharepoint.com/:w:/g/personal/jgriego21_unm_edu/IQDR5wXciJpNQKI-H2d36D0UAUZRltdI7uHMYZnR0s1rOcg?e=KDNdxe

## How to use

Simply open this project in intellij and hit run on Main in the src directory.

## Summary of Work

This project implemented and compared two versions of Dijkstra’s shortest‑path algorithm: an array‑based version using both adjacency lists and adjacency matrices, and a priority‑queue version using a binary min‑heap. The goal was to evaluate how data structure choice affects performance on graphs of different sizes and densities.

We tested the implementations on the four required example graphs (two sparse, two dense), an additional dense graph, and a wide range of generated sparse and dense graphs from 100 up to 30,000+ vertices. All experiments used source vertex 0, averaged five runs per test, and measured both runtime and memory usage. Extra credit was completed by reconstructing the shortest path using a parent array.

Results showed that the array‑based implementation is competitive only on very small graphs due to low overhead, but scales poorly with O(V²) behavior. The priority‑queue implementation consistently outperformed it on medium and large graphs, especially sparse ones, matching the expected O((V + E) log V) complexity. Dense graphs also favored the heap version, as adjacency‑matrix scans become expensive at scale. Both implementations produced identical shortest‑path distances across all tests.

Overall, the project demonstrated that while the array version is simple and effective for small inputs, the priority‑queue version is the superior choice for real‑world graph sizes due to significantly better scalability and performance.
