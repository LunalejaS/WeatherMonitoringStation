package Subjects;

import Observers.Observer;

public interface Subject {
    public void registrerObserver(Observer observer);
    public void removeObserver(Observer observer);
    public void notifyObservers();
}