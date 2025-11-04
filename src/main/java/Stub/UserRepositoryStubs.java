package Stub;

public class UserRepositoryStubs implements UserRepository {

    @Override
    public String getUserNameById(int id) {
        //connect with my db basec on my input i need to retreive the info
        //return the fake data instead of querying database

        if (id == 1) {return  "harsh";}
        return "Unknown User";
    }
}
