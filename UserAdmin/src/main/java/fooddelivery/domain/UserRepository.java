package fooddelivery.domain;

import fooddelivery.domain.*;
import java.util.Date;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

//<<< PoEAA / Repository
@RepositoryRestResource(collectionResourceRel = "users", path = "users")
public interface UserRepository extends PagingAndSortingRepository<User, Long> {
    @Query(
        value = "select user " +
        "from User user " +
        "where(:userType is null or user.userType = :userType) and (:adminStatus is null or user.adminStatus = :adminStatus) and (:page is null or user.page = :page) and (:size is null or user.size = :size)"
    )
    List<User> userList(
        UserType userType,
        UserAdminStatus adminStatus,
        Integer page,
        Integer size,
        Pageable pageable
    );

    @Query(
        value = "select user " +
        "from User user " +
        "where(:userId is null or user.userId = :userId)"
    )
    User userDetails(Long userId);
}
