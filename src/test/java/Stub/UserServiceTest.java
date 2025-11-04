package Stub;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class UserServiceTest {

    @Test
    public void testGetWelcomeMessage() {
        //inject the stub into the service
        UserRepository userRepositorystub = new UserRepositoryStubs();

        UserService userService = new UserService(userRepositorystub);

        //test the logic
        String msg = userService.getWelcomeMessage(1);

        assertEquals("welcome, harsh!", msg);
    }


    @Test
    public void testGetWelcomeMessageWithMOckito(){
//        UserRepository userRepositorystub = new UserRepositoryStubs();

        UserRepository mockRepo = Mockito.mock(UserRepository.class);

        when(userRepositorystub.getUserNameById(1)).thenReturn("harsh");

        UserService userService = new UserService(userRepositorystub);

        String msg = userService.getWelcomeMessage(1);
        assertEquals("welcome, harsh!", msg);


    }



}
