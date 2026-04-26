package br.com.fiap.checkpoint1.service;

import br.com.fiap.checkpoint1.model.OrderModel;
import br.com.fiap.checkpoint1.repository.OrderRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public OrderModel createOrder(OrderModel order) {
        return orderRepository.save(order);
    }

    public List<OrderModel> readAllOrders() {
        return orderRepository.findAll();
    }

    public OrderModel readOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pedido nao encontrado para o id: " + id));
    }

    public OrderModel updateOrder(Long id, OrderModel order) {
        OrderModel existingOrder = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pedido nao encontrado para o id: " + id));

        existingOrder.setClientName(order.getClientName());
        existingOrder.setTotalValue(order.getTotalValue());

        return orderRepository.save(existingOrder);
    }

    public void deleteOrderById(Long id) {
        try {
            orderRepository.deleteById(id);
        } catch (EmptyResultDataAccessException ex) {
            throw new EntityNotFoundException("Pedido nao encontrado para o id: " + id);
        }
    }
}
