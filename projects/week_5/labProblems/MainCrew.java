import java.util.*;

final class SecurityClearance {
    private final String clearanceId;
    private final String level;
    private final String[] authorizedSections;
    private final long expirationDate;

    public SecurityClearance(String clearanceId, String level, String[] authorizedSections, long expirationDate) {
        if (clearanceId == null || level == null || authorizedSections == null || expirationDate <= 0) {
            throw new IllegalArgumentException("Invalid clearance");
        }
        this.clearanceId = clearanceId;
        this.level = level;
        this.authorizedSections = Arrays.copyOf(authorizedSections, authorizedSections.length);
        this.expirationDate = expirationDate;
    }

    public String getClearanceId() { return clearanceId; }
    public String getLevel() { return level; }
    public String[] getAuthorizedSections() { return Arrays.copyOf(authorizedSections, authorizedSections.length); }
    public long getExpirationDate() { return expirationDate; }

    public final boolean canAccess(String section) { return Arrays.asList(authorizedSections).contains(section); }
    public final boolean isExpired() { return System.currentTimeMillis() > expirationDate; }
    public final int getAccessHash() { return Objects.hash(clearanceId, level); }
}

final class CrewRank {
    private final String rankName;
    private final int level;
    private final String[] permissions;

    private CrewRank(String rankName, int level, String[] permissions) {
        this.rankName = rankName;
        this.level = level;
        this.permissions = Arrays.copyOf(permissions, permissions.length);
    }

    public static CrewRank createCadet() { return new CrewRank("Cadet", 1, new String[]{"Basic"}); }
    public static CrewRank createOfficer() { return new CrewRank("Officer", 2, new String[]{"Basic","Control"}); }
    public static CrewRank createCommander() { return new CrewRank("Commander", 3, new String[]{"Control","Security"}); }

    public String getRankName() { return rankName; }
    public int getLevel() { return level; }
    public String[] getPermissions() { return Arrays.copyOf(permissions, permissions.length); }
}

class SpaceCrew {
    private final String crewId;
    private final String homeplanet;
    private final SecurityClearance clearance;
    private final CrewRank initialRank;
    private CrewRank currentRank;
    private int missionCount;
    private double spaceHours;
    public static final String STATION_NAME = "Stellar Odyssey";
    public static final int MAX_CREW_CAPACITY = 50;

    public SpaceCrew(String crewId, String homeplanet, SecurityClearance clearance, CrewRank rank) {
        this.crewId = crewId;
        this.homeplanet = homeplanet;
        this.clearance = clearance;
        this.initialRank = rank;
        this.currentRank = rank;
    }

    public void addMission(int missions, double hours) {
        missionCount += missions;
        spaceHours += hours;
    }

    public final String getCrewIdentification() { return crewId + "-" + homeplanet; }
    public final boolean canBePromoted() { return missionCount > 5 && currentRank.getLevel() < 3; }
    public final int calculateSecurityRating() { return currentRank.getLevel() * 100 + missionCount * 10; }

    @Override
    public String toString() {
        return "Crew " + crewId + " from " + homeplanet + " Rank: " + currentRank.getRankName() + " Missions: " + missionCount;
    }
}

public class MainCrew {
    public static void main(String[] args) {
        SecurityClearance clearance = new SecurityClearance("C001", "High", new String[]{"Control","Dock"}, System.currentTimeMillis()+1000000);
        CrewRank rank = CrewRank.createOfficer();
        SpaceCrew crew = new SpaceCrew("CR123", "Mars", clearance, rank);
        System.out.println(crew);
        crew.addMission(6, 120.5);
        System.out.println("Crew ID: " + crew.getCrewIdentification());
        System.out.println("Can be promoted: " + crew.canBePromoted());
        System.out.println("Security Rating: " + crew.calculateSecurityRating());
    }
}
