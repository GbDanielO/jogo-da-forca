package br.com.jogodaforca.model.business;



import java.util.Arrays;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.component.UIOutput;
import javax.faces.context.FacesContext;

import br.com.jogodaforca.model.bean.JogoDaForca;

@ManagedBean(name = "forcaBusiness")
@SessionScoped
public class JogoDaForcaBusiness {
	
	//metodo que inicia a partida
	public String init(FacesContext context, UIComponent palpiteButton, UIOutput palavraDoJogo, JogoDaForca jogo){
		jogo.carregaLista(); //chama o método que carrega a lista
		
		//sorteia uma palavra
		jogo.setPalavraSorteada();
		
		//zera o palpite
		jogo.setQuantErros(0);	
				
		//cria um array do tamanho da palavra sorteada com cada letra em uma posição
		jogo.setPalavra();
				
		//cria o array do jogo;
		jogo.setPalavraExibidaJogo(new char[jogo.getPalavra().length]);
				
		for(int i = 0; i < jogo.getPalavraExibidaJogo().length; i++){
			jogo.getPalavraExibidaJogo()[i] = '_';
		}
				
		jogo.setImg(jogo.getCaminho() + jogo.getNomeImg() + jogo.getExt());
		jogo.setLetrasUsadas("Letras usadas:");
		System.out.println(jogo.getImg());
		System.out.println(jogo.getPalavraSorteada());
		
		//esconde a palavra do jogo
		if(palavraDoJogo != null){
			palavraDoJogo.setRendered(false);
		}
		
		//zera o palpite
		if(palpiteButton != null){
			palpiteButton.setRendered(true);
		}
		return "jogoForca";
	}

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	//metodo que possui a regra de negócio do jogo
	public void jogada(FacesContext context, UIInput palpiteInput, UIComponent palpiteButton, UIOutput palavraDoJogo, JogoDaForca jogo){
				
		//se o número de tentativas for menor que 6 entra no jogo
		if(jogo.getQuantErros() < jogo.getMaxErros()){
						
			jogo.setPalpite(jogo.getPalpite().toLowerCase());
					
			if(jogo.getPalpite().length() > 1){
				if(jogo.getPalpite().equals(jogo.getPalavraSorteada())){
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Parabéns! Você acertou a palavra!"));
					jogo.setLetrasUsadas("Você ganhou!");
					palavraDoJogo.setRendered(true);
					palpiteButton.setRendered(false);
					palpiteInput.setValue("");
					return;
				}else{
					jogo.setImg(jogo.getCaminho() + jogo.getNomeImg() + 6 + jogo.getExt());
					context.addMessage(null, new FacesMessage("Que pena! Você errou a palavra!"));
					jogo.setLetrasUsadas("Você perdeu!");
					palavraDoJogo.setRendered(true);
					palpiteButton.setRendered(false);
					palpiteInput.setValue("");
					return;	
				}
			}else{
				jogo.setLetra(jogo.getPalpite().charAt(0));
					
				String ok = null; //variavel de verificação se a letra foi acertada
						
				ok = verificaAcento(jogo, ok); //criei um método para ver as letras com acento.
						
				//verifica se a letra do usuário consta na palavra
				char[] palavraExibida = jogo.getPalavraExibidaJogo(); //cria um cópia da palavra exibida para o usuário
				for(int i = 0;i<jogo.getPalavra().length;i++){	
					if(jogo.getLetra() == jogo.getPalavra()[i]){
						
						palavraExibida[i]= jogo.getLetra();
						jogo.setPalavraExibidaJogo(palavraExibida);		//se consta, insere no jogo para o usuário ver
						
						ok = "ok";				//variável ok deixa de ser nula para informar que a letra foi acertada
					}
							
				}
						
				//se ok for igual a null o usuário errou a tentativa, o numero de erros incrementado e a imagem é trocada.
				//e verifica-se se o jogador perdeu
				if(ok == null){
					jogo.setQuantErros(jogo.getQuantErros()+1);
					jogo.setImg(jogo.getCaminho() + jogo.getNomeImg() + jogo.getQuantErros() + jogo.getExt());  //monta-se o nome da imagem em tempo de execução 
						
					//verifica se ele perdeu
					if(jogo.getQuantErros() == jogo.getMaxErros()){
						context.addMessage(null, new FacesMessage("Que pena, você não acertou a palavra!"));
						jogo.setLetrasUsadas("Você perdeu!");
						palavraDoJogo.setRendered(true);
						palpiteButton.setRendered(false);
						palpiteInput.setValue("");
						return;	
					}
						
				}else if(Arrays.equals(jogo.getPalavra(), jogo.getPalavraExibidaJogo())){    //se ele não errou, verifica se ele ganhou o jogo e adequa a página a vitória...
					context.addMessage(null, new FacesMessage("Parabéns! Você acertou a palavra!"));
					jogo.setLetrasUsadas("Você ganhou!");
					palavraDoJogo.setRendered(true);
					palpiteButton.setRendered(false);
					palpiteInput.setValue("");
					
					return;
				}
			}	
		}
				
		//se ele não ganhou nem perdeu, segue para a próxima rodada
		jogo.setLetrasUsadas(jogo.getLetrasUsadas()+ " " + jogo.getLetra());
		palpiteInput.setValue("");
				
	}//fim das regras do jogo
	
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////			
	
	//metodo responsável pelas letras com acento
	public String verificaAcento(JogoDaForca jogo, String ok){
		if(jogo.getLetra() == 'a'){
			char[] letra1 = new char[3]; 
			letra1[0] = 'á' ; letra1[1] = 'ã'; letra1[2] = 'â'; 
			for(int a = 0;a < letra1.length; a++){
				
				//verifica se a letra do usuário consta na palavra
				char[] palavraExibida = jogo.getPalavraExibidaJogo(); //cria um cópia da palavra exibida para o usuário
				for(int i = 0;i<jogo.getPalavra().length;i++){	
					if(letra1[a] == jogo.getPalavra()[i]){
						
						palavraExibida[i] = letra1[a];
						jogo.setPalavraExibidaJogo(palavraExibida);		//se consta, insere no jogo para o usuário ver
						
						ok = "ok";				//variável ok deixa de ser nula para informar que a letra foi acertada
					}
							
				}
			}
		}
		
		if(jogo.getLetra() == 'e'){
			char[] letra1 = new char[2]; 
			letra1[0] = 'é' ; letra1[1] = 'ê'; 
			for(int a = 0;a < letra1.length; a++){
				
				//verifica se a letra do usuário consta na palavra
				char[] palavraExibida = jogo.getPalavraExibidaJogo(); //cria um cópia da palavra exibida para o usuário
				for(int i = 0;i<jogo.getPalavra().length;i++){	
					if(letra1[a] == jogo.getPalavra()[i]){
						
						palavraExibida[i] = letra1[a];
						jogo.setPalavraExibidaJogo(palavraExibida);		//se consta, insere no jogo para o usuário ver
						
						ok = "ok";				//variável ok deixa de ser nula para informar que a letra foi acertada
					}
							
				}
			} 
		}
		
		if(jogo.getLetra() == 'i'){
			char[] letra1 = new char[1]; 
			letra1[0] = 'í' ; 
			for(int a = 0;a < letra1.length; a++){
				
				//verifica se a letra do usuário consta na palavra
				char[] palavraExibida = jogo.getPalavraExibidaJogo(); //cria um cópia da palavra exibida para o usuário
				for(int i = 0;i<jogo.getPalavra().length;i++){	
					if(letra1[a] == jogo.getPalavra()[i]){
						
						palavraExibida[i] = letra1[a];
						jogo.setPalavraExibidaJogo(palavraExibida);		//se consta, insere no jogo para o usuário ver
						
						ok = "ok";				//variável ok deixa de ser nula para informar que a letra foi acertada
					}
							
				}
			}
		}
		
		if(jogo.getLetra() == 'o'){
			char[] letra1 = new char[3]; 
			letra1[0] = 'ô' ;letra1[1] = 'õ' ;letra1[2] = 'ó' ; 
			for(int a = 0;a < letra1.length; a++){
				
				//verifica se a letra do usuário consta na palavra
				char[] palavraExibida = jogo.getPalavraExibidaJogo(); //cria um cópia da palavra exibida para o usuário
				for(int i = 0;i<jogo.getPalavra().length;i++){	
					if(letra1[a] == jogo.getPalavra()[i]){
						
						palavraExibida[i]= letra1[a];
						jogo.setPalavraExibidaJogo(palavraExibida);		//se consta, insere no jogo para o usuário ver
						
						ok = "ok";				//variável ok deixa de ser nula para informar que a letra foi acertada
					}
							
				}
			}
		}
		
		if(jogo.getLetra() == 'u'){
			char[] letra1 = new char[1]; 
			letra1[0] = 'ú'; 
			for(int a = 0;a < letra1.length; a++){
				
				//verifica se a letra do usuário consta na palavra
				char[] palavraExibida = jogo.getPalavraExibidaJogo(); //cria um cópia da palavra exibida para o usuário
				for(int i = 0;i<jogo.getPalavra().length;i++){	
					if(letra1[a] == jogo.getPalavra()[i]){
						
						palavraExibida[i] = letra1[a];
						jogo.setPalavraExibidaJogo(palavraExibida);		//se consta, insere no jogo para o usuário ver
						
						ok = "ok";				//variável ok deixa de ser nula para informar que a letra foi acertada
					}
							
				}
			}
		}
		
		if(jogo.getLetra() == 'c'){
			char[] letra1 = new char[1]; 
			letra1[0] = 'ç'; 
			for(int a = 0; a < letra1.length; a++){
				
				//verifica se a letra do usuário consta na palavra
				char[] palavraExibida = jogo.getPalavraExibidaJogo(); //cria um cópia da palavra exibida para o usuário
				for(int i = 0;i<jogo.getPalavra().length;i++){	
					if(letra1[a] == jogo.getPalavra()[i]){
						
						palavraExibida[i] = letra1[a];
						jogo.setPalavraExibidaJogo(palavraExibida);		//se consta, insere no jogo para o usuário ver
						
						ok = "ok";				//variável ok deixa de ser nula para informar que a letra foi acertada
					}
							
				}
			}
		}
		
		return ok;
	}	


///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	//metodo que escolhe a imagem de acordo com o meme selecionado
	public void setaMeme(JogoDaForca jogo){
		jogo.setNomeImg("forca");
	}
	
	public void setaDilma(JogoDaForca jogo){
		jogo.setNomeImg("forcadilma");
	}
	
	public void setaDirceu(JogoDaForca jogo){
		jogo.setNomeImg("forcadirceu");
	}
	
	public void setaBibier(JogoDaForca jogo){
		jogo.setNomeImg("forcabibier");
	}
	
	public void setaLula(JogoDaForca jogo){
		jogo.setNomeImg("forcalula");
	}
	
	public void setaJean(JogoDaForca jogo){
		jogo.setNomeImg("forcajean");
	}

}
