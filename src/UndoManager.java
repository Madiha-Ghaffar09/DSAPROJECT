class UndoManager {

    private CustomStack<Action> actionStack;

    public UndoManager() {
        actionStack = new CustomStack<>();
    }

    public void addAction(String actionType, String description) {

        Action action =
                new Action(actionType, description);

        actionStack.push(action);
    }

    public Action undoLastAction() {

        if (actionStack.isEmpty()) {
            return null;
        }

        return actionStack.pop();
    }

    public Action viewLastAction() {

        if (actionStack.isEmpty()) {
            return null;
        }

        return actionStack.peek();
    }

    public boolean hasActions() {
        return !actionStack.isEmpty();
    }
}
