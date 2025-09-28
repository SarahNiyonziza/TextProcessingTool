package Regex;

import java.util.regex.*;

public class RegexProcessor {
    public static String findMatches(String text, String regex) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);
        StringBuilder result = new StringBuilder();

        while (matcher.find()) {
            result.append("Match: ").append(matcher.group())
                    .append(" at positions [")
                    .append(matcher.start()).append("-")
                    .append(matcher.end()).append("]\n");
        }
        return result.toString();
    }

    public static String replaceText(String text, String regex, String replacement) {
        return text.replaceAll(regex, replacement);
    }
}