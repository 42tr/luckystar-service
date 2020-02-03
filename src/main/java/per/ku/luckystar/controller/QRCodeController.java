package per.ku.luckystar.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import per.ku.luckystar.qrcode.QRCodeUtil;

@RestController
@CrossOrigin
public class QRCodeController {

    @GetMapping("/getQRCode")
    public String getQRCode(String msg) throws Exception {
        return QRCodeUtil.getQRCode(msg);
    }
}
