class Solution {
    public String discountPrices(String sentence, int discount) {
        String[] words = sentence.split(" ");
        double multiplier = (100.0 - discount) / 100.0;

        for (int i = 0; i < words.length; i++) {
            if (isPrice(words[i])) {
                // Use Long because prices can have up to 10 digits
                long originalPrice = Long.parseLong(words[i].substring(1));
                double discountedPrice = originalPrice * multiplier;

                // Format back with '$' and exactly two decimal places
                words[i] = String.format("$%.2f", discountedPrice);
            }
        }

        return String.join(" ", words);
    }

    private boolean isPrice(String word) {
        // Must have '$' plus at least one digit
        if (word.length() < 2 || word.charAt(0) != '$') {
            return false;
        }

        // Every character after '$' must be a digit
        for (int i = 1; i < word.length(); i++) {
            if (!Character.isDigit(word.charAt(i))) {
                return false;
            }
        }

        return true;
    }
}
