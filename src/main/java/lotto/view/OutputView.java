package lotto.view;

import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.Lotto;

public class OutputView {

    private OutputView() {
        throw new AssertionError("[ERROR] OutputView는 인스턴스화 할 수 없습니다.");
    }

    public static void printLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        System.out.println();
        for (Lotto lotto : lottos) {
            System.out.println(formatTicket(lotto));
        }
        System.out.println();
    }

    private static String formatTicket(Lotto lotto) {
        return lotto.getNumbers().stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", ", "[", "]"));
    }
}
