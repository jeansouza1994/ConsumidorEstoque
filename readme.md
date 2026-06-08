# Consumidor de Estoque

Microsserviço desenvolvido com Java e Spring Boot responsável por consumir mensagens da fila RabbitMQ relacionadas ao estoque de produtos.

## Tecnologias Utilizadas

* Java 21
* Spring Boot
* RabbitMQ
* Spring AMQP

## Objetivo

Consumir mensagens enviadas para a fila de estoque e processar os dados recebidos.

## Funcionamento

O consumidor permanece escutando a fila configurada e, sempre que uma nova mensagem é recebida, os dados do produto são exibidos no console.

### Exemplo de Mensagem

```json
{
  "codigoproduto": "15.10",
  "quantidade": 10.90
}
```

### Exemplo de Saída

```text
15.10
10.90
___________________
```