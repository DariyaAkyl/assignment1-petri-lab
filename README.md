# Assignment 1 - Petri Lab

## 1. What the program does?
Petri lab is a Java object-oriented program that simulates microbes living in a Petri dish. Each 'Microbe' can eat food, burn energy, divide into a new microbe, or die when the energy reaches zero. The 'Petridish' stores the microbes in an array and moves the simulation forward one tick at a time. Both classes also check all inputs so invalid values never crash the program.

## 2. How to compile and run?
Make sure your Java version is 17 or newer. It needs to be opened from the root of the repository - 'assignment1-petri-lab/', run:
- the project compiles with:
javac -d out src/*.java 
- and runs the simulation with:
java -cp out Main
- and  runs the unit tests with:
java -cp out PetriTests

## 3. Screenshots of outputs and diagram
![Class Diagram](docs/classes.png)

![Main output 1](docs/screenshots/main_output1.png)
![Main output 2](docs/screenshots/main_output2.png)
![Main output 3](docs/screenshots/main_output3.png)
![Main output 4](docs/screenshots/main_output4.png)

![PetriTests output](docs/screenshots/petritests_output.png)

## 4. Questions
- Why are there no setters for species, energy and generation? 
    A setter lets outside code put any value that you want directly into a field, which could break the rules. 'species' is fixed when a microbe created, because a living organism cannot change its species later. 'energy' must always stay between 1 and 100 and change only through actions like eat(), divide(), leave(), so nobodycan give energy to a dead microbe or set 100+. 'generation' starts at 1 and increases by 1 when microbe divides, so it cannot be faked. 
- Why does tick() save before, even though a daughter (energy ≤ 50) could not divide in its first tick anyway?
    When we save 'int before = count' , it locks the list of microbes that were already in the dish at the start of the tick. When new daughters are added to the array during division, the loop stops and doesnt process newborn microbes in the same turn.
- Bug i met and how i fixed it:
    In 'PetriTest', i created a microbe with 90 energy and 1.0 size and expected to have energy 45 after division.Inside 'tick()', 'live()' runs before 'divide()' and subtructs 3 times size, leaving only 87, which after division becomes 43, not 45.
## 5. AI use
- Tool: Gemini
- What for: Helped with the overview of the assignment; little bugs; what kind of microbes there is; ideas for checks in 'PetriTest'
