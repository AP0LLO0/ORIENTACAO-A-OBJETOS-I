public class EncomendasNormais {
    private static double precoKg;
    private int numPedido;
    private String dataPostagem;
    private double peso;

    public EncomendasNormais(int numPedido, String dataPostagem, double peso) {
        this.numPedido = numPedido;
        this.dataPostagem = dataPostagem;
        this.peso = peso;
    }

    public static void setPrecoKg(double preco) {
        precoKg = preco;
    }

    public static double getPrecoKg() {
        return precoKg;
    }

    public int getNumPedido() {
        return numPedido;
    }

    public String getDataPostagem() {
        return dataPostagem;
    }

    public double getPeso() {
        return peso;
    }

    public double calcularFrete() {
        return peso * precoKg;
    }

    @Override
    public String toString() {
        return String.format("Pedido: %d | Peso: %.2f kg | Frete: R$ %.2f",
                numPedido, peso, calcularFrete());
    }
}

