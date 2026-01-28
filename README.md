# Valley Day

Crop' n Run
A fast-paced survival farming game built with Java and LibGDX.

Overview
Crop' n Run is a dynamic arcade-style farming game where efficiency is survival. Players have to manage a farm under a strict time limit. You must plant, grow, and harvest a specific quota of crops while shooing off wildlife and surviving the mysterious "Upside Down" threats.

This project was developed as part of the Introduction to Programming course at the Technical University of Munich (TUM).

Gameplay Mechanics:-
The core loop revolves around the Harvest Quota. You cannot leave the map until you have successfully harvested the required number of mature crops and found the exit gate. 
`
Crop Life Cycle:-
Crops progress through four distinct states. Note that only Mature crops count toward your quota.
Seed: The initial planted state.
Sprout: Early growth phase (10s from Seed for default crop).
Mature: Ready for harvest (10s from Sprout for default crop). 
Warning: These attract wildlife!
Rotten: If not harvested within 60 seconds, the crop spoils.

There are in total five Crops with distinct growth phase and harvestScore. Following are the crops we added:

Crop Type	                  Growth Phase (Duration)	      Harvest Score
Crop (Default)	                    10 Seconds	                1 Point
Potatoes	                        15 Seconds	                2 Points
Tomato	                            25 Seconds	                3 Points
CornPlant	                        30 Seconds	                3 Points
GoldenCrop	                        35 Seconds	                10 Points
Pumpkin                             20 Seconds                  2 points


Wildlife & AI:-
Chickens: Wander randomly but will prioritize moving toward and destroying Mature crops.
Pumbaa: Specialized wildlife that adds to the farm's chaos.
Demogorgan: Spawns if the player stays within the Hut's radius for >10s. It tracks the player's 
coordinates directly. 


Environmental Effects:-
Rain: Randomly triggers to double crop growth speed (2 times multiplier).
Drought: Randomly triggers to reduce the crop growth speed
Fog of War: adds fog throughout the map; cleared dynamically as the player explores (2-tile radius).
Scarecrows: Act as a defensive boundary; wildlife will flee if they get within 3 tiles.

Items & Tools:-
Collect these by clearing Debris or Rocks:
Shovel: Permanent upgrade; halves debris removal time.
Fertilizer: Consumable; instantly advances all crops by one growth stage.
Watering Can: Consumable; restores all Rotten crops to Mature and resets their rot timers.

Scoring & Badges:-
Your final score is calculated at the Game Won Screen:
Base Score: Points awarded for reaching the quota.
Bonus Crops: +400 points for every crop harvested over the quota.
Time Bonus: +200 points for every second remaining on the clock.

Badges Awarded:-
Bronze: Score < 35,000
Silver: Score between 35,000 and 50,000
Gold: Score > 50,000


Technical Architecture:-
Collision & Physics (Box2D)
Sensors vs. Solids:   Collectibles and Crops use isSensor = true to allow player overlapping, while Fences and Rocks use StaticBody for hard collisions.
Custom Contact Listener:  The CollisionDetector class manages real-time interactions by using instanceof checks to resolve collisions among the Player, Wildlife, and other game objects.
Map Generation
MapLoader: A utility class that parses .properties files using a custom coordinate system (x,y=type).
Dynamic Scaling: The game world uses a TILE_SIZE_PX of 16 and a SCALE factor of 4 for consistent pixel-art rendering.



Controls:-
Key                            Action                         Technical Description   
Arrows                         Move           8-directional movement with diagonal normalization.
A                              Farm           Plants a seed in empty soil or harvests a Mature crop.
S                              Shoo           Scares away wildlife within a 1-tile radius (blocked by    obstacles such as fences and debris).

D                              Clear          Hold to remove debris/rocks (1.0s default; 0.5s with Shovel)(rocks can only be removed with Shovel)

ESC                             Menu           Pauses game logic and returns to the main menu.



Technical Stack:-
Language: Java
Framework: LibGDX
Physics: Box2D (Collision detection and movement)
Build Tool: Gradle
Pattern: Object-Oriented Programming (Abstract classes for GameObjects, Obstacles, and MoveableObjects)



Key Features Implemented:
Custom Map Loader: Parses .properties files into coordinate-based game worlds.
Behavior of wildlife: Wildlife uses Euclidean distance to track crops and actively destroy them. It also flees from Scarecrows and avoids targeting crops within a certain distance of one.
Multi-day Progression: A leveling system that increases difficulty as you progress(includes 3 levels by default).
Dynamic HUD: Real-time tracking of scores, inventory, and the sunset countdown.

Installation & Running:-
Ensure you have Java 17+ installed.
Clone the repository:
git clone - https://go49lab@artemis.tum.de/git/ITP2526ITP2526PROJECTWORK/itp2526itp2526projectwork-abdullahmalikjayatiwari.git



Navigate to the folder:

Run the game using Gradle:


In order for the code to run we need to make sure to do these changes:-
For Mac - settings.mimeFilter = null; (In ValleyDayGame.java file)
// uncomment the following line to run on macOS (In launch.json)
//"vmArgs": "-XstartOnFirstThread"

For Windows  - settings.mimeFilter = "Text/Plain"; (In ValleyDayGame.java file)



Credits
Developed by:
Jaya Tiwari
Abdullah Malik


