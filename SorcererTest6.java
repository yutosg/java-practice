/*
 * 提出者 26-1-211-0006 菅沼祐音
 * 課題11-6
 * 提出日 2026/6/23
 */

import java.util.Scanner;

/**
 * Sorcerer クラスの実行確認用クラス
 * Sorcerer クラスのオブジェクトを生成後，キーボードから指定した値だけ魔力を増減させる
 */
public class SorcererTest6 {
	/**
	 * メインメソッド
	 * @param args : コマンドライン引数は使用しない
	 */
	public static void main (String[] args) {
		// Scanner クラスのオブジェクトを生成する
		Scanner keyBoardScanner = new Scanner (System.in);
		// 名前「ハリー」，魔力11，抵抗力12で魔術師のオブジェクトを生成する
		Sorcerer sorcerer1 = new Sorcerer ("ハリー", 11, 12);
		// showName() で魔術師の名前を表示する
		sorcerer1.showName();
		// showState() で魔術師の状態を表示する
		sorcerer1.showState();
		// 「どのくらい強化しますか？」と表示する
		System.out.print("どのくらい強化しますか？");
		// キーボードから整数値を入力する
		int input1 = keyBoardScanner.nextInt();
		// enhance (int) で魔術師の魔力を（整数値）％増減する
		sorcerer1.enhance(input1);
		// showState() で魔術師の状態を表示する
		sorcerer1.showState();
		// Scanner クラスのオブジェクトを閉じる
		keyBoardScanner.close();
	}
}
