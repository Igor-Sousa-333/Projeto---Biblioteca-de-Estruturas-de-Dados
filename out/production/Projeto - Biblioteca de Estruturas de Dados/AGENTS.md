# AGENTS

## Purpose
This project is a small Java console application demonstrating a data structure library. It is intended for building and testing data structures such as `Pilha` (stack) with a menu-driven CLI.

## Project layout
- `Main.java` — entry point and interactive console menu.
- `estruturas/` — package containing data structure implementations.
  - `Pilha.java` — generic stack implementation with `create`, `push`, `pop`, `top`, `isEmpty`, and `isFull`.

## Build and run
From the repository root, compile and run with standard Java tools:

```bash
javac Main.java estruturas/Pilha.java
java Main
```

If more classes are added, compile the package recursively with:

```bash
javac Main.java estruturas/*.java
```

## Conventions
- Code is currently written with Portuguese identifiers, prompts, and comments.
- The interactive menu uses Portuguese user-facing text.
- The current project scaffolds a main menu for multiple data structures but only `Pilha` is implemented.

## Agent guidance
When editing or extending this repository, focus on:
- preserving Portuguese UI text and naming style
- keeping the CLI interactive menu structure consistent
- implementing missing data structures under `estruturas/`
- ensuring `Main.java` handles menu selections gracefully and does not crash on invalid input

## Notes
- No existing tests or documentation files were found in the workspace.
- Preference for minimal, direct instructions that help AI agents understand the root-level Java console app quickly.
