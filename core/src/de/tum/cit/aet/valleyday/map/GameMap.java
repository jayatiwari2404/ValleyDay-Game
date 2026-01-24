package de.tum.cit.aet.valleyday.map;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import de.tum.cit.aet.valleyday.ValleyDayGame;
import de.tum.cit.aet.valleyday.audio.MusicTrack;
import static de.tum.cit.aet.valleyday.map.GameObject.getEDistance;

/**
 * Represents the game map.
 * Holds all the objects and entities in the game.
 */
public class GameMap {

    // A static block is executed once when the class is referenced for the first
    // time.
    static {
        // Initialize the Box2D physics engine.
        com.badlogic.gdx.physics.box2d.Box2D.init();
    }

    // Box2D physics simulation parameters (you can experiment with these if you
    // want, but they work well as they are)
    /**
     * The time step for the physics simulation.
     * This is the amount of time that the physics simulation advances by in each
     * frame.
     * It is set to 1/refreshRate, where refreshRate is the refresh rate of the
     * monitor, e.g., 1/60 for 60 Hz.
     */
    private static final float TIME_STEP = 1f / Gdx.graphics.getDisplayMode().refreshRate;
    /** The number of velocity iterations for the physics simulation. */
    private static final int VELOCITY_ITERATIONS = 6;
    /** The number of position iterations for the physics simulation. */
    private static final int POSITION_ITERATIONS = 2;
    /**
     * The accumulated time since the last physics step.
     * We use this to keep the physics simulation at a constant rate even if the
     * frame rate is variable.
     */
    private float physicsTime = 0;

    /** The game, in case the map needs to access it. */
    private final ValleyDayGame game;
    /** The Box2D world for physics simulation. */
    private final World world;

    // Game objects
    private final Player player;

    // Exit
    private Exit exit;

    // private final Chest chest;

    // private final Flowers[][] flowers;

    private final Grass[][] grass;

    private final List<GameObject> gameObjects = new ArrayList<>();

    private final List<Fence> fences = new ArrayList<>();

    private final List<Debris> debris = new ArrayList<>();

    private final List<WildlifeVisitors> wildlife = new ArrayList<>();

    private final List<Collectibles> collectibles = new ArrayList<>();

    private final List<Crops> crops = new ArrayList<>();

    private final List<Fog> fogOfWar = new ArrayList<>();

    private Demogorgan demogorgan;

    private Hut hut;

    private ScareCrow scareCrow;

    private boolean raining = false;

    private float rainTimer = 0;

    private final float maxRainTimer = 15;

    private boolean fogOfWarOff = false;

    // private final List<Rock> rocks = new ArrayList<>();

    public GameMap(ValleyDayGame game, Map<Coordinate, Integer> parsedMap) {
        /*
         * this.game = game;
         * this.world = new World(Vector2.Zero, true);
         * // Create a player with initial position (1, 3)
         * this.player = new Player(this.world, 1, 3);
         * // Create a chest in the middle of the map
         * this.chest = new Chest(world, 3, 3);
         * // Create flowers in a 7x7 grid
         * this.flowers = new Flowers[7][7];
         * for (int i = 0; i < flowers.length; i++) {
         * for (int j = 0; j < flowers[i].length; j++) {
         * this.flowers[i][j] = new Flowers(i, j);
         * }
         * }
         */

        // Generate a Map with the parsedMap hashMap from MapLoader class
        this.game = game;
        this.world = new World(Vector2.Zero, true);

        // register a CollisionDetector
        this.world.setContactListener(new CollisionDetector());

        Player tempPlayer = null;

        Debris tempExit = null;

        /*
         * Dynamic Map size calculator to populate the Map with grass tiles before
         * placing the
         * custom objects from parsedMap from the map files
         */
        int xLargest = parsedMap.entrySet().stream()
                .mapToInt(t -> t.getKey().getX())
                .max()
                .orElse(0);
        int yLargest = parsedMap.entrySet().stream()
                .mapToInt(t -> t.getKey().getY())
                .max()
                .orElse(0);
        // increase size of array by 1 to cover the extreme edges of the map.
        this.grass = new Grass[xLargest + 1][yLargest + 1];

        // Background Generation: Fill the world with a base layer of grass

        for (int i = 0; i <= xLargest; i++) {
            for (int j = 0; j <= yLargest; j++) {
                this.grass[i][j] = new Grass(i, j);
            }
        }

        // Bonus -- FogOfWar generation: Fill the world with a layer of fog

        if (fogOfWarOff == false) {
            for (int i = 0; i <= xLargest; i++) {
                for (int j = 0; j <= yLargest; j++) {
                    this.fogOfWar.add(new Fog(i, j));
                }
            }
        }

        //// Object Spawning: Iterate through parsed data to place specific custom
        //// tiles/Objects
        for (Map.Entry<Coordinate, Integer> entry : parsedMap.entrySet()) {

            Coordinate c = entry.getKey();
            TileType type = TileType.fromValue(entry.getValue());
            if (type == null) {
                Gdx.app.error("MapLoader", "Skipping unknown tile ID: " + entry.getValue());
                continue; // Move to the next tile instead of crashing
            }

            // Create the appropriate game object based on tile type
            switch (type) {
                case FENCE -> {
                    Fence fence = new Fence(world, c.getX(), c.getY());
                    fences.add(fence);
                    gameObjects.add(fence);
                }
                case DEBRIS -> {
                    float weightage = MathUtils.random();
                    if (weightage > 0.10) {
                        Debris d = new Debris(world, c.getX(), c.getY());
                        debris.add(d);
                        gameObjects.add(d);
                    } else if (weightage <= 0.05 && this.getHut() == null) {
                        this.hut = new Hut(world, c.getX(), c.getY());
                        this.gameObjects.add(this.hut);
                    } else if (weightage > 0.05 && weightage <= 0.10 && this.scareCrow == null) {
                        this.scareCrow = new ScareCrow(world, c.getX(), c.getY());
                        this.gameObjects.add(this.scareCrow);
                    } else {
                        Rock d = new Rock(world, c.getX(), c.getY());
                        debris.add(d);
                        gameObjects.add(d);
                    }
                }
                case ENTRANCE -> {
                    tempPlayer = new Player(world, c.getX(), c.getY());
                    System.out.println("player spawns here" + c.getX() + ", " + c.getY());
                }
                case WILDLIFE_VISITOR -> {
                    float random = MathUtils.random();
                    if (random > 0.1) {
                        WildlifeVisitors wildlifeVisitor = new Chicken(world, c.getX(), c.getY());
                        System.out.println("chicken created in (" + c.getX() + ", " + c.getY() + ")");
                        wildlife.add(wildlifeVisitor);
                        gameObjects.add(wildlifeVisitor);
                    } else {
                        WildlifeVisitors wildlifeVisitor = new Pumbaa(world, c.getX(), c.getY());
                        System.out.println("Pumba created at (" + c.getX() + ", " + c.getY() + ")");
                        wildlife.add(wildlifeVisitor);
                        gameObjects.add(wildlifeVisitor);

                    }

                }
                case EXIT -> {
                    tempExit = new Debris(world, c.getX(), c.getY());
                }

                // Create debris with hidden collectibles inside
                case FERTILIZER -> {
                    Debris d = new Debris(world, c.getX(), c.getY());
                    d.setHiddenItem(TileType.FERTILIZER);
                    debris.add(d);
                    gameObjects.add(d);
                }
                case WATERING_CAN -> {
                    Debris d = new Debris(world, c.getX(), c.getY());
                    d.setHiddenItem(TileType.WATERING_CAN);
                    debris.add(d);
                    gameObjects.add(d);

                }
                case SHOVEL -> {
                    Debris d = new Debris(world, c.getX(), c.getY());
                    d.setHiddenItem(TileType.SHOVEL);
                    debris.add(d);
                    gameObjects.add(d);
                }
            }
        }

        // Safety: Fallback if the map file is missing an ENTRANCE (ID 2)
        if (tempPlayer == null) {
            // takes random x and y position and tries to assign player to this position if
            // there empty soil
            while (tempPlayer == null) {
                boolean occupied = false;
                int x = MathUtils.random(0, xLargest);
                int y = MathUtils.random(0, yLargest);
                for (GameObject object : this.getGameObjects()) {
                    if ((object.getX() == x) && (object.getY() == y)) {
                        occupied = true;
                        break;
                    }
                }
                if (occupied == false) {
                    tempPlayer = new Player(world, x, y);
                    Gdx.app.error("GameMap", "No Entrance found in map file! Spawning player at.(" + tempPlayer.getX()
                            + ", " + tempPlayer.getY() + ")");
                }
            }

            this.player = tempPlayer;
        } else {
            this.player = tempPlayer;
        }
        // initializing exit
        if (tempExit == null) {
            if (this.debris.isEmpty()) {
                Gdx.app.error("gameMap", "No debris found in map! Cannot place exit.");
            } else {
                int i = MathUtils.random(0, this.debris.size() - 1);
                boolean exitSet = false;

                while (exitSet == false) {
                    if (this.debris.get(i).getHiddenItem() == null) {
                        this.debris.get(i).setHiddenItem(TileType.EXIT);
                        exitSet = true;
                        Gdx.app.error("gameMap", "exit will spawn at this position :(" + this.debris.get(i).getX()
                                + ", " + this.debris.get(i).getY() + ")");
                    } else {
                        i++;
                        // i = MathUtils.random(0, this.debris.size());
                    }
                }
            }
        } else {
            tempExit.setHiddenItem(TileType.EXIT);
            this.debris.add(tempExit);
            this.gameObjects.add(tempExit);
            Gdx.app.error("gameMap",
                    "exit will spawn at this default position :(" + tempExit.getX() + ", " + tempExit.getY() + ")");
        }

    }

    /**
     * Updates the game state. This is called once per frame.
     * Every dynamic object in the game should update its state here.
     * 
     * @param frameTime the time that has passed since the last update
     */
    public void tick(float frameTime) {
        // Update player state (movement, animations, input handling)
        this.player.tick(frameTime);

        // wildlife movement
        for (WildlifeVisitors wildlifeVisitor : this.getWildlife()) {
            wildlifeVisitor.tick(frameTime);
        }

        // crop growing
        for (Crops crop : this.getCrops()) {
            crop.tick(frameTime);
        }

        // Handle debris removal if the player has held the D key for 1 second
        if (this.player.WantsToRemoveDebris() == true) {
            this.getPlayer().removeDebris(this);
            this.getPlayer().setWantsToRemoveDebris(false);
        }

        // Handle shooing of Wildlife visitors
        if (this.player.WantsToShooWildlifeVisitor() == true) {
            this.getPlayer().shoo(this);
            this.getPlayer().setWantsToShooWildlifeVisitor(false);
        }

        this.getPlayer().removeCollectible(this);

        if (this.player.isWantsToPlantOrHarvestCrop() == true) {
            this.player.harvestOrPlantCrop(this);
            this.player.setWantsToPlantOrHarvestCrop(false);
        }

        List<Crops> cropsToDestroy = this.crops.stream()
                .filter(Crops::isDestroyCrop)
                .collect(Collectors.toList());

        for (Crops crop : cropsToDestroy) {
            if (crop.isDestroyCrop() == true) {
                this.crops.remove(crop);
                this.gameObjects.remove(crop);
                crop.destroy();
            }
        }

        // gameLostScreen -> Case1: wildlifeTouchesPlayer and Case2 : ranOutOfTime
        if (player.isWildlifeTouchesPlayer() || player.isDemogorganTouchesPlayer()) {
            game.goToGameLostScreen();

        }
        if (player.isRanOutOfTime()) {
            game.goToGameLostScreen();
        }

        // check if player has fullfilled harvest quota, than unlock exit.
        if (player.getNumOfCropsHarvested() >= player.getHarvestQuota()) {
            if (exit != null) {
                exit.setUnlocked(true);
            }
        }

        // if collision detector detects collision between player and exit after it has
        // been unlocked
        if (player.isHasWonTheGame()) {
            game.goToGameWonScreen();
        }

        // GameLost screen if player ran out of time
        if (player.isRanOutOfTime()) {
            game.goToGameLostScreen();
        }

        for (WildlifeVisitors wildLife : this.wildlife) {
            wildLife.getMovementDirection(this);
        }

        // destroy hut when the threshold is met
        if (this.hut != null) {

            this.hut.playerWithinHutRadius(this, frameTime);

            if (this.hut.getTimer() >= this.hut.getThresholdTime()) {
                float x = this.hut.getX();
                float y = this.hut.getY();
                this.gameObjects.remove(this.hut);
                this.hut.destroy();
                MusicTrack.DEMOGORGAN2.play();
                this.hut = null;

                this.demogorgan = new Demogorgan(world, x, y);
                this.wildlife.add(demogorgan);
                this.gameObjects.add(demogorgan);
            }
        }
        if (this.demogorgan != null) {
            this.getDemogorgan().attackPlayer(this);
        }

        // tick method for Rain and it's effect on the growth of the crops
        if (this.raining == false) {
            for (Crops crop : this.getCrops()) {
                crop.setCropGrowthSpeed(1);
            }
            float random = MathUtils.random();
            if (random <= 0.0005) {
                this.raining = true;
                this.rainTimer = 0;
            }
        }
        if (this.raining == true) {
            for (Crops crop : this.getCrops()) {
                crop.setCropGrowthSpeed(2);
            }
            this.rainTimer += frameTime;
            if (this.rainTimer >= this.maxRainTimer) {
                this.raining = false;
            }
        }

        /* Clear fog of war as Player explores the map */
        Iterator<Fog> fogIterator = this.getFogOfWar().iterator();

        while (fogIterator.hasNext()) {
            Fog fog = fogIterator.next();
            if (getEDistance(fog, this.player) <= 2f) {
                fogIterator.remove();
            }
        }

        doPhysicsStep(frameTime);

        // calls removeCollectible method to collect collectibles when collision is
        // detected
        /*
         * call after doPhysicsStep to ensure that any collisions detected during the
         * current frame's physics simulation are handled immediately before the next
         * frame is rendered.
         * because box2d doesnt allow modification(such as removing objects) because it
         * is locked during physics step
         */
        // this.getPlayer().removeCollectible(this);
    }

    /**
     * Performs as many physics steps as necessary to catch up to the given frame
     * time.
     * This will update the Box2D world by the given time step.
     * 
     * @param frameTime Time since last frame in seconds
     */
    private void doPhysicsStep(float frameTime) {
        this.physicsTime += frameTime;
        while (this.physicsTime >= TIME_STEP) {
            this.world.step(TIME_STEP, VELOCITY_ITERATIONS, POSITION_ITERATIONS);
            this.physicsTime -= TIME_STEP;
        }
    }

    /** Returns the player on the map. */
    public Player getPlayer() {
        return player;
    }

    public static float getTimeStep() {
        return TIME_STEP;
    }

    public static int getVelocityIterations() {
        return VELOCITY_ITERATIONS;
    }

    public static int getPositionIterations() {
        return POSITION_ITERATIONS;
    }

    public float getPhysicsTime() {
        return physicsTime;
    }

    public ValleyDayGame getGame() {
        return game;
    }

    public World getWorld() {
        return world;
    }

    // gets the grass 2d array as a collected list of Grass objects.
    /**
     * Returns all grass tiles on the map as a flat list.
     * Converts the 2D grass array into a single list for easier iteration.
     * 
     * @return A list of all grass tiles.
     */
    public List<Grass> getGrass() {
        return Arrays.stream(grass)
                .flatMap(g -> Arrays.stream(g))
                .collect(Collectors.toList());
    }

    public List<Fence> getFences() {
        return fences;
    }

    public List<Debris> getDebris() {
        return debris;
    }

    public List<WildlifeVisitors> getWildlife() {
        return wildlife;
    }

    public List<Collectibles> getCollectibles() {
        return collectibles;
    }

    public void setExit(Exit exit) {
        this.exit = exit;
    }

    public List<GameObject> getGameObjects() {
        return gameObjects;
    }

    public List<Crops> getCrops() {
        return crops;
    }

    public Exit getExit() {
        return exit;
    }

    public Demogorgan getDemogorgan() {
        return demogorgan;
    }

    public Hut getHut() {
        return hut;
    }

    public boolean isRaining() {
        return raining;
    }

    public List<Fog> getFogOfWar() {
        return fogOfWar;
    }

    public ScareCrow getScareCrow() {
        return scareCrow;
    }

    /*
     * public List<Rock> getRocks() {
     * return rocks;
     * }
     */

    /**
     * Returns the chest on the map.
     * public Chest getChest() {
     * return chest;
     * }
     */

    /**
     * Returns the flowers on the map.
     * public List<Flowers> getFlowers() {
     * return Arrays.stream(flowers).flatMap(Arrays::stream).toList();
     * }
     */
}
