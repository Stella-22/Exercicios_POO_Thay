public class Main {
    public static void main(String[] args) {

        Aluno aluno = new Aluno();

        aluno.nome = "Estela";
        aluno.matricula = "123751";
        aluno.nota = 8.5f;

        Aluno aluno2 = new Aluno();

        aluno2.nome = "Thay";
        aluno2.matricula = "456123";
        aluno2.nota = 9.0f;

        aluno.mostrarDados();
        System.out.println();
        aluno2.mostrarDados();

        System.out.println();
        Produto produto = new Produto();
        produto.setNome("Sabonete");
        produto.setPreco(2.50f);

        System.out.println(produto.getNome()+ produto.getPreco());

    }

}
