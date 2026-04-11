package edu.hitsz.factory;

import edu.hitsz.activity.MainActivity;
import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.ElitePlusEnemy;
import edu.hitsz.application.ImageManager;
import edu.hitsz.strategy.ScatterShootStrategy;

public class ElitePlusEnemyFactory implements AircraftFactory{
    @Override
    public AbstractAircraft createAircraft(double speedX, double speedY, int hp) {
        AbstractAircraft eliteplusEnemy;

        // 生成-5到5之间的随机数（不包括0）
        int speedx;
        do {
            speedx = (int)(Math.random() * 11) - 5; // 生成-5到5的随机数
        } while (speedx == 0); // 如果为0则重新生成

        eliteplusEnemy = new ElitePlusEnemy(
                (int) (Math.random() * (MainActivity.WINDOW_WIDTH - ImageManager.ELITE_PLUS_IMAGE.getWidth())),
                (int) (Math.random() * MainActivity.WINDOW_HEIGHT * 0.05),
                speedx,
                speedY,
                hp
        );
        eliteplusEnemy.setStrategy(new ScatterShootStrategy());
        return eliteplusEnemy;
    }
}
