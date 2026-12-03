package com.pedrojvdv.marketplace.service.order;

import com.pedrojvdv.marketplace.database.model.discount.DiscountEntity;
import com.pedrojvdv.marketplace.database.model.order.OrderEntity;
import com.pedrojvdv.marketplace.database.model.product.ProductEntity;
import com.pedrojvdv.marketplace.database.model.user.UserEntity;
import com.pedrojvdv.marketplace.database.repository.discount.IDiscountRepository;
import com.pedrojvdv.marketplace.database.repository.order.IOrderRepository;
import com.pedrojvdv.marketplace.database.repository.product.IProductRepository;
import com.pedrojvdv.marketplace.dto.order.OrderDto;
import com.pedrojvdv.marketplace.dto.order.OrderUpdateDto;
import com.pedrojvdv.marketplace.exception.BadRequestException;
import com.pedrojvdv.marketplace.exception.NotFoundException;
import com.pedrojvdv.marketplace.service.auth.AuthenticatedUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final IOrderRepository orderRepository;
    private final IProductRepository productRepository;
    private final IDiscountRepository discountRepository;
    private final AuthenticatedUserService authenticatedUserService;

    @Transactional(rollbackFor = Exception.class)
    @PreAuthorize("isAuthenticated()")
    public void createOrder(OrderDto orderDto, String login) throws BadRequestException {
        if (login == null || login.isBlank()) {
            throw new BadRequestException("Login autenticado inválido.");
        }

        UserEntity user = authenticatedUserService.getCurrentAuthenticatedUser();

        ProductEntity product = productRepository.findById(orderDto.getProductId())
                .orElseThrow(() -> new NotFoundException("Produto não encontrado!"));

        DiscountEntity discount = discountRepository.findById(orderDto.getDiscountId())
                .orElseThrow(() -> new NotFoundException("Desconto não encontrado!"));

        orderRepository.save(OrderEntity.builder()
                .users(user)
                .discount(discount)
                .product(product)
                .quantity(orderDto.getQuantity())
                .orderTime(LocalDateTime.now())
                .build());
    }

    @Transactional(rollbackFor = Exception.class)
    @PreAuthorize("isAuthenticated()")
    public void updateOrder(OrderUpdateDto orderDto) throws NotFoundException {
        OrderEntity order = orderRepository.findById(orderDto.getOrderId())
                .orElseThrow(() -> new NotFoundException("Nenhuma ordem encontrada no sistema!"));
        if (orderDto.getQuantity() != null) {
            order.setQuantity(orderDto.getQuantity());
        }
        orderRepository.save(order);
    }

    @Transactional(rollbackFor = Exception.class)
    @PreAuthorize("isAuthenticated()")
    public void deleteOrder(Long id) throws NotFoundException {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order inexistente!"));
        orderRepository.delete(order);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("isAuthenticated()")
    public List<OrderDto> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    @PreAuthorize("isAuthenticated() && hasRole('ADMIN')")
    public List<OrderDto> getByOrderTime(LocalTime orderTime) {
        int hour = orderTime.getHour();
        int minute = orderTime.getMinute();

        return orderRepository.findOrderByHourAndMinute(hour, minute)
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    @PreAuthorize("isAuthenticated() && hasRole('ADMIN')")
    public List<OrderDto> getAllOrdersByUserId(Long userId) {
        return orderRepository.getAllOrdersByUserId(userId)
                .stream()
                .map(this::toDto)
                .toList();
    }

    private OrderDto toDto(OrderEntity p) {
        OrderDto dto = new OrderDto();

        dto.setOrderId(p.getId());
        dto.setOrderTime(p.getOrderTime());
        dto.setQuantity(p.getQuantity());

        if (p.getProduct() != null) {
            dto.setProductId(p.getProduct().getId());
        }
        if (p.getDiscount() != null) {
            dto.setDiscountId(p.getDiscount().getId());
        }
        if (p.getUsers() != null) {
            dto.setUserId(p.getUsers().getId());
        }
        return dto;
    }
}
