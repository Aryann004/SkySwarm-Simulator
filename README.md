# 🚁 SkySwarm Simulator

A desktop app for simulating a fleet of drones in a 3D world. The drones fly to target points, steer clear of each other, and talk to their neighbors, all inside a JavaFX interface where you can watch and control the run.

> **Credit:** SkySwarm Simulator is built on top of *Drone Fleet Simulation in Java with GUI* by Hassan Ali, released under the MIT License. See [LICENSE](LICENSE).

---

## Screenshots

**The interface at launch**: fleet, init, target, and camera controls

![Interface](screenshots/01-interface.png)

**Eight drones created with random starting positions**

![Drones initialized](screenshots/02-drones-initialized.png)

**The fleet flying toward its shared target** (t = 8.7 s)

![Fleet in flight](screenshots/03-fleet-in-flight.png)

**The fleet converging on the target** (t = 50 s)

![Fleet converging](screenshots/04-fleet-converging.png)

**Run finished, with metrics saved** (t = 120 s)

![Simulation finished](screenshots/05-simulation-finished.png)

**Flight trails**: a fading path behind each drone (t = 10 s)

![Flight trails](screenshots/06-flight-trails.png)

---

## What it does

- Simulates several drones with realistic motion: position, velocity, rotation, gravity, and air drag
- Sends drones to one shared target or to a different target each
- Keeps drones apart with a push-away force when they get too close
- Models limited radio range and lost packets between neighbors
- Keeps drones inside the world boundaries
- Saves every step to `Positions.csv` and a final summary to `Metrics.txt`
- A "Show flight trails" option that draws a fading path behind each drone

### The interface

- Live 2D view with an altitude effect
- Start, pause, reset, and a speed slider
- Random or zero starting positions
- Click a drone to follow it, drag to pan, scroll to zoom
- Switch on or off the grid, drone labels, neighbor links, and the water spray
- Show flight trails to see the path each drone has flown
- Choose your own drone and background images
- Load simulation settings from a file

### Game mode

Fly one drone yourself with `W A S D`, hold `SPACE` to spray, and complete the mission targets.

---

## Run it

You need **JDK 21** and an internet connection for the first run (Maven downloads the libraries).

```
git clone https://github.com/Aryann004/SkySwarm-Simulator.git
cd SkySwarm-Simulator/Code
.\mvnw.cmd javafx:run
```

On macOS or Linux, use `./mvnw javafx:run` instead.

If you get `JAVA_HOME not found`, set it to your JDK folder and try again:

```
$env:JAVA_HOME = "C:\path\to\your\jdk-21"
```

---

## Controls

| Where | Action | Input |
|---|---|---|
| Simulation tab | Start / pause / reset | Buttons on the right |
| Simulation tab | Pan / zoom | Mouse drag / mouse wheel |
| Simulation tab | Follow a drone / stop following | Click / Ctrl + Click |
| Game tab | Move | `W` `A` `S` `D` |
| Game tab | Spray | Hold `SPACE` |

---

## Settings

Edit `Code/simulation.properties`, then use **Load Constants File** in the app.

| Setting | Meaning |
|---|---|
| `numDrones` | How many drones to simulate |
| `totalTime` | Length of the run in seconds |
| `commRange` | How far drones can talk to each other |
| `packetLoss` | Chance that a message is lost |
| `minSafeDistance` | Distance at which drones start pushing apart |
| `envWidth`, `envHeight`, `envDepth` | Size of the world |

---

## Project layout

```
SkySwarm-Simulator/
├── Code/
│   ├── pom.xml
│   ├── simulation.properties
│   └── src/main/
│       ├── java/
│       │   ├── SwarmEngine/       # simulation: drones, control, collisions, comms
│       │   └── SwarmDashboard/    # JavaFX app
│       └── resources/SwarmDashboard/swarm-view.fxml
├── Drone Resources/               # images
├── LICENSE
└── README.md
```

---

## What I changed

- Renamed the project to SkySwarm Simulator, including the packages (`SwarmEngine`, `SwarmDashboard`), the main classes (`SwarmMain`, `SwarmApp`, `SwarmDashboardController`), the FXML file, and the Maven project details
- Fixed the Maven `mainClass` setting so the app starts with `mvnw javafx:run`
- Updated the FXML to JavaFX 21 to match the dependency version and remove the startup warning
- Added the Maven wrapper configuration (`.mvn/wrapper`) so the project builds on a fresh machine
- Set the default fleet to 8 drones and a 120 s run in `simulation.properties`
- - Added a "Show flight trails" option that draws a fading path behind each drone
- Removed build output and generated files from the repo and added a `.gitignore`
- Removed an unused image from `Drone Resources`
- Wrote a new README with my own screenshots and Windows run instructions
- Built and tested on Windows with JDK 21

---

## License

MIT License. The original copyright notice is kept in [LICENSE](LICENSE), as the license requires.
