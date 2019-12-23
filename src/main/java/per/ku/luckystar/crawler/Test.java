package per.ku.luckystar.crawler;

import com.alibaba.fastjson.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class Test {
    private String getHttpStr(String url){
        try {
            URL realUrl = new URL(url);
            HttpURLConnection connection = (HttpURLConnection) realUrl.openConnection();
            connection.setRequestProperty("accept", "*/*");
            connection.setRequestProperty("connection", "Keep-Alive");
            connection.setRequestProperty("user-agent", "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");
            // 建立实际的连接
            connection.connect();
            //请求成功
            if (connection.getResponseCode() == 200) {
                InputStream is = connection.getInputStream();
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                //10MB的缓存
                byte[] buffer = new byte[10485760];
                int len;
                while ((len = is.read(buffer)) != -1) {
                    baos.write(buffer, 0, len);
                }
                baos.close();
                is.close();
                return baos.toString();
            }
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public JSONObject getHttpJson(String url, int comefrom) {
        String jsonString = getHttpStr(url);
        return getJsonString(jsonString, comefrom);
    }

    public JSONObject getJsonString(String str, int comefrom) {
        JSONObject jo = null;
        if (comefrom == 1) {
            return JSONObject.parseObject(str);
        } else if (comefrom == 2) {
            int indexStart = 0;
            //字符处理
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == '(') {
                    indexStart = i;
                    break;
                }
            }
            String strNew = "";
            //分割字符串
            for (int i = indexStart + 1; i < str.length() - 1; i++) {
                strNew += str.charAt(i);
            }
            return JSONObject.parseObject(strNew);
        }
        return jo;
    }

    public Map<String, String> getLongzuLatestChapter(){
        String url = "http://longzu5.co/";
        String html = getHttpStr(url);
        Document document = Jsoup.parse(html);
        Element bookList = document.getElementsByClass("booklist").get(0);
        Element latestChapter = bookList.getElementsByTag("li").get(0).getElementsByTag("a").get(0);
        Map<String, String> map = new HashMap<>();
        map.put("title", latestChapter.attr("title"));
        map.put("href", latestChapter.attr("href"));
        return map;
    }

    public static void main(String[] args) {
        Map<String, String> map = new Test().getLongzuLatestChapter();
        System.out.println(map.get("title"));
        System.out.println(map.get("href"));
    }
}
