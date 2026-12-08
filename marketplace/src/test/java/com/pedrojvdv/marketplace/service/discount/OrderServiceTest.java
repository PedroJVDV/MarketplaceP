package com.pedrojvdv.marketplace.service.discount;

import com.pedrojvdv.marketplace.database.model.discount.DiscountEntity;
import com.pedrojvdv.marketplace.database.model.order.OrderEntity;
import com.pedrojvdv.marketplace.database.model.product.ProductEntity;
import com.pedrojvdv.marketplace.database.model.user.UserEntity;
import com.pedrojvdv.marketplace.database.repository.discount.IDiscountRepository;
import com.pedrojvdv.marketplace.database.repository.order.IOrderRepository;
import com.pedrojvdv.marketplace.database.repository.product.IProductRepository;
import com.pedrojvdv.marketplace.dto.order.OrderDto;
import com.pedrojvdv.marketplace.enums.discount.DiscountActive;
import com.pedrojvdv.marketplace.service.auth.AuthenticatedUserService;
import com.pedrojvdv.marketplace.service.order.OrderService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private IOrderRepository orderRepository;

    @Mock
    private IProductRepository productRepository;

    @Mock
    private IDiscountRepository discountRepository;

    @Mock
    private AuthenticatedUserService authenticatedUserService;

    @InjectMocks
    private OrderService orderService;

    @Test
    public void createOrderTest(){
        String login = "testuser@gmail.com";

        DiscountEntity discount = DiscountEntity.builder()
                .discountValue(new BigDecimal("10.00"))
                .discountActive(DiscountActive.YES)
                .build();

        ProductEntity product = ProductEntity.builder()
                .id(1L)
                .name("Test Product")
                .price(new BigDecimal("100.00"))
                .build();

        OrderDto dto = new OrderDto();
        dto.setQuantity(2);
        dto.setUserId(1L);
        dto.setDiscountId(1L);
        dto.setProductId(1L);

        UserEntity user = UserEntity.builder()
                .id(1L)
                .email(login)
                .usernameLogin("testuser")
                .build();

        when(authenticatedUserService.getCurrentAuthenticatedUser())
                .thenReturn(user);

        when(discountRepository.findById(1L))
                .thenReturn(Optional.of(discount));

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        orderService.createOrder(dto, login);

        ArgumentCaptor<OrderEntity> captor = ArgumentCaptor.forClass(OrderEntity.class);
        verify(orderRepository).save(captor.capture());

        OrderEntity saved = captor.getValue();
        assertEquals(2, saved.getQuantity());
        assertSame(user, saved.getUsers());
        assertSame(product, saved.getProduct());
        assertSame(discount, saved.getDiscount());
        assertNotNull(saved.getOrderTime());
    }
}
