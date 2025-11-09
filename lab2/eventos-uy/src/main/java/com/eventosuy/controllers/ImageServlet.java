package com.eventosuy.controllers;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@WebServlet("/images/*")
public class ImageServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServletContext context = getServletContext();
        String pathInfo = request.getPathInfo(); // ej "/002.jpg"
        if (pathInfo == null || pathInfo.equals("/")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        // Evitar path traversal
        String filename = new File(pathInfo).getName();

        // 1) Intentar resources/img dentro del WAR: /resources/img/{filename}
        String resourcePath = "/resources/img/" + filename;
        InputStream is = context.getResourceAsStream(resourcePath);
        if (is != null) {
            sendStream(response, context, is, filename);
            return;
        }

        // 2) Intentar carpeta uploads dentro del contexto (getRealPath)
        String uploadPath = context.getRealPath("/uploads");
        if (uploadPath != null) {
            Path p = Paths.get(uploadPath, filename);
            if (Files.exists(p) && Files.isRegularFile(p)) {
                try (InputStream fis = new FileInputStream(p.toFile())) {
                    sendStream(response, context, fis, filename);
                    return;
                }
            }
        }

        // 4) Nada -> enviar placeholder desde resources (asegurate de tenerlo en /resources/img/)
        InputStream placeholder = context.getResourceAsStream("/resources/img/placeholder.jpg");
        if (placeholder != null) {
            sendStream(response, context, placeholder, "placeholder.jpg");
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void sendStream(HttpServletResponse response, ServletContext context,
                            InputStream in, String filename) throws IOException {
        try (InputStream is = in; OutputStream os = response.getOutputStream()) {
            String mime = context.getMimeType(filename);
            if (mime == null) mime = "application/octet-stream";
            response.setContentType(mime);
            // si es posible obtener tamaño:
            if (is.markSupported()) {
                // no intentamos setContentLength si no lo sabemos
            }
            in.transferTo(os);
        }
    }
}
