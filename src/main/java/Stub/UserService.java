package Stub;

public class UserService {

    public UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public  String getWelcomeMessage(int userId) {
        String name = userRepository.getUserNameById(userId);
        return "Welcome, " + name +"!";
    }
}
