# Semáforo em Java

Fiz esse projeto pra praticar Java. É um semáforo simples que roda no terminal e fica trocando entre verde, amarelo e vermelho sem parar.

O verde e o vermelho ficam 5 segundos cada, e o amarelo fica 2.

Cada cor é um `enum` que guarda a mensagem, o tempo e qual vem depois. No começo eu tinha feito com três variáveis `boolean` (verde, amarelo e vermelho), mas com `enum` o código ficou mais limpo e não tem como o semáforo ficar com duas cores ligadas ao mesmo tempo.

## Como rodar

Precisa do Java 25 ou mais novo, porque usei o `void main()` sem classe e o `IO.println`.

```bash
git clone https://github.com/SEU-USUARIO/semaforo-java.git
cd semaforo-java
java src/Main.java
```

Pra parar é só dar `Ctrl + C`.

## O que pratiquei

- loop com `while`
- `Thread.sleep` pra pausar a execução
- `enum` pra controlar os estados
- `switch` com `->`
