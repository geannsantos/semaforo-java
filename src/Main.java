enum Sinal {
    VERDE("Sinal verde", 5000),
    AMARELO("Sinal amarelo", 2000),
    VERMELHO("Sinal vermelho", 5000);

    final String mensagem;
    final int duracaoMs;

    Sinal(String mensagem, int duracaoMs) {
        this.mensagem = mensagem;
        this.duracaoMs = duracaoMs;
    }

    Sinal proximo() {
        return switch (this) {
            case VERDE -> AMARELO;
            case AMARELO -> VERMELHO;
            case VERMELHO -> VERDE;
        };
    }
}

void main() throws InterruptedException {
    Sinal atual = Sinal.VERDE;

    while (true) {
        IO.println(atual.mensagem);
        Thread.sleep(atual.duracaoMs);
        atual = atual.proximo();
    }
}