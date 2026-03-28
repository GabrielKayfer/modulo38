package br.com.rpires.controller;

import javax.enterprise.context.RequestScoped;
import javax.inject.Named;

@Named("indexController")
@RequestScoped
public class IndexController {

	public String redirectHome() {
		return "/index.xhtml?faces-redirect=true";
	}

	public String redirectCarro() {
		return "/carro.xhtml?faces-redirect=true";
	}
}
