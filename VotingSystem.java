import java.util.ArrayList;

class VotingSystem {

    static ArrayList<Voter> voters = new ArrayList<>();
    static ArrayList<Party> parties = new ArrayList<>();

    public static void initialize() {
        voters.add(new Voter(1, "Alice"));
        voters.add(new Voter(2, "Bob"));

        parties.add(new Party(1, "Party A"));
        parties.add(new Party(2, "Party B"));
    }

    public static String vote(int voterId, int partyId) {

        for (Voter v : voters) {
            if (v.id == voterId) {

                if (v.hasVoted) {
                    return "You already voted!";
                }

                for (Party p : parties) {
                    if (p.id == partyId) {
                        p.votes++;
                        v.hasVoted = true;
                        return "Vote successful!";
                    }
                }
            }
        }
        return "Invalid voter or party!";
    }

    public static String getResults() {
        String result = "";
        for (Party p : parties) {
            result += p.name + " : " + p.votes + " votes\n";
        }
        return result;
    }
}