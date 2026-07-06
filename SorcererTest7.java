/*
 * 提出者 26-1-211-0006 菅沼祐音
 * 課題11-7
 * 提出日 2026/6/23
 */

/**
 * Sorcerer クラスの実行確認用クラス
 * Sorcerer クラスのオブジェクトを2つ生成後，一方の魔術師がもう一方に攻撃する
 */
public class SorcererTest7 {
	/**
	 * メインメソッド
	 * @param args : コマンドライン引数は使用しない
	 */
	public static void main (String[] args) {
		// 名前「ハリー」，魔力11，抵抗力12で魔術師1のオブジェクトを生成する
		Sorcerer sorcerer1 = new Sorcerer ("ハリー", 11, 12);
		// showName() で魔術師1の名前を表示する
		sorcerer1.showName();
		// showState() で魔術師1の状態を表示する
		sorcerer1.showState();
		// 名前「ドラコ」，魔力13，抵抗力20で魔術師2のオブジェクトを生成する
		Sorcerer sorcerer2 = new Sorcerer ("ドラコ", 13, 20);
		// showName() で魔術師2の名前を表示する
		sorcerer2.showName();
		// showState() で魔術師2の状態を表示する
		sorcerer2.showState();

		// attackTo (Sorcerer) で魔術師1が魔術師2に攻撃する
		sorcerer1.attackTo(sorcerer2);

		// enhance (int) で魔術師1の魔力を150％増減する
		sorcerer1.enhance(150);

		// attackTo (Sorcerer) で魔術師1が魔術師2に攻撃する
		sorcerer1.attackTo(sorcerer2);
	}
}
