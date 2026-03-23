import org.junit.jupiter.api.Test;

import com.example.Carrinho;

import static org.junit.jupiter.api.Assertions.*;

class CarrinhoTest {

    @Test
    public void deveRetornarQuantidadeItens() {
        Carrinho.getInstance().setQuantidadeItens(5);
        assertEquals(5, Carrinho.getInstance().getQuantidadeItens());
    }

    @Test
    public void deveRetornarValorTotal() {
        Carrinho.getInstance().setValorTotal(150.0);
        assertEquals(150.0, Carrinho.getInstance().getValorTotal());
    }
}