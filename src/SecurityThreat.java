import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SecurityThreat {
  int id;
  String description;
  int severity;
  LocalDate detectedAt;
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
