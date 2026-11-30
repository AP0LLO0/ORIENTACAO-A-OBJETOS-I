public class EncomendasExpressas extends EncomendasNormais{
    private static double precoKgExpressa;

    private int prazoEntrega;
    private String foneContato;

    public EncomendasExpressas(int numPedido, String dataPostagem, String foneContato) {
        super(numPedido, dataPostagem, peso);
        this.prazoEntrega = prazoEntrega;
        this.foneContato = foneContato;
    }

    public static void setPrecokgExpressa(double preco){
        
    }
}
