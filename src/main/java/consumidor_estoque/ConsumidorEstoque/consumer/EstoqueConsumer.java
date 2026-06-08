package consumidor_estoque.ConsumidorEstoque.consumer;


import consumidor_estoque.ConsumidorEstoque.constantes.RabbitmqConstantes;
import consumidor_estoque.ConsumidorEstoque.dto.EstoqueDto;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class EstoqueConsumer {

    @RabbitListener(queues = RabbitmqConstantes.FILA_ESTOQUE)
    private void consumidor(EstoqueDto estoqueDto) {
        System.out.println(estoqueDto.getCodigoproduto());
        System.out.println(estoqueDto.getQuantidade());
        System.out.println("___________________");
    }
}
