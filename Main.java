public class Main {
public static void main(String[] args) {
  Station s = new Station(); 
  s.setName("Santa Clara"); s.printName();
}
}

// Stationクラスに引数1のコンストラクタあり,コンパイルエラーでOK
// 明示的なコンストラクタがない時はデフォルトが呼ばれる