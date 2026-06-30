package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import repository.LeituraRepository;
import model.Leitura;

public class LeituraController implements LeituraRepository{
	
	private List<Leitura> listaLeitura = new ArrayList<Leitura>();
	int numero = 0;
	
	@Override
	public void listarTodosProdutos() {
		for (var leitura : listaLeitura) {
			leitura.visualizar();
		}

	}
	
	@Override
	public void cadastrarProduto(Leitura leitura) {
		listaLeitura.add(leitura);
		System.out.printf("O título %s foi criado com sucesso!%n", leitura.getTitulo());
	}
	
	@Override
	public void procurarPorID(String titulo) {

		Optional<Leitura> leitura = buscarNaCollection(titulo);

		if (leitura.isPresent())
			leitura.get().visualizar();
		else
			System.out.printf("\nO título %s não foi encontrado!", titulo);

	}

	@Override
	public void atualizarProduto(Leitura leitura) {
		Optional<Leitura> buscaLeitura = buscarNaCollection(leitura.getTitulo());

		if (buscaLeitura.isPresent()) {
			listaLeitura.set(listaLeitura.indexOf(buscaLeitura.get()), leitura);
			System.out.printf("\nO título %s foi atualizada com sucesso!", leitura.getTitulo());
		} else
			System.out.printf("\nO título %s não foi encontrado!", leitura.getTitulo());

	}

	@Override
	public void deletarProduto(String titulo) {
		Optional<Leitura> leitura = buscarNaCollection(titulo);

		if (leitura.isPresent()) {
			if (listaLeitura.remove(leitura.get()))
				System.out.printf("\nO título %s foi excluída com sucesso:", titulo);
		} else
			System.out.printf("\nO título %s não foi encontrado!", titulo);

	}
	
	public Optional<Leitura> buscarNaCollection(String titulo) {
		for (var leitura : listaLeitura) {
			if (leitura.getTitulo().equalsIgnoreCase(titulo))
				return Optional.of(leitura);
		}

		return Optional.empty();
	}
}
