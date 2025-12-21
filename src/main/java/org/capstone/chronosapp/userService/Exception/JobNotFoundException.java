package org.capstone.chronosapp.userService.Exception;

public class JobNotFoundException extends Exception {
    public JobNotFoundException(String message) {
        super(message);
    }
    public JobNotFoundException() {
      super("No job found");
    }
}
