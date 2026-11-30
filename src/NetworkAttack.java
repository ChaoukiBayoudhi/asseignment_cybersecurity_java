import enumerations.TrafficLevel;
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
public class NetworkAttack extends SecurityThreat {
    String sourceIP;
    String targetIP;
    TrafficLevel trafficLevel;

    public NetworkAttack(int id, String description, int severity, LocalDateTime detectedAt, String source,
            String sourceIP, String targetIP, TrafficLevel trafficLevel) {
        super(id, description, severity, detectedAt, source);
        this.sourceIP = sourceIP;
        this.targetIP = targetIP;
        this.trafficLevel = trafficLevel;
    }
    @Override
    public void displayDetails() {
        super.displayDetails();
        IO.println("Source IP: " + sourceIP);
        IO.println("Target IP: " + targetIP);
        IO.println("Traffic Level: " + trafficLevel);
    }
}
