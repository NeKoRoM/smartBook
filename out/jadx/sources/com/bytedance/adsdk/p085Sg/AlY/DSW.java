package com.bytedance.adsdk.p085Sg.AlY;

import android.util.Pair;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DSW {
    private final InterfaceC5672wN YFl;

    public DSW(InterfaceC5672wN interfaceC5672wN) {
        this.YFl = interfaceC5672wN;
    }

    /* JADX INFO: renamed from: Sg */
    private File m56139Sg(String str) throws FileNotFoundException {
        File file = new File(YFl(), YFl(str, EnumC5670tN.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(YFl(), YFl(str, EnumC5670tN.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    private File YFl() {
        File fileYFl = this.YFl.YFl();
        if (fileYFl.isFile()) {
            fileYFl.delete();
        }
        if (!fileYFl.exists()) {
            fileYFl.mkdirs();
        }
        return fileYFl;
    }

    private static String YFl(String str, EnumC5670tN enumC5670tN, boolean z2) {
        StringBuilder sb = new StringBuilder("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z2 ? enumC5670tN.YFl() : enumC5670tN.f62951tN);
        return sb.toString();
    }

    @WorkerThread
    Pair<EnumC5670tN, InputStream> YFl(String str) {
        try {
            File fileM56139Sg = m56139Sg(str);
            if (fileM56139Sg == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileM56139Sg);
            EnumC5670tN enumC5670tN = fileM56139Sg.getAbsolutePath().endsWith(".zip") ? EnumC5670tN.ZIP : EnumC5670tN.JSON;
            fileM56139Sg.getAbsolutePath();
            return new Pair<>(enumC5670tN, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    File YFl(String str, InputStream inputStream, EnumC5670tN enumC5670tN) throws IOException {
        File file = new File(YFl(), YFl(str, enumC5670tN, true));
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

    void YFl(String str, EnumC5670tN enumC5670tN) {
        File file = new File(YFl(), YFl(str, enumC5670tN, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        file2.toString();
        if (zRenameTo) {
            return;
        }
        file.getAbsolutePath();
        file2.getAbsolutePath();
    }
}
