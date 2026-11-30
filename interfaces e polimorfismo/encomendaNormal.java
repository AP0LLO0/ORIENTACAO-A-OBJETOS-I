public class EncomendaNormal {
    private static double precoKg;

    private int nroPedido;
    private String dataPostagem;
    private double peso;

    public EncomendaNormal(int nroPedido, String dataPostagem, double peso) {
        this.nroPedido = nroPedido;
        this.dataPostagem = dataPostagem;
        this.peso = peso;
    }

    public static void setPrecoKg(double preco) { precoKg = preco; }
    public static double getPrecoKg() { return precoKg; }

    public int getNroPedido() { return nroPedido; }
    public String getDataPostagem() { return dataPostagem; }
    public double getPeso() { return peso; }

    public double calcularFrete() {
        return peso * precoKg;
    }

    @Override
    public String toString() {
        return String.format("Pedido: %d | Peso: %.2f kg | Frete: R$ %.2f",
                nroPedido, peso, calcularFrete());
    }
}
