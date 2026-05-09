# EnigmaProject

EnigmaProject is a Java Swing simulator for an Enigma-style cipher machine. It renders an interactive machine view and uses rotor state to encode keyboard input.

## Features

- Swing-based Enigma machine interface
- Rotor wiring, offset, and stepping behavior
- Key and lamp rendering on a custom canvas
- Image-backed machine layout

## Tech Stack

- Java
- Swing/AWT
- Eclipse project metadata

## Getting Started

Import the project into Eclipse or compile from the command line:

```bash
javac -cp src src/*.java
java -cp src EnigmaModel
```

Run the app from the repository root so `Images/EnigmaTopView.png` is available.

## Project Structure

- `src/EnigmaModel.java`: encryption model and app launcher
- `src/EnigmaView.java`: Swing frame and custom canvas
- `src/EnigmaRotor.java`: rotor mapping and stepping logic
- `Images/`: simulator image assets
