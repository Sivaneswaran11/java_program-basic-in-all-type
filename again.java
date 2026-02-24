//>>> NUMBER BASED PLACEMENT CODING QUESTIONS  <<<//

// Reverse the number
/* 
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int m=0;
        while(n>0){
            int k=n%10;
            m=m*10+k;
            n=n/10;
        }
        System.out.println(m);
    }
}
Input:
1234
Output:
4321
*/
// check palindrome number
// the input num and reverse num is shoude be same
/*
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int m=0;
        int temp=n;
        while(n>0){
            int k=n%10;
            m=m*10+k;
            n=n/10;
        }
        if(temp==m){
            System.out.println("palindrome");
        }else {
         System.out.println("not a palindrome");
        }
    }
}
Input:
121
Output:
palindrome

Input:
123
Output:
not a palindrome
*/
// Anagarm 
/*
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        String a=scan.nextLine();
        String b=scan.nextLine();
        char [] a1=a.toCharArray();
        char []a2=b.toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);
        if(Arrays.equals(a1, a2)){
            System.out.println("Anagarm");
        }else{
            System.out.println("not a anagram");
        }
    }
}
Input:
listen
silent
Output:
Anagarm
*/
// armstrong number
/* 
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int temp =n;
        int m=0;
        while(n>0){
            int k=n%10;
            m=m+k*k*k;
            n=n/10;
        }
        if(temp==m){
            System.out.println("armstrong");
        }else{
            System.out.println("not a armstrong");
        }
    }
}
Input:
153
Output:
armstrong

Input:
123
Output:
not a armstrong
*/
// Fibonacci series
/*
import java.util.*;
class again{
    public static void  main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int a=0,b=1;
        for(int i=1;i<=n;i++){
            System.out.print(a+" ");
            int c=a+b;
            a=b;
            b=c;
        }
    }
}
Input:
5
Output:
0 1 1 2 3
*/
// factoril (without recursion)
/* 
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        System.out.println("factoril "+fact);
    }
}
Input:
5
Output:
factoril 120
*/
//  check prime number
/* 
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int count=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
        if(count==2){
            System.out.println("prime");
        }else{
            System.out.println("not prime");
        }
   }
}
Input:
7
Output:
prime

Input:
8
Output:
not prime
*/
//prime number in range
/*
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int i=2;i<=n;i++){
            boolean prime=true;
            for(int j=2;j<=i/2;j++){
                if(i%j==2){
                    prime=false;
                    break;
                }
            }
            if(prime){
                System.out.print(i+" ");
            }
        }
    }
}
Input:
10
Output:
2 3 5 7
*/
//Find GCD and LCM
/* 
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int b=scan.nextInt();
        int gcd=1;
        for(int i=1;i<=a||i<=b;i++){
            if(a%i==0|| b%i==0){
                gcd=i;
            }
        }
        int lcm=(a*b)/gcd;
        System.out.println("GCD = "+ gcd);
        System.out.println("LCM = "+ lcm);
    }
} 
Input:
12
18
Output:
GCD = 6
LCM = 36
*/
// Sum of digit until single digit
/* 
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        while(n>9){
            int sum=0;
            while(n>0){
                sum=sum+(n%10);
                n=n/10;
            }
            n=sum;
        }
        System.out.println("single digit "+n);
    }
}
Input:
9875
Output:
single digit 2
*/
// count the digit in a number
/* 
import java.util.*;
class again{
public static void main(String arg[]){
    Scanner scan=new Scanner(System.in);
    int n=scan.nextInt();
    int count=0;
    while(n>0){
        count++;
        n=n/10;
    }
    System.out.println(count);
}
Input:
12345
Output:
5
}*/

//>>> STRING BASED PLACEMENT CODING QUESTIONS  <<<//

// Reverse the string (type-1);
/*
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            System.out.print(ch);
        }
    }
}
Input:
hello
Output:
olleh
// type -2 using String Builder  //
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        StringBuilder sb=new StringBuilder(s);
        System.out.println(sb.reverse());
    }
}
// check palindrome string 
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        String k=s;
        String rev="";
        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            rev+=ch;
        }
        if(k.equals(rev)){
            System.out.println("palindrome");
        }else{
            System.out.println("not a palindrome");
        }
    }
}
Input:
race
care
Output:
Anagram
// Check anagram
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        String a=scan.nextLine();
        String b=scan.nextLine();
        char[] s1=a.toCharArray();
        char[] s2=b.toCharArray();
        Arrays.sort(s1);
        Arrays.sort(s2);
        if(Arrays.equals(s1, s2)){
            System.out.println("Anagram");
        }else{
            System.out.println("not a anagarm");
        }
    }
}
Input:
race
care
Output:
Anagram
// Count vowels and consonants (Type -1)
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        int count=0;
        int len=s.length();
        for(int i=0;i<len;i++){
            char ch=s.charAt(i);
            if((ch=='a'||ch=='e'||ch=='i'||ch=='o'||
            ch=='u' )||(ch=='A'||ch=='E'||ch=='I'||ch=='O'||
                ch=='U')){
                    count++;
                }
        }
        int consonants=len-count;
        System.out.println("vowels= "+ count+" consonants= "+consonants);
    }
}
Input:
hello
Output:
vowels= 2 consonants= 3
// type -2
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        int vowels=0;
        int consonants=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isLetter(ch)){
                if("aeiouAEIOU".indexOf(ch)!=-1){
                    vowels++;
                }else{
                    consonants++;
                }
            }
        }
        System.out.println("vowel = "+ vowels);
        System.out.println("consonants = "+ consonants);
    }
}
// type -3
import java.util.*;
class again {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter string: ");
        String s = scan.nextLine();
        int vowels = 0;
        int consonants = 0;
        for(char ch : s.toCharArray()){
            if(Character.isLetter(ch)){
                if("aeiouAEIOU".contains(String.valueOf(ch)))
                    vowels++;
                else
                    consonants++;
            }
        }
        System.out.println("Vowels = " + vowels);
        System.out.println("Consonants = " + consonants);
    }
}
// Remove spaces from string
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        String remove=s.replace(" ","");
        System.out.println(remove);
    }
}
Input:
hello world
Output:
helloworld
// Remove special characters
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        String remove=s.replaceAll("[^a-zA-Z0-9]","" );
        System.out.println(remove);
    }
}
Input:
h@el#lo12!
Output:
hello12
// Toggle case of string
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        String toggle="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='A'&& ch<='Z'){
                toggle+=(char)(ch+32);
            }else if(ch>='a'&& ch<='z'){
                toggle+=(char)(ch-32);
            }else{
                toggle+=ch;
            }
        }
        System.out.println(toggle);
    }
}
Input:
HeLLo
Output:
hEllO
// Find first non-repeating character
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        for(int i=0;i<s.length();i++){
            int count=0;
            for(int j=0;j<s.length();j++){
                if(s.charAt(i)==s.charAt(j)){
                    count++;
                } 
            }
            if(count==1){
                System.out.print(s.charAt(i));
            }
        }
    }
}
Input:
swiss
Output:
w
//find first repeating character
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        boolean found=false;
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<s.length();j++){
                if(s.charAt(i)==s.charAt(j)){
                    System.out.println(s.charAt(i));
                    found=true;
                    break;
                }
            }
            if(found) break;
        }
        if(!found){
            System.out.println("no repeating character");
        }
    }
}
Input:
programming
Output:
r
// count the character
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        while(s.length()>0){
            int count=0;
            char ch=s.charAt(0);
            for(int i=0;i<s.length();i++){
                if(ch==s.charAt(i)){
                    count++;
                }
            }
            System.out.println(ch+" "+ count);
            s = s.replace(ch + "", "");
        }
    }
}
Input:
aabbc
Output:
a 2
b 2
c 1

//>>> ARRAY BASED PLACEMENT CODING QUESTIONS  <<<//

// Reverse an array
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int arr[]=new int[a];
        for(int i=0;i<a;i++){
            arr[i]=scan.nextInt();
        }
        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]);
        }
    }
}
Input:
5
1 2 3 4 5
Output:
54321
// check array palindrome
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int arr[]=new int[a];
        int arr2[]=new int[a];
        for(int i=0;i<a;i++){
            arr[i]=scan.nextInt();
        }
        int j=0;
        for(int i=a-1;i>=0;i--){
            arr[j]=arr2[i];
            j++;
        }
        boolean ispalindrom=true;
        for(int i=0;i<a;i++){
            if(arr[i]!=arr2[i]){
                ispalindrom=false;
                break;
            }
        }
        if(ispalindrom){
            System.out.println("palindrom");
        }else{
            System.out.println("not palindrom");
        }
    }
}
Input:
5
1 2 3 2 1
Output:
palindrom
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr1[]=new int[n];
        int arr2[]=new int[n];
        for(int i=0;i<n;i++){
            arr1[i]=scan.nextInt();
        }
        int j=0;
        for(int i=n-1;i>=0;i--){
            arr2[i]=arr1[j];
            j++;
        }
        boolean ispalindrom=true;
        for(int i=0;i<n;i++){
            if(arr1[i]!=arr2[i]){
                ispalindrom=false;
                break;
            }
        }
        if(ispalindrom){
            System.out.println("palindrom");
        }else{
            System.out.println("not palindrome");
        }
    }
}
// Find max and min in array
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        int max=arr[0];
        int min=arr[0];
        for(int i=1;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("max ="+max);
        System.out.println("min ="+min);
    }
}
Input:
5
3 7 1 9 2
Output:
max =9
min =1
//Find second largest element
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        int first=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>first){
                second=first;
                first=arr[i];
            }else if(arr[i]>second&&arr[i]!=first){
                second=arr[i];
            }
        }
        if(second==Integer.MIN_VALUE){
            System.out.println(" not found");
        }else{
            System.out.println("found "+second);
        }
    }
}
Input:
5
10 20 5 40 30
Output:
found 30
// Remove duplicates from array
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        for(int i=0;i<n;i++){
            boolean isduplicate=false;
            for(int j=0;j<i;j++){
                if(arr[i]==arr[j]){
                    isduplicate=true;
                    break;
                }
            }
            if(!isduplicate){
                System.out.print(arr[i]+" ");
            }
        }
    }
}
Input:
6
1 2 2 3 4 4
Output:
1 2 3 4
//Find first non-repeating element
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=0;j<n;j++){
                if(i!=j&&arr[i]==arr[j]){
                    count++;
                }
            }
            if(count==0){
                System.out.print(arr[i]+" ");
            }
        }
    }
}
Input:
5
1 2 2 3 1
Output:
3
// Find missing number
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n-1;i++){
            arr[i]=scan.nextInt();
        }
        int total=n*(n+1)/2;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
        }
        int mis=total-sum;
        if(mis<0){
            mis*=-1;
        }
        System.out.println("mis = "+mis);
    }
}
Input:
5
1 2 3 5
Output:
mis = 4
// Move zeros to end
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        int k=0;
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                arr[k]=arr[i];
                k++;
            }
        }
        while(k<n){
            arr[k]=0;
            k++;
        }
        System.out.println(Arrays.toString(arr));
    }
}
Input:
5
0 1 0 3 12
Output:
[1, 3, 12, 0, 0]
// Rotate array left
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        int first =arr[0];
        for(int i=0;i<n-1;i++){
            arr[i]=arr[i+1];
        }
        arr[n-1]=first;
        System.out.println(Arrays.toString(arr));
    }
}
Input:
4
1 2 3 4
Output:
[2, 3, 4, 1]
// Rotate array Right
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int [n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        int last=arr[n-1];
        for(int i=n-1;i>0;i--){
            arr[i]=arr[i-1];
        }
        arr[0]=last;
        System.out.println(Arrays.toString(arr));
    }
}
Input:
4
1 2 3 4
Output:
[4, 1, 2, 3]
//merge two arrays
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int n1=scan.nextInt();
        int arr1[]=new int[n];
        int arr2[]=new int[n1];
        for(int i=0;i<n;i++){
            arr1[i]=scan.nextInt();
        }
        for(int i=0;i<n1;i++){
            arr2[i]=scan.nextInt();
        }
        int merge[]=new int[n+n1];
        int k=0;
        for(int i=0;i<n;i++){
            merge[k++]=arr1[i];
        }
        for(int i=0;i<n1;i++){
            merge[k++]=arr2[i];
        }
        System.out.println(Arrays.toString(merge));
    }
}
Input:
3
2
1 2 3
4 5
Output:
[1, 2, 3, 4, 5]

//>>>  LOOP / LOGIC BASED PLACEMENT CODING QUESTIONS  <<<//

//Print odd and even separately
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int i=1;i<=n;i++){
            if(i%2==0){
                System.out.println("even "+i);
            }else{
                System.out.println("odd "+i);
            }
        }
    }
}
Input:
5
Output:
odd 1
even 2
odd 3
even 4
odd 5
// Print odd and even separately in array
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        for(int i=0;i<n;i++){
            if (arr[i]%2==0) {
                System.out.println("Even "+ arr[i]);
            }else{
                System.out.println("Odd "+arr[i]);
            }
        }
    }
}
    Input:
5
1 2 3 4 5
Output:
Odd 1
Even 2
Odd 3
Even 4
Odd 5
// Replace even with 0 and odd with 1
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int i=1;i<=n;i++){
            if(i%2==0){
                System.out.print(0+" ");
            }else{
                System.out.print(1+" ");
            }
        }
    }
}
Input:
5
Output:
1 0 1 0 1
//Count frequency of elements
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        String n=scan.nextLine();
        int len=n.length();
        while(len>0){
            char ch=n.charAt(0);
            int count=0;
            for(int i=0;i<len;i++){
                char ch2=n.charAt(i);
                if(ch==ch2){
                    count++;
                }
            }
            System.out.print(ch+""+count);
            n=n.replace(ch+"","");
            len=n.length();
        }
    }
}
Input:
aabbc
Output:
a2b2c1

//Check array sorted or not
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        int check=arr[0];
        int count=0;
        for(int i=1;i<n;i++){
            if(check<arr[i]){
                count++;
                check++;
            }
        }
        if(check==n){
            System.out.println("Sorted");
        }else{
            System.out.println("Not sorted");
        }
    }
}
Input:
5
1 2 3 4 5
Output:
Sorted

Input:
5
5 3 4 1 2
Output:
Not sorted

//Find majority element
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        boolean isfound=false;
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=0;j<n;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            if(count>n/2){
                System.out.println("majority "+arr[i]);
                isfound=true;
                break;
            }
        }
        if(!isfound){
            System.out.println("no majority");
        }
    }
}
Input:
5
2 2 1 2 3
Output:
majority 2

Input:
5
1 2 3 4 5
Output:
no majority
// Pair sum equals given value(target value)
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        System.out.println("enter target");
        int target=scan.nextInt();
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println(arr[i]+" "+arr[j]);
                }
            }
        }
    }
}
Input:
5
1 2 3 4 5
5
Output:
enter target
1 4
2 3
// Leaders in array
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        int max=arr[n-1];
        System.out.println(max+" ");
        for(int i=n-2;i>=0;i--){
            if(arr[i]>max){
                max=arr[i];
                System.out.print(max+" ");
            }
        }
    }
}
Input:
6
16 17 4 3 5 2
Output:
2 
5 17 
// Difference between adjacent elements
import java.util.*;
class again{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        for(int i=0;i<n-1;i++){
            System.out.println(Math.abs(arr[i]-arr[i+1])+" ");
        }
    }
}
Input:
4
5 2 8 6
Output:
3 
6 
2 
// Count number of swaps
import java.util.*;
class again{
    public static void main(String arg[]){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        int Swap=0;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    Swap++;
                }
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        System.out.println("number of swap "+Swap);
    }
}
Input:
5
5 4 3 2 1
Output:
1 2 3 4 5 
number of swap 10
// Find peak element
import java.util.*;
class again{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        int max=arr[0];
        for(int i=1;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println(max);
    }
}
Input:
5
1 3 20 4 1
Output:
20
*/

