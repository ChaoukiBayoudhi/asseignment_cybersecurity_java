import enumerations.TrafficLevel;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)

public class PhishingAttack extends SecurityThreat{
    String senderAddress;
    boolean containsLinks;
    String requestsCredentials;
}
