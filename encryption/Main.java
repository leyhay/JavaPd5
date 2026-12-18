class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  String s = "supercalifragilisticexpiadadocious";
  String fart = System.out.println(encode(s, sub, sub2));

  void init(){

    // This example we are substituting the letters of the alphabet with unicode values
    // braile for vowels and consonants for chinese characters
    char[] sub = new char[26];
    sub[0] = 'a';
    sub[1] = 'e';
    sub[2] = 'i';
    sub[3] = 'o';
    sub[4] = 'u';
    sub[5] = 'b';
    sub[6] = 'c';
    sub[7] = 'd';
    sub[8] = 'f';
    sub[9] = 'g';
    sub[10] = 'h';
    sub[11] = 'j';
    sub[12] = 'k';
    sub[13] = 'l';
    sub[14] = 'm';
    sub[15] = 'n';
    sub[16] = 'p';
    sub[17] = 'q';
    sub[18] = 'r';
    sub[19] = 's';
    sub[20] = 't';
    sub[21] = 'v';
    sub[22] = 'w';
    sub[23] = 'x';
    sub[24] = 'y';
    sub[25] = 'z';

    //changing the characters to unicode thingys
    char[] sub2 = new char[26];
    sub2[0] = '\u2804';  // a
    sub2[1] = '\u2811';  // e
    sub2[2] = '\u2814';  // i
    sub2[3] = '\u2851';  // o
    sub2[4] = '\u2836';  // u
    sub2[5] = '\u2EBA';  //b
    sub2[6] = '\u2EBB';  //c
    sub2[7] = '\u2EBC';  //d
    sub2[8] = '\u2EBD';  //f
    sub2[9] = '\u2EBE';  //g
    sub2[10] = '\u2EBF';  //h
    sub2[11] = '\u2EC0';  //j
    sub2[12] = '\u2EC1';  //k
    sub2[13] = '\u2EC2';  //l
    sub2[14] = '\u2EC3';  //m
    sub2[15] = '\u2EC4';  //n
    sub2[16] = '\u2EC5';  //p
    sub2[17] = '\u2EC6';  //q
    sub2[18] = '\u2EC7';  //r
    sub2[19] = '\u2EB9';  //s
    sub2[20] = '\u2EC8';  //t
    sub2[21] = '\u2EC9';  //v
    sub2[22] = '\u2ECA';  //w
    sub2[23] = '\u2ECB';  //x
    sub2[24] = '\u2ECC';  //y
    sub2[25] = '\u2ECD';  //z
  
    //testing out the unicode values
   String fart = print(encode(s,sub, sub2)); 
    
  }

  //encode code
  String encode(String s, char[] sub, char[] sub2){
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
  
  int indexOf(char ch, char[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]==ch){
        return x;
      }
    }
    return -1;
  }
  
  //decode code
  String decode(String fart, char[] sub2, char[] sub){
    String bld="";
    char ch =' ';
    int index=0;
    for(int x=0; x<=fart.length()-1; x++){
      ch=fart.charAt(x);
      index=indexOf(ch,sub2);
      if(index!=-1){
        bld+=sub[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }
  



  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

}