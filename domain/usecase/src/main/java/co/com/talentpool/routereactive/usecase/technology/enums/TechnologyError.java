package co.com.talentpool.routereactive.usecase.technology.enums;

public enum TechnologyError {
    NAME_REQUIRED("Name is required"),
    NAME_TOO_LONG("Name must not exceed 50 characters"),
    DESCRIPTION_REQUIRED("Description is required"),
    DESCRIPTION_TOO_LONG("Description must not exceed 90 characters"),
    NAME_ALREADY_EXISTS("Technology name already exists"),
    INVALID_ID("Invalid technology ID"),
    NOT_FOUND("Technology not found");

    private final String message;

    TechnologyError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
