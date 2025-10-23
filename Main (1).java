import java.util.*;

interface ICommand {
    void Execute();
    void Undo();
}

class Light {
    public void On() { System.out.println("Свет включен."); }
    public void Off() { System.out.println("Свет выключен."); }
}

class Television {
    public void On() { System.out.println("Телевизор включен."); }
    public void Off() { System.out.println("Телевизор выключен."); }
}

class AirConditioner {
    public void On() { System.out.println("Кондиционер включен."); }
    public void Off() { System.out.println("Кондиционер выключен."); }
}

class LightOnCommand implements ICommand {
    private Light light;
    public LightOnCommand(Light light) { this.light = light; }
    public void Execute() { light.On(); }
    public void Undo() { light.Off(); }
}

class LightOffCommand implements ICommand {
    private Light light;
    public LightOffCommand(Light light) { this.light = light; }
    public void Execute() { light.Off(); }
    public void Undo() { light.On(); }
}

class TelevisionOnCommand implements ICommand {
    private Television tv;
    public TelevisionOnCommand(Television tv) { this.tv = tv; }
    public void Execute() { tv.On(); }
    public void Undo() { tv.Off(); }
}

class TelevisionOffCommand implements ICommand {
    private Television tv;
    public TelevisionOffCommand(Television tv) { this.tv = tv; }
    public void Execute() { tv.Off(); }
    public void Undo() { tv.On(); }
}

class AirConditionerOnCommand implements ICommand {
    private AirConditioner ac;
    public AirConditionerOnCommand(AirConditioner ac) { this.ac = ac; }
    public void Execute() { ac.On(); }
    public void Undo() { ac.Off(); }
}

class AirConditionerOffCommand implements ICommand {
    private AirConditioner ac;
    public AirConditionerOffCommand(AirConditioner ac) { this.ac = ac; }
    public void Execute() { ac.Off(); }
    public void Undo() { ac.On(); }
}

class RemoteControl {
    private ICommand onCommand;
    private ICommand offCommand;
    public void SetCommands(ICommand onCommand, ICommand offCommand) {
        this.onCommand = onCommand;
        this.offCommand = offCommand;
    }
    public void PressOnButton() {
        if (onCommand != null) onCommand.Execute();
        else System.out.println("Команда не назначена");
    }
    public void PressOffButton() {
        if (offCommand != null) offCommand.Execute();
        else System.out.println("Команда не назначена");
    }
    public void PressUndoButton() {
        if (onCommand != null) onCommand.Undo();
        else System.out.println("Нет действия для отмены");
    }
}

abstract class Beverage {
    public void PrepareRecipe() {
        BoilWater();
        Brew();
        PourInCup();
        AddCondiments();
    }
    private void BoilWater() { System.out.println("Кипячение воды..."); }
    private void PourInCup() { System.out.println("Наливание в чашку..."); }
    protected abstract void Brew();
    protected abstract void AddCondiments();
}

class Tea extends Beverage {
    protected void Brew() { System.out.println("Заваривание чая..."); }
    protected void AddCondiments() { System.out.println("Добавление лимона..."); }
}

class Coffee extends Beverage {
    protected void Brew() { System.out.println("Заваривание кофе..."); }
    protected void AddCondiments() { System.out.println("Добавление сахара и молока..."); }
}

class HotChocolate extends Beverage {
    protected void Brew() { System.out.println("Нагревание шоколада..."); }
    protected void AddCondiments() { System.out.println("Добавление взбитых сливок..."); }
}

interface IMediator {
    void SendMessage(String message, Colleague sender);
}

abstract class Colleague {
    protected IMediator mediator;
    public Colleague(IMediator mediator) { this.mediator = mediator; }
    public abstract void ReceiveMessage(String message);
}

class ChatMediator implements IMediator {
    private List<Colleague> colleagues = new ArrayList<>();
    public void RegisterColleague(Colleague colleague) { colleagues.add(colleague); }
    public void SendMessage(String message, Colleague sender) {
        for (Colleague c : colleagues)
            if (c != sender) c.ReceiveMessage(message);
    }
}

class User extends Colleague {
    private String name;
    public User(IMediator mediator, String name) {
        super(mediator);
        this.name = name;
    }
    public void Send(String message) {
        System.out.println(name + " отправляет: " + message);
        mediator.SendMessage(message, this);
    }
    public void ReceiveMessage(String message) {
        System.out.println(name + " получил сообщение: " + message);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("===== Паттерн Command =====");
        Light light = new Light();
        Television tv = new Television();
        AirConditioner ac = new AirConditioner();
        RemoteControl remote = new RemoteControl();
        remote.SetCommands(new LightOnCommand(light), new LightOffCommand(light));
        remote.PressOnButton();
        remote.PressOffButton();
        remote.PressUndoButton();
        remote.SetCommands(new TelevisionOnCommand(tv), new TelevisionOffCommand(tv));
        remote.PressOnButton();
        remote.PressOffButton();
        remote.SetCommands(new AirConditionerOnCommand(ac), new AirConditionerOffCommand(ac));
        remote.PressOnButton();
        remote.PressOffButton();

        System.out.println("\n===== Паттерн Template Method =====");
        Beverage tea = new Tea();
        tea.PrepareRecipe();
        System.out.println();
        Beverage coffee = new Coffee();
        coffee.PrepareRecipe();
        System.out.println();
        Beverage hotChoco = new HotChocolate();
        hotChoco.PrepareRecipe();

        System.out.println("\n===== Паттерн Mediator =====");
        ChatMediator chat = new ChatMediator();
        User alice = new User(chat, "Алиса");
        User bob = new User(chat, "Боб");
        User charlie = new User(chat, "Чарли");
        chat.RegisterColleague(alice);
        chat.RegisterColleague(bob);
        chat.RegisterColleague(charlie);
        alice.Send("Привет всем!");
        bob.Send("Привет, Алиса!");
        charlie.Send("Всем привет!");
    }
}

