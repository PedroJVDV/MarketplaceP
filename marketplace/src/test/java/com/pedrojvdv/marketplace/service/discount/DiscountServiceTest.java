package com.pedrojvdv.marketplace.service.discount;

import com.pedrojvdv.marketplace.database.model.discount.DiscountEntity;
import com.pedrojvdv.marketplace.database.repository.discount.DiscountSelectionProjection;
import com.pedrojvdv.marketplace.database.repository.discount.IDiscountRepository;
import com.pedrojvdv.marketplace.dto.discount.DiscountDto;
import com.pedrojvdv.marketplace.enums.discount.DiscountActive;
import com.pedrojvdv.marketplace.exception.BadRequestException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DiscountServiceTest {

    @Mock
    private IDiscountRepository discountRepository;

    @InjectMocks
    private DiscountService discountService;

    @Test
    public void createDiscountTest() {
        DiscountDto dto = new DiscountDto();
        dto.setDiscountValue(new BigDecimal("10.00"));
        dto.setDiscountActive(DiscountActive.YES);

        discountService.createDiscount(dto);

        ArgumentCaptor<DiscountEntity> captor = ArgumentCaptor.forClass(DiscountEntity.class);

        verify(discountRepository).save(captor.capture());

        DiscountEntity saved = captor.getValue();
        assertEquals(new BigDecimal("10.00"), saved.getDiscountValue());
        assertEquals(DiscountActive.YES, saved.getDiscountActive());
    }

    @Test
    public void updateDiscountTest() throws BadRequestException {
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

    @Test
    public void deleteDiscountTest() throws BadRequestException {
        DiscountEntity discount = DiscountEntity.builder()
                .discountValue(new BigDecimal("10.00"))
                .discountActive(DiscountActive.YES)
                .build();

        when(discountRepository.findById(1L))
                .thenReturn(Optional.of(discount));

        discountService.deleteDiscount(1L);

        ArgumentCaptor<DiscountEntity> captor = ArgumentCaptor.forClass(DiscountEntity.class);

        verify(discountRepository).delete(captor.capture());

        DiscountEntity saved = captor.getValue();
        assertEquals(new BigDecimal("10.00"), saved.getDiscountValue());
        assertEquals(DiscountActive.YES, saved.getDiscountActive());
    }

    @Test
    public void getDiscountByIdTest() {
        DiscountEntity discount = DiscountEntity.builder()
                .discountValue(new BigDecimal("10.00"))
                .discountActive(DiscountActive.YES)
                .build();

        when(discountRepository.findById(1L))
                .thenReturn(Optional.of(discount));

        Optional<DiscountEntity> result = discountService.getDiscountById(1L);

        verify(discountRepository).findById(1L);

        assertEquals(true, result.isPresent());
        assertEquals(new BigDecimal("10.00"), result.get().getDiscountValue());
        assertEquals(DiscountActive.YES, result.get().getDiscountActive());
    }

    @Test
    public void getAllDiscount() {

        DiscountSelectionProjection discount1 = mock(DiscountSelectionProjection.class);
        DiscountSelectionProjection discount2 = mock(DiscountSelectionProjection.class);

        when(discountRepository.findAllDiscounts())
                .thenReturn(List.of(discount1, discount2));

        List<DiscountSelectionProjection> result = discountService.getAllDiscounts();

        verify(discountRepository).findAllDiscounts();
        assertEquals(2, result.size());
    }

    @Test
    public void getDiscountByValueTest() {
        BigDecimal discountValue = new BigDecimal("10.00");

        DiscountSelectionProjection discount1 = mock(DiscountSelectionProjection.class);
        DiscountSelectionProjection discount2 = mock(DiscountSelectionProjection.class);

        when(discountRepository.getByDiscountValue(discountValue))
                .thenReturn(List.of(discount1, discount2));

        List<DiscountSelectionProjection> result =
                discountService.getAllDiscountsByValue(discountValue);

        verify(discountRepository).getByDiscountValue(discountValue);
        assertEquals(2, result.size());
    }

    @Test
    public void getDiscountByActiveTest() {
        DiscountActive discountActive = DiscountActive.YES;

        DiscountSelectionProjection discount1 = mock(DiscountSelectionProjection.class);
        DiscountSelectionProjection discount2 = mock(DiscountSelectionProjection.class);

        when(discountRepository.getByActiveDiscount(discountActive))
                .thenReturn(List.of(discount1, discount2));

        List<DiscountSelectionProjection> result =
                discountService.getAllDiscountsActive(discountActive);

        verify(discountRepository).getByActiveDiscount(discountActive);
        assertEquals(2, result.size());
    }

    @Test
    public void getDiscountByInactiveTest() {
        DiscountActive discountActive = DiscountActive.NO;

        DiscountSelectionProjection discount1 = mock(DiscountSelectionProjection.class);
        DiscountSelectionProjection discount2 = mock(DiscountSelectionProjection.class);

        when(discountRepository.getByInactiveDiscount(discountActive))
                .thenReturn(List.of(discount1, discount2));

        List<DiscountSelectionProjection> result =
                discountService.getAllDiscountsInactive(discountActive);

        verify(discountRepository).getByInactiveDiscount(discountActive);
        assertEquals(2, result.size());
    }
}
