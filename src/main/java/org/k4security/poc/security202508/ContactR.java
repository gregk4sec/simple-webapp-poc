package org.k4security.poc.security202508;

public record ContactR(long rid, String name, String email, String phone, String creatorEamil, String uid,
        long createdDate) {
    public ContactR(String name, String email, String phone, String creatorEamil, String uid) {
        this(-1, name, email, phone, creatorEamil, uid, System.currentTimeMillis());
    }
}
