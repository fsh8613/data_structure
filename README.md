Train Station Simulator
A Java-based, text-driven railway station simulator. Manage wagons as they move between an input queue, a capacity-limited siding (stack), and an output queue. The simulator also records operational events and compresses the event log using Huffman coding.
Features
Register wagons with unique positive integer IDs and positive integer weights.
Move wagons between the input queue, stack, and output queue.
Enforce both the maximum wagon count and maximum total weight of the stack.
Search for wagons and display the current station status.
Compress the event log and verify that decoding restores the original log.
View a color-coded terminal interface and an introductory command guide.
Technologies
Java — JDK 25 (2025 release)
Java standard library
ANSI escape sequences for terminal colors
Git and GitHub for version control
IntelliJ IDEA for development (optional for running the program)
Getting Started
Requirements
Install JDK 25 and make sure `java` and `javac` are available in your terminal. Use a terminal that supports ANSI colors and RGB (true color) for the intended appearance. No external Java libraries are required by the supplied source code.
Run with IntelliJ IDEA
Download the repository using Code → Download ZIP, or clone it using Git.
Open the project folder in IntelliJ IDEA.
Set the project SDK to JDK 25 in File → Project Structure → Project.
Open `Main.java` and run its `main()` method.
Run from the terminal
If `Main.java` is in `src/` and the `Train` package is in `src/Train/`, run these commands from the project root (adjust the paths if your checkout uses a different layout):
```sh
javac -encoding UTF-8 -d out src/Main.java src/Train/*.java
java -cp out Main
```
How to Use
When the program starts, enter two positive integers:
m: maximum number of wagons allowed in the stack.
W: maximum combined weight allowed in the stack.
The available commands are displayed after initialization. Enter one command per line. Command keywords are case-insensitive.
Available Commands
Command	Description
`ENQ id weight`	Register a new wagon at the end of the input queue.
`PUSH`	Move the first input wagon onto the stack if both capacity limits permit it.
`POP`	Move the top wagon of the stack to the end of the output queue.
`BYPASS`	Move the first input wagon directly to the end of the output queue.
`DEQ`	Remove the first wagon from the output queue.
`FIND id`	Find a wagon and display its location, position, and weight.
`SHOW`	Display the three structures, wagon counts, stack weight, and remaining capacities.
`COMPRESS`	Compress the event log, display Huffman information, and verify decoding.
`HELP`	Display the command guide.
`EXIT`	Clear the station structures and exit the program.
Important Rules
IDs and weights must be positive integers.
A registered ID cannot be reused, even after its wagon leaves the station.
The stack limits apply to `PUSH`, not to registration or `BYPASS`.
Reaching either stack limit exactly is allowed.
A rejected operation does not move or remove a wagon.
Example Usage
Start the program and enter `2` for the maximum wagon count and `50` for the maximum total weight. Then enter the following commands, one per line:
```text
ENQ 1 20
ENQ 2 30
ENQ 3 10
PUSH
PUSH
PUSH
SHOW
POP
BYPASS
DEQ
FIND 2
COMPRESS
EXIT
```
After `SHOW`, the expected station status is as follows (ANSI color codes and prompts omitted):
```text
Input Queue: [ID: 3, Weight: 10]
Input Queue Size: 1
Input Queue First: [ID: 3, Weight: 10]

Stack: [ID: 2, Weight: 30] -> [ID: 1, Weight: 20]
Stack Size: 2
Stack Top: [ID: 2, Weight: 30]
Current Weight: 50
Remaining Count Capacity: 0
Remaining Weight Capacity: 0

Output Queue:
Output Queue Size: 0
Output Queue First: Empty
```
The third `PUSH` is rejected because the stack is full. `POP` then transfers wagon 2 to the output queue; `BYPASS` transfers wagon 3 behind it. `DEQ` removes wagon 2, so `FIND 2` reports `Wagon not found!`.
The expected event log at `COMPRESS` is `AAABBFCDE`. The compression output should include the original and decoded logs, the encoded bit string, the Huffman tree and codes, compression statistics, and `Verification: true`.
Event Log
Symbol	Event
A	Successful ENQ
B	Successful PUSH
C	Successful POP
D	Successful BYPASS
E	Successful DEQ
F	Rejected operation or invalid command
Valid `FIND`, `SHOW`, `COMPRESS`, `HELP`, and `EXIT` commands do not add events to the log.
Terminal Colors
Color	Meaning
Lilac	General information and menus
Cyan	Wagons, queue and stack contents, and Huffman tree nodes
Red	Errors and rejected station operations
Yellow	Input warnings, missing wagons, and empty states
Green	Successful search results
The exact colors depend on terminal support and configuration.


## Screenshots

### Station Status

![Station Status](screenshots/photo_2026-12-16_19-39-00.jpg)

### Huffman Compression

![Huffman Compression](screenshots/photo_2026-12-16_19-39-05.jpg)

## Contributors

- Narges Arshadi
- Fateme Sadat Hosseini

---

Developed as a Data Structures course project.