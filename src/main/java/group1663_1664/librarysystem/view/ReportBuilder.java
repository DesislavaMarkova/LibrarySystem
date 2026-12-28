package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.model.*;
import group1663_1664.librarysystem.service.LibraryService;
import java.util.List;
import java.util.stream.Collectors;

public class ReportBuilder {
    private final LibraryService lib;

    public ReportBuilder(LibraryService lib) {
        this.lib = lib;
    }

    public String build(char code) {
        return switch (code) {
            case '1' -> "=== ПОДАДЕНИ ФОРМУЛЯРИ ===\n\n" + lib.getForms().stream()
                    .map(f -> f.getSubmissionDate() + " | " + f.getStatus() + " | " + f.getApplicantName()
                            + " (" + f.getDesiredUsername() + ") | " + f.getPersonalInfo())
                    .collect(Collectors.joining("\n"));
            case '2' -> "=== КНИГИ И СЪСТОЯНИЕ ===\n\n" + lib.getBooks().stream()
                    .map(b -> "[" + b.getInventoryNumber() + "] " + b.getTitle() + " - " + b.getAuthor()
                            + " (" + b.getPublishYear() + " г., " + b.getGenre() + ") | " + b.getStatus()
                            + " | " + b.getCondition() + (b.getAuditNote().isEmpty() ? "" : "\n   -> " + b.getAuditNote()))
                    .collect(Collectors.joining("\n"));
            case '3' -> "=== ПОТРЕБИТЕЛИ И ЗАЕТИ КНИГИ ===\n\n" + lib.getReaders().stream()
                    .map(this::formatReader)
                    .collect(Collectors.joining("\n"));
            default -> "=== РЕЙТИНГ НА ПОТРЕБИТЕЛИТЕ ===\n\n" + lib.getReaders().stream()
                    .map(r -> r.getFullName() + " (" + r.getUsername() + ") -> "
                            + r.getLoyaltyLabel() + " (Закъснения: " + r.getLateReturnsCount() + ")")
                    .collect(Collectors.joining("\n"));
        };
    }

    private String formatReader(Reader r) {
        List<BorrowRecord> active = lib.getBookService().getActiveBorrows(r.getUsername());
        String books = active.isEmpty() ? "   -> Няма текущо заети книги."
                : active.stream().map(b -> "   -> " + b.getBookTitle() + " (до " + b.getDueDate() + ")")
                .collect(Collectors.joining("\n"));
        return r.getFullName() + " (" + r.getUsername() + ") | Одобрен: " + r.getApprovalDate()
                + " | " + r.getPersonalInfo() + " | Активен: " + (r.isActive() ? "Да" : "Не") + "\n" + books;
    }
}