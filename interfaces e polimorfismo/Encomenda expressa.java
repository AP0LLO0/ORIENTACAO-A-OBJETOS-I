public class EncomendaExpressa extends EncomendaNormal {
    private static double precoKgExpressa;

    private int prazoEntrega;
    private String foneContato;

    public EncomendaExpressa(int nroPedido, String dataPostagem, double peso,
                             int prazoEntrega, String foneContato) {
        super(nroPedido, dataPostagem, peso);
        this.prazoEntrega = prazoEntrega;
        this.foneContato = foneContato;
    }

    public static void setPrecoKgExpressa(double preco) { precoKgExpressa = preco; }
    public static double getPrecoKgExpressa() { return precoKgExpressa; }

    public int getPrazoEntrega() { return prazoEntrega; }
    public String getFoneContato() { return foneContato; }

    @Override
    public double calcularFrete() {
        double valor = getPeso() * precoKgExpressa;
        if (prazoEntrega <= 2) {
            valor *= 1.25;
        }
        return valor;
    }
}
