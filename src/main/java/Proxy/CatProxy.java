package Proxy;

public class CatProxy {
    private final String password;
    private final CatGetter catGetter;

    public CatProxy(String password, CatGetter catGetter) {
        this.password = password;
        this.catGetter = catGetter;
    }

    public String getCat(String password) {
        if (password.equals(this.password)) {
            return catGetter.getCat();
        } else {
            return "Wrong password!";
        }
    }
}
