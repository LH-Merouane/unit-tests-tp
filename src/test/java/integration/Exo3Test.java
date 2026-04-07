package integration;

import org.example.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class Exo3Test {

    @Mock
    private ProductApiClient productApiClient;

    @InjectMocks
    private ProductService productService;

    // Scénario 1 : Récupération réussie
    @Test
    void testGetProduct_success() throws Exception {
        String productId = "PROD-001";
        Product mockProduct = new Product(productId, "Laptop", 999.99);
        when(productApiClient.getProduct(productId)).thenReturn(mockProduct);

        Product result = productService.getProduct(productId);

        assertNotNull(result);
        assertEquals(productId, result.getId());
        assertEquals("Laptop", result.getName());
        assertEquals(999.99, result.getPrice(), 1e-9);

        // Vérifie l'appel avec le bon argument
        verify(productApiClient, times(1)).getProduct(productId);
    }

    // Scénario 2 : Format de données incompatible (retourne null)
    @Test
    void testGetProduct_incompatibleData_returnsNull() throws Exception {
        String productId = "PROD-002";
        when(productApiClient.getProduct(productId)).thenReturn(null);

        Product result = productService.getProduct(productId);

        assertNull(result);
        verify(productApiClient).getProduct(productId);
    }

    // Scénario 3 : Échec d'appel API (exception)
    @Test
    void testGetProduct_apiFailure_throwsException() throws Exception {
        String productId = "PROD-003";
        when(productApiClient.getProduct(productId))
                .thenThrow(new RuntimeException("API unavailable"));

        Exception ex = assertThrows(RuntimeException.class, () ->
                productService.getProduct(productId)
        );

        assertEquals("API unavailable", ex.getMessage());
        verify(productApiClient).getProduct(productId);
    }

    // Scénario bonus : timeout / exception réseau
    @Test
    void testGetProduct_networkTimeout() throws Exception {
        String productId = "PROD-004";
        when(productApiClient.getProduct(productId))
                .thenThrow(new Exception("Connection timeout"));

        assertThrows(Exception.class, () ->
                productService.getProduct(productId)
        );
    }
}