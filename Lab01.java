/*Blackjack
 *By Ellery A. Shaw
 --Errors
*add splitting and more full features
*/
import java.util.Random; 
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.*;
import java.util.*;

public class Lab01{
	
	public static void main(String[] args) throws InterruptedException{
		
		System.out.println("Hello"+" "+"User");
		
		Scanner myObj = new Scanner(System.in);// Create a Scanner object
	    System.out.println("Enter username");
	    String userName = myObj.nextLine();  // Read user input
	    

	      //Total wins for user
	    int lineNum = (0);
	    int wins = (0);
	    boolean userNotFound = false;
	    
	    //finding data
        String filePath = "C:\\Users\\hobby\\coding\\Lab01\\src\\userdata.txt";
      
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {
            	lineNum++;
                String[] parts = line.split(","); // split by comma
                String username = parts[0];
                String number = parts[1];

                if (username.equals(userName)) {
                    System.out.println("Score = "+ number);
                    wins = Integer.parseInt(number);
                    found = true;
                    break; // stop after first match
                }
            }

            if (!found) {
                System.out.println("Username not found.");
                userNotFound = true;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    
	    

	    //storing data
        
 
		   while(true){//Great big loop that can turn back time
			    Random r= new Random();
			    //player cards
			    int r1 = r.nextInt(11)+1;
			    int r2 = r.nextInt(11)+1;
			    int r3 = r.nextInt(11)+1;
			    //Dealer cards
			    int r4 = r.nextInt(11)+1;
			    int r5 = r.nextInt(11)+1;
			    int r6 = r.nextInt(11)+1;
			    
			    //player computations
			    System.out.println("your cards =" +r1 + " " + r2);
			    int p1Sum = r1+r2;			  
				    if(p1Sum > 21) { //check if user busts
				    	System.out.println("You bust!! Try again next time!");
				    }else if(p1Sum==21) {
					    	System.out.println("Blackjack!");					    	
				    }
				    
				    
				    System.out.println("dealer's cards " + r4 + " hidden");
				    ArrayList<Integer> playerHand = new ArrayList<>();
				    playerHand.add(r1);
				    playerHand.add(r2);
					 while(true) { //repeats player choice until stay, bust, or blackjack
					    System.out.println("hit or stay?");
					    Scanner choice = new Scanner(System.in); 
					    String HitOrPass = choice.nextLine(); 
					    //hit or pass logic block
					    if ("hit".equalsIgnoreCase(HitOrPass)) {

					        int newCard = r.nextInt(11)+1;   // generate new card
					        playerHand.add(newCard);       // add to hand

					        // Print cards
					        System.out.print("your cards = ");				     
					        p1Sum = 0;
					        for (int card : playerHand) {
					            System.out.print(card + " ");
					            p1Sum += card;
					        }
					        System.out.println();

					        // Check win conditions
					        if (p1Sum == 21) {
					            System.out.println("Blackjack!");
					            break;

					        } else if (p1Sum > 21) {
					            System.out.println("You bust!");
					            break;

					        } else {
					            continue;
					        }					  
					    }else if("stay".equalsIgnoreCase(HitOrPass)){
					    	
					    	break;
					    	
					    }else { //in case player can't spell
					    	
					    	 System.out.println("Please type 'hit' or 'stay' exactly ");
					    	 continue;
					    	 
					    }
					 }
		   			
				 	//begin dealer sequence
				    System.out.println("dealer's cards " + r4 + " and " + r5);
			    	int DealSum = r4+r5;
			    	boolean DealHit = false;
			    	while(true) {
			    	
				    	if(DealSum == 21) {
				    		
				    		System.out.println("Dealer blackjack!!");
				    		wins++;
				    		break;
				 	
				    	}else if((DealSum <= 16)&&(DealHit==false)) {
				    		
				    		System.out.println("Dealer hits");
				    		DealHit = true;
				    		System.out.println("dealer's cards " + r4 + " and " + r5 + " and " + r6);
				    		DealSum = r4+r5+r6;
				    		continue;
				    		
						}else if(DealSum>21) {
							
							System.out.println("Dealer bust!! you win your bet!!");
							wins++;
							break;
							
						}else {
							
							System.out.println("dealer stays");
							
							if(p1Sum==DealSum) {
								
								System.out.println("Same score as dealer, bet returned!");
								break;
								
							}else if(p1Sum>DealSum) {
								
								System.out.println("you beat the dealer! you win!");
								wins++;
								break;
							}else {
								System.out.println("You lose!");
								break;
							}
							
						
						}
			    	}
			    	
			    	System.out.println("try again?");
			    	System.out.println("yes or no");
				    Scanner YOrN = new Scanner(System.in); 
				    String yes = YOrN.nextLine();
				    
				    if("yes".equalsIgnoreCase(yes)) {
				    	continue;
				    }
				    break;
		
	   			}
			//updating username data
	          String newUsername = userName;
	          int newNumber = wins;

	          List<String> lines = new ArrayList<>();

	          // Step 1: Read all lines
	          try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
	              String line;
	              int currentLine = 1;
	              while ((line = reader.readLine()) != null) {
	                  if (currentLine == lineNum) {
	                      // Replace the line with the new data
	                      line = newUsername + "," + newNumber;
	                  }
	                  lines.add(line);
	                  currentLine++;
	              }
	          } catch (IOException e) {
	              e.printStackTrace();
	          }

	          // Step 2: Write all lines back to the file
	          if(userNotFound == false) {
		          try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
		              for (String l : lines) {
		                  writer.write(l);
		                  writer.newLine();
		              }
		              System.out.println("Total score is now " + newNumber);
		          } catch (IOException e) {
		              e.printStackTrace();
		          }
	          } else if (userNotFound == true) {
	        
	                  try (BufferedWriter writer =
	                           new BufferedWriter(new FileWriter(filePath, true))) {

	                      writer.write(newUsername + "," + newNumber);
	                      writer.newLine();   // moves to next line

	                      System.out.println("New user added.");

	                  } catch (IOException e) {
	                      e.printStackTrace();
	                  }
	          }
	    	  
		    }    
	}