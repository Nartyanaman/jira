public class Bug {
    private int id;
    private String title;
    private String priority;
    private String status;
    private String assignedTo;
    private String description;

    public Bug(int id, String title, String priority, String status, String assignedTo) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.status = status;
        this.assignedTo = assignedTo;
        this.description = ""; 
    }


    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

     public String getDescription() {
        return description;
    }

   
    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }

      public void setDescription(String description) {
        this.description = description;
    }

  
    @Override
    public String toString() {
        return "Bug ID: " + id + " | Title: " + title + " | Priority: " + priority +
                " | Status: " + status + " | Assigned To: " + assignedTo+
                " | Description: " + description;
    }
}
