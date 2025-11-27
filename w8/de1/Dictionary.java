package w8.de1;

public class Dictionary {
    private DictList<String> enList = new DictList<>();
    private DictList<String> viList = new DictList<>();

    public void loadDictionary(String[] en, String[] vi) {
        for (String s : en)
            enList.add(s);
        for (String s : vi)
            viList.add(s);
    }

    public DictList<String> translate(DictList<String> en) {
        DictList<String> translated = new DictList<>();
        for (int i = 0; i < en.size(); i++) {
            for (int j = 0; j < enList.size(); j++) {
                if (en.get(i).equals(enList.get(j))) {
                    translated.add(viList.get(j));
                    break;
                }
            }
        }
        return translated;
    }
}
