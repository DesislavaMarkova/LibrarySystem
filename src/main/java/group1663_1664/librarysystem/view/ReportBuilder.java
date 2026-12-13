package group1663_1664.librarysystem.view;

import group1663_1664.librarysystem.model.Book;
import group1663_1664.librarysystem.model.BookAuditRecord;
import group1663_1664.librarysystem.model.BorrowRecord;
import group1663_1664.librarysystem.model.Reader;
import group1663_1664.librarysystem.model.ReaderForm;
import group1663_1664.librarysystem.service.LibraryService;
import java.util.List;

public class ReportBuilder {
    private LibraryService libraryService;

    public ReportBuilder(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    public String buildFormsReport() {
        StringBuilder sb = new StringBuilder("=== СПРАВКА: ПОДАДЕНИ ФОРМУЛЯРИ ===\n\n");
        for (ReaderForm f : libraryService.getData().getForms()) {
            sb.append("Дата: ").append(f.getSubmissionDate())
                    .append(" | Статус: ").append(f.getStatus())
                    .append(" | Кандидат: ").append(f.getApplicantName())
                    .append(" (").append(f.getDesiredUsername()).append(")")
                    .append(" | Съдържание: ").append(f.getPersonalInfo()).append("\n");
        }
        return sb.toString();
    }

    public String buildBooksReport() {
        StringBuilder sb = new StringBuilder("=== СПРАВКА: КНИГИ И СЪСТОЯНИЕ ===\n\n");
        for (Book b : libraryService.getData().getBooks()) {
            sb.append("[").append(b.getInventoryNumber()).append("] ")
                    .append(b.getTitle()).append(" - ").append(b.getAuthor())
                    .append(" (").append(b.getPublishYear()).append(" г., ").append(b.getGenre()).append(")")
                    .append(" | Статус: ").append(b.getStatus())
                    .append(" | Състояние: ").append(b.getCondition()).append("\n");
        }
        sb.append("\n--- История на бракувани и архивирани книги ---\n");
        for (BookAuditRecord a : libraryService.getData().getAuditRecords()) {
            sb.append(a.getActionDate()).append(" | ").append(a.getInventoryNumber())
                    .append(" (").append(a.getBookTitle()).append(") -> ").append(a.getActionStatus())
                    .append(" | Причина: ").append(a.getReason()).append("\n");
        }
        return sb.toString();
    }

    public String buildUsersReport() {
        StringBuilder sb = new StringBuilder("=== СПРАВКА: ПОТРЕБИТЕЛИ И ЗАЕТИ КНИГИ ===\n\n");
        for (Reader r : libraryService.getUserService().getReaders()) {
            sb.append("Читател: ").append(r.getFullName()).append(" (").append(r.getUsername()).append(")")
                    .append(" | Одобрен на: ").append(r.getApprovalDate())
                    .append(" | Инфо: ").append(r.getPersonalInfo())
                    .append(" | Активен: ").append(r.isActive() ? "Да" : "Не").append("\n");
            List<BorrowRecord> borrows = libraryService.getBookService().getActiveBorrowsForReader(r.getUsername());
            if (borrows.isEmpty()) {
                sb.append("   -> Няма текущо заети книги.\n");
            } else {
                for (BorrowRecord br : borrows) {
                    sb.append("   -> Книга: ").append(br.getBookTitle()).append(" (до ").append(br.getDueDate()).append(")\n");
                }
            }
        }
        return sb.toString();
    }

    public String buildRatingReport() {
        StringBuilder sb = new StringBuilder("=== СПРАВКА: РЕЙТИНГ НА ПОТРЕБИТЕЛИТЕ ===\n\n");
        for (Reader r : libraryService.getUserService().getReaders()) {
            String label = r.getLateReturnsCount() > 0 ? "НЕЛОЯЛЕН" : "ЛОЯЛЕН";
            sb.append(r.getFullName()).append(" (").append(r.getUsername()).append(")")
                    .append(" -> Рейтинг: ").append(label)
                    .append(" (Закъснения: ").append(r.getLateReturnsCount()).append(")\n");
        }
        return sb.toString();
    }
}