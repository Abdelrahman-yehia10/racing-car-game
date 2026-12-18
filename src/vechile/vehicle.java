package vechile;



public abstract class vehicle {

   
    private static final double SPEED_FACTOR = 1.5;    
    private static final double ACCEL_FACTOR = 16.0;     
    private static final double BRAKE_FACTOR = 3.0;     

    private String name;
    private double maxSpeed;
    private double acceleration;
    private double handling;

    private double speed;
    private double x;
    private double y;

    private double heading;
    private double boostAmount;
    private double boostTime;
    private double hitTime;         
    private double steeringLockTime;


    public vehicle(String name, double maxSpeed,
                   double acceleration, double handling) {

        this.name = name;
        this.maxSpeed = maxSpeed;
        this.acceleration = acceleration;
        this.handling = handling;

        speed = 0;
        x = 0;
        y = 0;
        heading = 0;

        boostAmount = 0;
        boostTime = 0;
        hitTime = 0;
        steeringLockTime = 0;
    }

    public String getName() {
        return name;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public double getAcceleration() {
        return acceleration;
    }

    public double getHandling() {
        return handling;
    }

    public double getSpeed() {
        return speed;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getHeading() {
        return heading;
    }


    public void accelerate(double deltaTime) {

        speed = speed + acceleration * ACCEL_FACTOR * deltaTime;

        double currentMaxSpeed = maxSpeed * SPEED_FACTOR;

        if (boostTime > 0) {
            currentMaxSpeed = maxSpeed * SPEED_FACTOR + boostAmount;
        }

        if (speed > currentMaxSpeed) {
            speed = currentMaxSpeed;
        }
    }


    public void brake(double deltaTime) {

        speed = speed - acceleration * ACCEL_FACTOR * BRAKE_FACTOR * deltaTime;

        if (speed < 0) {
            speed = 0;
        }
    }


    public void steer(int direction, double deltaTime) {

        if (steeringLockTime > 0) {
            return;
        }

        double turnSpeed = handling * 10 * SPEED_FACTOR;

        heading = heading +
                direction * Math.toRadians(turnSpeed) * deltaTime;
    }



    public void update(double deltaTime) {

        if (hitTime > 0) {
            hitTime = Math.max(0, hitTime - deltaTime);
        }

        if (boostTime > 0) {

            boostTime = boostTime - deltaTime;

            if (boostTime <= 0) {

                boostTime = 0;
                boostAmount = 0;

                if (speed > maxSpeed * SPEED_FACTOR) {
                    speed = maxSpeed * SPEED_FACTOR;
                }
            }
        }


        if (steeringLockTime > 0) {

            steeringLockTime = steeringLockTime - deltaTime;

            if (steeringLockTime < 0) {
                steeringLockTime = 0;
            }
        }


        x = x + Math.cos(heading) * speed * deltaTime;

        y = y + Math.sin(heading) * speed * deltaTime;
    }


    public void applyBoost(double amount, double duration) {

        boostAmount = amount * SPEED_FACTOR;
        boostTime = duration;

        speed = speed + boostAmount;

        if (speed > maxSpeed * SPEED_FACTOR + boostAmount) {
            speed = maxSpeed * SPEED_FACTOR + boostAmount;
        }
    }


    public void loseSteeringControl(double duration) {

        steeringLockTime = duration;
    }


    public boolean isSteeringLocked() {

        return steeringLockTime > 0;
    }

    public void markHit() {
        hitTime = 1.0;
    }

    public boolean isHit() {
        return hitTime > 0;
    }

    public boolean isBoosted() {

        return boostTime > 0;
    }

    protected void reduceSpeed(double amount) {

        speed = speed - amount * SPEED_FACTOR;

        if (speed < 0) {
            speed = 0;
        }
    }


    public void setPosition(double x, double y) {

        this.x = x;
        this.y = y;
    }


    public void setHeading(double heading) {

        this.heading = heading;
    }


    public void reset() {

        speed = 0;
        x = 0;
        y = 0;
        heading = 0;

        boostAmount = 0;
        boostTime = 0;
        hitTime = 0;
        steeringLockTime = 0;
    }

    public abstract void onCollision();

}