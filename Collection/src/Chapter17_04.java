import common.Food;
import common.FoodUtill;
import java.util.ArrayList;

public class Chapter17_04 extends FoodUtill {
    public static void main(String[] args) {
    	// TODO FoodUtillクラスのgetFoodListメソッドを使用して料理一覧を取得してください
		ArrayList<Food> foods = FoodUtill.getFoodList();


    	/*
    	 *  TODO 料理一覧の中からランダムに3品選んで、
    	 *  選んだ料理名3つと合計の値段を出力してください。
    	 *  ※ 同じ料理が2回以上表示されてはいけません 
    	 *  例）
    	 *  焼きそば
    	 *  カレー
    	 *  ナポリタン
    	 *  合計金額は1650円です
    	 */
    	
		int total = 0;
		for(int i = 0; i < 3; i++){
		int num = new java.util.Random().nextInt(foods.size());
		Food food = foods.get(num);
		System.out.println(food.getName());
		total += food.getPrice();
		foods.remove(num);
		}
	System.out.println("合計金額は" + total + "円です");

    }
} 