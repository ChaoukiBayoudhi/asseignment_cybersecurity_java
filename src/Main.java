import enumerations.MalwareType;

void main(){
    MalwareAttack malwareAttack = new MalwareAttack();
    malwareAttack.setId(11);
    malwareAttack.setDescription("A malware attack");
    malwareAttack.setSeverity(1);
    malwareAttack.setSource("source 1");
    malwareAttack.setDetectedAt(LocalDate.now());
    malwareAttack.setFileName("malware1.xyz");
    malwareAttack.setMalwareType(MalwareType.TROJAN);
    malwareAttack.setQuarantine(false);
    malwareAttack.displayDetails();
}