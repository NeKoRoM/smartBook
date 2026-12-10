package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.utils.vc */
/* JADX INFO: loaded from: classes9.dex */
public class C6135vc {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.vc$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    static class AnonymousClass1 implements Comparator<File> {
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(File file, File file2) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.vc$YFl */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class YFl implements Comparator<File> {
        private YFl() {
        }

        /* synthetic */ YFl(AnonymousClass1 anonymousClass1) {
            this();
        }

        private int YFl(long j3, long j4) {
            if (j3 < j4) {
                return -1;
            }
            return j3 == j4 ? 0 : 1;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return YFl(file.lastModified(), file2.lastModified());
        }
    }

    public static byte[] AlY(File file) {
        FileInputStream fileInputStream;
        if (file != null && file.isFile() && file.exists() && file.canRead() && file.length() > 0) {
            try {
                long length = file.length();
                Long lValueOf = Long.valueOf(length);
                fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[lValueOf.intValue()];
                    if (fileInputStream.read(bArr) == length) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused) {
                        }
                        return bArr;
                    }
                } catch (Throwable unused2) {
                    if (fileInputStream != null) {
                    }
                    return null;
                }
            } catch (Throwable unused3) {
                fileInputStream = null;
            }
            try {
                fileInputStream.close();
            } catch (Throwable unused4) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    private static String m57514Sg(Context context) {
        File cacheDir;
        if (context == null || (cacheDir = context.getCacheDir()) == null) {
            return null;
        }
        return cacheDir.getPath();
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57515Sg(File file) throws IOException {
        if (file.exists()) {
            YoT.YFl("splashLoadAd", "update file modify time");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (file.setLastModified(jCurrentTimeMillis)) {
                return;
            }
            m57518wN(file);
            if (file.lastModified() < jCurrentTimeMillis) {
                new Date(file.lastModified()).toString();
                file.getAbsolutePath();
            }
        }
    }

    public static File YFl(Context context, boolean z2, String str) {
        String absolutePath = context.getCacheDir().getAbsolutePath();
        if (z2) {
            str = YFl(context) + "-" + str;
        }
        if (absolutePath != null) {
            String str2 = File.separator;
            if (!absolutePath.endsWith(str2)) {
                absolutePath = absolutePath + str2;
            }
        }
        File file = new File(absolutePath + str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File YFl(Context context, boolean z2, String str, String str2) {
        String strM57514Sg = m57514Sg(context);
        if (z2) {
            str = YFl(context) + "-" + str;
        }
        if (strM57514Sg != null) {
            String str3 = File.separator;
            if (!strM57514Sg.endsWith(str3)) {
                strM57514Sg = strM57514Sg + str3;
            }
        }
        String str4 = strM57514Sg + str;
        File file = new File(str4);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(str4, str2);
    }

    public static String YFl(Context context) {
        String strYFl = Wwa.YFl(context);
        return (TextUtils.isEmpty(strYFl) || !strYFl.contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) ? strYFl : strYFl.replace(StringUtils.PROCESS_POSTFIX_DELIMITER, "-");
    }

    public static List<File> YFl(File file) {
        LinkedList linkedList = new LinkedList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return linkedList;
        }
        List<File> listAsList = Arrays.asList(fileArrListFiles);
        Collections.sort(listAsList, new YFl(null));
        return listAsList;
    }

    /* JADX INFO: renamed from: tN */
    public static void m57516tN(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            try {
                file.delete();
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    m57516tN(file2);
                } else {
                    try {
                        file2.delete();
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
        try {
            file.delete();
        } catch (Throwable unused3) {
        }
    }

    /* JADX INFO: renamed from: vc */
    private static void m57517vc(File file) throws IOException {
        if (!file.delete() || !file.createNewFile()) {
            throw new IOException("Error recreate zero-size file ".concat(String.valueOf(file)));
        }
    }

    /* JADX INFO: renamed from: wN */
    private static void m57518wN(File file) throws IOException {
        RandomAccessFile randomAccessFile;
        long length = file.length();
        if (length == 0) {
            m57517vc(file);
            return;
        }
        try {
            randomAccessFile = new RandomAccessFile(file, "rwd");
            long j3 = length - 1;
            try {
                randomAccessFile.seek(j3);
                byte b3 = randomAccessFile.readByte();
                randomAccessFile.seek(j3);
                randomAccessFile.write(b3);
                randomAccessFile.close();
            } catch (Throwable unused) {
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            }
        } catch (Throwable unused2) {
            randomAccessFile = null;
        }
    }
}
