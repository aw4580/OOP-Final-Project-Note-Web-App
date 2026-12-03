public class ExpirableNote extends Note implements Expirable {
    private String expireTime;

    @Override
    public String getExpireTime() {
        return expireTime;
    }

    @Override
    public void setExpireTime(String expireTime) {
        this.expireTime = expireTime;
    }

    @Override
    public void show() {
    }
}
