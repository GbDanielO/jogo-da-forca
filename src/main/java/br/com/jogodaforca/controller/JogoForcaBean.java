package br.com.jogodaforca.controller;

import java.io.Serializable;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.SessionScoped;
import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.component.UIOutput;
import javax.faces.context.FacesContext;

import br.com.jogodaforca.model.bean.JogoDaForca;
import br.com.jogodaforca.model.business.JogoDaForcaBusiness;

@ManagedBean(name="jogoForcaBean")
@SessionScoped
public class JogoForcaBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@ManagedProperty("#{forcaBusiness}")
	private JogoDaForcaBusiness forcaBusiness;
	
	private JogoDaForca jogo = new JogoDaForca();
	
	//campos do formulário passador por bindings
	private UIInput palpiteInput;		//input do palpite
	private UIComponent palpiteButton;  //botão que envia o palpite
	private UIOutput palavraDoJogo;		//texto que exibe a palavra que foi usada no jogo
	
	public JogoDaForcaBusiness getForcaBusiness() {
		return forcaBusiness;
	}

	public void setForcaBusiness(JogoDaForcaBusiness forcaBusiness) {
		this.forcaBusiness = forcaBusiness;
	}

	public JogoDaForca getJogo() {
		return jogo;
	}

	public void setJogo(JogoDaForca jogo) {
		this.jogo = jogo;
	}
	
	
	//campos do formulário passados por bindings
	public UIInput getPalpiteInput() {
		return palpiteInput;
	}

	public void setPalpiteInput(UIInput palpiteInput) {
		this.palpiteInput = palpiteInput;
	}

	public UIComponent getPalpiteButton() {
		return palpiteButton;
	}

	public void setPalpiteButton(UIComponent palpiteButton) {
		this.palpiteButton = palpiteButton;
	}
	
	public UIOutput getPalavraDoJogo() {
		return palavraDoJogo;
	}

	public void setPalavraDoJogo(UIOutput palavraDoJogo) {
		this.palavraDoJogo = palavraDoJogo;
	}
	
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	//metodo responsavel por iniciar o jogo
	public String init(){
		return forcaBusiness.init(FacesContext.getCurrentInstance(), palpiteButton, palavraDoJogo, jogo);
	}
	
	//metodo que controla a partida
	public void jogada(){
		forcaBusiness.jogada(FacesContext.getCurrentInstance(), palpiteInput, palpiteButton, palavraDoJogo, jogo);
	}

	//metodos que mudam as imagens da forca
	public void setaMeme(){
		forcaBusiness.setaMeme(jogo);
		forcaBusiness.init(FacesContext.getCurrentInstance(), palpiteButton, palavraDoJogo, jogo);
	}
	
	public void setaDilma(){
		forcaBusiness.setaDilma(jogo);
		forcaBusiness.init(FacesContext.getCurrentInstance(), palpiteButton, palavraDoJogo, jogo);
	}
	
	public void setaDirceu(){
		forcaBusiness.setaDirceu(jogo);
		forcaBusiness.init(FacesContext.getCurrentInstance(), palpiteButton, palavraDoJogo, jogo);
	}
	
	public void setaBibier(){
		forcaBusiness.setaBibier(jogo);
		forcaBusiness.init(FacesContext.getCurrentInstance(), palpiteButton, palavraDoJogo, jogo);
	}
	
	public void setaLula(){
		forcaBusiness.setaLula(jogo);
		forcaBusiness.init(FacesContext.getCurrentInstance(), palpiteButton, palavraDoJogo, jogo);
	}
	
	public void setaJean(){
		forcaBusiness.setaJean(jogo);
		forcaBusiness.init(FacesContext.getCurrentInstance(), palpiteButton, palavraDoJogo, jogo);
	}
}