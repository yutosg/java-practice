/*
 * 提出者 26-1-211-0006 菅沼祐音
 * 課題11-5
 * 提出日 2026/6/18
 */

/**
 * Sorcerer クラスの実行確認用クラス
 * Sorcerer クラスのオブジェクトを生成後，魔力を増減させる
 */
public class SorcererTest5 {
	/**
	 * メインメソッド
	 * @param args : コマンドライン引数は使用しない
	 */
	public static void main (String[] args) {
		// 名前「ハリー」，魔力11，抵抗力12で魔術師のオブジェクトを生成する
		Sorcerer sorcerer1 = new Sorcerer ("ハリー", 11, 12);
		// showName() で魔術師の名前を表示する
		sorcerer1.showName();
		// showState() で魔術師の状態を表示する
		sorcerer1.showState();
		// enhance (int) で魔術師の魔力を55％増減する
		sorcerer1.enhance(55);
		// showState() で魔術師の状態を表示する
		sorcerer1.showState();
		// enhance (int) で魔術師の魔力を-20％増減する
		sorcerer1.enhance(-22);
		// showState() で魔術師の状態を表示する
		sorcerer1.showState();

	}
}
