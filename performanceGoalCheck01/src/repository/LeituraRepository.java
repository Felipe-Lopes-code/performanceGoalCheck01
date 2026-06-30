package repository;

import model.Leitura;

public interface LeituraRepository {

		public void listarTodosProdutos();
		public void cadastrarProduto(Leitura leitura);
		public void procurarPorID(String titulo);
		public void atualizarProduto(Leitura leitura);
		public void deletarProduto(String titulo);
}
