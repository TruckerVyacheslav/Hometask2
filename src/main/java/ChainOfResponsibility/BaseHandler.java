package ChainOfResponsibility;

abstract public class BaseHandler {
    protected BaseHandler next;

    public void setNext(BaseHandler handler) {
        this.next = handler;
    }

    public String handle(User user) {
        if (next != null) {
            return next.handle(user);
        }
        return "";
    }
}
