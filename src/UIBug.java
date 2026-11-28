public class UIBug extends Bug {

    public UIBug(int id, String title, String description,
            Priority priority, Status status) {

        super(id, title, description, priority, status);
    }

    @Override
    public String getBugType() {
        return "UI";
    }
}