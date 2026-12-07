public class EncomendasExpressas extends EncomendasNormais {
    private static double precoKgExpressa;
    private int prazoEntrega;
    private String foneContato;

    public EncomendasExpressas(int numPedido, String dataPostagem, double peso, int prazoEntrega, String foneContato) {
        super(numPedido, dataPostagem, peso);
        this.prazoEntrega = prazoEntrega;
        this.foneContato = foneContato;
    }

    public static void setPrecokgExpressa(double preco) {
        precoKgExpressa = preco;
    }

    public static double getPrecoKgExpressa() {
        return precoKgExpressa;
    }

    public int getPrazoEntrega() {
        return prazoEntrega;
    }

    public String getFoneContato() {
        return foneContato;
    }

    @Override
    public double calcularFrete() {
        double freteBase = getPeso() * precoKgExpressa;
        if (prazoEntrega <= 2) {
            return freteBase * 1.25;
        }
        return freteBase;
    }

    @Override
    public String toString() {
        return String.format("Pedido: %d | Peso: %.2f kg | Frete: R$ %.2f",
                getNumPedido(), getPeso(), calcularFrete());
    }
}
