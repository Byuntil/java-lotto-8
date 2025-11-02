package lotto.service;

import lotto.model.Lotto;
import lotto.model.PurchaseAmount;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoServiceTest {
    @Test
    @DisplayName("구매 개수만큼 로또를 발행한다")
    void success_issueTicketTest() {
        // given
        PurchaseAmount purchaseAmount = PurchaseAmount.of(1000);
        LottoService lottoService = new LottoService();
        // when
        List<Lotto> tickets = lottoService.issueTickets(purchaseAmount);

        // then
        assertThat(tickets.size()).isEqualTo(purchaseAmount.calculateLottoAmount());
    }
}