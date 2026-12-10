package net.lingala.zip4j.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.CRC32;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.progress.ProgressMonitor;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes3.dex */
public class CRCUtil {
    /* JADX INFO: renamed from: a */
    public static long m161541a(String str, ProgressMonitor progressMonitor) throws Throwable {
        if (!Zip4jUtil.m161581x(str)) {
            throw new ZipException("input file is null or empty, cannot calculate CRC for the file");
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                Zip4jUtil.m161561d(str);
                FileInputStream fileInputStream2 = new FileInputStream(new File(str));
                try {
                    byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
                    CRC32 crc32 = new CRC32();
                    while (true) {
                        int i3 = fileInputStream2.read(bArr);
                        if (i3 == -1) {
                            long value = crc32.getValue();
                            try {
                                fileInputStream2.close();
                                return value;
                            } catch (IOException unused) {
                                throw new ZipException("error while closing the file after calculating crc");
                            }
                        }
                        crc32.update(bArr, 0, i3);
                        if (progressMonitor != null) {
                            progressMonitor.m161494k(i3);
                            if (progressMonitor.m161487d()) {
                                progressMonitor.m161491h(3);
                                progressMonitor.m161492i(0);
                                try {
                                    fileInputStream2.close();
                                    return 0L;
                                } catch (IOException unused2) {
                                    throw new ZipException("error while closing the file after calculating crc");
                                }
                            }
                        }
                    }
                } catch (IOException e3) {
                    e = e3;
                    throw new ZipException(e);
                } catch (Exception e4) {
                    e = e4;
                    throw new ZipException(e);
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused3) {
                            throw new ZipException("error while closing the file after calculating crc");
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            e = e5;
        } catch (Exception e6) {
            e = e6;
        }
    }
}
