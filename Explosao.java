import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Explosao here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Explosao extends Actor
{
    private int tempo = 30;
    
    public Explosao(){
        getImage().scale(100,100);
    }
    /**
     * Act - do whatever the Explosao wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        desaparecer();
    }
    
    private void desaparecer(){
        tempo--;
        
        if(tempo == 0){
            getWorld().removeObject(this);
        }
    }
}
