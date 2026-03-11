package feira.solucao.entrega;

public class EntregaExpressa implements CalculadoraPrazoEntrega {

    @Override
    public int calcularPrazo(int distancia) {
        return distancia / 20;
    }
}

// Implementa a regra de cálculo da entrega expressa: alternativa de entrega com prazo diferente
// SRP: classe calcula apenas o prazo da entrega expressa
// LSP: pode ser usada no lugar de outra implementação da interface CalculadoraPrazoEntrega sem exigir tratamento especial