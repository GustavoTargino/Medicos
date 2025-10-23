package controllers;

import java.util.List;

import models.Especialidade;
import models.Medico;
import play.data.validation.Valid;
import play.mvc.Controller;

public class Medicos extends Controller {

	public static void form() {
		List<Especialidade> especialidade = Especialidade.findAll();
		render(especialidade);
	}

	public static void listar() {
		List<Medico> medicos = Medico.findAll();
		render(medicos);
	}
	
	

	public static void salvar(@Valid Medico medico) {
		
		if (validation.hasErrors()) {
			params.flash();
			validation.keep();
			form();
		
		}
		
		flash.success(medico.nome + " foi cadastrado com sucesso.");
		medico.save();
		listar();
	}

	public static void deletar(Long id) {
		Medico medico = Medico.findById(id);
		medico.delete();
	}
	
	public static void editar(Long id) {
		Medico medico = Medico.findById(id);
		List<Especialidade> especialidade = Especialidade.findAll();
		renderTemplate("Medicos/form.html", medico, especialidade);
	}
}
