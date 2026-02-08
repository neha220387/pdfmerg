package com.pdf.pdfmerge.controller;

import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;

@RestController
@RequestMapping("/api/pdf")
@CrossOrigin("*")
public class PdfMergeController {

    @PostMapping("/merge")
    public ResponseEntity<byte[]> mergePdf(
            @RequestParam("pdf1") MultipartFile pdf1,
            @RequestParam("pdf2") MultipartFile pdf2) {

        try {
            PDFMergerUtility merger = new PDFMergerUtility();
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            merger.addSource(pdf1.getInputStream());
            merger.addSource(pdf2.getInputStream());
            merger.setDestinationStream(outputStream);
            merger.mergeDocuments(null);

            byte[] mergedPdf = outputStream.toByteArray();

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=merged.pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(mergedPdf);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
