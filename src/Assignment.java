import java.time.LocalDate;
import java.util.ArrayList;

public class Assignment {

    protected LocalDate dueDate;
    protected String description;
    protected boolean pending;
    protected LocalDate submitDate;

    public Assignment(LocalDate dueDate, String description) {
        this.dueDate = dueDate;
        this.description = description;
        this.submitDate = null;
        this.pending = true;
    }

    public String getDescription() {
        return this.description;
    }

    //fiz metodos novos pq nao queria acessar os protegidos
    public LocalDate getDueDate() {
        return this.dueDate;
    }

    public LocalDate getSubmitDate() {
        return this.submitDate;
    }

    public boolean isPending() {
        return this.pending;
    }


    public void complete(LocalDate date) {
        this.submitDate = date;
        this.pending = false;
    }


    public int daysLeft() {
        return dueDate.compareTo(LocalDate.now());
    }

    private String status() {

        if (isPending()) {

            if (LocalDate.now().isAfter(getDueDate())) {
                return "Late";
            }

            return "due in " + daysLeft() + " days";
        }

        return "Done";
    }

    public String getStatus(){
        return this.status();
    }


    public String message() {
        return "Assignment " + this.description + " is " + status();

    }

    public String toString(){
        return
                "dueDate=" + getDueDate() + ',' +
                "description=" + getDescription() + ',' +
                "pending=" + isPending() + ',' +
                "submitDate=" + getSubmitDate();
    }

}
