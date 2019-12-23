package per.ku.luckystar.crawler;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.util.HashMap;
import java.util.Map;

public class Crawler {

    public static Map<String, String> getLongzuLatestChapter(){
        String url = "http://longzu5.co/";
        String html = HttpTool.getHttpStr(url);
        Document document = Jsoup.parse(html);
        Element bookList = document.getElementsByClass("booklist").get(0);
        Element latestChapter = bookList.getElementsByTag("li").get(0).getElementsByTag("a").get(0);
        Map<String, String> map = new HashMap<>();
        map.put("chapter", latestChapter.attr("title"));
        map.put("href", latestChapter.attr("href"));
        return map;
    }

    public static void main(String[] args) {
        Map<String, String> map = getLongzuLatestChapter();
        System.out.println(map.get("chapter"));
        System.out.println(map.get("href"));
    }
}
