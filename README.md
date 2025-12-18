# Water Fight Game

A turn-based strategy game implemented in **Java** using strong **Object-Oriented Design (OOD)** principles.  
Players battle against multiple computer-controlled opponents hidden behind blanket forts placed on a grid. The objective is to destroy all opponent forts before the opposing team accumulates enough points to win.

---

## Architecture & Design

The application follows **MVC principles** and a **Layered Architecture**:

- **Model layer**
  - Core game logic, state management, scoring rules, and polyomino generation
  - No input/output operations
- **UI layer**
  - Handles user input, command-line interaction, and board rendering
- **Design artifacts**
  - CRC cards for responsibility-driven design
  - UML class diagram documenting class relationships
  - Written design explanation outlining key workflows

Key design principles applied:
- Encapsulation and high cohesion
- Command–query separation
- Immutable data structures where appropriate
- Stream-based data processing

---

## How to Run

### Compile and Run
```bash
javac *.java
java WaterFightGame
