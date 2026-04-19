public class Encapsulation {

    public static void main(String[] args) {
        
    
    book b1=new book( "Harry Potter", "Rowling" ,"Kodlama vakti" ,400);
    
    b1.pageSize(); // 
  System.out.println("*yeni olcu");
 //  System.out.println(b1.getPageNumber());

  b1.setPageNumber( 500); // menfi deyer daxil etsek qiymuyacaq !
  System.out.println(b1.getPageNumber());

  book b2 =new book ("Lord of de " ,"peter","kodlama vakti",500);
  b2.setName("lord of the rings");
  System.out.println(b2.getName());

  System.out.println("encapsulation tetbiq etdik");
  
    
    }
    
}

    

