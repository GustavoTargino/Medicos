package models;

import java.util.Date;

import javax.persistence.Entity;

import javax.persistence.ManyToOne;

import play.data.validation.Required;
import play.db.jpa.Model;

@Entity
public class Medico extends Model {
	

	@Required
	public String nome;
	
	@Required
	public Integer crm;
	
	public String dataNascimento;
	
	@ManyToOne
	public Especialidade especialidade;

	@Override
	public String toString() {
		return nome;
	}

}


