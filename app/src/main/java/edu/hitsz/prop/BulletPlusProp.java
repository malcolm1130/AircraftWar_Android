package edu.hitsz.prop;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.strategy.RingShootStrategy;
import edu.hitsz.strategy.StraightShootStrategy;
public class BulletPlusProp extends AbstractProp{

    public BulletPlusProp(int locationX, int locationY, double speedX, double speedY){
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public synchronized void effect(AbstractAircraft aircraft){
        Runnable r = ()->{
            RingShootStrategy ringShootStrategy = new RingShootStrategy();
            aircraft.setStrategy(ringShootStrategy);
            try{
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if(aircraft.getStrategy() == ringShootStrategy){
                aircraft.setStrategy(new StraightShootStrategy());
            }
        };
        new Thread(r).start();
        System.out.println("FirePlusSupply active!");
        vanish();
    }
}

