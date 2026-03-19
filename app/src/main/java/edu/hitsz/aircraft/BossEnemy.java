package edu.hitsz.aircraft;

/**
 * boss敌机
 * 散射子弹
 * 坠毁最多生成3个道具
 */
public class BossEnemy extends AbstractEnemyAircraft {
    public BossEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        propNum = 3;//  最大可生成道具数量
    }
}