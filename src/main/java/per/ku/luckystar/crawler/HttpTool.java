package per.ku.luckystar.crawler;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class HttpTool {
    private static Integer TIMEOUT = 60 * 1000;

    public static String getHttpStr(String url) {
        try {
            URL realUrl = new URL(url);
            HttpURLConnection connection = (HttpURLConnection) realUrl.openConnection();
            connection.setRequestProperty("accept", "*/*");
            connection.setRequestProperty("connection", "Keep-Alive");
            connection.setRequestProperty("user-agent",
                    "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");
            // 建立实际的连接
            connection.setConnectTimeout(TIMEOUT);// 连接主机的超时时间
            connection.setReadTimeout(TIMEOUT);// 从主机读取数据的超时时间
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

    public static String getHttpStrByGBK(String url) {
        try {
            URL realUrl = new URL(url);
            HttpURLConnection connection = (HttpURLConnection) realUrl.openConnection();
            connection.setRequestProperty("accept", "*/*");
            connection.setRequestProperty("connection", "Keep-Alive");
            connection.setRequestProperty("user-agent",
                    "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");
            // 建立实际的连接
            connection.setConnectTimeout(TIMEOUT);// 连接主机的超时时间
            connection.setReadTimeout(TIMEOUT);// 从主机读取数据的超时时间
            connection.connect();
            //请求成功
            if (connection.getResponseCode() == 200) {
                InputStreamReader isr = new InputStreamReader(connection.getInputStream(), "gbk");
                BufferedReader br = new BufferedReader(isr);
                String line;
                StringBuffer result = new StringBuffer();
                while (null != (line = br.readLine())) {
                    result.append(line);
                }
                br.close();
                isr.close();
                connection.disconnect();
                return result.toString();
            }
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public static String getHttpStrByGBK(String url, String data) {
        try {
            // 1. 获取访问地址URL
            URL realUrl = new URL(url);
            // 2. 创建HttpURLConnection对象
            HttpURLConnection connection = (HttpURLConnection) realUrl
                    .openConnection();
            /* 3. 设置请求参数等 */
            // 请求方式
            connection.setRequestMethod("POST");
            // 超时时间
            connection.setConnectTimeout(3000);
            // 设置是否输出
            connection.setDoOutput(true);
            // 设置是否读入
            connection.setDoInput(true);
            // 设置是否使用缓存
            connection.setUseCaches(false);
            // 设置此 HttpURLConnection 实例是否应该自动执行 HTTP 重定向
            connection.setInstanceFollowRedirects(true);
            // 设置使用标准编码格式编码参数的名-值对
            connection.setRequestProperty("Content-Type",
                    "application/x-www-form-urlencoded");
            // 避免防爬虫
            connection.setRequestProperty("User-Agent",
                    "ozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/79.0.3945.130 Safari/537.36");
            // 连接
            connection.setConnectTimeout(TIMEOUT);// 连接主机的超时时间
            connection.setReadTimeout(TIMEOUT);// 从主机读取数据的超时时间
            connection.connect();
            /* 4. 处理输入输出 */
            // 写入参数到请求中
            OutputStream out = connection.getOutputStream();
            out.write(data.getBytes());
            out.flush();
            out.close();

            // 从连接中读取响应信息
            StringBuilder msg = new StringBuilder();
            int code = connection.getResponseCode();
            if (code == 200) {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream(), "GBK"));
                String line;

                while ((line = reader.readLine()) != null) {
                    msg.append(line + "\n");
                }
                reader.close();
            }
            // 5. 断开连接
            connection.disconnect();

            // 处理结果
            return msg.toString();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}
