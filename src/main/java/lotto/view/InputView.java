package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public static final String LOTTO_PURCHASE_MESSAGE = "구입금액을 입력해 주세요.";

    public String readLottoPurchasePrice() {
        System.out.println(LOTTO_PURCHASE_MESSAGE);
        String purchasePrice = Console.readLine();
        InputValidator.validateBlankValue(purchasePrice);
        return purchasePrice;
    }
}
