package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private InputView() {
        throw new AssertionError("[ERROR] InputView는 인스턴스화 할 수 없습니다.");
    }

    public static int inputMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();

        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자만 입력할 수 있습니다.");
        }

        return Integer.parseInt(input);
    }
}
