package pers.ku.luckystar.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import pers.ku.luckystar.QRCode.QRCodeUtil;

@RestController
@CrossOrigin
public class QRCodeController {

    @GetMapping("/GetQRCode")
    public String get(String msg) throws Exception {
        return QRCodeUtil.getQRCode(msg);
    }
}
