package be.thomasmore.oo2.week6_OPL;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class UserRegistry {
    private final Set<User> users = new HashSet<>();

    public boolean registerUser(User u) {
        return users.add(u);
    }

    public List<String> getHighReputationNames(int min) {
        return users.stream()
                .filter(u -> u.reputationPoints() > min)
                .map(User::name)
                .sorted()
                .toList();
    }

    public Optional<User> findUser(String email) {
        return users.stream()
                .filter(u -> u.email().equalsIgnoreCase(email))
                .findFirst();
    }

    public int getNumberOfUsers() {
        return users.size();
    }
}
