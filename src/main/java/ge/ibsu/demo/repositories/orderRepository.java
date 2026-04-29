package ge.ibsu.demo.repositories;


import ge.ibsu.demo.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface orderRepository extends JpaRepository<Order, Long> {
    @Query(
            "SELECT o FROM Order o " +
                    "WHERE(:customerName is NULL OR LOWER(o.customerName)LIKE LOWER(CONCAT('%', :customerName, '%')))" +
                        "AND (:status IS NULL OR o.status= :status)"+
                            "ORDER BY o.createdAt DESC")
    List<Order> findByCustomerAndStatus(
            @Param("customerName") String customerName,
            @Param("status") String status);
}
