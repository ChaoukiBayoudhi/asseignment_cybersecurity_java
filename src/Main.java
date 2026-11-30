import enumerations.MalwareType;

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
        malwareAttack.displayDetails();


}
