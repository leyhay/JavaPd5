class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

    String s = "world";
    // This example we are substituting vowels
    // with unicode characters
    char[] sub = new char[5];
    sub[0] = 'a';
    sub[1] = 'e';
    sub[2] = 'i';
    sub[3] = 'o';
    sub[4] = 'u';

    char[] sub2 = new char[5];
    sub2[0] = '\u2536';  // a
    sub2[1] = '\u2811';  // e
    sub2[2] = '\u2814';  // i
    sub2[3] = '\u2851';  // o
    sub2[4] = '\u2836';  // u

//now constonats
    char[] sub3 = new char[21];
    sub3[0] = 'b';
    sub3[1] = 'c';
    sub3[2] = 'd';
    sub3[3] = 'f';
    sub3[4] = 'g';
    sub3[5] = 'h';
    sub3[6] = 'j';
    sub3[7] = 'k';
    sub3[8] = 'l';
    sub3[9] = 'm';
    sub3[10] = 'n';
    sub3[11] = 'p';
    sub3[12] = 'q';
    sub3[13] = 'r';
    sub3[14] = 's';
    sub3[15] = 't';
    sub3[16] = 'v';
    sub3[17] = 'w';
    sub3[18] = 'x';
    sub3[19] = 'y';
    sub3[20] = 'z';

    char[] sub4 = new char[21];
    sub4[0] = '\u2591';
    sub4[1] = '\u2911';
    sub4[2] = '\u2512';
    sub4[3] = '\u2693';
    sub4[4] = '\u2514';
    sub4[5] = '\u7915';
    sub4[6] = '\u2916';
    sub4[7] = '\u2917';
    sub4[8] = '\u2918';
    sub4[9] = '\u2919';
    sub4[10] = '\u2921';
    sub4[11] = '\u5922';
    sub4[12] = '\u2923';
    sub4[13] = '\u2924';
    sub4[14] = '\u2925';
    sub4[15] = '\u2926';
    sub4[16] = '\u2927';
    sub4[17] = '\u2928';
    sub4[18] = '\u2928';
    sub4[19] = '\u2929';
    sub4[20] = '\u2930';
    
   print(vowels(s,sub, sub2)); 
    
  }

  String vowels(String s, char[] sub, char[] sub2){
    String bld="";
    char ch =' ';
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      index=indexOf(ch,sub);
      if(index!=-1){
        bld+=sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }

  String consonants(String s, char[] sub3, char[] sub4){
    String bld=""; 
    char ch =' ';
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      index=indexOf(ch,sub3);
      if(index!=-1){
        bld+=sub4[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }
  
  int indexOf(char ch, char[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]==ch){
        return x;
      }
    }
    return -1;
  }
  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

}