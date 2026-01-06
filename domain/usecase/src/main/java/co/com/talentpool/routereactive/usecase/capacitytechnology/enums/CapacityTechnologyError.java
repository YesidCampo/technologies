package co.com.talentpool.routereactive.usecase.capacitytechnology.enums;

public enum CapacityTechnologyError {

    CAPACITY_ID_REQUIRED("Capacity ID is required"),
    TECHNOLOGY_ID_REQUIRED("Technology ID is required"),
    CAPACITY_AND_TECHNOLOGY_EXISTS("CapacityTechnology association already exists"),
    INVALID_ID("Invalid Capacity ID"),
    NOT_FOUND("Capacity not found");

    private final String message;

    CapacityTechnologyError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
