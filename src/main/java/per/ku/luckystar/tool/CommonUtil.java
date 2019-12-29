package per.ku.luckystar.tool;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CommonUtil {
    public static String generateToken(String userCode){
        Date date = new Date();
        DateFormat df = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        String str = df.format(date);
        return DESUtil.getEncryptString(userCode+str);
    }
}
