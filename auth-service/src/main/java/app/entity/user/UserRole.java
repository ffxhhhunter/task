package app.entity.user;

public enum UserRole {
    ADMIN, MODERATOR, REGULAR;

    public String getAuthority() {
        return "ROLE_" + this.name();
    }
}
