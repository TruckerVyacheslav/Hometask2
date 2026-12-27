package ChainOfResponsibility;

public class GuestHandler extends BaseHandler {
    public String handle(User user) {
        if (user == User.GUEST) {
            return "Hello Guest!";
        }
        return super.handle(user);
    }
}
