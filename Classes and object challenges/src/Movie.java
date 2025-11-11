import java.util.Scanner;
public class Movie {
    String title;
    double rating;
    public  Movie(String title,double rating){
        this.title=title;
        this.rating=rating;}
    public  void displayRating(){
        System.out.println("titre de film :"+title);
        if(rating>8){
            System.out.println("rating:"+"Excellent");
        } else if (rating>5 ) {
            System.out.println("rating:"+"Good");
        }
        else {
            System.out.println("rating:"+"POOR");
        }}}
