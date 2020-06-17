package cn.xyg.comm.file;

import cn.xyg.comm.util.DateUtil;
import lombok.extern.java.Log;
import lombok.extern.log4j.Log4j2;
import org.springframework.util.Assert;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.Iterator;
import java.util.UUID;

@Log4j2
public abstract class UploadFileUtil {

    /**
     * @param multiRequest
     * @param filePath     文件路径
     * @throws Exception
     */
    public final void uploadFile(MultipartHttpServletRequest multiRequest, String filePath) throws Exception {
        Assert.notNull(filePath, "filePath is not null；[文件路径不能为空]");
        long startTime = System.currentTimeMillis();
        //获取multiRequest 中所有的文件名
        Iterator iter = multiRequest.getFileNames();
        while (iter.hasNext()) {
            //一次遍历所有文件
            MultipartFile file = multiRequest.getFile(iter.next().toString());
            File newFile = this.createFile(file, filePath);
            saveMassage(newFile);
        }
        long endTime = System.currentTimeMillis();
        System.out.println("运行时间：" + String.valueOf(endTime - startTime) + "ms");
    }

    /**
     * 保存文件信息到数据库
     *
     * @param file
     * @return
     */
    public abstract Object saveMassage(File file);

    protected final File createFile(MultipartFile file, String filePath) throws IOException {
        InputStream inputStream = file.getInputStream();
        ImageInputStream iis = ImageIO.createImageInputStream(inputStream);
        Iterator<ImageReader> iters = ImageIO.getImageReaders(iis);
        if (!iters.hasNext()) {
            throw new RuntimeException("请上传图片!!!!!");
        }
        if (file != null) {
            String timeNow = DateUtil.formatDateTime(new Date(), "yyyyMMdd");
            String filename = file.getOriginalFilename();
            String ext = null;
            if (filename.contains(".")) {
                ext = filename.substring(filename.lastIndexOf("."));
            } else {
                ext = "";
            }
            String uuid = UUID.randomUUID().toString().replaceAll("-", "");
            String path = filePath + File.separator + timeNow + File.separator + uuid + ext;
            log.info("path:{}", path);
            File targetFile = new File(path);
            targetFile.getParentFile().mkdirs();
            targetFile.createNewFile();
            //上传
            file.transferTo(targetFile);
            return targetFile;
        }
        return null;
    }
}
