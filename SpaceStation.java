import java.util.*;

enum CrewRank {
    CADET(1), OFFICER(2), COMMANDER(3), CAPTAIN(4), ADMIRAL(5);
    private final int level;
    CrewRank(int level) { this.level = level; }
    public int getLevel() { return level; }
}

class SpaceCrew {
    final String crewId;
    final String homeplanet;
    final CrewRank initialRank;
    String name;
    CrewRank currentRank;
    int skillLevel;
    int missionCount;
    int spaceHours;

    static final String STATION_NAME = "Stellar Odyssey";
    static final int MAX_CREW_CAPACITY = 50;
    static int totalCrew = 0;

    public SpaceCrew(String name) {
        this(name, randomHomePlanet(), CrewRank.CADET, 1, 0, 0);
    }

    public SpaceCrew(String name, String homeplanet, CrewRank rank) {
        this(name, homeplanet, rank, 1, 0, 0);
    }

    public SpaceCrew(String name, String homeplanet, CrewRank rank, int skill, int missions) {
        this(name, homeplanet, rank, skill, missions, missions * 100);
    }

    public SpaceCrew(String name, String homeplanet, CrewRank rank, int skill, int missions, int hours) {
        this.crewId = UUID.randomUUID().toString();
        this.name = name;
        this.homeplanet = homeplanet;
        this.initialRank = rank;
        this.currentRank = rank;
        this.skillLevel = skill;
        this.missionCount = missions;
        this.spaceHours = hours;
        totalCrew++;
    }

    public final String getCrewIdentification() {
        return crewId + " | " + name + " from " + homeplanet;
    }

    public final boolean canBePromoted() {
        return currentRank.getLevel() < CrewRank.ADMIRAL.getLevel();
    }

    public final int calculateSpaceExperience() {
        return skillLevel * 10 + missionCount * 5 + spaceHours / 50;
    }

    private static String randomHomePlanet() {
        String[] planets = {"Earth", "Mars", "Venus", "Jupiter", "Titan"};
        return planets[new Random().nextInt(planets.length)];
    }

    public String getCrewStatus() {
        return name + " | Rank: " + currentRank + " | Skill: " + skillLevel + " | Missions: " + missionCount + " | Hours: " + spaceHours;
    }
}

class PilotCrew extends SpaceCrew {
    final String flightCertification;
    public PilotCrew(String name, String planet, CrewRank rank, String cert) {
        super(name, planet, rank);
        this.flightCertification = cert;
    }
}

class ScienceCrew extends SpaceCrew {
    final String specialization;
    public ScienceCrew(String name, String planet, CrewRank rank, String spec) {
        super(name, planet, rank);
        this.specialization = spec;
    }
}

class EngineerCrew extends SpaceCrew {
    final String certification;
    public EngineerCrew(String name, String planet, CrewRank rank, String cert) {
        super(name, planet, rank);
        this.certification = cert;
    }
}

final class SpaceStationRegistry {
    static void displayAllCrew(SpaceCrew[] crew) {
        for (SpaceCrew c : crew) {
            System.out.println(c.getCrewIdentification());
            System.out.println(c.getCrewStatus());
            System.out.println("Experience: " + c.calculateSpaceExperience());
            System.out.println();
        }
    }

    static void checkEmergencyEligibility(SpaceCrew[] crew) {
        boolean hasPilot = false, hasEngineer = false, hasScience = false;
        for (SpaceCrew c : crew) {
            if (c instanceof PilotCrew) hasPilot = true;
            if (c instanceof EngineerCrew) hasEngineer = true;
            if (c instanceof ScienceCrew) hasScience = true;
        }
        System.out.println("Emergency Team: " + (hasPilot && hasEngineer && hasScience ? "Ready" : "Incomplete"));
    }
}

public class SpaceStation {
    public static void main(String[] args) {
        SpaceCrew c1 = new SpaceCrew("Alex");
        SpaceCrew c2 = new SpaceCrew("Mira", "Mars", CrewRank.OFFICER);
        SpaceCrew c3 = new SpaceCrew("Zane", "Venus", CrewRank.COMMANDER, 5, 3);
        PilotCrew p1 = new PilotCrew("Orion", "Earth", CrewRank.CAPTAIN, "X-Wing");
        ScienceCrew s1 = new ScienceCrew("Lyra", "Titan", CrewRank.OFFICER, "Astrobiology");
        EngineerCrew e1 = new EngineerCrew("Vega", "Jupiter", CrewRank.COMMANDER, "Quantum Engines");

        SpaceCrew[] crew = {c1, c2, c3, p1, s1, e1};
        SpaceStationRegistry.displayAllCrew(crew);
        SpaceStationRegistry.checkEmergencyEligibility(crew);
        System.out.println("Total Crew Registered: " + SpaceCrew.totalCrew);
    }
}
