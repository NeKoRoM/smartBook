package com.apm.insight.p030h;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import androidx.annotation.Nullable;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3975j;
import com.unity3d.services.UnityAdsConstants;
import dalvik.system.BaseDexClassLoader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.apm.insight.h.c */
/* JADX INFO: loaded from: classes.dex */
public class C3943c {

    /* JADX INFO: renamed from: a */
    private static List<String> f52109a = new ArrayList();

    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m44734a(Context context, String str, File file) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String strM44735a = m44735a(applicationInfo.sourceDir, str, file);
        if (strM44735a == null) {
            return null;
        }
        for (String str2 : applicationInfo.splitSourceDirs) {
            strM44735a = m44735a(str2, str, file);
            if (strM44735a == null) {
                return null;
            }
        }
        try {
            ClassLoader classLoader = C3943c.class.getClassLoader();
            while (!(classLoader instanceof BaseDexClassLoader) && classLoader.getParent() != null) {
                classLoader = classLoader.getParent();
            }
            if (!(classLoader instanceof BaseDexClassLoader)) {
                return strM44735a;
            }
            Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(classLoader);
            Field declaredField2 = obj.getClass().getDeclaredField("nativeLibraryDirectories");
            declaredField2.setAccessible(true);
            for (String str3 : (String[]) declaredField2.get(obj)) {
                File file2 = new File(str3, System.mapLibraryName(str));
                if (file2.exists()) {
                    C3973h.m44940a(file2, file);
                    C3975j.m44968a(file.getAbsolutePath(), 493);
                    return null;
                }
            }
            return "not_found";
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m44735a(String str, String str2, File file) {
        InputStream inputStream;
        ZipFile zipFile;
        String message;
        FileOutputStream fileOutputStream = null;
        try {
            zipFile = new ZipFile(new File(str), 1);
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("lib/");
                String str3 = Build.CPU_ABI;
                sb.append(str3);
                sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                sb.append(System.mapLibraryName(str2));
                ZipEntry entry = zipFile.getEntry(sb.toString());
                if (entry == null) {
                    int iIndexOf = str3.indexOf(45);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("lib/");
                    if (iIndexOf <= 0) {
                        iIndexOf = str3.length();
                    }
                    sb2.append(str3.substring(0, iIndexOf));
                    sb2.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                    sb2.append(System.mapLibraryName(str2));
                    String string = sb2.toString();
                    ZipEntry entry2 = zipFile.getEntry(string);
                    if (entry2 == null) {
                        message = "Library entry not found:" + string;
                        C3975j.m44967a((Closeable) null);
                        C3975j.m44967a((Closeable) null);
                        return message;
                    }
                    entry = entry2;
                }
                file.createNewFile();
                InputStream inputStream2 = zipFile.getInputStream(entry);
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i3 = inputStream2.read(bArr);
                            if (i3 <= 0) {
                                C3975j.m44968a(file.getAbsolutePath(), 493);
                                C3975j.m44967a(fileOutputStream2);
                                C3975j.m44967a(inputStream2);
                                C3975j.m44969a(zipFile);
                                return null;
                            }
                            fileOutputStream2.write(bArr, 0, i3);
                        }
                    } catch (Throwable th) {
                        fileOutputStream = fileOutputStream2;
                        inputStream = inputStream2;
                        th = th;
                        try {
                            message = th.getMessage();
                            C3975j.m44967a(fileOutputStream);
                            C3975j.m44967a(inputStream);
                            return message;
                        } finally {
                            C3975j.m44967a(fileOutputStream);
                            C3975j.m44967a(inputStream);
                            C3975j.m44969a(zipFile);
                        }
                    }
                } catch (Throwable th2) {
                    inputStream = inputStream2;
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            zipFile = null;
        }
    }
}
