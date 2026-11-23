package com.pedrojvdv.marketplace.service.discount;

import com.pedrojvdv.marketplace.database.model.Discount.DiscountEntity;
import com.pedrojvdv.marketplace.database.repository.Discount.IDiscountRepository;
import com.pedrojvdv.marketplace.dto.Discount.DiscountDto;
import com.pedrojvdv.marketplace.enums.Discount.DiscountActive;
import com.pedrojvdv.marketplace.exception.BadRequestException;
import com.pedrojvdv.marketplace.service.Discount.DiscountService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DiscountServiceTest{

    @Mock
    private IDiscountRepository discountRepository;

    @InjectMocks
    private DiscountService discountService;

    @Test
    public void createDiscountTest (){
        DiscountDto dto = new DiscountDto();
        dto.setDiscountValue(new BigDecimal("10.00"));
        dto.setDiscountActive(DiscountActive.YES);

        discountService.createDiscount(dto);

        ArgumentCaptor<DiscountEntity> captor = ArgumentCaptor.forClass(DiscountEntity.class);

        verify(discountRepository).save(captor.capture());

        DiscountEntity saved = captor.getValue();
        assertEquals(new BigDecimal ("10.00"), saved.getDiscountValue());
        assertEquals(DiscountActive.YES, saved.getDiscountActive());
    }

    @Test
    public void updateDiscountTest()throws BadRequestException {
        //ALREADY CREATED DISCOUNT
        DiscountEntity discount = DiscountEntity.builder()
                .discountValue(new BigDecimal("10.00"))
                .discountActive(DiscountActive.YES)
                .build();

        //CREATING NEW DISCOUNT
        DiscountDto dto = new DiscountDto();
        dto.setDiscountValue(new BigDecimal("20.00"));
        dto.setDiscountActive(DiscountActive.NO);

        // FILTERING BY SEARCHING FOR DISCOUNT ID
        when(discountRepository.findById(1L))
                .thenReturn(Optional.of(discount));

        // SETTING DISCOUNT INSIDE THE SERVICE
        discountService.updateDiscount(dto, 1L);

        verify(discountRepository).findById(1L);
        verify(discountRepository).save(discount);

        assertEquals(new BigDecimal("20.00"), discount.getDiscountValue());
        assertEquals(DiscountActive.NO, discount.getDiscountActive());
    }
}
