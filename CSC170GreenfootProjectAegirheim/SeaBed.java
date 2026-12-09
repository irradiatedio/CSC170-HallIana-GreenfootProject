import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class seaBed here.
 * 
 * @author Iana Hall 
 * @version (a version number or a date)
 */
public class SeaBed extends World
{

    /**
     * Constructor for objects of class seaBed.
     * 
     */
    
    private GreenfootSound mapLoad = new GreenfootSound("sound1.wav");
    //make tile size
    //a tile size of 65 is small enough to prevent slipping into the walls, and 
    //big enough to make rounding corners and corridors forgiving.
    private static final int TILE_SIZE = 65;
    // create the coord array for the Respawn Point Actor
    private int[] respawnCoords = new int[2];
    //hold for the current map data
    private char[][] activeMap;
    //reference for pathfinding
    private void pathfindMap(char[][] currentMap){
        this.activeMap = currentMap;
    }

    //the game is not randomly generated, so each map is hardcoded on a 2d array
    //w = wall
    //. = empty space
    //p = player

    //z = DemoBeast
    //Z = DemoVigilant
    //D = Domestic Beast
    //d = Draugr
    //S = Sea Monster
    //R = Giant Rat
    //U = Unaccounted (He/Him)
    //u = Unaccounted (She/Her)

    //A= Access Point 1
    //a= Access Switch 1
    //B= Access Point 2
    //b= Access Switch 2
    //C= Access Point 3
    //c= Access Swtich 3

    //e = Escape
    //r = Respawn Point
    /*
    private char[][] seaBedDEMO = {
    {'w','w','w','w','w','w','w','w','w','w','w','w','w','w'},
    {'w','p','.','.','.','A','.','.','.','.','.','.','z','w'},
    {'w','r','.','.','.','w','w','w','.','w','w','w','w','w'},
    {'w','.','a','.','.','w','.','w','.','.','.','.','.','w'},
    {'w','.','.','.','.','w','.','w','w','w','w','w','.','w'},
    {'w','w','w','w','w','.','.','.','.','.','.','.','.','w'},
    {'w','.','.','.','.','.','w','w','w','w','.','w','w','w'},
    {'w','.','.','.','w','w','w','.','b','w','.','w','.','w'},
    {'w','.','.','.','.','.','w','.','w','w','.','w','.','w'},
    {'w','w','w','w','w','.','w','.','w','.','.','.','.','w'},
    {'w','.','.','.','w','.','.','.','.','.','.','w','w','w'},
    {'w','.','e','.','w','w','w','w','w','w','.','.','.','w'},
    {'w','.','.','.','B','Z','.','.','.','.','.','w','.','w'},
    {'w','w','w','w','w','w','w','w','w','w','w','w','w','w'},
    };
     */

    private char[][] seaBedOne = {
            {'w','w','w','w','w','w','w','w','w','w','w','w','w','w'},
            {'w','.','.','.','.','.','.','.','.','.','.','D','.','w'},
            {'w','.','w','w','w','w','w','w','w','.','.','.','.','w'},
            {'w','.','w','a','.','.','.','.','w','w','w','.','w','w'},
            {'w','.','w','.','.','.','.','.','.','.','.','.','.','w'},
            {'w','.','w','.','.','.','.','D','.','.','.','.','.','w'},
            {'w','.','w','.','.','D','.','.','.','.','w','w','w','w'},
            {'w','.','.','w','.','.','.','.','.','.','A','.','.','w'},
            {'w','.','.','w','w','w','w','.','d','.','w','.','w','w'},
            {'w','.','.','.','.','.','.','.','.','.','w','.','w','w'},
            {'w','.','.','D','.','.','.','.','.','w','w','.','w','w'},
            {'w','.','.','.','.','.','w','.','.','w','.','.','.','w'},
            {'w','p','w','w','w','w','r','.','.','w','.','e','.','w'},
            {'w','w','w','w','w','w','w','w','w','w','w','w','w','w'},
        };

    private char[][] seaBedTwo = {
            {'w','w','w','w','w','w','w','w','w','w','w','w','w','w'},
            {'w','p','w','.','.','.','.','.','.','.','R','.','.','w'},
            {'w','.','.','.','.','.','.','.','.','.','.','.','.','w'},
            {'w','.','R','w','w','w','w','.','w','w','w','.','.','w'},
            {'w','.','w','w','.','.','.','.','.','.','w','w','.','w'},
            {'w','.','w','a','.','.','.','.','.','.','.','w','R','w'},
            {'w','.','w','.','.','.','.','.','.','.','.','w','.','w'},
            {'w','.','w','.','.','.','S','.','.','.','.','.','.','w'},
            {'w','.','.','.','.','.','.','.','.','.','b','w','.','w'},
            {'w','.','.','w','.','.','.','.','.','.','w','w','.','w'},
            {'w','.','R','.','.','w','A','w','.','w','w','.','.','w'},
            {'w','.','.','.','.','w','B','w','.','.','.','R','.','w'},
            {'w','.','.','.','r','w','e','w','.','.','.','.','.','w'},
            {'w','w','w','w','w','w','w','w','w','w','w','w','w','w'},
        };

    private char[][] seaBedThree = {
            {'w','w','w','w','w','w','w','w','w','w','w','w','w','w'},
            {'w','.','.','p','.','.','w','.','.','.','.','.','.','w'},
            {'w','.','.','.','.','.','w','.','u','.','w','b','.','w'},
            {'w','.','w','.','w','.','w','.','.','w','w','w','.','w'},
            {'w','.','.','.','.','.','w','.','w','w','w','w','.','w'},
            {'w','.','w','r','w','.','A','.','.','.','.','.','.','w'},
            {'w','.','.','.','.','.','w','.','.','.','.','U','.','w'},
            {'w','.','w','.','w','.','w','.','.','.','.','.','.','w'},
            {'w','.','.','.','d','.','w','B','w','w','w','w','w','w'},
            {'w','w','w','w','a','w','w','.','.','.','.','.','d','w'},
            {'w','w','.','.','w','.','.','.','.','w','.','w','.','w'},
            {'w','e','.','.','C','.','.','U','.','w','.','w','.','w'},
            {'w','w','U','.','w','.','u','.','.','.','.','.','c','w'},
            {'w','w','w','w','w','w','w','w','w','w','w','w','w','w'},
        };           

    int currentLevel = 1;
    //OH. I could make a custom level mode with this. To Do(if time), implement a Level Editor???

    public SeaBed()
    {    
        // Sets the world to a size equal to 14 x 14 tiles
        super(14 * TILE_SIZE, 14 * TILE_SIZE, 1);
        // Make tan
        Color tan = new Color(210, 180, 140);
        // Make one pixel of tan. Set as repeating background.
        GreenfootImage bgImage = new GreenfootImage(1,1);
        bgImage.setColor(tan);
        bgImage.drawRect(0,0,1,1);
        setBackground(bgImage);
        
        //makes sure Score is always on top
        setPaintOrder(Score.class, Player.class, Wall.class, Enemy.class);

        generateMap(seaBedOne);
        Score score = new Score(); 
        addObject(score, 80, 30);

        //prepare();
        prepare();
    }

    private void generateMap(char[][] currentMap){
        mapLoad.play();
        this.activeMap = currentMap;

        //to save hasGold, isBrave, and Current HP between maps

        boolean savedGold = true;
        boolean savedBrave = true;
        int savedCHP = 20;

        if (!getObjects(Player.class).isEmpty()) {
            Player player = (Player) getObjects(Player.class).get(0);
            savedGold = player.getGold();
            savedBrave = player.getBrave();
            savedCHP = player.getCurrentHP();
        }

        //clear all actors (except score) on the map to prepare for the next
        removeObjects(getObjects(Wall.class));
        removeObjects(getObjects(Player.class));
        removeObjects(getObjects(Enemy.class));
        removeObjects(getObjects(Escape.class));
        removeObjects(getObjects(AccessPoint.class));
        removeObjects(getObjects(AccessSwitch.class)); 

        int[][] accessPair1 = {{-1,-1},{-1,-1}};
        int[][] accessPair2 = {{-1,-1},{-1,-1}};
        int[][] accessPair3 = {{-1,-1},{-1,-1}};

        //accessPair_[0][] are for the coords for the Access Point, while accessPair[1][] are for the Access Switch
        //accessPair_[][0] is x, accessPair_[][1] is y
        //respawnPoint[0] is x, respawnPoint[1] is y

        for (int row = 0 ; row < currentMap.length; row++){
            for (int col = 0 ; col < currentMap[row].length; col++){
                //calculate placement of pixels, centering on the actor
                int x = (col * TILE_SIZE) + (TILE_SIZE / 2);
                int y = (row * TILE_SIZE) + (TILE_SIZE / 2);

                //setting up tiles
                if (currentMap[row][col] == 'w') {
                    addObject(new Wall(), x, y);
                } else if (currentMap[row][col] == 'p'){
                    Player player = new Player();
                    player.setGold(savedGold);
                    player.setBrave(savedBrave);
                    player.setCurrentHP(savedCHP);
                    addObject(player, x, y);
                } else if (currentMap[row][col] == 'z'){
                    addObject(new Enemy("demoBeast"), x, y);
                } else if (currentMap[row][col] == 'Z'){
                    addObject(new Enemy("demoVigilant"), x, y);
                }else if (currentMap[row][col] == 'd'){
                    addObject(new Enemy("draugr"), x, y);
                }else if (currentMap[row][col] == 'D'){
                    addObject(new Enemy("domesticBeast"), x, y);
                }else if (currentMap[row][col] == 'S'){
                    addObject(new Enemy("seaMonster"), x, y);
                }else if (currentMap[row][col] == 'R'){
                    addObject(new Enemy("rodentOfUnusualSize"), x, y);
                }else if (currentMap[row][col] == 'U'){
                    addObject(new Enemy("unaccountedHe"), x, y);
                }else if (currentMap[row][col] == 'u'){
                    addObject(new Enemy("unaccountedShe"), x, y);
                } else if (currentMap[row][col] == 'A'){
                    //create the first access point
                    accessPair1[0][0] = col;
                    accessPair1[0][1] = row;
                    //addObject(new accessPoint(), x, y);
                } else if (currentMap[row][col] == 'a'){
                    //create the first access switch
                    accessPair1[1][0] = col;
                    accessPair1[1][1] = row;
                } else if (currentMap[row][col] == 'B'){
                    //create the second access point
                    accessPair2[0][0] = col;
                    accessPair2[0][1] = row;
                } else if (currentMap[row][col] == 'b'){
                    //create the second access switch
                    accessPair2[1][0] = col;
                    accessPair2[1][1] = row;
                } else if (currentMap[row][col] == 'C'){
                    //create the third access point
                    accessPair3[0][0] = col;
                    accessPair3[0][1] = row;
                } else if (currentMap[row][col] == 'c'){
                    //create the third access switch
                    accessPair3[1][0] = col;
                    accessPair3[1][1] = row;
                } else if (currentMap[row][col] == 'e'){
                    addObject(new Escape(), x, y);
                } else if (currentMap[row][col] == 'r'){
                    respawnCoords[0] = x;
                    respawnCoords[1] = y;
                }// entering a '.' in the array will generate an empty space, for standardization
            }
        }
        int progressPair = 0;
        lockAndKey(accessPair1);
        lockAndKey(accessPair2);
        lockAndKey(accessPair3);
    }

    public void loadNextLevel(){
        currentLevel++;

        if (currentLevel == 2){
            generateMap(seaBedTwo);
        } else if (currentLevel == 3){
            generateMap(seaBedThree);
        } else {
            //trigger an ending.
            boolean endingGold = false;
            boolean endingCoward = false;
            //pull in the player object and check for gold and if they ever fled
            if (!getObjects(Player.class).isEmpty()){
                Player player = (Player) getObjects(Player.class).get(0);
                endingGold = player.getGold();
                endingCoward = player.getBrave();
            }
            Greenfoot.setWorld(new Ending(endingGold, endingCoward, false));
        }
    }

    private void lockAndKey(int[][] accessCoords){
        //check for if the pairs are active or one is missing
        if(accessCoords[0][0] == -1 || accessCoords[1][0] == -1){
            return;
            //Level Editor idea: add a warning for incomplete pairs?
            //if either of the pair is missing, the pair will not appear in the map. Perfect!
        }
        //calculate placement for the Access Point, centering on the actor
        int pointX = (accessCoords[0][0] * TILE_SIZE) + (TILE_SIZE / 2);
        int pointY = (accessCoords[0][1] * TILE_SIZE) + (TILE_SIZE / 2);

        //calculate placement for the Access Switch, centering on the actor
        int switchX = (accessCoords[1][0] * TILE_SIZE) + (TILE_SIZE / 2);
        int switchY = (accessCoords[1][1] * TILE_SIZE) + (TILE_SIZE / 2);

        AccessPoint accessPoint = new AccessPoint();
        addObject(accessPoint, pointX, pointY);
        addObject(new AccessSwitch(accessPoint),switchX, switchY);

    }

    public int[] getRespawnPoint(){
        return respawnCoords;
    }

    public int getTileSize(){
        return TILE_SIZE;
    }

    //This headache is for enemy pathfinding
    public int[] getNextStep(int startCol, int startRow, int targetCol, int targetRow) {
        if (activeMap == null || (startCol == targetCol && startRow == targetRow)) {
            return new int[]{targetCol, targetRow};
        }

        int rows = activeMap.length;
        int cols = activeMap[0].length;

        // Clamp target inside map bounds
        if (targetRow < 0) {
            targetRow = 0;
        }
        if (targetRow >= rows){ 
            targetRow = rows - 1;
        }
        if (targetCol < 0){
            targetCol = 0;
        }
        if (targetCol >= cols){ 
            targetCol = cols - 1;
        }

        boolean[][] visited = new boolean[rows][cols];
        int[][][] parent = new int[rows][cols][2];

        // The queue, each slot holding {col, row}
        int[][] queue = new int[rows * cols][2];
        int head = 0;
        int tail = 0;

        // Enqueue starting tile
        queue[tail][0] = startCol;
        queue[tail][1] = startRow;
        tail++;
        visited[startRow][startCol] = true;

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        if (activeMap[targetRow][targetCol] == 'w') {
            for (int i = 0; i < dirs.length; i++) {
                int adjC = targetCol + dirs[i][0];
                int adjR = targetRow + dirs[i][1];
                if (adjR >= 0 && adjR < rows && adjC >= 0 && adjC < cols && activeMap[adjR][adjC] != 'w') {
                    targetCol = adjC;
                    targetRow = adjR;
                    break;
                }
            }
        }
        // check if start and target are the same tile
        if (startCol == targetCol && startRow == targetRow) {
            return new int[]{targetCol, targetRow};
        }

        while (head < tail) {
            // Dequeue next tile
            int c = queue[head][0];
            int r = queue[head][1];
            head++;

            if (c == targetCol && r == targetRow) {
                while (parent[r][c][0] != startCol || parent[r][c][1] != startRow) {
                    int prevC = parent[r][c][0];
                    int prevR = parent[r][c][1];
                    c = prevC;
                    r = prevR;
                }
                return new int[]{c, r};
            }

            for (int i = 0; i < dirs.length; i++) {
                int newC = c + dirs[i][0];
                int newR = r + dirs[i][1];

                if (newR >= 0 && newR < rows && newC >= 0 && newC < cols && !visited[newR][newC]) {
                    if (activeMap[newR][newC] == 'w') {
                        continue;
                    }

                    int checkX = (newC * TILE_SIZE) + (TILE_SIZE / 2);
                    int checkY = (newR * TILE_SIZE) + (TILE_SIZE / 2);
                    if (!getObjectsAt(checkX, checkY, AccessPoint.class).isEmpty()) {
                        continue;
                    }

                    visited[newR][newC] = true;
                    parent[newR][newC][0] = c;
                    parent[newR][newC][1] = r;

                    // Enqueue neighbor
                    queue[tail][0] = newC;
                    queue[tail][1] = newR;
                    tail++;
                }
            }
        }

        return new int[]{startCol, startRow};
    }

    public int[] getWanderWaypoint(int startCol, int startRow, boolean ghost){
        if (activeMap == null){
            return new int[]{startCol,startRow};
        }

        int rows = activeMap.length;
        int cols = activeMap[0].length;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        //pick a random starting direction. If not viable, try another.
        int startDir = Greenfoot.getRandomNumber(4);

        for (int attempt = 0; attempt < 4; attempt++){
            int d = (startDir + attempt)%4;
            //move 1-3 tiles.
            int maxDistance = Greenfoot.getRandomNumber(3) + 1;

            int validCol = startCol;
            int validRow = startRow;

            for (int step = 1; step <= maxDistance; step++){
                int nextCol = startCol + (dirs[d][0] * step);
                int nextRow = startRow + (dirs[d][1] * step);

                //stop checking this direction if out of bounds or blocked by a wall
                if (nextRow < 1 || nextRow >= rows -1 || nextCol < 1 || nextCol >= cols - 1) {
                    break;
                }

                if (!ghost){
                    if (activeMap[nextRow][nextCol] == 'w') {
                        break;
                    }

                    //stop if blocked by an Access Point
                    int checkX = (nextCol * TILE_SIZE) + (TILE_SIZE / 2);
                    int checkY = (nextRow * TILE_SIZE) + (TILE_SIZE / 2);
                    if (!getObjectsAt(checkX, checkY, AccessPoint.class).isEmpty()) {
                        break;
                    }
                }

                // This tile is clear—save it as our furthest valid waypoint
                validCol = nextCol;
                validRow = nextRow;
            }

            // Return as soon as we find at least 1 clear tile in this direction
            if (validCol != startCol || validRow != startRow) {
                return new int[]{validCol, validRow};
            }
        }

        // Fallback if boxed in on all 4 sides
        return new int[]{startCol, startRow};
    }

    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        Player player = new Player();
    }
}
