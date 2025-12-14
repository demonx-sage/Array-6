public class MiniBookCorner {
    public static void main(String[] args) {
        String[] categories = {"Fiction", "Nepali"};
        String[][] titles = { {"Asahamati"}, {"Seto Bagh"} };
        double[][] prices = {{750.0},{650.0} };

        for (int i = 0; i < categories.length; i++)
        {
            String title = titles[i][0];
            double price = prices[i][0];

            if (title == null)
            {
                title = "[No Title Included]";
            }

            System.out.println(categories[i] + ": " + title + " - Rs. " + price);
        }
    }
}