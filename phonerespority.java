package Placement.example.demo.repository;

public class phonerespority extends Jparespository<phone, Long> {
    optional<phone> findById(String phonenumber) {
        // Implementation to find a phone by its ID
    }
}
