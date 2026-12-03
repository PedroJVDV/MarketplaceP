package com.pedrojvdv.marketplace.service.discount;

import com.pedrojvdv.marketplace.database.model.discount.DiscountEntity;
import com.pedrojvdv.marketplace.database.repository.discount.DiscountSelectionProjection;
import com.pedrojvdv.marketplace.database.repository.discount.IDiscountRepository;
import com.pedrojvdv.marketplace.dto.discount.DiscountDto;
import com.pedrojvdv.marketplace.enums.discount.DiscountActive;
import com.pedrojvdv.marketplace.exception.NotFoundException;
import com.pedrojvdv.marketplace.exception.BadRequestException;
import lombok.RequiredArgsConstructor;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DiscountService {

    private final IDiscountRepository discountRepository;

    @PreAuthorize("hasRole('SELLER') OR hasRole('ADMIN')")
    @Transactional(rollbackFor = Exception.class)
    public void createDiscount(DiscountDto discountDto) {

        DiscountEntity discount = DiscountEntity.builder()
                .discountValue(discountDto.getDiscountValue())
                .discountActive(discountDto.getDiscountActive())
                .build();

        discountRepository.save(discount);
    }

    @PreAuthorize("hasRole('SELLER') OR hasRole('ADMIN')")
    @Transactional(rollbackFor = Exception.class)
    public void updateDiscount(DiscountDto discountDto, Long discountId) throws BadRequestException {
        DiscountEntity discount = discountRepository.findById(discountId)
                .orElseThrow(() -> new BadRequestException("Desconto não encontrado!"));

        if (discountDto.getDiscountValue() != null) {
            discount.setDiscountValue(discountDto.getDiscountValue());
        }
        if (discountDto.getDiscountActive() != null) {
            discount.setDiscountActive(discountDto.getDiscountActive());
        }
        discountRepository.save(discount);
    }

    @PreAuthorize("hasRole('SELLER') OR hasRole('ADMIN')")
    @Transactional(rollbackFor = Exception.class)
    public void deleteDiscount(Long id) throws NotFoundException {
        DiscountEntity discount = discountRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Desconto não encontrado!"));

        discountRepository.delete(discount);
    }

    @Transactional(readOnly = true)
    public List<DiscountSelectionProjection> getAllDiscounts() {
        return discountRepository.findAllDiscounts();
    }

    @Transactional(readOnly = true)
    public Optional<DiscountEntity> getDiscountById(Long id) {
        return discountRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<DiscountSelectionProjection> getAllDiscountsByValue(BigDecimal discountValue) {
        if (discountValue == null) {
            throw new NotFoundException( "Valor do desconto nulo!");
        }

        List<DiscountSelectionProjection> discounts = discountRepository.getByDiscountValue(discountValue);

        if (discounts == null || discounts.isEmpty()) {
            throw new NotFoundException( "Nenhum desconto encontrado com este valor!");
        }

        return discounts;
    }

    @Transactional(readOnly = true)
    public List<DiscountSelectionProjection> getAllDiscountsActive(DiscountActive discountActive) {
        return discountRepository.getByActiveDiscount(discountActive);
    }

    @Transactional(readOnly = true)
    public List<DiscountSelectionProjection> getAllDiscountsInactive(DiscountActive discountActive) {
        return discountRepository.getByInactiveDiscount(discountActive);
    }

}
