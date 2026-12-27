package ChainOfResponsibility;

public class AdminHandler extends BaseHandler {
    @Override
    public String handle(User user) {
        if (user == User.ADMIN) {
            return "Hello Admin!";
        }
        return super.handle(user);
    }
}
