# Climate Action Hierarchy

A Java type hierarchy modeling measures designed to mitigate or avoid the negative effects of climate change. This project serves as a standalone consistency check focusing on **subtype relationships**, **Design by Contract (assertions)**, and **behavioral substitutability (Liskov Substitution Principle)**.

## Overview

The system represents various climate actions as abstract classes and interfaces, enforcing real-world constraints through contracts (preconditions, postconditions, invariants, and history constraints) rather than relying purely on structural typing.

Key goals of the implementation:
- Establish **all valid subtype relationships** supported by the domain specification.
- Avoid invalid inheritance where real-world properties contradict each other.
- Document **textual justifications** (e.g., counterexamples) for all non-existing subtype relationships in `Test.java`.
- Verify **behavioral substitutability** using custom test cases (without relying on `instanceof`, casts, or external testing frameworks).

## Modeled Types

- **`Action`** – Base type for any climate action, tracking preconditions, expectations, costs, and temporal ordering via a doubly linked list (`previous`, `next`, `add`, `addBefore`, `remove`).
- **`CO2Binding`** – Actions that bind atmospheric CO₂ long-term (at least a decade).
- **`Cooling`** – Actions that reduce local temperature, tracking both cooling effect and any neighboring warming effect.
- **`EvaporativeCooling`** – Cooling actions based on water evaporation.
- **`Forestation`** – Large-scale, contiguous afforestation with long-term CO₂ binding, cooling, and water retention effects.
- **`GreenUmbrella`** – Transportable plant-based shade structures used temporarily for heat relief.
- **`ImmediateAction`** – Short-term emergency measures (< 1 year) mitigating acute dangers.
- **`LocalAction`** – Actions affecting a definable, non-global local area.
- **`PermanentAction`** – Actions with lasting effects (~1 year or longer), including duration and annual costs.
- **`PlantBased`** – Actions utilizing living plants that evaporate water.
- **`Shadowing`** – Long-term shading of human living/working spaces.
- **`UrbanLandscaping`** – Permanent urban greenery providing shade and evaporative cooling.
- **`WaterSupply`** – Actions securing or improving drinking water supply for a limited area.

## Getting Started

### Prerequisites
- Java Development Kit (JDK) — uses only standard Java libraries (no external dependencies such as JUnit).

### Compile and Run

```bash
git clone [https://github.com/rminkovska/climate-action-hierarchy.git](https://github.com/rminkovska/climate-action-hierarchy.git)
cd climate-action-hierarchy/Aufgabe4
javac *.java
java Test
