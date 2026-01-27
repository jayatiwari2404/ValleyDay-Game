[33mcommit c95d6658d0c5e8f0ef6941fc6728e0671bf0d231[m
Author: [1;31mjayat2404[m <go49lab@mytum.de>
Date:   Mon Jan 26 11:31:42 2026 +0100

    J commit 12:
    Subject- implementation of tomato
    core changes-
    1. made a tomato java class which extends crops which is a base class for crops
    2.overriden the getCurrentAppearance and tick method  for specifications according to the tomato
    3. in tick method, the new elasped timer  for the tomato for each state is increased to 25 seconds for each state
    4.  the updated random probability of the player to plant a tomato was kept between (0.3 to 0.6) so it is randomly spawned.

1	1	core/src/de/tum/cit/aet/valleyday/ValleyDayGame.java
7	1	core/src/de/tum/cit/aet/valleyday/map/Player.java
59	0	core/src/de/tum/cit/aet/valleyday/map/Tomato.java
3	3	core/src/de/tum/cit/aet/valleyday/texture/Textures.java

[33mcommit 615ad244c277258cea14f5a877326d85c0a563fa[m
Author: [1;31mjayat2404[m <go49lab@mytum.de>
Date:   Mon Jan 26 10:01:57 2026 +0100

    J commit 11 -
    Subject - Bonus- added an extra crop - Pumpkin
    Core Changes :
    1. Created a pumkin class which extends the base crop class
    2. override the two methods, @getCurrentAppearance @Tick
    3. Increased the time for each state to 20 second before changing to another cropstate
    4. added Textures for 2 crops - Pumpkin and Tomatoes

1	1	.vscode/launch.json
104	1	README.md
1	1	core/src/de/tum/cit/aet/valleyday/ValleyDayGame.java
57	0	core/src/de/tum/cit/aet/valleyday/map/Pumpkin.java
19	0	core/src/de/tum/cit/aet/valleyday/texture/Textures.java

[33mcommit 39a8e7fbad963915c7af370eb6c6c26965f3eca6[m
Author: [1;31mjayat2404[m <go49lab@mytum.de>
Date:   Sat Jan 24 21:26:22 2026 +0100

    J commit 10:
    Subject - bonus - MultiDay Progression with consecutive maps
    Core Changes:
    1. created a multiday Progression where we implemented it with consecutive maps
    2. added 3 maps with increasing difficulty levels (map 1, 4, 5)
    3. created a method that initialize the multiday Game with map 1,  once the player wins the game, it automatically offers the option of next level.
    4. initialized an array for storing all the 3 maps.
    5. we implemented the option of retrying where the player get to play the same level as they failed to win

1	1	.vscode/launch.json
-	-	assets/audio/strangerThings.mp3
-	-	assets/texture/Demogorgan2.png
60	1	core/src/de/tum/cit/aet/valleyday/ValleyDayGame.java
2	1	core/src/de/tum/cit/aet/valleyday/audio/MusicTrack.java
1	0	core/src/de/tum/cit/aet/valleyday/map/Chicken.java
53	31	core/src/de/tum/cit/aet/valleyday/map/GameMap.java
1	1	core/src/de/tum/cit/aet/valleyday/map/MapLoader.java
20	0	core/src/de/tum/cit/aet/valleyday/map/Pumbaa.java
18	4	core/src/de/tum/cit/aet/valleyday/screen/GameLostScreen.java
7	4	core/src/de/tum/cit/aet/valleyday/screen/GameScreen.java
20	4	core/src/de/tum/cit/aet/valleyday/screen/GameWonScreen.java
73	1	core/src/de/tum/cit/aet/valleyday/screen/MenuScreen.java
2	3	core/src/de/tum/cit/aet/valleyday/texture/SpriteSheet.java
2	0	core/src/de/tum/cit/aet/valleyday/texture/Textures.java
184	341	maps/map-1.properties
367	0	maps/map-3.properties
248	0	maps/map-4.properties
296	0	maps/map-5.properties

[33mcommit a549f37b208ab6bffb0db32264f740a52b1735a7[m
Author: [1;31mjayat2404[m <go49lab@mytum.de>
Date:   Thu Jan 22 19:54:46 2026 +0100

    J commit 9:
    subject -  added Rain - bonus
    Core Changes :
    Core Changes:
    
    1. Rain Animations & Visuals: Added animations for rain and implemented a dedicated Rain class.
    
    2. Rendering Integration: Updated the GameScreen to render the rain overlay using the custom draw method defined in the Rain class.
    
    3. Dynamic Weather Logic: Implemented functionality for rain to occur at random intervals for specific durations.
    
    4. Gameplay Mechanics: Added a buff where active rain increases the growth speed of crops, regardless of their current growth state.
    
    5. Bug Fixes: Resolved a "ghost collision" issue where the player

-	-	assets/texture/rain.png
28	9	core/src/de/tum/cit/aet/valleyday/map/CollisionDetector.java
18	1	core/src/de/tum/cit/aet/valleyday/map/Crops.java
35	0	core/src/de/tum/cit/aet/valleyday/map/GameMap.java
2	2	core/src/de/tum/cit/aet/valleyday/map/Player.java
55	0	core/src/de/tum/cit/aet/valleyday/map/Rain.java
1	1	core/src/de/tum/cit/aet/valleyday/map/WildlifeVisitors.java
19	3	core/src/de/tum/cit/aet/valleyday/screen/GameScreen.java
8	2	core/src/de/tum/cit/aet/valleyday/texture/Animations.java
2	1	core/src/de/tum/cit/aet/valleyday/texture/SpriteSheet.java
0	0	.gitattributes => maps/.gitattributes

[33mcommit 4aadc360b4b5d367d64ab488c2107a78ef5a87ca[m
Author: [1;31mjayat2404[m <go49lab@mytum.de>
Date:   Tue Jan 20 21:15:08 2026 +0100

    J commit 7:
    Subject -  Bonus - Scoring System  for the player
    Core Changes
    1.  added scoring system on two basis
    a. added a method in the player class which calculates the final score which is a sum of the extra harvested plant and extra time saved.
    b. here we initialised two constant values for harvested plant (100) and for time (200), accordingly we will have our final score
    c. second criteria is solely on the basis of the harvested plant , when the player harvest (1.5x, 2x, 3x <)  times of the quota, accordingly we will assign the badge
    d. gold, silver and bronze (three badges)

-	-	assets/texture/badges.png
3	0	core/src/de/tum/cit/aet/valleyday/audio/MusicTrack.java
31	45	core/src/de/tum/cit/aet/valleyday/map/Player.java
19	1	core/src/de/tum/cit/aet/valleyday/screen/GameWonScreen.java
2	1	core/src/de/tum/cit/aet/valleyday/texture/SpriteSheet.java
6	0	core/src/de/tum/cit/aet/valleyday/texture/Textures.java
1	1	maps/map-2.properties
