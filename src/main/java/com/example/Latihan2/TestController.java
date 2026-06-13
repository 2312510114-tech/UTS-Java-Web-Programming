package com.example.Latihan2; 

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @RequestMapping("/")
    @ResponseBody
    public String index() {
        // Kamu bisa mengganti data di bawah ini dengan biodata kamu sendiri
        String biodata = "<h1>Biodata Mahasiswa</h1>" +
                         "-----------------------------------<br>" +
                         "<b>Nama :</b> Nando Yan Pratama<br>" +
                         "<b>NIM  :</b> 231251014<br>" +
                         "<b>Jurusan :</b> Sistem Informasi<br>" +
                         "<b>Angkatan :</b> 2023<br>" +
                         "<b>Status :</b> Aktif<br>" +
                         "-----------------------------------";
        
        return biodata;
    }
}