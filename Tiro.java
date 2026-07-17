import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class tiro here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Tiro extends Actor
{
    /**
     * Act - do whatever the tiro wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
       movimentar();
       destruirAsteroide();
       //Pedro: Modifiquei pq tava dando erro. O sumir tiro removia o tiro e destruirAsteroide 
       //tentava usar ele e vice versa
       if (getWorld() != null)
    {
        sumirTiro();
    }
       
    }
     private void movimentar(){
         setLocation(getX(), getY() - 10);
    }
    private void sumirTiro(){
        if(getY() == 0){
            MyWorld mundo = (MyWorld) getWorld();
            mundo.removeObject(this);
        }
    }
    //Pedro: Metodo pra destruir os asteroides com contato do tiro
    private void  destruirAsteroide(){
        if(isTouching(Asteroide.class))
        {
            MyWorld mundo = (MyWorld)getWorld();
            
            removeTouching(Asteroide.class);
            
            //Bruno: Adicionar ponto a partir dos tiros
            mundo.getPlacar().adicionarPonto();
            
            mundo.removeObject(this);
        }

    }
}
