public class Breakfast{

 public static void main (String[] args){
	
	
	System.out.print(toUpperCase("the lord is good"));
	
	
	}

    public static char toUpperCase(String text) {
  
   
      char NewText = ' ';

   for(int index = 0; index < text.length();index++){
   
    char character = text.charAt(index);
    
      if (character >= 'a' && character <= 'z'){
          
           NewText = NewText + (character - 32);
           char NewerText = (char) NewText;
            }
      else {
                
                NewText = NewText + character;
                char NewerText = (char) NewText;
            }
        }

        return NewerText;
    
    
    
    
    
    
    }
}
          
      
      
   
   
   
   











