package src.Events;
import src.Enums.*;

public class areaEvent {  
    public eventTypes eventType;
    public areas area;
    String description;
    public enemies enemy;
    public int enemyCount;
    


    public void play(){
        switch(eventType){
            case ENEMY:
                break;
            case INFO:
                break;
            case CHARACTER:
                break;
            case INVENTORY:
                break;
            case SHOP:
                break;
            default:
                break;
        }
    }
}
