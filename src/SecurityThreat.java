import lombok.*;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SuperBuilder
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Accessors(fluent = true, chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class SecurityThreat {
  int id;
  String description;
  int severity;
  LocalDateTime detectedAt;
  String source;
  public double calculateRisk(){return 0;}
  public void displayDetails(){
    IO.println("Threat ID: " + id);
    IO.println("Description: " + description);
    IO.println("Severity: " + severity);
    IO.println("Detected Date: " + detectedAt);
    IO.println("Source: " + source);
  }
}
