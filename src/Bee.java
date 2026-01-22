public abstract class Bee {
    int health;
    String state;
    String name;

    public Bee(String name) {
        this.name = name;
        this.health = 100;
        this.state = "alive";
    }

    public void state() {
    }

    public void damage() {
        if (state.equals("dead")) {
            health += 0;
        } else {
            health -= (int) (Math.random() * health);
            state();
        }
    }

    public String print() {
        return name + "\t| Health: " + health + "\t| State: " + state;
    }
}
