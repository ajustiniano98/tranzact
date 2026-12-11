package data;

import com.github.javafaker.Faker;

public class InformationBuilder {
    private String name;
    private String lastname;
    private String zipCode;
    private Faker faker = new Faker();


    public InformationBuilder WithRandomData(){

          this.name = faker.name().firstName();
          this.lastname = faker.name().lastName();
          this.zipCode = faker.address().zipCode();
          return this;
    }


    public Information build(){
      return new Information(this.name,this.lastname,this.zipCode);
    }


}
