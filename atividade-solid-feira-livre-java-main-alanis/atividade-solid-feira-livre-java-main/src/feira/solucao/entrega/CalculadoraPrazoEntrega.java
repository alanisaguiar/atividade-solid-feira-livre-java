package feira.solucao.entrega;

public interface CalculadoraPrazoEntrega {
    int calcularPrazo(int distancia);
}

// Define o contrato para cálculo de prazo de entrega: trabalha com diferentes tipos de entrega
// ISP: a interface define apenas o comportamento necessário para cálculo de prazo
// DIP: o sistema depende desta abstração, não das classes concretas
// LSP: pode substituir outra sem quebrar o comportamento 