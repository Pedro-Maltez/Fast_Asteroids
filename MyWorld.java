import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{

    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    
    public MyWorld()
    {    
        super(500, 600, 1);
    
        Nave player = new Nave();
        addObject(player, 250, 550);
    
        vidas = new ContadorVidas();
        addObject(vidas, 440, 40);
        
        placar = new Placar();
        addObject(placar,90,20);
    }
    //surgimento aleatorio dos asteroides
    public void act(){
        spawnAsteroides();
        spawnMinerais();
        spawnCoracoes();
    }
    private void spawnAsteroides(){
        if(!jogoAcabando && Greenfoot.getRandomNumber(100) < 2)
        {
            addObject(new Asteroide(), Greenfoot.getRandomNumber(500), 0);
        }
        }
     //surgimento aleatorio dos minerais   
    private void spawnMinerais(){
        if (Greenfoot.getRandomNumber(1000) < 2){
         int posicao = Greenfoot.getRandomNumber(500);//largura do mapa
             Mineral rosa = new Mineral();
            addObject(rosa, posicao, 0);
        }
        
        } 
    
    //Bruno: Método para que os corações existam apenas quando menor que 3
    //e que não apareça quando a vida estiver cheia
    private void spawnCoracoes(){
        if(vidas.getVidas() <3){
            if(getObjects(Coracao.class).isEmpty()){
                if(Greenfoot.getRandomNumber(2000) < 2){
                    int posicao = Greenfoot.getRandomNumber(500);
                    addObject(new Coracao(), posicao, 0);
                }
            }
        }
    }
    //contador de vidas 
    private ContadorVidas vidas;
    
    //Placar
    private Placar placar;
    
    //controlar os asteroides
    private boolean jogoAcabando = false;
    
    public void perderJogo()
    {
        jogoAcabando = true;
    
    
        // remove asteroides que já estão na tela
        removeObjects(getObjects(Asteroide.class));
    
    
        // mostra Game Over
        GameOver tela = new GameOver();
    
        addObject(tela, 250, 300);
    }
    
    //Bruno: Criação Placar
    public Placar getPlacar(){
        return placar;
    }
    
    }
    

