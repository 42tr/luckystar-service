package per.ku.luckystar.crawler;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import per.ku.luckystar.exception.LuckystarException;
import per.ku.luckystar.tool.CommonUtil;
import per.ku.luckystar.vo.ResultEnum;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.*;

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

    public static List<Map<String, String>> qryComicChapter(String comicId, String starSource) {
        if (starSource.equals("MKZ")) {
            return qryComicChapterInMKZ(comicId);
        } else if (starSource.equals("AL")) {
            return qryComicChapterInAL(comicId);
        } if (starSource.equals("FZDM")) {
            return qryComicChapterInFZDM(comicId);
        }

        return null;
    }


    public static List<Map<String, String>> qryComicChapterInFZDM(String comicId) {
        List<Map<String, String>> list = new ArrayList<>();

        String url = "https://manhua.fzdm.com/" + comicId;
        String html = HttpTool.getHttpStr(url);
        Document document = Jsoup.parse(html);
        Elements chapters = document.getElementsByClass("pure-u-1-2");
        for (Element chapter : chapters) {
            Element chapterInfo = chapter.getElementsByTag("a").get(0);
            Map<String, String> map = new HashMap<>();
            map.put("chapterId", chapterInfo.attr("href"));
            map.put("title", chapterInfo.attr("title"));
            list.add(map);
        }
        Collections.reverse(list);
        return list;
    }

    public static List<Map<String, String>> qryComicChapterInAL(String comicId) {
        List<Map<String, String>> list = new ArrayList<>();

        String url = "http://www.alimanhua.com/manhua/" + comicId;
        String html = HttpTool.getHttpStrByGBK(url);
        Document document = Jsoup.parse(html);
        Element chapterList = document.getElementById("play_0");
        Elements chapters = chapterList.getElementsByTag("a");
        for (Element chapter : chapters) {
            Map<String, String> map = new HashMap<>();
            map.put("chapterId", chapter.attr("href"));
            map.put("title", chapter.attr("title"));
            list.add(map);
        }
        Collections.reverse(list);
        return list;
    }

    public static List<Map<String, String>> qryComicChapterInMKZ(String comicId) {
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

    public static String qryLatestComicChapter(String comicId, String starSourceCode) {
        if (starSourceCode.equals("MKZ")) {
            return qryLatestComicChapterInMKZ(comicId);
        } else if (starSourceCode.equals("AL")) {
            return qryLatestComicChapterInAL(comicId);
        } else if (starSourceCode.equals("FZDM")) {
            return qryLatestComicChapterInFZDM(comicId);
        }
        return null;
    }

    public static String qryLatestComicChapterInFZDM(String comicId) {
        String url = "https://manhua.fzdm.com/" + comicId;
        String html = HttpTool.getHttpStr(url);
        Document document = Jsoup.parse(html);
        Element chapter = document.getElementsByClass("pure-u-1-2").get(0).getElementsByTag("a").get(0);
        return chapter.attr("title");
    }

    public static String qryLatestComicChapterInAL(String comicId) {
        String url = "http://www.alimanhua.com/manhua/" + comicId;
        String html = HttpTool.getHttpStrByGBK(url);
        Document document = Jsoup.parse(html);
        Element chapterList = document.getElementById("play_0");
        Element latestChapter = chapterList.getElementsByTag("a").get(0);
        return latestChapter.attr("title");
    }


    public static String qryLatestComicChapterInMKZ(String comicId) {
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

    public static Map<String, Object> qryChapterImages(String comicId, String chapterId, String starSourceCode) {
        if (starSourceCode.equals("MKZ")) {
            return qryChapterImagesInMKZ(comicId, chapterId);
        } else if (starSourceCode.equals("AL")) {
            return qryChapterImagesInAL(comicId, chapterId);
        } else if (starSourceCode.equals("FZDM")) {
            return qryChapterImagesInFZDM(comicId, chapterId);
        }

        return null;
    }

    public static Map<String, Object> qryChapterImagesInFZDM(String comicId, String chapterId) {
        String url = "https://manhua.fzdm.com/" + comicId + chapterId;
        String suffix = "";
        int id = 0;

        List<Map<String, String>> list = new ArrayList<>();
        a:
        while (true) {
            String html = HttpTool.getHttpStr(url + suffix);
            Document document = Jsoup.parse(html);
            Map<String, String> map = new HashMap<>();
            String imgUrl = "http://" + CommonUtil.regex(html, "(mhss=\")([0-9a-zA-Z./]+)(\")", 2)
                    + "/" + CommonUtil.regex(html, "(mhurl=\")([0-9a-zA-Z./]+)(\")", 2);
            System.out.println(imgUrl);
            map.put("src", imgUrl);
            map.put("id", String.valueOf(id++));
            list.add(map);
            Elements elements = document.getElementsByClass("pure-button-primary");
            for (Element element : elements) {
                if (element.text().equals("下一页")) {
                    suffix = element.attr("href");
                    continue a;
                }
            }
            break;
        }

        Map<String, Object> map = new HashMap<>();
        map.put("data", list);
        map.put("chapterId", chapterId);
        map.put("chapterName", chapterId);
        return map;
    }

    public static Map<String, Object> qryChapterImagesInAL(String comicId, String chapterId) {
        String url = "http://m.alimanhua.com/" + chapterId;
        String html = HttpTool.getHttpStrByGBK(url);
        Document document = Jsoup.parse(html);
        String cp = CommonUtil.regex(html, "(cp=\")(\\w+=*)(\";)", 2);
        String js = "function base64decode(str){var base64EncodeChars=\"ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/\";" +
                "var base64DecodeChars=new Array(-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,62,-1,-1,-1,63,52,53,54,55,56,57,58,59,60,61,-1,-1,-1,-1,-1,-1,-1,0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,-1,-1,-1,-1,-1,-1,26,27,28,29,30,31,32,33,34,35,36,37,38,39,40,41,42,43,44,45,46,47,48,49,50,51,-1,-1,-1,-1,-1);" +
                "var c1,c2,c3,c4;var i,len,out;len=str.length;i=0;out=\"\";while(i<len){do{c1=base64DecodeChars[str.charCodeAt(i++)&255]}while(i<len&&c1==-1);if(c1==-1){break}do{c2=base64DecodeChars[str.charCodeAt(i++)&255]}while(i<len&&c2==-1);if(c2==-1){break}out+=String.fromCharCode((c1<<2)|((c2&48)>>4));do{c3=str.charCodeAt(i++)&255;if(c3==61){return out}c3=base64DecodeChars[c3]}while(i<len&&c3==-1);" +
                "if(c3==-1){break}out+=String.fromCharCode(((c2&15)<<4)|((c3&60)>>2));do{c4=str.charCodeAt(i++)&255;if(c4==61){return out}c4=base64DecodeChars[c4]}while(i<len&&c4==-1);if(c4==-1){break}out+=String.fromCharCode(((c3&3)<<6)|c4)}return out};\n" +
                "cp=\"" + cp + "\";\neval(base64decode(cp).slice(4));";
        String imageStr = CommonUtil.excuteJs(js);
        List<String> images = CommonUtil.regexList(imageStr, "(')([a-zA-Z0-9/.]*)(')", 2);
        int id = 0;
        List<Map<String, String>> list = new ArrayList<>();
        for (String image : images) {
            Map map = new HashMap();
            map.put("src", "http://res.img.220012.net/" + image);
            map.put("id", id++);
            list.add(map);
        }

        Map<String, Object> map = new HashMap<>();
        map.put("data", list);
        map.put("chapterId", chapterId);
        Element title = document.getElementById("mangaTitle");
        String titleStr = title.text();
        String comicName = title.getElementsByTag("a").text();
        map.put("chapterName", titleStr.substring(comicName.length()));
        return map;
    }

    public static Map<String, Object> qryChapterImagesInMKZ(String comicId, String chapterId) {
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

    public static Map<String, Object> qryChapterImagesBefore(String comicId, String chapterId, String starSourceCode) {
        List<Map<String, String>> list = qryComicChapter(comicId, starSourceCode);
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

        Map<String, Object> map = qryChapterImages(comicId, beforeChapterId, starSourceCode);
        map.put("chapterName", beforeChapterName);
        map.put("chapterId", beforeChapterId);
        return map;
    }

    public static Map<String, Object> qryChapterImagesAfter(String comicId, String chapterId, String starSourceCode) {
        List<Map<String, String>> list = qryComicChapter(comicId, starSourceCode);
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

        Map<String, Object> map = qryChapterImages(comicId, afterChapterId, starSourceCode);
        map.put("chapterName", afterChapterName);
        map.put("chapterId", afterChapterId);
        return map;
    }

    public static List<Map<String, String>> searchComic(String comicName) {
        List<Map<String, String>> mkzList = searchComicInMKZ(comicName);
        List<Map<String, String>> alList = searchComicInAL(comicName);
        alList.addAll(mkzList);
        return alList;
    }

    public static List<Map<String, String>> searchComicInMKZ(String comicName) {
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
            map.put("starSource", "漫客栈");
            map.put("starSourceCode", "MKZ");
            list.add(map);
        }

        return list;
    }

    public static List<Map<String, String>>  searchComicInAL(String comicName) {
        List<Map<String, String>> list = new ArrayList<>();

        String url = "http://www.alimanhua.com/e/search/index.php";
        String params;
        try {
            params = "orderby=1&myorder=1&tbname=mh&tempid=3&show=title%2Cplayer%2Cplayadmin%2Cbieming%2Cpinyin&keyboard="
                + URLEncoder.encode(comicName, "GBK")
                + "&Submit=%E6%90%9C%E7%B4%A2%E6%BC%AB%E7%94%BB";
        } catch (UnsupportedEncodingException e) {
            params = "";
        }

        String html = HttpTool.getHttpStrByGBK(url, params);
        Document document = Jsoup.parse(html);
        Element element = document.getElementById("dmList");
        if (element != null) {
            Elements comics = element.getElementsByTag("li");
            for (Element comic : comics) {
                Map<String, String> map = new HashMap<>();
                String href = comic.getElementsByClass("pic").get(0).attr("href");
                map.put("comicId", CommonUtil.regex(href, "(/manhua/)(\\d+)", 2));
                Element img = element.getElementsByTag("img").get(0);
                map.put("src", img.attr("_src"));
                map.put("name", img.attr("alt"));
                Element chapter = comic.getElementsByClass("yellow").get(0);
                map.put("latestChapterId", " ");
                map.put("latestChapter", chapter.text());
                map.put("starSource", "阿狸漫画");
                map.put("starSourceCode", "AL");
                list.add(map);
            }
        }

        return list;
    }


}
