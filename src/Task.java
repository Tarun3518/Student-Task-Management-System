public class Task {
    private int id;
    private String title;
    private String description;
    private String priority;
    private boolean completed;

    public Task(int id, String title,String description, String priority,boolean completed){
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.completed = completed;
    }
    public Task(String title, String description, String priority, boolean completed) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.completed = completed;
    }
    public int getId() {
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getDescription(){
        return description;
    }
    public String getPriority(){
        return priority;
    }
    public boolean isCompleted(){
        return completed;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }
    public void setId(){
        this.id = id;
    }
    public void setTitle(String title){
        this.title = title;
    }
    public  void setDescription(String description){
        this.description = description;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public void displayTask(){
        System.out.println("Task ID:"+id);
        System.out.println("Title:"+title);
        System.out.println("Description:"+description);
        System.out.println("Priority:"+priority);
        System.out.println((isCompleted())?"Completed":"Pending");
    }
}
