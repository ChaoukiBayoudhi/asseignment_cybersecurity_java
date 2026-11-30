import lombok.*;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@SuperBuilder
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Accessors(fluent = true, chain = true)
@NoArgsConstructor
public class PhishingAttack extends SecurityThreat {
    String senderAddress;
    boolean containsLinks;
    boolean requestsCredentials;

    public PhishingAttack(int id, String description, int severity, LocalDateTime detectedAt, String source,
            String senderAddress, boolean containsLinks, boolean requestsCredentials) {
        super(id, description, severity, detectedAt, source);
        this.senderAddress = senderAddress;
        this.containsLinks = containsLinks;
        this.requestsCredentials = requestsCredentials;
    }
    @Override
    public void displayDetails() {
        super.displayDetails();
        IO.println("Sender Address: " + senderAddress);
        IO.println("Contains Links ? " + containsLinks);
        IO.println("Requests Credentials ? " + requestsCredentials);

    }
}
