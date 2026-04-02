/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication_05;

import java.util.Scanner;

/**
 *
 * @author alexandrebarao
 */
public class JavaApplication_05 {

    public static void main(String[] args) {
        String pasta = "./imagens/";
        Scanner scanner = new Scanner(System.in);
        String ficheiro = scanner.nextLine();
        String caminho = pasta + ficheiro;

        ConversorImagemAED minhaImagem = new ConversorImagemAED(caminho);

       minhaImagem.converteBW("./imagens/fotoBW.jpg");
       minhaImagem.histogramaCsvBW("./imagens/fotoBWCSV.csv");
       minhaImagem.aumentarExposição(100,"./imagens/fotoaumentada.jpg");
       minhaImagem.diminuirExposicao("./imagens/fotodiminuir.jpg");

       







        /*
       minhaImagem.converteBW("./imagens/fotoBW.jpg");
       minhaImagem.negativoBW("./imagens/fotoNegativo.jpg");
       minhaImagem.detetarContornosBW("./imagens/fotoContornos.jpg");
       minhaImagem.histogramaCsvBW("./ficheiros/histogramafotoBW.csv");
       minhaImagem.binarizarBW("./imagens/fotoBinario50.jpg", 50);
       minhaImagem.binarizarBW("./imagens/fotoBinario120.jpg", 120);
       minhaImagem.binarizarBW("./imagens/fotoBinario200.jpg", 200);
       minhaImagem.converteUmaCorRGB("./imagens/fotoRed.jpg", 0);
       minhaImagem.converteUmaCorRGB("./imagens/fotoGreen.jpg", 1);
       minhaImagem.converteUmaCorRGB("./imagens/fotoBlue.jpg", 2);
       minhaImagem.espelhar("./imagens/fotoEspelhado.jpg");
       minhaImagem.criarMargem(200, "./imagens/fotoMargem.jpg");
       
        minhaImagem.pinturaAOleo("./imagens/fotoPinturaAOleo.jpg", 20);
        
       minhaImagem.rodarEsquerda("./imagens/fotoEsquerda1.jpg");      

       ConversorImagemAED minhaImagem2 = new ConversorImagemAED("./imagens/fotoEsquerda1.jpg");
       minhaImagem2.rodarEsquerda("./imagens/fotoEsquerda2.jpg");
         
       ConversorImagemAED minhaImagem3 = new ConversorImagemAED("./imagens/fotoEsquerda2.jpg");
       minhaImagem3.rodarEsquerda("./imagens/fotoEsquerda3.jpg");
         
       ConversorImagemAED minhaImagem4 = new ConversorImagemAED("./imagens/fotoEsquerda3.jpg");
       minhaImagem4.rodarEsquerda("./imagens/fotoEsquerda4.jpg");
       */

    }

}
