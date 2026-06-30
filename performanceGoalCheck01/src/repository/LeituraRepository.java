package repository;

import model.Leitura;

public interface LeituraRepository {

		public void listarTodosProdutos();
		public void cadastrarProduto(Leitura leitura);
		public void procurarPorID(int numero);
		public void atualizarProduto(Leitura leitura);
		public void deletarProduto(int numero);
}
