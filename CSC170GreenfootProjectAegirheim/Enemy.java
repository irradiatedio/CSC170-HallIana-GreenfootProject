import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Enemy here.
 * 
 * @author Iana Hall
 * @version (a version number or a date)
 */
public class Enemy extends Actor
{
    /**
     * Act - do whatever the Enemy wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private String name;
    private int HP;
    private int currentHP;
    private int speed;
    private boolean huntsYou = false;
    private boolean ghost = false;
    private boolean hasGold = false;
    private int agression;
    private int attack;
    private int defense;
    private String[] passMyTurn = new String[3];

    private int waypointX = -1;
    private int waypointY = -1;
    private int wanderX = -1;
    private int wanderY = -1;
    private int wanderWait = 0;

    public Enemy(String name){
        if ("demoBeast".equals(name)){
            setImage("ppl1.png");
            this.name = name;
            this.HP = 20;
            this.currentHP = 20;
            this.speed = 1;
            this.huntsYou = true;
            this.ghost = false;
            this.hasGold = false;
            this.agression = 3;
            this.attack = 5;
            this.defense = 3;
            this.passMyTurn[0] = "\nThe eldrich creature shudders. \nParts of its alien body appear and disappear rapidly.";
            this.passMyTurn[1] = "\nPart of you is thankful this... \nthing won't follow you on your real adventure. \nWait, what?";
            this.passMyTurn[2] = "\nYou can't make heads or tails of this thing's anatomy...";

        } else if ("demoVigilant".equals(name)){
            setImage("ppl2.png");
            this.name = name;
            this.HP = 30;
            this.currentHP = 30;
            this.speed = 0;
            this.huntsYou = false;
            this.ghost = false;
            this.hasGold = false;
            this.agression = 3;
            this.attack = 10;
            this.defense = 4;
            this.passMyTurn[0] = "\nThis armorclad wight stands perfectly still\n...rattling with impatience.";
            this.passMyTurn[1] = "\nThis flavor text is a test.\nIf you are reading this, enemy.getRandomFlavor() is working.\nHm? No, I didn't say anything.";
            this.passMyTurn[2] = "\nThe watchman wedges its axe into a wall\nand looks down at the chain shackled to its leg.\nIt looks at your ring and howls!";

        }else if ("draugr".equals(name)){
            setImage("ppl2.png");
            this.name = "Draugr";
            this.HP = 30;
            this.currentHP = 30;
            this.speed = 2;
            this.huntsYou = true;
            this.ghost = false;
            this.hasGold = true;
            this.agression = 5;
            this.attack = 5;
            this.defense = 4;
            this.passMyTurn[0] = "\nThe draugr tenses, curling in on itself before whipping\nits head back to emit a scream of rage\nthat echoes off the dungeon walls!";
            this.passMyTurn[1] = "\nThere's so much gold embedded this thing's skin...";
            this.passMyTurn[2] = "\nNot satisfied with the axe in its hand, the draugr drops it\n and rips a new one out of its mummified body.";

        }else if ("domesticBeast".equals(name)){
            setImage("lizard2.png");
            this.name = "Domestic Beast";
            this.HP = 15;
            this.currentHP = 15;
            this.speed = 2;
            this.huntsYou = false;
            this.ghost = false;
            this.hasGold = true;
            this.agression = 6;
            this.attack = 4;
            this.defense = 3;
            this.passMyTurn[0] = "\nWhose horse(?) is this?\nWhy are there gold rings wrapped around its horns?";
            this.passMyTurn[1] = "\nThe goat... thing lowers its head to brandish\nits horns and hiss at you like lizard!";
            this.passMyTurn[2] = "\nIt stamps a hoof and pulverizes a rock underfoot...";

        }else if ("seaMonster".equals(name)){
            setImage("lobster.png");
            this.name = "Sea Monster";
            this.HP = 30;
            this.currentHP = 30;
            this.speed = 1;
            this.huntsYou = true;
            this.ghost = false;
            this.hasGold = false;
            this.agression = 6;
            this.attack = 10;
            this.defense = 4;
            this.passMyTurn[0] = "\nThe massive crustacean lets out a low gurgling\nas it runs you down unceasingly.";
            this.passMyTurn[1] = "\nIts mandibles part to reveal its horrible pit of a maw...";
            this.passMyTurn[2] = "\nThe beast snaps its largest claw...\nThe sound and the pressure wave almost made you black out!";

        }else if ("rodentOfUnusualSize".equals(name)){
            setImage("mouse.png");
            this.name = "Giant Dormouse";
            this.HP = 5;
            this.currentHP = 5;
            this.speed = 4;
            this.huntsYou = false;
            this.ghost = true;
            this.hasGold = true;
            this.agression = 8;
            this.attack = 5;
            this.defense = 7;
            this.passMyTurn[0] = "\nIt wiggles its furry tail, making the many rings\nbraided into it ring and clatter loudly.\nAdorable!";
            this.passMyTurn[1] = "\nYes, it's fluffy and about the size of a dog.\n\nNo, it won't let you pet it.";
            this.passMyTurn[2] = "\nIt's darting around faster that you can swing your oar!";

        }else if ("unaccountedHe".equals(name)){
            setImage("ppl1.png");
            this.name = "Unaccounted";
            this.HP = 20;
            this.currentHP = 20;
            this.speed = 3;
            this.huntsYou = false;
            this.ghost = false;
            this.hasGold = false;
            this.agression = 6;
            this.attack = 6;
            this.defense = 4;
            this.passMyTurn[0] = "\n\"Please, northerner.\"\nHe readies his spear with a trembling voice,\n\"Your goddess cast me out. It's nothing\npersonal, I just need that ring!\"";
            this.passMyTurn[1] = "\nYou recognize his face.\nHe was part of the southman merchant ship\n that exploded last spring.\nStill, it's you or him.";
            this.passMyTurn[2] = "\nThe heavy realization that neither Frith nor brotherhood\nwill stop either of you in this moment\nweighs heavy on your mind.";

        }else if ("unaccountedShe".equals(name)){
            setImage("ppl1.png");
            this.name = "Unaccounted";
            this.HP = 20;
            this.currentHP = 20;
            this.speed = 3;
            this.huntsYou = false;
            this.ghost = false;
            this.hasGold = false;
            this.agression = 6;
            this.attack = 4;
            this.defense = 6;
            this.passMyTurn[0] = "\n\"Please, felagis.\"\nShe raises her shield with a steady voice,\n\"We can't pass on without an offering.\nI need that gold so I can finally rest!\"";
            this.passMyTurn[1] = "\nYou recognize her face.\nShe was part of the lost voyage to the west lands.\nUnfortunately, it's you or her.";
            this.passMyTurn[2] = "\nThe heavy realization that neither Frith nor sisterhood\nwill stop either of you in this moment\nweighs heavy on your mind.";
        }
        
        GreenfootImage img = getImage();
        if (name.equals("seaMonster")){
            img.scale(110,100);
        } else {
            img.scale(55, 55);
        }
        setImage(img);
    }   

    public void act()
    {
            checkPlayerMovement();
    }

    public void checkPlayerMovement(){
        if (getWorld().getObjects(Player.class).isEmpty()){
            return;
        }
        Player player = (Player) getWorld().getObjects(Player.class).get(0);

        if (player!= null) {
            if (player.playerMovement()){
                if (huntsYou){
                    pursuePlayer(player);
                } else {
                    wander();
                }
            }
        }
    }

    public void pursuePlayer(Player player) {
        int oldX = getX();
        int oldY = getY();

        int targetX = player.getX();
        int targetY = player.getY();

        if (!ghost) {
            SeaBed world = (SeaBed) getWorld();
            int tileSize = world.getTileSize(); 

            int foeCol = oldX / tileSize;
            int foeRow = oldY / tileSize;
            int playerCol = player.getX() / tileSize;
            int playerRow = player.getY() / tileSize;

            // Only use maze tile targeting when in a different grid cell than the player
            if (foeCol != playerCol || foeRow != playerRow) {
                int[] nextTile = world.getNextStep(foeCol, foeRow, playerCol, playerRow);
                targetX = (nextTile[0] * tileSize) + (tileSize / 2);
                targetY = (nextTile[1] * tileSize) + (tileSize / 2);
            }
        }

        int foeX = oldX - targetX;
        int foeY = oldY - targetY;

        int[] difference = {foeX, foeY};
        int[] steps = new int[2];

        for (int i = 0; i < difference.length; i++) {
            if (difference[i] > 0) {
                steps[i] = -Math.min(speed, difference[i]);
            } else if (difference[i] < 0) {
                steps[i] = Math.min(speed, -difference[i]);
            } else {
                steps[i] = 0;
            }
        }

        int stepX = steps[0];
        int stepY = steps[1];

        if (Math.abs(foeX) > Math.abs(foeY)) {
            // Try horizontal
            setLocation(oldX + stepX, oldY);
            if (!ghost && (isTouching(Wall.class) || isTouching(AccessPoint.class))) {
                setLocation(oldX, oldY + stepY);
                if (!ghost && (isTouching(Wall.class) || isTouching(AccessPoint.class))) {
                    setLocation(oldX, oldY);
                }
            }
        } else {
            // Try vertical
            setLocation(oldX, oldY + stepY);
            if (!ghost && (isTouching(Wall.class) || isTouching(AccessPoint.class))) {
                setLocation(oldX + stepX, oldY);
                if (!ghost && (isTouching(Wall.class) || isTouching(AccessPoint.class))) {
                    setLocation(oldX, oldY);
                }
            }
        }
    }

    public void wander() {
        int oldX = getX();
        int oldY = getY();

        SeaBed world = (SeaBed) getWorld();
        int tileSize = world.getTileSize();

        int foeCol = oldX / tileSize;
        int foeRow = oldY / tileSize;

        // Pick a new wall-free point within 3 tiles if none is set or it has reached one
        // First-time setup: pick an initial waypoint immediately
        if (wanderX == -1) {
            int[] targetTile = world.getWanderWaypoint(foeCol, foeRow, ghost);
            wanderX = (targetTile[0] * tileSize) + (tileSize / 2);
            wanderY = (targetTile[1] * tileSize) + (tileSize / 2);
        }
        // when reaching a waypoint, pause briefly before moving to the next
        else if (oldX == wanderX && oldY == wanderY) {
            if (wanderWait > 0) {
                wanderWait--;
                // Stand still for this frame
                return; 
            }
            int[] targetTile = world.getWanderWaypoint(foeCol, foeRow, ghost);
            wanderX = (targetTile[0] * tileSize) + (tileSize / 2);
            wanderY = (targetTile[1] * tileSize) + (tileSize / 2);
            // Pause 20–59 frameS
            wanderWait = Greenfoot.getRandomNumber(40) + 20; 
        }

        int targetX = wanderX;
        int targetY = wanderY;

        if (!ghost) {
            int goalCol = wanderX / tileSize;
            int goalRow = wanderY / tileSize;

            if (foeCol != goalCol || foeRow != goalRow) {
                int[] nextTile = world.getNextStep(foeCol, foeRow, goalCol, goalRow);
                targetX = (nextTile[0] * tileSize) + (tileSize / 2);
                targetY = (nextTile[1] * tileSize) + (tileSize / 2);
            }
        }

        int foeX = oldX - targetX;
        int foeY = oldY - targetY;

        int[] difference = {foeX, foeY};
        int[] steps = new int[2];

        for (int i = 0; i < difference.length; i++) {
            if (difference[i] > 0) {
                steps[i] = -Math.min(speed, difference[i]);
            } else if (difference[i] < 0) {
                steps[i] = Math.min(speed, -difference[i]);
            } else {
                steps[i] = 0;
            }
        }

        int stepX = steps[0];
        int stepY = steps[1];

        if (Math.abs(foeX) > Math.abs(foeY)) {
            setLocation(oldX + stepX, oldY);
            if (!ghost && (isTouching(Wall.class) || isTouching(AccessPoint.class))) {
                setLocation(oldX, oldY + stepY);
                if (!ghost && (isTouching(Wall.class) || isTouching(AccessPoint.class))) {
                    setLocation(oldX, oldY);
                    // Blocked—pick a new waypoint next frame
                    wanderX = -1; 
                }
            }
        } else {
            setLocation(oldX, oldY + stepY);
            if (!ghost && (isTouching(Wall.class) || isTouching(AccessPoint.class))) {
                setLocation(oldX + stepX, oldY);
                if (!ghost && (isTouching(Wall.class) || isTouching(AccessPoint.class))) {
                    setLocation(oldX, oldY);
                    // Blocked—pick a new waypoint next frame
                    wanderX = -1;
                }
            }
        }
    }

    //battle getters
    public int getHP() {
        return HP;
    }

    public int getCurrentHP(){
        return currentHP;
    }

    public void takeDamage(int amount){
        currentHP = Math.max(0, currentHP- amount);
    }

    public int getFoeAttack (){
        return attack;
    }

    public int getFoeDefense() {
        return defense;
    }

    public int getAggression(){
        return agression;
    }

    public String getFoeName () {
        return name;
    }

    public String getRandomFlavor (){
        int index = Greenfoot.getRandomNumber(passMyTurn.length);
        return passMyTurn[index];
    }
    
    public boolean getGold(){
        return hasGold;
    }
}
