package lotto.view;

import lotto.dto.LottosResponse;

public class OutputView {

    public static final String ISSUED_TICKETS_COUNT_MESSAGE = "\n%d개를 구매했습니다.%n";

    public void printIssuedTickets(final LottosResponse lottosResponse) {
        System.out.printf(ISSUED_TICKETS_COUNT_MESSAGE, lottosResponse.getTicketCount());
        lottosResponse.tickets().forEach(System.out::println);
    }
}
