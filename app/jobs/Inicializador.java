package jobs;

import models.Operador;
import models.Especialidade;
import play.jobs.Job;
import play.jobs.OnApplicationStart;

@OnApplicationStart
public class Inicializador extends Job {

	@Override
	public void doJob() throws Exception {
		if (Operador.count() == 0) {
			Operador op1 = new Operador();
			op1.nome = "Joao Silva";
			op1.username = "joao";
			op1.senha = "joao";
			op1.save();

			Operador op2 = new Operador();
			op2.nome = "Administrador";
			op2.username = "admin";
			op2.senha = "admin";
			op2.admin = true;
			op2.save();
		}

		if (Especialidade.count() == 0) {
			Especialidade ta1 = new Especialidade("Clínico Geral");
			ta1.nome = "Clínico Geral";
			ta1.save();

			Especialidade ta2 = new Especialidade("Cardiologista");
			ta2.nome = "Cardiologista";
			ta2.save();

			Especialidade ta3 = new Especialidade("Dermatologista");
			ta3.nome = "Dermatologista";
			ta3.save();

			Especialidade ta4 = new Especialidade("Ortopedista");
			ta4.nome = "Ortopedista";
			ta4.save();

			Especialidade ta5 = new Especialidade("Pediatra");
			ta5.nome = "Pediatra";
			ta5.save();
		}
	}
}
