package src.Events;
import src.Enums.*;

public class fixedAreaEvents {
    public String description;
    public String prompter;
    public eventTypes eventType;
    public fixedAreaEvents(String prompter, String desc){
        this.description = desc;
        this.prompter = prompter;
    }
}
