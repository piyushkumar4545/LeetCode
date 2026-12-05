
class Solution {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        Arrays.sort(products);

        List<List<String>> ans = new ArrayList<>();
        StringBuilder prefix = new StringBuilder();

        for (char c : searchWord.toCharArray()) {
            prefix.append(c);

            List<String> list = new ArrayList<>();

            for (String product : products) {
                if (product.startsWith(prefix.toString())) {
                    list.add(product);

                    if (list.size() == 3) {
                        break;
                    }
                }
            }

            ans.add(list);
        }

        return ans;
    }
}
