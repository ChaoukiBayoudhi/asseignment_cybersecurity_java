import enumerations.MalwareType;
import enumerations.TrafficLevel;

import java.time.LocalDateTime;

void main() {
    PhishingAttack psAttack = new PhishingAttack(
            12, "Phishing attack", 5, LocalDateTime.now(), "source 2",
            "sender 1", true, true);

    IO.println("Phishing Info :");
    psAttack.displayDetails();

    MalwareAttack malwareAttack = new MalwareAttack(
            11, "A malware attack", 1, LocalDateTime.now(), "source 1",
            "malware1.xyz", MalwareType.TROJAN, false);

    IO.println("Malware Info :");


    //polymorphisme
    SecurityThreat threat;
    IO.println("1-Malware attack");
    IO.println("2-Phishing attack");
    IO.println("3-Network attack");
    IO.println("0-Exit");
    Scanner sc = new Scanner(System.in);
    int choice;
    do {
        IO.println("Enter choice: ");
        choice = sc.nextInt();
    } while (choice < 0||choice>3);
    switch (choice) {
        case 1:
            threat = MalwareAttack.builder()
                    .id(5)
                    .source("source 1")
                    .description("A malware Attack")
                    .severity(3)
                    .detectedAt(LocalDateTime.now())
                    .fileName("fich1.plm")
                    .malwareType(MalwareType.SPYWARE)
                    .isQuarantine(false)
                    .build();
            break;
            case 2:
                threat = PhishingAttack.builder()
                        .id(5)
                        .source("source 1")
                        .description("A malware Attack")
                        .severity(3)
                        .detectedAt(LocalDateTime.now())
                        .senderAddress("sender 1")
                        .containsLinks(false)
                        .requestsCredentials(true)
                        .build();
                break;
                case 3:
                    threat = NetworkAttack.builder()
                            .id(5)
                            .source("source 1")
                            .description("A malware Attack")
                            .severity(3)
                            .detectedAt(LocalDateTime.now())
                            .sourceIP("196.22.12.5")
                            .targetIP("196.234.7.33")
                            .trafficLevel(TrafficLevel.medium)
                            .build();
    }
    threat.displayDetails();


}
