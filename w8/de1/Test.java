package w8.de1;

public class Test {
    public static void main(String[] args) {
        String[] en = {"one", "two", "three", "four", "five"};
        String[] vi = {"mot", "hai", "ba", "bon", "nam"};
        Dictionary dc = new Dictionary();
        dc.loadDictionary(en, vi);
        DictList<String> enl = new DictList<>();
        enl.add("one");
        enl.add("one");
        enl.add("three");
        DictList<String> trans = dc.translate(enl);
        for (int i = 0; i < trans.size(); i++) {
            System.out.println(trans.get(i));
        }   
    }
}
