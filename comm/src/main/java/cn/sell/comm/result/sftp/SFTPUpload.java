package cn.sell.comm.result.sftp;

import com.jcraft.jsch.*;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.lang3.StringUtils;

import java.io.*;
import java.util.Properties;
import java.util.Vector;

/**
 * @ClasssName: SFTPUpload
 * @description: TODO sftp操作文件，进行文件的上传下载
 * @Auctior: limi
 * @Date: 2019/7/2415:15
 **/
@Log4j2
public class SFTPUpload {

    private final String host;
    private final int port;
    private final String username;
    private final String password;

    private static ChannelSftp sftp;

    private static SFTPUpload instance = null;

    private SFTPUpload(String host, int port, String username, String password) {
        this.host = host;
        this.port = port;
        this.username = username;
        this.password = password;
    }

    /**
     * 获取sftp链接
     */
    
    public static SFTPUpload getInstance(String host, int port, String username, String password) {
        if (instance == null) {
            instance = new SFTPUpload(host, port, username, password);
        }
        return instance;
    }

    /**
     * 连接sftp服务器
     *
     * @param host     主机
     * @param port     端口
     * @param username 用户名
     * @param password 密码
     * @return ChannelSftp sftp连接对象
     */
    public ChannelSftp connect(String host, int port, String username, String password) throws Exception {
        ChannelSftp sftp;
        try {
            JSch jsch = new JSch();
            Session sshSession = jsch.getSession(username, host, port);
            sshSession.setPassword(password);
            Properties sshConfig = new Properties();
            sshConfig.put("userauth.gssapi-with-mic", "no");
            sshConfig.put("StrictHostKeyChecking", "no");
            sshSession.setConfig(sshConfig);
            sshSession.connect();
            log.info("SFTP Session connected.");
            Channel channel = sshSession.openChannel("sftp");
            channel.connect();
            sftp = (ChannelSftp) channel;
            log.info("连接成功！Connected to " + host);
        } catch (Exception e) {
            log.info("连接失败！Connected to " + host);
            log.info(e);
            e.printStackTrace();
            throw new Exception(e.getMessage());
        }
        return sftp;
    }

    /**
     * 下载单个文件
     *
     * @param directory      ：远程下载目录(以路径符号结束)
     * @param remoteFileName FTP服务器文件名称 如：xxx.txt ||xxx.txt.zip
     * @param localFile      本地文件路径 如 D:\\xxx.txt
     * @return
     * @throws Exception
     */
    public File downloadFile(String directory, String remoteFileName, String localFile) throws Exception {
        log.info(">>>>>>>>FtpUtil-->downloadFile--sftp下载文件" + remoteFileName + "开始>>>>>>>>>>>>>");
        sftp = instance.connect(host, port, username, password);   //获取连接
        File file = null;
        OutputStream output = null;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            file = new File(localFile);
            if (file.getParentFile() != null && file.getParentFile().exists()) {
                log.info("删除文件夹：{}", file.getParent());
                file.getParentFile().delete();
                if (file.exists()) {
                    int i = localFile.lastIndexOf("/");
                    log.info("要删除的文件为：{}", localFile.substring(i + 1));
                    new File(localFile.substring(i + 1)).delete();
                }
            }
            log.info("开始创建文件夹：{}", file.getParent());
            file.getParentFile().mkdirs();
            log.info("开始创建文件：{}", file.getName());
            file.createNewFile();
            log.info("创建文件成功");
            sftp.cd(directory);
            log.info("--1");
            output = new FileOutputStream(file);
            log.info("--2");
            bufferedOutputStream = new BufferedOutputStream(output);
            log.info("--3");
            sftp.get(remoteFileName, bufferedOutputStream);
            log.info("===DownloadFile:" + remoteFileName + " success from sftp.");
        } catch (SftpException e) {
            if (e.toString().equals("No such file")) {
                log.info(">>>>>>>>FtpUtil-->downloadFile--ftp下载文件失败" + directory + remoteFileName + "不存在>>>>>>>>>>>>>");
                throw new Exception("FtpUtil-->downloadFile--ftp下载文件失败" + directory + remoteFileName + "不存在");
            }
            throw new Exception("ftp目录或者文件异常，检查ftp目录和文件" + e.getMessage());
        } catch (FileNotFoundException e) {
            throw new Exception("本地目录异常，请检查" + file.getPath() + e.getMessage());
        } catch (IOException e) {
            throw new Exception("创建本地文件失败" + file.getPath() + e.getMessage());
        } finally {
            disconnect();
            if (bufferedOutputStream != null) {
                try {
                    bufferedOutputStream.close();
                } catch (IOException e) {
                    throw new Exception("Close BufferedOutputStream error." + e.getMessage());
                }
            }
            if (output != null) {
                try {
                    output.close();
                } catch (IOException e) {
                    throw new Exception("Close FileOutputStream error." + e.getMessage());
                }
            }
        }
        log.info(">>>>>>>>FtpUtil-->downloadFile--ftp下载文件结束>>>>>>>>>>>>>");
        return file;
    }


    /**
     * 上传单个文件
     *
     * @param directory      ：远程上传目录(以路径符号结束)/data/wwwroot/ftpupload/sx/701000001460436/
     * @param uploadFilePath 要上传的文件 如：/data/wwwroot/ftpupload/SX_17_6360_20191101172443.tif
     * @param fileName       FTP服务器文件名称 如：701000001460436_01_f39bfd195d304d2ba7552ea0557b1edd.tif
     * @throws Exception
     */
    public void uploadFile(String directory, String uploadFilePath, String fileName)
            throws Exception {
        log.info(">>>>>>>>FtpUtil-->uploadFile--ftp上传文件开始>>>>>>>>>>>>>," +
                        "\n上传到服务器上的路径为：{}," +
                        "\n准备上传的文件：{}" +
                        "\n文件的新名称为：{}"
                , directory, uploadFilePath, fileName);
        log.info("host:{}\nport:{}\nusername:{}\npassword:{}", host, port, username, password);
        sftp = instance.connect(host, port, username, password);   //获取连接
        FileInputStream in = null;
        String pwd = sftp.pwd();
        createDir(directory);
        log.info("当前路径为：{}", pwd);
        File file = new File(uploadFilePath);
        try {
            in = new FileInputStream(file);
            sftp.put(in, fileName);
            log.info("上传完成");
        } catch (FileNotFoundException e) {
            log.info("文件不存在-->" + uploadFilePath);
            e.printStackTrace();
            throw new Exception("文件不存在-->" + uploadFilePath);
        } catch (SftpException e) {
            log.info("sftp异常-->" + e.getMessage());
            e.printStackTrace();
            throw new Exception("sftp异常-->" + e.getMessage());
        } finally {
            disconnect();
            if (in != null) {
                try {
                    in.close();
                } catch (IOException e) {
                    e.printStackTrace();
                    throw new Exception("Close stream error." + e.getMessage());
                }
            }
        }
        log.info(">>>>>>>>FtpUtil-->uploadFile--ftp上传文件结束>>>>>>>>>>>>>");
    }


    /**
     * 下载文件
     *
     * @param downloadFilePath 下载的文件完整目录
     * @param saveFile         存在本地的路径 + name
     */
    public File download(String downloadFilePath, String saveFile) {
        try {
            int i = downloadFilePath.lastIndexOf(File.separator);
            if (i == -1) {
                return null;
            }
            log.info("当前路径为：{}", sftp.pwd());
            File file = new File(saveFile.substring(i + 1));
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            sftp.get(downloadFilePath.substring(i + 1), fileOutputStream);
            fileOutputStream.close();
            return file;
        } catch (Exception e) {
            log.info(e);
            return null;
        } finally {
            disconnect();
        }
    }

    /**
     * 删除文件
     *
     * @param directory  要删除文件所在目录
     * @param deleteFile 要删除的文件
     */
    public void deleteFile(String directory, String deleteFile) {
        try {
            sftp.cd(directory);
            sftp.rm(deleteFile);
        } catch (Exception e) {
            log.info(e.getMessage());
        }
    }

    /**
     * 断开sftp连接
     */
    public void disconnect() {
        log.info("断开sftp连接");
        try {
            if (null != sftp) {
                sftp.getSession().disconnect();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (null != sftp) {
            sftp.quit();
            sftp.disconnect();
        }
    }

    // 创建目录
    public void createDir(String path) throws Exception {
        try {
            sftp.cd(path);
        } catch (SftpException e) {
            //捕获异常则说明此目录不存在，需要创建
            String[] dirs = path.split("/");
            //默认从第一层开始验证目录是否存在
            String tempPath = "";
            for (String dir : dirs) {
                if (!StringUtils.isNotBlank(dir)) {
                    continue;
                }
                tempPath += "/" + dir;
                try {
                    sftp.cd(tempPath);
                } catch (SftpException ex) {
                    log.info("创建目录" + tempPath, ex.getMessage());
                    try {
                        sftp.mkdir(tempPath);
                        sftp.cd(tempPath);
                    } catch (SftpException exc) {
                        log.info("创建目录" + tempPath + "失败", exc.getMessage());
                    }
                }
            }
            log.info("创建目录完成");
        }
    }

    /**
     * 列出目录下的文件
     *
     * @param directory 要列出的目录
     * @throws SftpException
     */
    public Vector<ChannelSftp.LsEntry> listFiles(String directory) throws SftpException {
        Vector ls = sftp.ls(directory);
        return ls;
    }

}
