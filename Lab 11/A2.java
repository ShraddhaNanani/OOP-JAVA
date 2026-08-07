/*
    Create interface EventListener with performEvent() method. Create MouseListener 
interface which inherits EventListener along with mouseClicked(), mousePressed(), 
mouseReleased(), mouseMoved(), mouseDragged() methods. Also create KeyListener 
interface which inherits EventListener along with keyPressed(), keyReleased() methods. 
WAP to create EventDemo class which implements MouseListener and KeyListener and 
demonstrate all the methods of the interfaces.
*/

interface EventListener{
    abstract void performEvent();
}

interface MouseListener extends EventListener{
    abstract void mouseClicked();
    abstract void mousePressed();
    abstract void mouseReleased();
    abstract void mouseMoved();
    abstract void mouseDragged();
}

interface KeyListener extends EventListener{
    abstract void keyPressed();
    abstract void keyReleased();
}

class EventDemo implements MouseListener,KeyListener{
    
    public void performEvent(){
        System.out.println("performEvent method call");
    }
    public void mouseClicked(){
        System.out.println("mouseClicked method call");
    }
    public void mousePressed(){
        System.out.println("mousePressed method call");
    }
    public void mouseReleased(){
        System.out.println("mouseReleased method call");
    }
    public void mouseMoved(){
        System.out.println("mouseMoved method call");
    }
    public void mouseDragged(){
        System.out.println("mouseDragged method call");
    }
    public void keyPressed(){
        System.out.println("keyPressed method call");
    }
    public void keyReleased(){
        System.out.println("keyReleased method call");
    }
}


public class A2 {
    public static void main(String[] args){
        EventDemo eventDemo = new EventDemo();

        eventDemo.performEvent();
        eventDemo.mouseClicked();
        eventDemo.mouseDragged();
        eventDemo.mouseMoved();
        eventDemo.mousePressed();
        eventDemo.mouseReleased();
        eventDemo.keyPressed();
        eventDemo.keyReleased();
    }
}
