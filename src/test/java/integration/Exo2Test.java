package integration;

import org.example.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class Exo2Test {

    @Mock
    private OrderDao orderDao;

    @InjectMocks
    private OrderService orderService;

    // On mock OrderService pour le controller aussi
    @Mock
    private OrderService mockOrderService;

    @Test
    void testOrderController_callsOrderService() {
        // Arrange
        Order order = new Order("ORD-001", "Laptop", 2);
        OrderController controller = new OrderController(mockOrderService);

        // Act
        controller.createOrder(order);

        // Assert : OrderService.createOrder appelé avec le bon argument
        verify(mockOrderService, times(1)).createOrder(order);
    }

    @Test
    void testOrderService_callsOrderDao() {
        // Arrange
        Order order = new Order("ORD-002", "Mouse", 1);

        // Act
        orderService.createOrder(order);

        // Assert : OrderDao.saveOrder appelé avec le bon objet commande
        verify(orderDao, times(1)).saveOrder(order);
    }

    @Test
    void testFullChain_controllerToDao() {
        // Test de la chaîne complète via des mocks en cascade
        Order order = new Order("ORD-003", "Keyboard", 3);
        OrderService realOrderService = new OrderService(orderDao);
        OrderController controller = new OrderController(realOrderService);

        controller.createOrder(order);

        verify(orderDao, times(1)).saveOrder(order);
    }
}