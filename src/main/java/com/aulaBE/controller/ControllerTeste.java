package com.aulaBE.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ControllerTeste {

	@GetMapping("/")
	public String index() {
		return "index.html";
	}
	
	@GetMapping("/sobre")
	public String indexSobre(){
		return "indexSobre.html";
	}
	
	@GetMapping("/visao")
		public String indexVisao() {
		return "indexVisao.html";
	}
	
	@GetMapping("/missao")
	public String indexMissao() {
		return "indexMissao.html";
	}
	
	@GetMapping("/valores")
	public String indexValores() {
		return "indexValores.html";
	}
}
