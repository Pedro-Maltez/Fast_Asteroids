import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class nave here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Nave extends Actor
{
    private boolean podeAtirar = true;
    private boolean tiroDuplo = false;
    private int tempoTiroDuplo = 0;
    
    //Modificando a escala da nave 
    public Nave() {
        getImage().scale(80, 80); 
    }
    public void act()
    {
        movimentar();
        atirar();
        colisao();
        
        if(getWorld() == null){
            return;
        }
        pegarMineral();
        pegarCoracao();
        atualizarTiroDuplo();
    }
     private void movimentar(){
         //deixei aqui pra gente testar as possibilidades de movimentação
          //if (Greenfoot.isKeyDown("up")){
           // move(4);
        //}
         //if (Greenfoot.isKeyDown("down")){
            //move(-4);
        //}
        //Pedro: Eu adicionei a opção de trocar com A e D tb
        if (Greenfoot.isKeyDown("right")  ||(Greenfoot.isKeyDown("d"))){
            setLocation(getX()+ 4, getY());
        }
        
        if (Greenfoot.isKeyDown("left")  || (Greenfoot.isKeyDown("a"))){
            setLocation(getX()- 4, getY());
            
        }
    }
    private void atirar(){
        //Pedro: Adicionei o espaço, além do ENTER
        if ((Greenfoot.isKeyDown("enter") || Greenfoot.isKeyDown("space")) && podeAtirar){
           MyWorld mundo = (MyWorld) getWorld();
           //Bruno:Mudei o método para o mineral gerar tiro duplo
           if(tiroDuplo){
               mundo.addObject(new Tiro(), getX() - 20, getY() -20);
               mundo.addObject(new Tiro(), getX() +20, getY() -20);
           } else{
               mundo.addObject(new Tiro(), getX(),getY() -20);
           }
           
           podeAtirar = false;
        }
        
          if (!Greenfoot.isKeyDown("enter") && !Greenfoot.isKeyDown("space")) {
            podeAtirar = true;
        }
    }
    
     
    private void colisao()
         {
            if(isTouching(Asteroide.class))
            {
                World mundo = getWorld();
        
                mundo.addObject(
                    new Explosao(),
                    getX(),
                    getY()
                );
        
                removeTouching(Asteroide.class);
        
                ContadorVidas contador =
                (ContadorVidas)mundo.getObjects(ContadorVidas.class).get(0);
        
        
                contador.perderVida();
        
        
                if(contador.getVidas() <= 0)
                {
                    MyWorld meuMundo = (MyWorld)mundo;
        
                    meuMundo.perderJogo();
        
                    mundo.removeObject(this);
        
                    Greenfoot.stop();
                }
                else
                {
                    setLocation(250,550);
                }
            }
        }
    
    private void pegarMineral(){
        //Bruno: Modificação para tiro duplo ter tempo
        if (isTouching(Mineral.class)){
            removeTouching(Mineral.class);
            tiroDuplo = true;
            
            tempoTiroDuplo = 300;
        }
    }
    
    private void atualizarTiroDuplo(){
        if(tiroDuplo){
            tempoTiroDuplo--;
            if(tempoTiroDuplo <=0){
                tiroDuplo = false;
            }
        }
    }
    
    private void pegarCoracao(){
        if(isTouching(Coracao.class)){
            removeTouching(Coracao.class);
            
            World mundo = getWorld();
            
            ContadorVidas contador = 
                (ContadorVidas) mundo.getObjects(ContadorVidas.class).get(0);
            contador.ganharVida();
        }
    }
}
