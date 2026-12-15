package dk.ultrabarx.screensync;

public class WakeTimingTest {
 static void equal(long expected,long actual){if(expected!=actual)throw new AssertionError(expected+" != "+actual);}
 public static void main(String[] args){
  WakeTiming t=new WakeTiming();
  equal(-1,t.target(0));

  // onCreate and onStartCommand with Core already awake. Leave both screens alone.
  t.update(1,true,100,1000);
  equal(-1,t.target(100));
  t.update(1,true,105,1000);
  equal(995,t.remaining(105));
  equal(-1,t.target(1099));equal(1,t.target(1100));
  t.update(1,true,1200,1000);equal(1,t.target(1200));

  // A real sleep cancels a pending wake. A later wake gets its own deadline.
  t.update(0,true,1300,1000);equal(0,t.target(1300));
  t.update(1,true,1400,1000);equal(-1,t.target(1400));
  t.update(0,true,1500,1000);equal(0,t.remaining(1500));equal(0,t.target(2400));
  t.update(1,true,2500,1000);equal(-1,t.target(3499));equal(1,t.target(3500));

  // Always on and zero delay remain immediate, unknown display state sends nothing.
  t.update(-1,true,3600,1000);equal(-1,t.target(3600));
  t.update(1,true,3700,3000);equal(-1,t.target(3700));
  t.update(1,false,3800,1000);equal(1,t.target(3800));equal(0,t.remaining(3800));
  t.update(0,true,3900,1000);equal(0,t.target(3900));
  t.update(1,true,4000,0);equal(1,t.target(4000));
  System.out.println("Wake timing checks passed");
 }
}
