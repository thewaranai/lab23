import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Group group1 = new Group("Группа 1");
        Group group2 = new Group("Группа 2");
        Group group3 = new Group("Группа 3");
        Group group4 = new Group("Группа 4");


        User user1 = new User("Пользователь 1");
        User user2 = new User("Пользователь 2");


        user1.subscribe(group1);
        user1.subscribe(group2);
        user1.subscribe(group3);

        user2.subscribe(group1);
        user2.subscribe(group2);
        user2.subscribe(group3);
        user2.subscribe(group4);


        group1.postNotification("Новое сообщение в группе 1");
        group2.postNotification("Обновление в группе 2");
        group3.postNotification("Важное объявление в группе 3");
        group4.postNotification("Событие в группе 4");
    }
}


interface Observer {
    void update(String groupName, String notification);
}


interface Subject {
    void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(String notification);
}


class Group implements Subject {
    private String name;
    private List<Observer> observers = new ArrayList<>();

    public Group(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
        System.out.println(((User) observer).getName() + " подписался на " + name);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
        System.out.println(((User) observer).getName() + " отписался от " + name);
    }

    @Override
    public void notifyObservers(String notification) {
        for (Observer observer : observers) {
            observer.update(name, notification);
        }
    }

    public void postNotification(String notification) {
        System.out.println("\nГруппа '" + name + "' публикует: " + notification);
        notifyObservers(notification);
    }
}


class User implements Observer {
    private String name;
    private List<Group> subscriptions = new ArrayList<>();

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void subscribe(Group group) {
        group.registerObserver(this);
        subscriptions.add(group);
    }

    public void unsubscribe(Group group) {
        group.removeObserver(this);
        subscriptions.remove(group);
    }

    @Override
    public void update(String groupName, String notification) {
        System.out.println(name + " получил уведомление от '" + groupName + "': " + notification);
    }
}
