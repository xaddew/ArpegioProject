# ARPEGIO — 2D Video Game in Java Swing

**Arpegio** is a 2D platformer and combat video game developed in **Java** using **Java Swing**. The project implements a strict **Model-View-Controller (MVC)** architecture and serves as the final project for the course *Paradigmas de la Programación*.

## Plot
The Pianista, leader of a jazz band on the verge of breaking up, is transported to a governed abstract world. To return to the real world and reunite the band, the Pianist must traverse **24 interconnected rooms**, overcome traps, and face enemies to rescue his bandmates: the **Saxofonista** and the **Baterista**.

Each rescued member contributes their own weapon and attack pattern, allowing players to switch between abilities to defeat the main antagonist: the **Ente Superior**.

## Game Controls

| Action | Primary Keys | Alternative Keys |
| :--- | :---: | :---: |
| **Move Left** | `←` (Left Arrow) | `A` |
| **Move Right** | `→` (Right Arrow) | `D` |
| **Jump / Double Jump** | `Z` | `J` |
| **Fire Projectile** | `X` | `K` |
| **Switch Tool** | `Q` | — |
| **Pause Menu** | `ESC` | — |
| **Save Game** | `G` | — |
| **Load Game** | `C` | — |

## Project Structure
```text
Arpegio/
├── src/
│   ├── controlador/
│   │   └── JuegoControlador.java
│   ├── modelo/
│   │   ├── combate/       # Projectile.java, EnemyProjectile.java, Target.java
│   │   ├── enemigos/      # Enemy.java, MinorEnemy.java, SuperiorEntity.java
│   │   ├── escenario/     # Block.java, MovingPlatform.java, Lever.java
│   │   ├── gestores/      # LevelManager.java, LevelContent.java
│   │   ├── jugadores/     # BandMember.java, Pianist.java
│   │   └── Partida.java
│   ├── persistencia/      # FileManagement.java, RankingManagement.java, RankingLog.java
│   └── vista/             # MainWindow.java, GameWindow.java, LevelPanel.java, PauseMenu.java, RankingWindow.java
├── assets/
│   ├── niveles/           # CSV files for the 24 rooms (room1.csv - room24.csv)
│   └── ranking.csv        # History of highest scores
├── partida.txt            # Permanent game save file
└── README.md
```
## Compilation and Execution

### Prerequisites
* **Java Development Kit (JDK):** Version 17 or higher (compatible with JDK 21 / 24).
* **Recommended IDE:** Apache NetBeans IDE 31.
* *Tested only on Windows 11*

## Authors

* **[@xaddew](https://github.com/xaddew) | Christhoper** — Developer
* **[@galois392](https://github.com/galois392) | Vicente** — Developer
