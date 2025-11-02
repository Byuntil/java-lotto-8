package lotto.model;

import lotto.model.validator.LottoNumberValidator;

public class WinningLotto {
    private final Lotto ticket;
    private final BonusNumber bonusNumber;

    private WinningLotto(Lotto ticket, BonusNumber bonusNumber) {
        LottoNumberValidator.validateWinningLotto(ticket, bonusNumber);
        this.ticket = ticket;
        this.bonusNumber = bonusNumber;
    }

    public static WinningLotto of(final Lotto ticket, final BonusNumber bonusNumber) {
        return new WinningLotto(ticket, bonusNumber);
    }
}
