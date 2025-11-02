package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public static final String LOTTO_PURCHASE_MESSAGE = "구입금액을 입력해 주세요.";
    public static final String WINNING_LOTTO_NUMBER_MESSAGE = System.lineSeparator() + "당첨 번호를 입력해 주세요.";

    public String readLottoPurchasePrice() {
        System.out.println(LOTTO_PURCHASE_MESSAGE);
        String purchasePrice = Console.readLine();
        InputValidator.validateBlankValue(purchasePrice);
        return purchasePrice;
    }

    public String readWinningLottoNumber() {
        System.out.println(WINNING_LOTTO_NUMBER_MESSAGE);
        String winningLottoNumber = Console.readLine();
        InputValidator.validateBlankValue(winningLottoNumber);
        return winningLottoNumber;
    }
}
