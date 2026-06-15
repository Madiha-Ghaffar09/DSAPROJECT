class Action {

private String actionType;
private String description;

public Action(String actionType, String description) {
    this.actionType = actionType;
    this.description = description;
}

public String getActionType() {
    return actionType;
}

public String getDescription() {
    return description;
}

@Override
public String toString() {
    return actionType + " : " + description;
}
}