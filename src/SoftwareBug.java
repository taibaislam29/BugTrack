public class SoftwareBug extends Bug{
    public SoftwareBug(int id, String title, String description, Priority priority, Status status){

        super(id, title, description, priority, status);

    }
    @Override
    public String getBugType(){
        return "SOFTWARE";
    }
    
}