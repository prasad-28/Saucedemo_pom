package com.prasad.POM;

public class LoginScenarios {
	
	 LoginActions login; 
	 
	    public LoginScenarios(LoginActions login) { 
	        this.login = login; 
	    }
	    
	    public void validLogin() { 
	        login.login("kiran@gmail.com", "123456"); 
	 
	        if (login.isDashboardDisplayed()) { 
	            System.out.println("PASS → Valid Login"); 
	        } else { 
	            System.out.println("FAIL → Valid Login"); 
	        } 
	    }
	    
	    // Invalid username 
	    public void invalidUsername() { 
	        login.login("prasad@3333", "123456"); 
	 
	        if (login.userErrorMessage().equals("Please enter email as kiran@gmail.com")) { 
	            System.out.println("PASS → Invalid Username"); 
	        } else { 
	            System.out.println("FAIL → Invalid Username"); 
	        }
	        
	    } 
	    
	    // Invalid password 
	    public void invalidPassword() { 
	        login.login("kiran@gmail.com", "1212121"); 
	 
	        if (login.passwordErrorMessage().equals("Please enter password 123456")) { 
	            System.out.println("PASS → Invalid Password"); 
	        } else { 
	            System.out.println("FAIL → Invalid Password"); 
	        } 
	    }
	    
	    //  Empty username 
	    public void emptyUsername() { 
	        login.login("", "123456"); 
	 
	        if (login.userErrorMessage().equals("Please enter email.")) { 
	            System.out.println("PASS → Empty Username"); 
	        } else { 
	            System.out.println("FAIL → Empty Username"); 
	        } 
	    }
	    
	    //  Empty password 
	    public void emptyPassword() { 
	        login.login("kiran@gmail.com", ""); 
	        if (login.passwordErrorMessage().equals("Please enter password.")) { 
	            System.out.println("PASS → Empty Password"); 
	        } else { 
	            System.out.println("FAIL → Empty Password"); 
	        }
	       
	    }
	     
	 // Empty fields 
	    public void emptyFields() { 
	        login.login("", ""); 
	 
	        String userError = login.userErrorMessage();
	        String passError = login.passwordErrorMessage();
	        
	        
	        if (userError.equals("Please enter email.") && passError.equals("Please enter password.") ) { 
	            System.out.println("PASS → Empty Fields"); 
	        } else { 
	            System.out.println("FAIL → Empty Fields"); 
	        } 
	    }
	    
	    //  Locked account 
//	    public void lockedUser() { 
//	        login.login("lockedUser", "password"); 
//	 
//	        if (login.getErrorMessage().equals("User locked")) { 
//	            System.out.println("PASS → Locked User"); 
//	        } else { 
//	            System.out.println("FAIL → Locked User"); 
//	        } 
//	    } 
	} 


