import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Placar here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Placar extends Actor
{   
    private int pontos = 0;
    
    public Placar(){
        atualizarImagem();
    }
    
    public void adicionarPonto(){
        pontos++;
        
        if(pontos > recorde){
            recorde = pontos;
        }
        atualizarImagem();
    }
    
    public int getPontos(){
        return pontos;
    }
    
    private void atualizarImagem(){
    GreenfootImage imagem = new GreenfootImage(180, 50);

    GreenfootImage texto1 = new GreenfootImage(
        "Asteroides: " + pontos,
        20,
        Color.WHITE,
        new Color(0,0,0,0)
    );

    GreenfootImage texto2 = new GreenfootImage(
        "Recorde: " + recorde,
        20,
        Color.WHITE,
        new Color(0,0,0,0)
    );

    imagem.drawImage(texto1, 0, 0);
    imagem.drawImage(texto2, 0, 25);

    setImage(imagem);
}
    
    private static int recorde = 0;
    
}
