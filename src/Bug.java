public abstract class Bug {
    private final int id;
    private String title;
    private String description;
    private Priority priority;
    private Status status;

    public Bug(int id, String title, String description, Priority priority, Status status){
        if(id <= 0){
            throw new IllegalArgumentException("Invalid Bug ID");
        }
        this.id = id;
        setTitle(title);
        setDescription(description);
        setPriority(priority);
        setStatus(status);
    }

    public int getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public String getDescription(){
        return description;
    }

    public Priority getPriority(){
        return priority;
    }

    public Status getStatus(){
        return status;
    }

    public void setTitle(String title){
        if(title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title.trim();
    }
    public void setDescription(String description){
        if(description == null || description.trim().isEmpty()){
            throw new IllegalArgumentException("Description cannot be empty");
        }
        this.description = description.trim();
    }
    public void setPriority(Priority priority){
        if(priority == null){
            throw new IllegalArgumentException("Invalid Priority");
        }
        this.priority = priority;
    }
    public void setStatus(Status status){
        if(status == null){
            throw new IllegalArgumentException("Invalid Status");
        }
        this.status = status;
    }
    public abstract String getBugType();

    public String getBugDetails(){
        return "ID: " + id + 
                  " | Type: " + getBugType() +
                  " | Title: " + title +
                  " | Description: " + description + 
                  " | Priority: " + priority +
                  " | Status: " + status;
    }
}
