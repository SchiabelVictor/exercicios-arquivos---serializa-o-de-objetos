import java.io.Serializable;
import java.util.ArrayList;

public class Pedido implements Serializable{
    private int codigo;
    private ArrayList<Produto> lista = new ArrayList<>();

    public Pedido(int codigo) {
        this.codigo = codigo;
        this.lista = new ArrayList<>();
    }

    public void addProd(Produto novoProd){
        this.lista.add(novoProd);

    }
    
    @Override
    public String toString() {
        
        return ("Codigo: " + codigo + " produtos: " + lista);
    }
}
