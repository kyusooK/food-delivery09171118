package fooddelivery.infra;

import fooddelivery.domain.*;
import java.util.Optional;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//<<< Clean Arch / Inbound Adaptor

@RestController
// @RequestMapping(value="/users")
@Transactional
public class UserController {

    @Autowired
    UserRepository userRepository;

    @RequestMapping(
        value = "/users/{id}/approveuser",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public User approveUser(
        @PathVariable(value = "id") Long id,
        @RequestBody ApproveUserCommand approveUserCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /user/approveUser  called #####");
        Optional<User> optionalUser = userRepository.findById(id);

        optionalUser.orElseThrow(() -> new Exception("No Entity Found"));
        User user = optionalUser.get();
        user.approveUser(approveUserCommand);

        userRepository.save(user);
        return user;
    }

    @RequestMapping(
        value = "/users/{id}/blockuser",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public User blockUser(
        @PathVariable(value = "id") Long id,
        @RequestBody BlockUserCommand blockUserCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /user/blockUser  called #####");
        Optional<User> optionalUser = userRepository.findById(id);

        optionalUser.orElseThrow(() -> new Exception("No Entity Found"));
        User user = optionalUser.get();
        user.blockUser(blockUserCommand);

        userRepository.save(user);
        return user;
    }

    @RequestMapping(
        value = "/users/{id}/deleteuser",
        method = RequestMethod.DELETE,
        produces = "application/json;charset=UTF-8"
    )
    public User deleteUser(
        @PathVariable(value = "id") Long id,
        @RequestBody DeleteUserCommand deleteUserCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /user/deleteUser  called #####");
        Optional<User> optionalUser = userRepository.findById(id);

        optionalUser.orElseThrow(() -> new Exception("No Entity Found"));
        User user = optionalUser.get();
        user.deleteUser(deleteUserCommand);

        userRepository.delete(user);
        return user;
    }
}
//>>> Clean Arch / Inbound Adaptor
