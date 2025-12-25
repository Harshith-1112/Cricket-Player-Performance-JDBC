package com.codegnan.exceptions;

//Custom exception — thrown when player ID is not found

public class PlayerNotFoundException extends Exception {

 public PlayerNotFoundException(String message) {
     super(message);
 }
}

