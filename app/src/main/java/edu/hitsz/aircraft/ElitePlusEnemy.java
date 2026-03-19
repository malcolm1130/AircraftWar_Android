package edu.hitsz.aircraft;

import edu.hitsz.application.Game.Game;
import edu.hitsz.basic.Observer;

/**
 * 超级精英敌机
 * 散射子弹
 * 坠毁最多生成1个道具
 */
public class ElitePlusEnemy extends AbstractEnemyAircraft implements Observer {
    public ElitePlusEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        propNum = 1;//  最大可生成道具数量
    }
    public void update(){
        this.decreaseHp(20);
        if(this.notValid()){
            Game.addScore(10);
        }
    }
}
