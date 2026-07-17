import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Objetocaindo here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ObjetoCaindo extends Actor
{
    protected int velocidade =5;
    //Bruno: Realizei a alteração sugerida para criar um superclasse
    public void act()
    {
        queda();
        sumirQueda();
    }
    
    protected void queda(){
        setLocation(getX(), getY() + velocidade);
    }
    
    protected void sumirQueda(){
        if(getY() >= getWorld().getHeight() - 10){
            getWorld().removeObject(this);
        }
    }
}
