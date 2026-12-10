package com.airbnb.lottie.network;

import android.util.Pair;
import androidx.annotation.RestrictTo;
import com.airbnb.lottie.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public class NetworkCache {

    /* JADX INFO: renamed from: a */
    private final LottieNetworkCacheProvider f51657a;

    public NetworkCache(LottieNetworkCacheProvider lottieNetworkCacheProvider) {
        this.f51657a = lottieNetworkCacheProvider;
    }

    /* JADX INFO: renamed from: b */
    private static String m44139b(String str, FileExtension fileExtension, boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z2 ? fileExtension.m44138a() : fileExtension.f51656b);
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    private File m44140c(String str) {
        File file = new File(m44141d(), m44139b(str, FileExtension.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m44141d(), m44139b(str, FileExtension.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private File m44141d() {
        File fileMo43573a = this.f51657a.mo43573a();
        if (fileMo43573a.isFile()) {
            fileMo43573a.delete();
        }
        if (!fileMo43573a.exists()) {
            fileMo43573a.mkdirs();
        }
        return fileMo43573a;
    }

    /* JADX INFO: renamed from: a */
    Pair m44142a(String str) {
        try {
            File fileM44140c = m44140c(str);
            if (fileM44140c == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileM44140c);
            FileExtension fileExtension = fileM44140c.getAbsolutePath().endsWith(".zip") ? FileExtension.ZIP : FileExtension.JSON;
            Logger.m44307a("Cache hit for " + str + " at " + fileM44140c.getAbsolutePath());
            return new Pair(fileExtension, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    void m44143e(String str, FileExtension fileExtension) {
        File file = new File(m44141d(), m44139b(str, fileExtension, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        Logger.m44307a("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        Logger.m44309c("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
    }

    /* JADX INFO: renamed from: f */
    File m44144f(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(m44141d(), m44139b(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i3 = inputStream.read(bArr);
                    if (i3 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i3);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }
}
