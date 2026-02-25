package team.glhf.nev.controller;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import team.glhf.nev.enumeration.HttpCodeEnum;
import team.glhf.nev.exception.NevException;

import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Resource controller for web application
 *
 * @author Steveny
 * @since 2023/1/28
 */
@RestController
@RequestMapping("/resources")
public class ResourceController {

    @GetMapping("/{fileName:.+}")
    public void getStatic(@PathVariable String fileName, HttpServletResponse response) {
        // 清理非法字符
        String safeFileName = FileUtil.cleanInvalid(fileName);
        String resourceBasePath = "/home/ubuntu/resources/";
        String fullPath = FileUtil.normalize(resourceBasePath + safeFileName);
        if (!fullPath.startsWith(FileUtil.normalize(resourceBasePath))
                || !FileUtil.exist(fullPath) || FileUtil.isDirectory(fullPath)) {
            throw new NevException(HttpCodeEnum.REQUEST_ERROR);
        }

        InputStream inputStream = null;
        ServletOutputStream outputStream = null;
        try {
            String mimeType = FileUtil.getMimeType(fullPath);
            response.setContentType(mimeType != null ? mimeType : MediaType.APPLICATION_OCTET_STREAM_VALUE);
            // 解决中文文件名乱码
            response.setHeader("Content-Disposition",
                    "inline; filename=\"" + URLEncoder.encode(safeFileName, StandardCharsets.UTF_8) + "\"");
            response.setCharacterEncoding(StandardCharsets.UTF_8.name());

            inputStream = FileUtil.getInputStream(fullPath);
            outputStream = response.getOutputStream();
            IoUtil.copy(inputStream, outputStream);
            outputStream.flush();
        } catch (Exception e) {
            throw new NevException(HttpCodeEnum.REQUEST_ERROR);
        } finally {
            IoUtil.close(inputStream);
            IoUtil.close(outputStream);
        }
    }
}