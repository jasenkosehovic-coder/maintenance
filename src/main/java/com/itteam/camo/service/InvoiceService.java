package com.itteam.camo.service;

import com.itteam.camo.dto.InvoiceHeaderRequestDTO;
import com.itteam.camo.dto.InvoiceHeaderResponseDTO;
import com.itteam.camo.dto.InvoiceItemRequestDTO;
import com.itteam.camo.dto.InvoiceItemResponseDTO;
import com.itteam.camo.entities.InvoiceHeader;
import com.itteam.camo.entities.InvoiceItem;
import com.itteam.camo.entities.Users;
import com.itteam.camo.exception.BadRequestException;
import com.itteam.camo.exception.NoContentFoundException;
import com.itteam.camo.repositories.InvoiceHeaderRepository;
import com.itteam.camo.repositories.InvoiceItemRepository;
import com.itteam.camo.repositories.UsersRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.List;

import static org.apache.commons.lang3.StringUtils.isBlank;

@Slf4j
@Service
public class InvoiceService {

    private final InvoiceHeaderRepository invoiceHeaderRepository;
    private final InvoiceItemRepository invoiceItemRepository;
    private final UsersRepository usersRepository;

    public InvoiceService(
            InvoiceHeaderRepository invoiceHeaderRepository,
            InvoiceItemRepository invoiceItemRepository,
            UsersRepository usersRepository) {
        this.invoiceHeaderRepository = invoiceHeaderRepository;
        this.invoiceItemRepository = invoiceItemRepository;
        this.usersRepository = usersRepository;
    }

    // ─── Invoice Header ─────────────────────────────────────────────────────────

    public List<InvoiceHeaderResponseDTO> findInvoicesByUserId(Integer userId) {
        return invoiceHeaderRepository.findByUsers_UserIdOrderByInvoiceDateDesc(userId)
                .stream()
                .map(this::toHeaderResponseDto)
                .toList();
    }

    @Transactional
    public InvoiceHeaderResponseDTO createInvoice(Integer userId, InvoiceHeaderRequestDTO request) {
        Users user = getUserOrThrow(userId);
        validateHeader(request);
        InvoiceHeader header = new InvoiceHeader();
        applyHeaderRequest(header, request, user, true);
        InvoiceHeader saved = invoiceHeaderRepository.save(header);
        return toHeaderResponseDto(saved);
    }

    @Transactional
    public InvoiceHeaderResponseDTO updateInvoice(Integer userId, Integer invoiceHeaderId, InvoiceHeaderRequestDTO request) {
        InvoiceHeader header = getHeaderForUserOrThrow(userId, invoiceHeaderId);
        validateHeader(request);
        applyHeaderRequest(header, request, header.getUsers(), false);
        InvoiceHeader saved = invoiceHeaderRepository.save(header);
        return toHeaderResponseDto(saved);
    }

    @Transactional
    public void deleteInvoice(Integer userId, Integer invoiceHeaderId) {
        InvoiceHeader header = getHeaderForUserOrThrow(userId, invoiceHeaderId);
        invoiceHeaderRepository.delete(header);
    }

    // ─── Invoice Items ───────────────────────────────────────────────────────────

    public List<InvoiceItemResponseDTO> findItemsByInvoiceId(Integer invoiceHeaderId) {
        return invoiceItemRepository.findByInvoiceHeader_InvoiceHeaderIdOrderByArticleNameAsc(invoiceHeaderId)
                .stream()
                .map(this::toItemResponseDto)
                .toList();
    }

    @Transactional
    public InvoiceItemResponseDTO createItem(Integer invoiceHeaderId, InvoiceItemRequestDTO request) {
        InvoiceHeader header = invoiceHeaderRepository.findById(invoiceHeaderId)
                .orElseThrow(() -> new NoContentFoundException("Invoice not found: " + invoiceHeaderId));
        validateItem(request);
        InvoiceItem item = new InvoiceItem();
        applyItemRequest(item, request, header, true);
        InvoiceItem saved = invoiceItemRepository.save(item);
        return toItemResponseDto(saved);
    }

    @Transactional
    public InvoiceItemResponseDTO updateItem(Integer invoiceHeaderId, Integer invoiceItemId, InvoiceItemRequestDTO request) {
        InvoiceItem item = getItemOrThrow(invoiceHeaderId, invoiceItemId);
        validateItem(request);
        applyItemRequest(item, request, item.getInvoiceHeader(), false);
        InvoiceItem saved = invoiceItemRepository.save(item);
        return toItemResponseDto(saved);
    }

    @Transactional
    public void deleteItem(Integer invoiceHeaderId, Integer invoiceItemId) {
        InvoiceItem item = getItemOrThrow(invoiceHeaderId, invoiceItemId);
        invoiceItemRepository.delete(item);
    }

    // ─── Private helpers ─────────────────────────────────────────────────────────

    private void validateHeader(InvoiceHeaderRequestDTO request) {
        if (isBlank(request.getInvoiceNumber())) {
            throw new BadRequestException("Broj fakture je obavezan");
        }
        if (request.getInvoiceDate() == null) {
            throw new BadRequestException("Datum fakture je obavezan");
        }
        if (isBlank(request.getSupplierName())) {
            throw new BadRequestException("Naziv dobavljača je obavezan");
        }
    }

    private void validateItem(InvoiceItemRequestDTO request) {
        if (isBlank(request.getArticleName())) {
            throw new BadRequestException("Naziv artikla je obavezan");
        }
        if (request.getQuantity() == null || request.getQuantity().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("Količina mora biti veća od nule");
        }
        if (request.getPurchasePrice() == null || request.getPurchasePrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new BadRequestException("Nabavna cijena mora biti >= 0");
        }
    }

    private void applyHeaderRequest(InvoiceHeader header, InvoiceHeaderRequestDTO request, Users user, boolean isCreate) {
        header.setInvoiceNumber(request.getInvoiceNumber());
        header.setInvoiceDate(request.getInvoiceDate());
        header.setSupplierName(request.getSupplierName());
        header.setDescription(request.getDescription());
        header.setVatRate(request.getVatRate() != null ? request.getVatRate() : BigDecimal.valueOf(17));
        header.setTotalAmountWithoutVat(request.getTotalAmountWithoutVat() != null ? request.getTotalAmountWithoutVat() : BigDecimal.ZERO);
        header.setTotalAmountWithVat(request.getTotalAmountWithVat() != null ? request.getTotalAmountWithVat() : BigDecimal.ZERO);
        header.setActive(request.getActive() != null ? request.getActive() : Boolean.TRUE);
        header.setUsers(user);
        header.setCompanies(user != null ? user.getCompanies() : null);
        if (isCreate) {
            header.setSysCreatedBy(user != null ? user.getUserName() : null);
        } else {
            header.setSysModifiedBy(user != null ? user.getUserName() : null);
        }
    }

    private void applyItemRequest(InvoiceItem item, InvoiceItemRequestDTO request, InvoiceHeader header, boolean isCreate) {
        item.setInvoiceHeader(header);
        item.setArticleCode(request.getArticleCode());
        item.setArticleName(request.getArticleName());
        item.setQuantity(request.getQuantity());
        item.setPurchasePrice(request.getPurchasePrice());

        BigDecimal margin = request.getMarginPercent() != null ? request.getMarginPercent() : BigDecimal.ZERO;
        BigDecimal vat = request.getVatRate() != null ? request.getVatRate() : BigDecimal.valueOf(17);
        item.setMarginPercent(margin);
        item.setVatRate(vat);

        // priceWithoutVat = purchasePrice * (1 + margin/100)
        BigDecimal priceWithoutVat = request.getPurchasePrice()
                .multiply(BigDecimal.ONE.add(margin.divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP)))
                .setScale(4, RoundingMode.HALF_UP);
        item.setPriceWithoutVat(priceWithoutVat);

        // mpcPrice = priceWithoutVat * (1 + vat/100)
        BigDecimal mpcPrice = priceWithoutVat
                .multiply(BigDecimal.ONE.add(vat.divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP)))
                .setScale(4, RoundingMode.HALF_UP);
        item.setMpcPrice(mpcPrice);

        // totalAmount = quantity * mpcPrice
        BigDecimal totalAmount = request.getQuantity().multiply(mpcPrice).setScale(4, RoundingMode.HALF_UP);
        item.setTotalAmount(totalAmount);

        item.setActive(request.getActive() != null ? request.getActive() : Boolean.TRUE);
        String username = header.getUsers() != null ? header.getUsers().getUserName() : null;
        if (isCreate) {
            item.setSysCreatedBy(username);
        } else {
            item.setSysModifiedBy(username);
        }
    }

    private Users getUserOrThrow(Integer userId) {
        return usersRepository.findById(userId)
                .orElseThrow(() -> new NoContentFoundException("User not found: " + userId));
    }

    private InvoiceHeader getHeaderForUserOrThrow(Integer userId, Integer invoiceHeaderId) {
        return invoiceHeaderRepository.findByInvoiceHeaderIdAndUsers_UserId(invoiceHeaderId, userId)
                .orElseThrow(() -> new NoContentFoundException("Invoice not found for user " + userId));
    }

    private InvoiceItem getItemOrThrow(Integer invoiceHeaderId, Integer invoiceItemId) {
        return invoiceItemRepository.findByInvoiceItemIdAndInvoiceHeader_InvoiceHeaderId(invoiceItemId, invoiceHeaderId)
                .orElseThrow(() -> new NoContentFoundException("Invoice item not found: " + invoiceItemId));
    }

    private InvoiceHeaderResponseDTO toHeaderResponseDto(InvoiceHeader header) {
        return new InvoiceHeaderResponseDTO(
                header.getInvoiceHeaderId(),
                header.getInvoiceNumber(),
                header.getInvoiceDate(),
                header.getSupplierName(),
                header.getDescription(),
                header.getVatRate(),
                header.getTotalAmountWithoutVat(),
                header.getTotalAmountWithVat(),
                header.getActive(),
                header.getSysCreatedBy(),
                header.getSysModifiedBy()
        );
    }

    private InvoiceItemResponseDTO toItemResponseDto(InvoiceItem item) {
        return new InvoiceItemResponseDTO(
                item.getInvoiceItemId(),
                item.getInvoiceHeader() != null ? item.getInvoiceHeader().getInvoiceHeaderId() : null,
                item.getArticleCode(),
                item.getArticleName(),
                item.getQuantity(),
                item.getPurchasePrice(),
                item.getMarginPercent(),
                item.getPriceWithoutVat(),
                item.getVatRate(),
                item.getMpcPrice(),
                item.getTotalAmount(),
                item.getActive(),
                item.getSysCreatedBy(),
                item.getSysModifiedBy()
        );
    }
}
