package per.ku.luckystar.crawler;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import per.ku.luckystar.exception.LuckystarException;
import per.ku.luckystar.vo.ResultEnum;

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

    public static List<Map<String, String>> qryComicChapter(String comicId) {
        List<Map<String, String>> list = new ArrayList<>();

        String url = "https://comic.mkzcdn.com/chapter/?comic_id=" + comicId;
        String data = HttpTool.getHttpStr(url);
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

    public static String qryLatestComicChapter(String comicId) {
        String url = "https://comic.mkzcdn.com/chapter/?comic_id=" + comicId;
        String data = HttpTool.getHttpStr(url);
        JSONObject jsonObject = JSONObject.parseObject(data);
        if (jsonObject.get("code").equals("200")) {
            JSONArray datas = jsonObject.getJSONArray("data");
            JSONObject latestChapter = (JSONObject) datas.get(datas.size()-1);
            return (String) latestChapter.get("title");
        }

        return null;
    }

    public static Map<String, Object> qryChapterImages(String comicId, String chapterId) {
        String url = "https://www.mkzhan.com/" + comicId + "/" + chapterId + ".html";
        String html = HttpTool.getHttpStr(url);
        Document document = Jsoup.parse(html);
        int id = 0;
        Elements imgs = document.getElementsByClass("lazy-read");
        List<Map<String, String>> list = new ArrayList<>();
        for (Element img : imgs) {
            Map map = new HashMap();
            map.put("src", img.attr("data-src"));
            map.put("id", id++);
            list.add(map);
        }

        Map<String, Object> map = new HashMap<>();
        map.put("data", list);
        map.put("chapterId", chapterId);
        map.put("chapterName", document.getElementsByClass("last-crumb").get(0).text());
        return map;
    }

    public static Map<String, Object> qryChapterImagesBefore(String comicId, String chapterId) {
        List<Map<String, String>> list = qryComicChapter(comicId);
        String beforeChapterId = null, beforeChapterName=null;
        for (Map<String, String> stringStringMap : list) {
            if (stringStringMap.get("chapterId").equals(chapterId)) {
                break;
            }
            beforeChapterId = stringStringMap.get("chapterId");
            beforeChapterName = stringStringMap.get("title");
        }
        if (beforeChapterId==null)
            throw new LuckystarException(ResultEnum.FIRST_CHAPTER);

        Map<String, Object> map = qryChapterImages(comicId, beforeChapterId);
        map.put("chapterName", beforeChapterName);
        map.put("chapterId", beforeChapterId);
        return map;
    }

    public static Map<String, Object> qryChapterImagesAfter(String comicId, String chapterId) {
        List<Map<String, String>> list = qryComicChapter(comicId);
        String beforeChapterId = null, afterChapterId = null, afterChapterName = null;
        for (Map<String, String> stringStringMap : list) {
            if (chapterId.equals(beforeChapterId)) {
                afterChapterId = stringStringMap.get("chapterId");
                afterChapterName = stringStringMap.get("title");
                break;
            }
            beforeChapterId = stringStringMap.get("chapterId");
        }
        if (afterChapterId==null)
            throw new LuckystarException(ResultEnum.LAST_CHAPTER);

        Map<String, Object> map = qryChapterImages(comicId, afterChapterId);
        map.put("chapterName", afterChapterName);
        map.put("chapterId", afterChapterId);
        return map;
    }

    public static List<Map<String, String>> searchComic(String comicName) {
        List<Map<String, String>> list = new ArrayList<>();

        String url = "https://www.mkzhan.com/search/?keyword=" + comicName;
        String html = HttpTool.getHttpStr(url);
        Document document = Jsoup.parse(html);
        Elements elements = document.getElementsByClass("common-comic-item");
        for (Element element : elements) {
            Map<String, String> map = new HashMap<>();
            map.put("comicId", element.attr("data-cid"));
            Element comic = element.getElementsByTag("img").get(0);
            map.put("src", comic.attr("data-src"));
            map.put("name", comic.attr("alt"));
            Element latestChapter = element.getElementsByClass("hl").get(0);
            map.put("latestChapterId", latestChapter.attr("href"));
            map.put("latestChapter", latestChapter.text());
            list.add(map);
        }

        return list;
    }

}
