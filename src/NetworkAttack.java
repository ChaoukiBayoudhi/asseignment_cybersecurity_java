import enumerations.TrafficLevel;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)

public class NetworkAttack extends SecurityThreat{
   String sourceIP;
   String targetIP;
   TrafficLevel trafficLevel;
}
