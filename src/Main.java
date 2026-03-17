public class Main {
    public static void main(String[] args) {

        PagamentoCartao cartao = new PagamentoCartao();
        cartao.setNumeroCartao("123456789");
        cartao.setTitular("Guilherme");

        PagamentoPix pix = new PagamentoPix();
        pix.setChavePix("guilherme@email.com");
        pix.setNomeTitular("Guilherme");

        cartao.realizarPagamento(150);
        pix.realizarPagamento(75);
    }
}