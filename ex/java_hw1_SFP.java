import java.util.*;
import java.io.*;
class SFP{
	public static void main(String[] args)throws Exception{
		Scanner scnf = new Scanner (new File(args[0]));//開檔並讀到名為scnf物件中
		int line_sum=0;//行的和
		int word_sum=0;//字的和
		int real_sum=0; //實數的和
		while(scnf.hasNextLine()){					//判斷後方是否還有東西 沒東西則停止迴圈(以\n為分割)
			String Line=scnf.nextLine();			//把行為單位切出來並存入Line當中
			System.out.println(Line);				//把存入在Line的字串output
			line_sum++;								//計算行數 每切出一行便+1
			Scanner scnfline=new Scanner(Line);		//宣告一個物件用來存剛剛切出來的字串
			while(scnfline.hasNext()){				//判斷後方是否還有東西 沒東西則停止迴圈(預設以 為分割)
				word_sum++;							//計算單字數 每切出一個便+1
				if(scnfline.hasNextDouble()){		//如果下一個字串是實數
					scnfline.nextDouble();			//把實數切出來						
					real_sum++;						//計算實數 每切出一個便+1
				}
				else{								//如果不是實數
					scnfline.next();				//把字串切出去					
				}
			}
			scnfline.close();						//把scnfline這個物件關閉
		}	
			scnf.close();							//把scnf這個物件關閉
			System.out.println("line:"+line_sum);	//把行的和印出來
			System.out.println("words:"+word_sum);	//把字的和印出來
			System.out.println("real numbers:"+real_sum);//把實數的和印出來
	}
}