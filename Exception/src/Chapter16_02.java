import java.io.*;
import java.util.Scanner;

public class Chapter16_02 {
	public static void main(String[] args) {
		// コンソールに入力された内容をファイルに出力するという処理を作成します。
		System.out.println("日記をつけます。");
		System.out.println("本日のコメントを入力してください");
		Scanner sc = new Scanner(System.in);
		String input = sc.nextLine();
		/*TODO: 調べながら入力された値をファイルに出力してください。
		*      ※ 複数行登録したら改行して、書き込みできるようにしてください。 
		*      出力ファイル名 :diary.txt
		*      出力場所      :任意の場所（どこでもOK）
		*/
		
		try{
			FileWriter fw = new FileWriter("diary.txt" , true);
			PrintWriter pw = new PrintWriter(fw);

			pw.println(input);
			pw.close();

		}catch(Exception ex) {
			ex.printStackTrace();

		}	
	}
} 
