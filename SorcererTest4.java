/*
 * 提出者 26-1-211-0006 菅沼祐音
 * 課題11-4
 * 提出日 2026/6/23
 */

/**
 * Sorcerer クラスの実行確認用クラス
 * Sorcerer クラスのオブジェクトを生成後，抵抗力を読み込み，抵抗力を再設定する
 */
public class SorcererTest4 {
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

		// getResist() で魔術師の抵抗力を得る
		sorcerer1.getResist();
		// 抵抗力を5増やす
		// setResist (int) で魔術師の抵抗力を設定する
		sorcerer1.setResist(17);
		// 「守りの指輪を装備しました．」と表示する
		System.out.println("守りの指輪を装備しました．");
		// showState() で魔術師の状態を表示する
		sorcerer1.showState();
	}
}
