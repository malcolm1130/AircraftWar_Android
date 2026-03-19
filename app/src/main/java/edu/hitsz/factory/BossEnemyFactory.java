package edu.hitsz.factory;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.AbstractEnemyAircraft;
import edu.hitsz.aircraft.BossEnemy;
import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;
import edu.hitsz.strategy.RingShootStrategy;

public class BossEnemyFactory implements EnemyFactory{
    public AbstractEnemyAircraft createEnemy(int hp, int speedY) {
        AbstractEnemyAircraft bossEnemy;

        // 生成-5到5之间的随机数（不包括0）
        int speedx;
        do {
            speedx = (int)(Math.random() * 11) - 5; // 生成-5到5的随机数
        } while (speedx == 0); // 如果为0则重新生成

        bossEnemy = new BossEnemy(
                (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.MOB_ENEMY_IMAGE.getWidth())),
                (int) (Math.random() * Main.WINDOW_HEIGHT * 0.15),speedx, speedY, hp);

        bossEnemy.setStrategy(new RingShootStrategy());
        return bossEnemy;
    }

}
