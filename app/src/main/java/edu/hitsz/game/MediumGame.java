package edu.hitsz.game;

import android.content.Context;
import android.os.Handler;

import java.io.IOException;

import edu.hitsz.activity.MainActivity;
import edu.hitsz.application.ImageManager;
import edu.hitsz.factory.BossEnemyFactory;
import edu.hitsz.factory.EliteEnemyFactory;
import edu.hitsz.factory.ElitePlusEnemyFactory;
import edu.hitsz.factory.MobEnemyFactory;


public class MediumGame extends Game {

    public MediumGame(Context context, Handler handler) throws IOException, ClassNotFoundException {
        super(context,handler);
        this.backGround = ImageManager.BACKGROUND2_IMAGE;
        cycleDuration = 480;
        enemyMaxNumber = 6;
        threshold = 500;
        BOSS_ENEMY_HP = 300;
    }

    @Override
    protected void generateBoss() {

        if(Game.score >= threshold){
            if(!isBossExist()){
                super.generateBoss();
                factory = new BossEnemyFactory();
                enemyAircrafts.add(factory.createAircraft(5,0, BOSS_ENEMY_HP));
                System.out.println("产生boss敌机!普通模式BOSS机血量不随出现次数提升！");
            }
            threshold = threshold + 500;
        }
    }

    @Override
    protected void addEnemy() {
        if (enemyAircrafts.size() < enemyMaxNumber) {
            if(Math.random() > 0.5){
                factory = new MobEnemyFactory();
                enemyAircrafts.add(factory.createAircraft(0,3,20));
            }
            else if (Math.random() < 0.7){
                factory = new EliteEnemyFactory();
                enemyAircrafts.add(factory.createAircraft(0,4,40));
            }
            else{
                factory = new ElitePlusEnemyFactory();
                enemyAircrafts.add(factory.createAircraft(0,4,40));
            }
        }
    }




}
