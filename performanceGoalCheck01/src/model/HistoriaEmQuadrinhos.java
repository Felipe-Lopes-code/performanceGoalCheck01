package model;

public class HistoriaEmQuadrinhos extends Leitura{
	
	private String cores;

	public HistoriaEmQuadrinhos(String titulo, String autor, String idioma, String editora, int tipo, float preco, String cores) {
		super(titulo, autor, idioma, editora, tipo, preco);
		this.setCores(cores);
	}

	public String getCores() {
		return cores;
	}

	public void setCores(String cores) {
		this.cores = cores;
	}
	
	@Override
	public void visualizar() {
		super.visualizar();
		System.out.printf("Cores: %s%n", this.cores);
	}
}
