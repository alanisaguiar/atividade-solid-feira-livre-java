package feira.solucao.entrega;

public class EntregaNormal implements CalculadoraPrazoEntrega {

    @Override
    public int calcularPrazo(int distancia) {
        return distancia / 10;
    }
}

// Implementa a regra de cálculo da entrega normal: comportamento padrao de entrega
// SRP: classe calcula apenas o prazo da entrega normal
// LSP: pode ssubstituir qualquer outra implementação de CalculadoraPrazoEntrega sem quebrar o sistema