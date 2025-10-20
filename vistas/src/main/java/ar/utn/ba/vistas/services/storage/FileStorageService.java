package ar.utn.ba.vistas.services.storage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class FileStorageService {

    private final Path rootDir;

    public FileStorageService(@Value("${uploads.dir:uploads}") String uploadsDir) throws IOException {
        this.rootDir = Paths.get(uploadsDir).toAbsolutePath().normalize();
        Files.createDirectories(this.rootDir);
    }

    public StoredMedia store(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) return null;

        String original = StringUtils.cleanPath(file.getOriginalFilename() != null ? file.getOriginalFilename() : "archivo");
        String safeBase = original.replaceAll("[^a-zA-Z0-9._-]", "_");
        String ext = "";
        int dot = safeBase.lastIndexOf('.');
        if (dot >= 0) ext = safeBase.substring(dot);

        String unique = UUID.randomUUID().toString() + ext;

        Path target = rootDir.resolve(unique);
        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

        String contentType = file.getContentType() != null ? file.getContentType().toLowerCase(Locale.ROOT) : "";
        String tipo = contentType.startsWith("image/") ? "IMAGEN" : contentType.startsWith("video/") ? "VIDEO" : contentType.startsWith("audio/") ? "AUDIO" : "OTRO";

        String publicUrl = "/uploads/" + unique;
        return new StoredMedia(tipo, publicUrl, safeBase);
    }

    public List<StoredMedia> storeAll(MultipartFile[] files) throws IOException {
        List<StoredMedia> list = new ArrayList<>();
        if (files == null) return list;
        for (MultipartFile f : files) {
            StoredMedia sm = store(f);
            if (sm != null) list.add(sm);
        }
        return list;
    }
}
