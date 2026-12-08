package estoque.ventus.VentusEstoque.product;

import estoque.ventus.VentusEstoque.product.dto.ProductDtoCreate;
import estoque.ventus.VentusEstoque.product.dto.ProductDtoResponse;
import estoque.ventus.VentusEstoque.product.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.*;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.Mockito.*;

@WebMvcTest(ProductController.class)
@AutoConfigureMockMvc(addFilters = false)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    private ProductDtoResponse product1;

    @BeforeEach
    void setUp () {
        product1 = new ProductDtoResponse(
                1L,
                "Martelo",
                "MTL-001",
                "Ferramentas",
                new BigDecimal("50"),
                10,
                true,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }

    @Test
    @DisplayName("Deve retornar os produtos ativos")
    void findByActiveTrue() throws Exception {
        //Arrange
        Pageable pageable = PageRequest.of(1, 15, Sort.by("createdAt").descending());
        List<ProductDtoResponse> products = List.of(product1);
        Page<ProductDtoResponse> page =
                new PageImpl<>(products, pageable, products.size());

        when(productService.findByActiveTrue(pageable))
                .thenReturn(page);
        //Act
        mockMvc.perform(get("/products")
                        .param("page", "1")
                        .param("size", "15")
                        .param("sort", "createdAt,desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.content[0].id").value(1))
                .andExpect(jsonPath("$.content[0].name").value("Martelo"))
                .andExpect(jsonPath("$.content[0].quantity").value(10));

        verify(productService).findByActiveTrue(pageable);
        //Assert

    }

    @Test
    @DisplayName("Deve rejeitar produto com nome vazio")
    void cadastroDeProdutos() throws Exception {
        //Arrange
        String json = """
    {
        "name": "",
        "sku": "MTL-001",
        "category": "Ferramentas",
        "price": 50
    }
    """;
        //Act

        mockMvc.perform(post("/products")
                .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                .content(json))
        .andExpect(status().isBadRequest());

        //Assert
        verifyNoInteractions(productService);
    }

}