package ch10.Sample;

import java.util.Random;

public class WinningStrategy implements Strategy {
    private Random random;  // 난수 생성기
    private boolean won = false;    // 처음 손을 위한 디폴트 값
    private Hand prevHand;

    public WinningStrategy(int seed) {
        random = new Random(seed);
    }

    @Override
    public Hand nextHand() {   
        if (!won) {
            prevHand = Hand.getHand(random.nextInt(3));
        }
        return prevHand;
    }

    @Override
    public void study(boolean win) {
        won = win;
    }
}
