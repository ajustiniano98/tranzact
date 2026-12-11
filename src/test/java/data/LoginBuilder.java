package data;

public class LoginBuilder {
    private String username;
    private String password;

    public LoginBuilder WithValidCredentials(){
          this.username = "standard_user";
          this.password = "secret_sauce";
          return this;
    }
    public LoginBuilder WithInvalidCredentials() {
        this.username = "locked_out_user";
        this.password = "secret_sauce";
        return this;
    }

    public Login build(){
      return  new Login(this.username,this.password);
    }


}
