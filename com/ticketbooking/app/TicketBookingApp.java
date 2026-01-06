package com.ticketbooking.app;
import java.util.*;

import com.ticketbooking.model.Show;

public class TicketBookingApp{
    static class Booking{
        int bookid;
        int showid;
        int seat_no_booked;
        Booking(int bookid,int showid,int seat_no_booked){
        this.bookid=bookid;
        this.showid=showid;
        this.seat_no_booked=seat_no_booked;
    }
    }
    
    public static void main(String[]args){
        ArrayList<Show>shows=new ArrayList<>();
        ArrayList<Booking>bookings = new ArrayList<>();

        shows.add(new Show(1,"Avatar",10));
        shows.add(new Show(2,"Zootopia",25));
        shows.add(new Show(3,"Spongebob",12));

        System.out.println("||||| Welcome to ticket bookings |||||");
        Scanner sc=new Scanner(System.in);
        int counter=100;
        int choice;
        do{
            System.out.println("1. View the available shows");
            System.out.println("2. Book the ticket");
            System.out.println("3. Cancel the booking");
            System.out.println("4. Exit");
            System.out.println("Enter your choice");

            choice=sc.nextInt();
            switch(choice){


                case 1:
                    for(Show s: shows){
                        System.out.println("Shows: "+  " " +s.id+ " "+s.name+" "+s.seat);
                    }
                    break;


                case 2:
                    System.out.println("Enter show id: ");
                    int s_id=sc.nextInt();
                    Show select=null;

                    for(Show s: shows){
                        if(s.id == s_id){
                            select=s;
                            break;
                        }
                    }
                    if(select==null){
                        System.out.println("Invalid show id");
                        break;
                    }
                    //no of seats
                    System.out.println("Enter the number of seats: ");
                    int seats=sc.nextInt();

                    if(seats>select.seat){
                        System.out.println("Seats are unavailable currently"); 
                        break;
                    }
                    select.seat -= seats;
                    counter++;

                    Booking bk=new Booking(counter,s_id,seats);
                    bookings.add(bk);

                    System.out.println("Booking is successful ! ! !");
                    System.out.println("Booking id is generated!" + " "+ counter);
                    break;


                case 3:
                    System.out.println("Enter id to cancel");
                    int bookingid=sc.nextInt();
                    Booking cancel=null;
                    for(Booking b:bookings){
                        if(b.bookid==bookingid){
                            cancel=b;
                            break;
                        }

                    }
                    if(cancel==null){
                        System.out.println("Invalid booking id");
                        break;
                    }
                //alter seats after cancellation
                for(Show s: shows){
                    if(s.id==cancel.showid){
                        s.seat+=cancel.seat_no_booked;
                        break;
                    }
                }
                bookings.remove(cancel);
                System.out.println("Cancellation is successful ! ");

                case 4:
                    System.out.println("Exit");
                    break;    
                default:
                    System.out.println("Invalid input");
            }
        }while(choice!=4);
        sc.close();
    }
}