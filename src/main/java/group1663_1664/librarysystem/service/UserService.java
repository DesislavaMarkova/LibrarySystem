package group1663_1664.librarysystem.service;

import group1663_1664.librarysystem.enums.FormStatus;
import group1663_1664.librarysystem.enums.NotificationType;
import group1663_1664.librarysystem.model.Notification;
import group1663_1664.librarysystem.model.Operator;
import group1663_1664.librarysystem.model.Reader;
import group1663_1664.librarysystem.model.ReaderForm;
import group1663_1664.librarysystem.model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class UserService {
    private LibraryData data;

    public UserService(LibraryData data) {
        this.data = data;
    }

    public User login(String username, String password) {
        for (User user : data.getUsers()) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password) && user.isActive()) {
                return user;
            }
        }
        return null;
    }

    public boolean usernameExists(String username) {
        for (User user : data.getUsers()) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }

    public boolean createOperator(String username, String password, String fullName, String personalInfo, String department) {
        if (usernameExists(username)) {
            return false;
        }
        data.getUsers().add(new Operator(username, password, fullName, personalInfo, department));
        return true;
    }

    public boolean submitReaderForm(String applicantName, String desiredUsername, String desiredPassword, String personalInfo) {
        if (usernameExists(desiredUsername)) {
            return false;
        }
        String id = UUID.randomUUID().toString().substring(0, 6);
        ReaderForm form = new ReaderForm(id, applicantName, desiredUsername, desiredPassword, personalInfo);
        data.getForms().add(form);
        data.getNotifications().add(new Notification(
                UUID.randomUUID().toString(),
                NotificationType.NEW_READER_REQUEST,
                "Нова заявка за читател от: " + applicantName + " (" + desiredUsername + ")"
        ));
        return true;
    }

    public void approveForm(ReaderForm form) {
        if (form.getStatus() == FormStatus.PENDING) {
            form.setStatus(FormStatus.APPROVED);
            Reader reader = new Reader(form.getDesiredUsername(), form.getDesiredPassword(), form.getApplicantName(), form.getPersonalInfo());
            data.getUsers().add(reader);
        }
    }

    public void rejectForm(ReaderForm form) {
        if (form.getStatus() == FormStatus.PENDING) {
            form.setStatus(FormStatus.REJECTED);
        }
    }

    public void unsubscribeReader(Reader reader) {
        reader.setActive(false);
    }

    public List<Reader> getReaders() {
        List<Reader> readers = new ArrayList<>();
        for (User user : data.getUsers()) {
            if (user instanceof Reader) {
                readers.add((Reader) user);
            }
        }
        return readers;
    }
}