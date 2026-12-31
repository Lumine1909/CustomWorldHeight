package io.github.lumine1909.customworldheight.api;

public class BadHeightException extends Exception {

    private final Identifier id;
    private final Height height;

    public BadHeightException(Identifier id, Height height, Exception cause) {
        super(cause);
        this.id = id;
        this.height = height;
    }

    public Identifier getId() {
        return id;
    }

    public Height getHeight() {
        return height;
    }

    @Override
    public String getMessage() {
        return "Bad height " + height + " for identifier " + id + " caused " + getCause();
    }
}
