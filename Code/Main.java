

    //SECURITY SYSTEM
public static String hashPass(String password) {
    return Integer.toString(password.hashCode());
}

public static boolean authenticatePass(String enteredPass, String hashedPass) {
    return hashPass(enteredPass).equals(hashedPass);
}

public static void main(String[] args) {

    String password = "MyPassword123"; //Example password++++++++++++++++++++++++++++

    String hashedPassword = hashPass(password);

    boolean authenticated = authenticatePass(password, hashedPassword);

    System.out.println(authenticated);
    }
}



public static void main(String[] args){
    MyFrame mainFrame = new MyFrame();
    }
}
