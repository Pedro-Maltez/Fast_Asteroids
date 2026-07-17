import greenfoot.*;

public class ContadorVidas extends Actor
{
    private int vidas = 3;
    private GreenfootImage coracao;

    public ContadorVidas()
    {
        // usa uma imagem que já existe no Greenfoot
        coracao = new GreenfootImage("apple1.png");

        // diminui o tamanho para caber na tela
        coracao.scale(25, 25);

        atualizarImagem();
    }


    public void perderVida()
    {
        vidas--;

        atualizarImagem();

        if(vidas <= 0)
        {
            Greenfoot.stop();
        }
    }
    
    public void ganharVida(){
        if (vidas < 3){
            vidas++;
            atualizarImagem();
        }
    }


    public int getVidas()
    {
        return vidas;
    }


    private void atualizarImagem()
    {
        GreenfootImage imagem = new GreenfootImage(110, 40);

        for(int i = 0; i < vidas; i++)
        {
            imagem.drawImage(coracao, i * 35, 5);
        }

        setImage(imagem);
    }
}