public class book {
    public String author,publisher;
    private int pageNumber;String name;
    // parametrli contructor 
    book(String name,String  author,String publisher,int pageNumber){
        this.name=name;
        this.author=author;
        this.publisher=publisher;

        // demeli burda yanlis deyer girilmesini engelledik 
        if(pageNumber<1){
            this.pageNumber=10;
        }else{
         this.pageNumber=pageNumber;
        }

    }
    // pageNumberi yazdirmaq ucun metod yaradiriq
    public void pageSize(){
       System.out.println( pageNumber);
    }
    
    public int getirPageSize(){ //bunu yadda saxlamaq ucun bele etdik
        return this.pageNumber;
    }
    public int getPageNumber(){ // private olan deyisene muraciet ucun get set den sonra istenilen isim ola bilermis
        return this.pageNumber; // demeli get ile muraciet edib yazdirmaq olar
    }
    public void  degistirPageSize(int size){// set void tipli olur
        this.pageNumber=size;
    }
    public void setPageNumber( int size){ // private olan deyiseni deyismek olurrr
        // yeni deyerinde menfi olmamasini temun edek 
        if(size<1){
            System.out.println("sehife sayi neqatif olamaz!");
            this.pageNumber=10;
        }else{
            this.pageNumber=size;
        }
        
    }
    public String getName(){
        return this.name;
    }
    public void setName( String name){
        this.name=name;
    }

       
    
    
}    

