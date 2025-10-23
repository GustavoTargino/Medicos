package controllers;

import java.util.List;

import models.Especialidade;
import models.Medico;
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

	public static void salvar(Medico medico) {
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
