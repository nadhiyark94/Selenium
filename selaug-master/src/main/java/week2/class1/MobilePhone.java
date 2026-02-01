package week2.class1;

public class MobilePhone extends TeleCom 
implements MobileDesign , ProviderRules{

/*public MobilePhone(int total) {
System.out.println("inSide Constructor");
totalCount = total;
modelNumber = "1100";
}
*/
public String modelNumber;
public int totalCount;

//Method,Variable,constructor,Blocks

//Syntax
//AccessModifer returnType MethodName(Argument)



public boolean sendSMS(String name) {
return true;
}

public void addContact(String name,int number) {

}

public boolean deleteContact(String name) {
return false;
}

public int getGroupCount() {
return totalCount;
}

@Override
public void support4G() {
System.out.println("4G Supported");

}

@Override
public void enableWifi() {
System.out.println("Wifi Enabled");

}

@Override
public void support5G() {
System.out.println("5G Supported");

}

@Override
public void enableSIM() {
// TODO Auto-generated method stub

}}