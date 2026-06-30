package model;

public class Livro extends Leitura{
	
	private String midia;

	public Livro(String titulo, String autor, String idioma, String editora, int tipo, float preco, String midia) {
		super(titulo, autor, idioma, editora, tipo, preco);
		this.midia = midia;
	}

	public String getMidia() {
		return midia;
	}

	public void setMidia(String midia) {
		this.midia = midia;
	}
	
	@Override
	public void visualizar() {
		super.visualizar();
		System.out.printf("Mídia: %s%n", this.midia);
	}
	
}
