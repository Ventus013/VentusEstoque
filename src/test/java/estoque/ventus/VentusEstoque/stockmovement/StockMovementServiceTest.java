package estoque.ventus.VentusEstoque.stockmovement;

import estoque.ventus.VentusEstoque.exception.InsufficientStockException;
import estoque.ventus.VentusEstoque.product.ProductService;
import estoque.ventus.VentusEstoque.product.model.Product;
import estoque.ventus.VentusEstoque.stockmovement.dto.StockMovementDtoCreate;
import estoque.ventus.VentusEstoque.stockmovement.dto.StockMovementDtoResponse;
import estoque.ventus.VentusEstoque.stockmovement.model.MovementType;
import estoque.ventus.VentusEstoque.stockmovement.model.StockMovement;
import estoque.ventus.VentusEstoque.users.UserService;
import estoque.ventus.VentusEstoque.users.model.User;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StockMovementServiceTest {

    @Mock
    private StockMovementRepository stockMovementRepository;

    @Mock
    private UserService userService;

    @Mock
    private ProductService productService;

    @InjectMocks
    private StockMovementService stockMovementService;

    @Test
    @DisplayName("Teste de criação de movimentação do estoque, deve retornar uma quantidade de 10 itens adicionados, e 10 no estoque")
    void createStockMovementInbound() {

        StockMovementDtoCreate dtoCreate = new StockMovementDtoCreate(
                1L,
                10,
                MovementType.INBOUND
        );

        User expectedUser = new User(
              "Guilherme",
              "guiventura@gmail.com",
              "1234"
        );

        Product expectedProduct = new Product(
                "Martelo",
                "MTL-001",
                "Ferramentas",
                new BigDecimal("50")
        );

        when(userService.findActiveUserByIdOrThrow(1L)).thenReturn(expectedUser);
        ReflectionTestUtils.setField(expectedUser, "id", 1L);

        when(productService.findProductByIdOrThrow(1L)).thenReturn(expectedProduct);
        ReflectionTestUtils.setField(expectedProduct, "id", 1L);

        when(stockMovementRepository.save(any(StockMovement.class))).thenAnswer(invocation -> invocation.getArgument(0));

        StockMovementDtoResponse stockMovement = stockMovementService.create(dtoCreate, 1L);

        verify(userService).findActiveUserByIdOrThrow(1L);
        verify(productService).findProductByIdOrThrow(1L);
        verify(stockMovementRepository).save(any(StockMovement.class));

        assertEquals(1L, stockMovement.productId());
        assertEquals(stockMovement.productName(), expectedProduct.getName());
        assertEquals(10, stockMovement.quantity());
        assertEquals(10, expectedProduct.getQuantity());
        assertEquals(stockMovement.type(), dtoCreate.type());
        assertEquals( 1L,stockMovement.userId());

    }

    @Test
    @DisplayName("Teste de criação de movimentação do estoque, deve retornar uma quantidade de 7 itens removidos, e 3 no estoque")
    void createStockMovementOutbound() {

        StockMovementDtoCreate dtoCreate = new StockMovementDtoCreate(
                1L,
                7,
                MovementType.OUTBOUND
        );

        User expectedUser = new User(
                "Guilherme",
                "guiventura@gmail.com",
                "1234"
        );

        Product expectedProduct = new Product(
                "Martelo",
                "MTL-001",
                "Ferramentas",
                new BigDecimal("50")
        );

       expectedProduct.addStock(10);

        when(userService.findActiveUserByIdOrThrow(1L)).thenReturn(expectedUser);
        ReflectionTestUtils.setField(expectedUser, "id", 1L);

        when(productService.findProductByIdOrThrow(1L)).thenReturn(expectedProduct);
        ReflectionTestUtils.setField(expectedProduct, "id", 1L);

        when(stockMovementRepository.save(any(StockMovement.class))).thenAnswer(invocation -> invocation.getArgument(0));

        StockMovementDtoResponse stockMovement = stockMovementService.create(dtoCreate, 1L);

        verify(userService).findActiveUserByIdOrThrow(1L);
        verify(productService).findProductByIdOrThrow(1L);
        verify(stockMovementRepository).save(any(StockMovement.class));

        assertEquals(1L, stockMovement.productId());
        assertEquals(stockMovement.productName(), expectedProduct.getName());
        assertEquals(7, stockMovement.quantity());
        assertEquals(3, expectedProduct.getQuantity());
        assertEquals(stockMovement.type(), dtoCreate.type());
        assertEquals( 1L,stockMovement.userId());

    }

    @Test
    @DisplayName("Teste de estoque insuficente para a movimentação, temos um estoque de 10, e tentamos retirar 15 lançando o erro InsufficientStockException")
    void quantidadeInsufficient() {

        StockMovementDtoCreate dtoCreate = new StockMovementDtoCreate(
                1L,
                15,
                MovementType.OUTBOUND
        );

        User expectedUser = new User(
                "Guilherme",
                "guiventura@gmail.com",
                "1234"
        );

        Product expectedProduct = new Product(
                "Martelo",
                "MTL-001",
                "Ferramentas",
                new BigDecimal("50")
        );

        expectedProduct.addStock(10);

        when(userService.findActiveUserByIdOrThrow(1L)).thenReturn(expectedUser);
        ReflectionTestUtils.setField(expectedUser, "id", 1L);

        when(productService.findProductByIdOrThrow(1L)).thenReturn(expectedProduct);
        ReflectionTestUtils.setField(expectedProduct, "id", 1L);

        InsufficientStockException exception = assertThrows(
                InsufficientStockException.class,
                () -> stockMovementService.create(dtoCreate, 1L),
                "Não é possivel retirar mais do que tem no estoque!"
        );

        verify(userService).findActiveUserByIdOrThrow(1L);
        verify(productService).findProductByIdOrThrow(1L);
        verify(stockMovementRepository, never()).save(any(StockMovement.class));

        assertEquals("Não é possivel retirar mais do que tem no estoque!", exception.getMessage());
        assertEquals(10, expectedProduct.getQuantity());
    }

}