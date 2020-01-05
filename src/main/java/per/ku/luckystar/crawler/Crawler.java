package per.ku.luckystar.crawler;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Crawler {

    public static Map<String, String> getLongzuLatestChapter() {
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

    public static List<Map<String, String>> getDoupoChapter() {
        List<Map<String, String>> list = new ArrayList<>();

        String url = "https://comic.mkzcdn.com/chapter/?comic_id=49733";
        String data = HttpTool.getHttpStr(url);
        System.out.println(data);
        JSONObject jsonObject = JSONObject.parseObject(data);
        if (jsonObject.get("code").equals("200")) {
            JSONArray datas = jsonObject.getJSONArray("data");
            datas.forEach(element -> {
                Map<String, String> map = new HashMap();
                JSONObject jo = (JSONObject) element;
                map.put("chapterId", (String) jo.get("chapter_id"));
                map.put("title", (String) jo.get("title"));
                list.add(map);
            });
        }
        return list;
    }

    public static List<Map<String, String>> qryDoupoChapterImages(String chapterId) {
        List<Map<String, String>> list = new ArrayList<>();

        String url = "https://www.mkzhan.com/49733/" + chapterId + ".html";
        String html = HttpTool.getHttpStr(url);
        Document document = Jsoup.parse(html);
        int id = 0;
        Elements imgs = document.getElementsByClass("lazy-read");
        for (Element img : imgs) {
            Map map = new HashMap();
            map.put("src", img.attr("data-src"));
            map.put("id", id++);
            list.add(map);
        }

        return list;
    }

    public static Map<String, Object> qryDoupoChapterImagesBefore(String chapterId) {
        List<Map<String, String>> list = getDoupoChapter();
        String beforeChapterId = null, beforeChapterName=null;
        for (Map<String, String> stringStringMap : list) {
            if (stringStringMap.get("chapterId").equals(chapterId)) {
                break;
            }
            beforeChapterId = stringStringMap.get("chapterId");
            beforeChapterName = stringStringMap.get("title");
        }

        Map<String, Object> map = new HashMap<>();
        map.put("data", qryDoupoChapterImages(beforeChapterId));
        map.put("chapterId", beforeChapterId);
        map.put("chapterName", beforeChapterName);
        return map;
    }

    public static Map<String, Object> qryDoupoChapterImagesAfter(String chapterId) {
        List<Map<String, String>> list = getDoupoChapter();
        String beforeChapterId = null, afterChapterId = null, afterChapterName = null;
        for (Map<String, String> stringStringMap : list) {
            if (chapterId.equals(beforeChapterId)) {
                afterChapterId = stringStringMap.get("chapterId");
                afterChapterName = stringStringMap.get("chapterName");
                break;
            }
            beforeChapterId = stringStringMap.get("chapterId");
        }

        Map<String, Object> map = new HashMap<>();
        map.put("data", qryDoupoChapterImages(afterChapterId));
        map.put("chapterId", afterChapterId);
        map.put("chapterName", afterChapterName);
        return map;
    }

}
