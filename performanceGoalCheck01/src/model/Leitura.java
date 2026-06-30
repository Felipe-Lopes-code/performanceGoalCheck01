package model;

import decoracao.util.Cores;

public abstract class Leitura {

	private String titulo;
	private String autor;
	private String idioma;
	private String editora;
	private int tipo;
	private float preco;

	public Leitura(String titulo, String autor, String idioma, String editora, int tipo, float preco) {
		this.titulo = titulo;
		this.autor = autor;
		this.idioma = idioma;
		this.editora = editora;
		this.tipo = tipo;
		this.preco = preco;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public String getIdioma() {
		return idioma;
	}

	public void setIdioma(String idioma) {
		this.idioma = idioma;
	}

	public String getEditora() {
		return editora;
	}

	public void setEditora(String editora) {
		this.editora = editora;
	}

	public int getPremios() {
		return tipo;
	}

	public void setPremios(int tipo) {
		this.tipo = tipo;
	}

	public float getPreco() {
		return preco;
	}

	public void setPreco(float preco) {
		this.preco = preco;
	}
	
	public int getTipo() {
		return tipo;
	}

	public void setTipo(int tipo) {
		this.tipo = tipo;
	}

	public void visualizar() {
		String tipo = "";

		switch (this.tipo) {
		case 1:
			tipo = "História em Quadrinhos";
			break;
		case 2:
			tipo = "Livro";
			break;
		}

		System.out.println(Cores.ANSI_BLACK_BACKGROUND + Cores.TEXT_RED_BOLD + "\n\n" + "=".repeat(40));

		System.out.printf(Cores.TEXT_WHITE_BOLD + "%-40s%n", "Dados do Produto");

		System.out.println(Cores.ANSI_BLACK_BACKGROUND + Cores.TEXT_RED_BOLD + "=".repeat(40));

		System.out.printf(Cores.TEXT_WHITE_BOLD + "%-20s %s%n", "Título:", this.titulo);
		System.out.printf("%-20s %s%n", "Autor(a):", this.autor);
		System.out.printf("%-20s %s%n", "Idioma:", this.idioma);
		System.out.printf("%-20s %s%n", "Editora:", this.editora);
		System.out.printf("%-20s %s%n", "Tipo:", tipo);
		System.out.printf("%-20s %.2f%n", "Preço:", this.preco);
	}
}