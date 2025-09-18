package org.example;

public class Loginresponse {
        private String token;
        private String userId;
        private String message;

        // Getter and Setter for token
        public String getToken() {
            return token;
        }
        public void setToken(String token) {
            this.token = token;
        }

        // Getter and Setter for userId
        public String getUserId() {
            return userId;
        }
        public void setUserId(String userId) {
            this.userId = userId;
        }

        // Getter and Setter for message
        public String getMessage() {
            return message;
        }
        public void setMessage(String message) {
            this.message = message;
        }
}
