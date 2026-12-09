import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Ending here.
 * 
 * @author Iana Hall 
 * @version (a version number or a date)
 */
public class Ending extends World
{

    /**
     * Constructor for objects of class Ending.
     * 
     */
    public Ending(boolean hasGold, boolean isBrave, boolean defeated)
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 400, 1);
        
        GreenfootImage bgImage = new GreenfootImage(1,1);
        bgImage.setColor(Color.BLACK);
        bgImage.drawRect(0,0,1,1);
        setBackground(bgImage);
        
        if (defeated){
            //loss condition screen
            showText("Your soul lays on the sand of the Sea Bed.\nSlowly, the current strips you away...\nFirst, your Minni, your Hamr, and Hamingja dissolve.\nThen your Wod and Ferah are picked clean.\nIn time, all that remains to be buried in the sands are your\nHugr and Fylgia, laid together forever,\nuntil the day of Ragnarok and all that comes after.\nPress [Enter] to play again.", getWidth() / 2, getHeight() / 2);
        } else if (hasGold && isBrave){
            //best ending
            showText("The halls of Aegirheim are bright and covered in gold and stones.\nTaking your seat at the great table, you find you're sitting among\nyour crewmates! They all listen and cheer as you tell\ntale of your journey to Aegirhiem.\nThe plan among you all is clear:\n Your crew's next heading is Helheim, and the hall of Eljudnir\n for eternal rest.\n\nYou have reached the Best Ending.\nPress [Enter] to play again.",getWidth() / 2, getHeight() / 2);
        } else if (hasGold && !isBrave){
            //good ending
            showText("The halls of Aegirheim are bright and covered in gold and stones.\nTaking your seat at the great table, you listen to\n all the stories of glory the sailors and warriors tell.\nOnce the horn is passed to you, you tell of your journey here.\nOnce tell of you failing to hold your ground slips\nfrom your drunken lips,The mood grows colder...\n\nYou've just found the Good Ending\nPress [Enter] to play again.",getWidth() / 2, getHeight() / 2);
        } else {
            //bad ending
            showText("The halls of Aegirheim are bright and covered in gold and stones.\nThe Goddess Ran looms over your shoulder as you enter,\ncurious of what your offering to this great hall will be.\nHearing of your lack of gold,\nyou were cast out with the rest of the Unaccounted.\n\nYou've just found the Bad Ending.\nPress [Enter] to play again.", getWidth() / 2, getHeight() / 2);
        }
        
        //showText("This is the end of the prototype stage\nThis stage is meant for quick testing of implemented features for\nease of testing and grading.\nThank you.\n-Iana", 300, 100);
        //Greenfoot.stop();
    }
    
    public void act(){
        if (Greenfoot.isKeyDown("enter")){
            Greenfoot.setWorld(new SeaBed());
        }
    }
}
