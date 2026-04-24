package edu.wgu.d387_sample_code.internationalization;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

//B3a presentation TZ
@RestController
@CrossOrigin
@RequestMapping("/time")
public class TZConverterController {

    @Autowired
    private TZConverter TZConverter;

    @GetMapping("/presentation")
    public List<String>getConvertedTimes() {
        return TZConverter.getConvertedTimes();
    }

}
