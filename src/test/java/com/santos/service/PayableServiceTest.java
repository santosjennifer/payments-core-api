package com.santos.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.santos.exception.BusinessException;
import com.santos.infrastructure.repository.PayableRepository;
import com.santos.model.dto.PayableSummaryResponse;
import com.santos.model.entity.Payable;
import com.santos.model.enums.PayableStatus;

@ExtendWith(MockitoExtension.class)
public class PayableServiceTest {

	@Mock
	private PayableRepository repository;

	@InjectMocks
	private PayableService service;

	@Test
	void shouldCalculatePayableSummaryCorrectly() throws BusinessException {
        List<Payable> payables = List.of(
            payable(PayableStatus.PAID, "100.00", "2.00"),
            payable(PayableStatus.PAID, "200.00", "4.00"),
            payable(PayableStatus.PAID, "99.99", "1.99"),
            payable(PayableStatus.WAITING_FUNDS, "150.00", "6.00"),
            payable(PayableStatus.WAITING_FUNDS, "49.99", "1.99")
        );

		when(repository.findByMerchantIdAndPaymentDateBetween(anyLong(), any(), any())).thenReturn(payables);

		PayableSummaryResponse response = service.calculatePayableSummary(
				1L, 
				LocalDate.now().minusDays(10),
				LocalDate.now());
		
		assertEquals(0, response.getTotalPaid().compareTo(new BigDecimal("399.99")));
		assertEquals(0, response.getTotalFees().compareTo(new BigDecimal("7.99")));
		assertEquals(0, response.getTotalWaitingFunds().compareTo(new BigDecimal("199.99")));
	}
	
	@Test
	void shouldThrowExceptionWhenDateRangeIsInvalid() {
	    LocalDate startDate = LocalDate.now();
	    LocalDate endDate = startDate.minusDays(1);

	    assertThrows(BusinessException.class, () -> service.calculatePayableSummary(1L, startDate, endDate));

	    verifyNoInteractions(repository);
	}
	
	@Test
	void shouldThrowExceptionWhenMerchantIdIsInvalid() {
	    assertThrows(BusinessException.class, () -> service.calculatePayableSummary(0L, LocalDate.now(), LocalDate.now()));

	    verifyNoInteractions(repository);
	}
	
    private Payable payable(PayableStatus status, String total, String discount ) {
            Payable p = new Payable();
            p.setStatus(status);
            p.setTotal(new BigDecimal(total));
            p.setDiscount(new BigDecimal(discount));
            return p;
        }
}