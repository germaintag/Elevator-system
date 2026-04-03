# Functional Specifications - Elevator Simulation

## 1. Project Overview
This project is a Java-based software simulation of an intelligent elevator system. The primary goal is to demonstrate proficiency in **Object-Oriented Programming (OOP)**, layered architecture (**Model-Service-UI**), and algorithmic sorting logic.

## 2. Building Configuration
- **Minimum Floor:** 0 (Ground Floor).
- **Maximum Floor:** 10.
- **Basement:** Not supported in this version.

## 3. Movement Logic (SCAN Algorithm)
The elevator implements an optimized flow logic to improve efficiency:
- **Sequential Processing:** When moving in a specific direction, the elevator only stops at requested floors on its current path (e.g., stops at 2, then 4, then 6).
- **Selective Stop:** The elevator only stops if the current floor is present in the `requestedFloors` list.
- **Parking Strategy:** If no requests are pending, the elevator automatically returns to floor **0** (default idle position).

## 4. User Interface (CLI)
The system simulates a realistic control panel:
1. **Request:** The user first indicates their intent (Up or Down).
2. **Selection:** Once "inside the cabin," the user enters the destination floor.
3. **Feedback:** The console provides real-time updates for floor transitions and door operations.

## 5. Technical Constraints
- **Encapsulation:** Private attributes with access through Getters and Setters.
- **Strong Typing:** Use of a custom `Enum` for direction management (UP, DOWN, IDLE).
- **Collections:** Use of a dynamic `List` for managing the floor request queue.

## 6. Test Scenarios (Validation)
- **Scenario 1:** Elevator is at floor 0, user requests floor 5. Expected: Move UP and stop at 5.
- **Scenario 2 (Optimization):** Elevator is moving from 0 to 8. At floor 2, a new request for floor 4 is added. Expected: Stop at floor 4 *before* reaching floor 8.
- **Scenario 3 (Idle):** No more requests in queue. Expected: Return to floor 0.
- **Scenario 4 (Safety):** User enters floor 12. Expected: System ignores the request or displays an error.