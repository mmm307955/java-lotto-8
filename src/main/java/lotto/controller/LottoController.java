package lotto.controller;

import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final LottoMachine lottoMachine = new LottoMachine();

    public void run() {
        int puttedAmount = InputView.inputMoney();
        List<Lotto> lottos = lottoMachine.buyLottos(puttedAmount);
        OutputView.printLottos(lottos);
        Lotto winningLotto = InputView.inputWinningNumbers();
        BonusNumber bonusNumber = InputView.inputBonusNumber(winningLotto);
    }
}
