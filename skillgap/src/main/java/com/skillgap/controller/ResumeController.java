package com.skillgap.controller;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.skillgap.dto.ResumeResult;
import com.skillgap.service.ResumeAnalyzerService;

import ch.qos.logback.core.util.Loader;

@Controller
public class ResumeController {

    @Autowired
    private ResumeAnalyzerService resumeAnalyzerService;

    @GetMapping("/resume-analyzer")
    public String showPage() {

        return "resume-analyzer";
    }

    @PostMapping("/analyze-resume")
    public String analyzeResume(
            @RequestParam("resumeFile") MultipartFile file,
            Model model) {

        try {

            PDDocument document =
                    PDDocument.load(file.getInputStream());

            PDFTextStripper stripper =
                    new PDFTextStripper();

            String resumeText =
                    stripper.getText(document);

            document.close();

            ResumeResult result =
                    resumeAnalyzerService
                            .analyzeResume(resumeText);

            model.addAttribute("result", result);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "resume-analyzer";
    }
}