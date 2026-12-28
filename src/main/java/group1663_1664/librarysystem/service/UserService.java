package group1663_1664.librarysystem.service;

import group1663_1664.librarysystem.enums.FormStatus;
import group1663_1664.librarysystem.model.*;
import java.util.UUID;

public class UserService {
    private final LibraryService lib;

    public UserService(LibraryService lib) {
        this.lib = lib;
    }

    public User login(String u, String p) {
        return lib.getUsers().stream()
                .filter(x -> x.isActive() && x.getUsername().equals(u) && x.getPassword().equals(p))
                .findFirst().orElse(null);
    }

    public boolean usernameExists(String u) {
        return lib.getUsers().stream().anyMatch(x -> x.getUsername().equalsIgnoreCase(u));
    }

    public boolean createOperator(String u, String p, String name, String info, String dept) {
        if (u.isEmpty() || p.isEmpty() || usernameExists(u)) return false;
        lib.getUsers().add(new Operator(u, p, name, info, dept));
        lib.save();
        return true;
    }

    public boolean submitForm(String name, String u, String p, String info) {
        if (u.isEmpty() || p.isEmpty() || usernameExists(u)
                || lib.getForms().stream().anyMatch(f
                -> f.getStatus() == FormStatus.PENDING && f.getDesiredUsername().equalsIgnoreCase(u)))
            return false;
        lib.getForms().add(new ReaderForm(UUID.randomUUID().toString().substring(0, 6), name, u, p, info));
        lib.save();
        return true;
    }

    public void approveForm(ReaderForm f) {
        if (f.getStatus() != FormStatus.PENDING || usernameExists(f.getDesiredUsername())) return;
        f.setStatus(FormStatus.APPROVED);
        lib.getUsers().add(new Reader(f.getDesiredUsername(), f.getDesiredPassword(),
                f.getApplicantName(), f.getPersonalInfo()));
        lib.save();
    }

    public void rejectForm(ReaderForm f) {
        if (f.getStatus() == FormStatus.PENDING) {
            f.setStatus(FormStatus.REJECTED);
            lib.save();
        }
    }

    public void unsubscribeReader(Reader r) {
        r.setActive(false);
        lib.save();
    }
}