package edu.hitsz.prop;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.strategy.ScatterShootStrategy;
import edu.hitsz.strategy.StraightShootStrategy;
public class BulletProp extends AbstractProp{

    public BulletProp(int locationX, int locationY, double speedX, double speedY){
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public synchronized void effect(AbstractAircraft aircraft){
        Runnable r = ()->{
            ScatterShootStrategy scatterShootStrategy = new ScatterShootStrategy();
            aircraft.setStrategy(scatterShootStrategy);
            try{
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if(aircraft.getStrategy() == scatterShootStrategy){
                aircraft.setStrategy(new StraightShootStrategy());
            }
        };
        new Thread(r).start();
        System.out.println("FireSupply active!");
        vanish();
    }
}

