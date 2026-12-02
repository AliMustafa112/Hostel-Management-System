package service;
import model.Student;
public interface StudentStore { void add(Student student); Student find(String id); Student[] all(); }
