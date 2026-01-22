package br.com.jogodaforca.model.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Random;

public class JogoDaForca implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private char letra; //recebe a letra digitada pelo usuario
	private String palpite; //recebe uma palavra inteira digitada pelo usuário
	
	private char[] palavra; 	 //recebe um array de char da palavra escolhida aleatoriamente para a partida
	private char[] palavraExibidaJogo;		 //array de char mostrado ao usuário com os traços e que é substituidos pelas letras acertadas
	private String letrasUsadas; //armazena as letras usadas pelo jogador
	
	private String palavraSorteada; //a palavra sorteada
	
	private int quantErros; 	//contador de erros do usuario
	private int maxErros = 6; //máximo de erros permitidos
	
	private String caminho = "./img/"; 			//caminho padrão das imagens da forca
	private String nomeImg = "forca";			//nome das imagens de acordo com o escolhido pelo usuário
	private String ext = ".png";				//extenção das imagens
	private String img; 						//caminho montado depois de concatenar o caminho+quantPalpite+ext
	
	private ArrayList<String> palavras = new ArrayList<String>(); //todas as palavras do jogo

	public char getLetra() {
		return letra;
	}

	public void setLetra(char letra) {
		this.letra = letra;
	}

	public String getPalpite() {
		return palpite;
	}

	public void setPalpite(String palpite) {
		this.palpite = palpite;
	}

	public char[] getPalavra() {
		return palavra;
	}

	public void setPalavra() {
		palavra = palavraSorteada.toCharArray();
	}

	public char[] getPalavraExibidaJogo() {
		return palavraExibidaJogo;
	}

	public void setPalavraExibidaJogo(char[] palavra) {
		this.palavraExibidaJogo = palavra;
	}

	public String getLetrasUsadas() {
		return letrasUsadas;
	}

	public void setLetrasUsadas(String letrasUsadas) {
		this.letrasUsadas = letrasUsadas;
	}

	public String getPalavraSorteada() {
		return palavraSorteada;
	}

	public void setPalavraSorteada() {
		Random r = new Random();
		this.palavraSorteada = palavras.get(r.nextInt(palavras.size()));
	}

	public int getQuantErros() {
		return quantErros;
	}

	public void setQuantErros(int quantErros) {
		this.quantErros = quantErros;
	}

	public int getMaxErros() {
		return maxErros;
	}

	public void setMaxErros(int maxErros) {
		this.maxErros = maxErros;
	}

	public String getCaminho() {
		return caminho;
	}

	public void setCaminho(String caminho) {
		this.caminho = caminho;
	}

	public String getNomeImg() {
		return nomeImg;
	}

	public void setNomeImg(String nomeImg) {
		this.nomeImg = nomeImg;
	}

	public String getExt() {
		return ext;
	}

	public void setExt(String ext) {
		this.ext = ext;
	}

	public String getImg() {
		return img;
	}

	public void setImg(String img) {
		this.img = img;
	}

	public ArrayList<String> getPalavras() {
		return palavras;
	}

	public void setPalavras(ArrayList<String> palavras) {
		this.palavras = palavras;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////	
	//método que seta o array de palavras
	public void carregaLista(){
		palavras.add("casa"); 				palavras.add("cama");
		palavras.add("livro");				palavras.add("faca");
		palavras.add("carro");				palavras.add("televisão");
		palavras.add("computador");			palavras.add("cachorro");
		palavras.add("liquidificador");		palavras.add("gato");
		palavras.add("árvore");				palavras.add("papagaio");
		palavras.add("flor");				palavras.add("macaco");
		
		palavras.add("escola"); 			palavras.add("cajú");
		palavras.add("cadeira");			palavras.add("manga");
		palavras.add("panela");				palavras.add("banana");
		palavras.add("furadeira");			palavras.add("paralelepipedo");
		palavras.add("pneu");				palavras.add("peixe");
		palavras.add("rio");				palavras.add("morcego");
		palavras.add("mar");				palavras.add("geladeira");
		
		palavras.add("barata"); 			palavras.add("pato");
		palavras.add("batata");				palavras.add("moto");
		palavras.add("peira");				palavras.add("uva");
		palavras.add("baleia");				palavras.add("queijo");
		palavras.add("cavalo");				palavras.add("galinha");
		palavras.add("rato");				palavras.add("leite");
		palavras.add("abelha");				palavras.add("vaca");
		
		palavras.add("cobra"); 				palavras.add("caneta");
		palavras.add("escorpião");			palavras.add("avião");
		palavras.add("camaleão");			palavras.add("biscoito");
		palavras.add("pão");				palavras.add("bola");
		palavras.add("bode");				palavras.add("relógio");
		palavras.add("ovelha");				palavras.add("abacaxi");
		palavras.add("lápis");				palavras.add("escova");
		
		palavras.add("abacate"); 			palavras.add("tatu");
		palavras.add("laranja");			palavras.add("camelo");
		palavras.add("café");				palavras.add("morango");
		palavras.add("chocolate");			palavras.add("maçã");
		palavras.add("pêra");				palavras.add("jaca");
		palavras.add("leão");				palavras.add("ameixa");
		palavras.add("onça");				palavras.add("tangerina");
	}


}
