package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import okio.Segment;

/* JADX INFO: renamed from: com.my.target.m1 */
/* JADX INFO: loaded from: classes10.dex */
public final class C17906m1 {

    /* JADX INFO: renamed from: b */
    public static final long f128513b = TimeUnit.DAYS.toMillis(7);

    /* JADX INFO: renamed from: c */
    public static final FilenameFilter f128514c = new FilenameFilter() { // from class: com.my.target.wc
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("mytrg_");
        }
    };

    /* JADX INFO: renamed from: d */
    public static final FilenameFilter f128515d = new FilenameFilter() { // from class: com.my.target.xc
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.endsWith(".mp4");
        }
    };

    /* JADX INFO: renamed from: e */
    public static volatile C17906m1 f128516e;

    /* JADX INFO: renamed from: a */
    public final File f128517a;

    public C17906m1(File file) {
        this.f128517a = file;
    }

    /* JADX INFO: renamed from: a */
    public static File m117289a(Context context) throws Exception {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            throw new Exception("can't get context cache dir");
        }
        File file = new File(cacheDir, "mytargetcache");
        if (!file.exists() && !file.mkdirs()) {
            throw new Exception("can't create mytarget cache dir");
        }
        if (file.isDirectory() && file.canWrite()) {
            return file;
        }
        throw new Exception("can't write to mytarget cache dir");
    }

    /* JADX INFO: renamed from: b */
    public static C17906m1 m117291b(Context context) {
        C17906m1 c17906m1 = f128516e;
        if (c17906m1 == null) {
            synchronized (C17906m1.class) {
                c17906m1 = f128516e;
                if (c17906m1 == null) {
                    try {
                        c17906m1 = new C17906m1(m117289a(context));
                        f128516e = c17906m1;
                    } catch (Exception e3) {
                        AbstractC17864ja.m117090c("DiskCache: unable to create cache dir: " + e3);
                        return null;
                    }
                }
            }
        }
        return c17906m1;
    }

    /* JADX INFO: renamed from: a */
    public final int m117293a(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[Segment.SIZE];
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, Segment.SIZE);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream, Segment.SIZE);
                int i3 = 0;
                while (true) {
                    try {
                        int i4 = bufferedInputStream.read(bArr, 0, Segment.SIZE);
                        if (i4 == -1) {
                            bufferedOutputStream.flush();
                            bufferedOutputStream.close();
                            bufferedInputStream.close();
                            return i3;
                        }
                        bufferedOutputStream.write(bArr, 0, i4);
                        i3 += i4;
                    } catch (Throwable th) {
                        try {
                            bufferedOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                bufferedInputStream.close();
                throw th4;
            }
        } catch (Throwable th5) {
            AbstractC17864ja.m117087a("DiskCache: Error - " + th5.getMessage());
            throw th5;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized Bitmap m117294a(String str) {
        String str2;
        try {
            m117306d();
            File fileM117298a = m117298a(str, ".img");
            if (!fileM117298a.exists()) {
                return null;
            }
            AbstractC17864ja.m117087a("DiskCache: Get image - " + fileM117298a.getPath());
            try {
                return BitmapFactory.decodeFile(fileM117298a.getAbsolutePath());
            } catch (OutOfMemoryError e3) {
                System.gc();
                AbstractC17864ja.m117090c("DiskCache: OutOfMemoryError, trying once again");
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 2;
                    return BitmapFactory.decodeFile(fileM117298a.getAbsolutePath(), options);
                } catch (OutOfMemoryError unused) {
                    str2 = "DiskCache: OutOfMemoryError, called twice - " + e3;
                    AbstractC17864ja.m117090c(str2);
                    return null;
                }
            } catch (Throwable th) {
                str2 = "DiskCache: exception - " + th;
                AbstractC17864ja.m117090c(str2);
                return null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized File m117295a(int i3, String str, boolean z2) {
        File fileM117298a;
        m117306d();
        fileM117298a = m117298a(Integer.toString(i3), ".json");
        AbstractC17864ja.m117087a("DiskCache: Save text - " + fileM117298a.getPath());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (fileM117298a.exists() && z2) {
            jCurrentTimeMillis = fileM117298a.lastModified();
        }
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileM117298a), StandardCharsets.UTF_8.newEncoder());
            try {
                outputStreamWriter.write(str);
                outputStreamWriter.close();
                if (!fileM117298a.setLastModified(jCurrentTimeMillis)) {
                    AbstractC17864ja.m117087a("DiskCache: Unable to set last modified to file - " + fileM117298a.getPath());
                }
                outputStreamWriter.close();
            } catch (Throwable th) {
                try {
                    outputStreamWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            AbstractC17864ja.m117090c("DiskCache: exception - " + th3);
            return null;
        }
        return fileM117298a;
    }

    /* JADX INFO: renamed from: a */
    public final File m117296a(InputStream inputStream, File file) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                m117293a(inputStream, fileOutputStream);
                fileOutputStream.close();
                return file;
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            AbstractC17864ja.m117090c("DiskCache: exception - " + th3);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized File m117297a(InputStream inputStream, String str) {
        File fileM117298a;
        m117306d();
        fileM117298a = m117298a(str, ".img");
        AbstractC17864ja.m117087a("DiskCache: Save image - " + fileM117298a.getPath());
        return m117296a(inputStream, fileM117298a);
    }

    /* JADX INFO: renamed from: a */
    public final File m117298a(String str, String str2) {
        return new File(this.f128517a.getAbsolutePath() + File.separator + ("mytrg_" + AbstractC17923n1.m117366c(str) + str2));
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m117299a(int i3, long j3) {
        m117306d();
        File fileM117298a = m117298a(Integer.toString(i3), ".json");
        if (!fileM117298a.exists()) {
            return null;
        }
        if (fileM117298a.isFile() && System.currentTimeMillis() - fileM117298a.lastModified() > j3) {
            AbstractC17864ja.m117087a("DiskCache: Remove expired file - " + fileM117298a.getPath());
            if (!fileM117298a.delete()) {
                AbstractC17864ja.m117087a("DiskCache: Unable to delete file - " + fileM117298a.getAbsolutePath());
            }
            return null;
        }
        AbstractC17864ja.m117087a("DiskCache: Get text - " + fileM117298a.getPath());
        try {
            FileInputStream fileInputStream = new FileInputStream(fileM117298a);
            try {
                StringBuilder sb = new StringBuilder();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, StandardCharsets.UTF_8));
                char[] cArr = new char[1024];
                while (true) {
                    int i4 = bufferedReader.read(cArr);
                    if (i4 == -1) {
                        break;
                    }
                    sb.append(new String(cArr, 0, i4));
                }
                if (sb.length() == 0) {
                    AbstractC17864ja.m117087a("DiskCache: Error - cache file is empty");
                    fileInputStream.close();
                    return null;
                }
                String string = sb.toString();
                fileInputStream.close();
                return string;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            AbstractC17864ja.m117090c("DiskCache: exception - " + th3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117300a() throws Exception {
        AbstractC17864ja.m117087a("DiskCache: cache dir was deleted during runtime, re-creating...");
        if (!this.f128517a.mkdirs()) {
            throw new Exception("can't re-create cache dir in runtime");
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized File m117301b(InputStream inputStream, String str) {
        File fileM117298a;
        m117306d();
        fileM117298a = m117298a(str, ".mp4");
        AbstractC17864ja.m117087a("DiskCache: Save video - " + fileM117298a.getPath());
        return m117296a(inputStream, fileM117298a);
    }

    /* JADX INFO: renamed from: b */
    public String m117302b(String str) {
        return m117303b(str, ".mp4");
    }

    /* JADX INFO: renamed from: b */
    public final synchronized String m117303b(String str, String str2) {
        m117306d();
        File fileM117298a = m117298a(str, str2);
        if (!fileM117298a.exists()) {
            return null;
        }
        AbstractC17864ja.m117087a("DiskCache: Get path - " + fileM117298a.getPath());
        try {
            return fileM117298a.getAbsolutePath();
        } catch (Throwable th) {
            AbstractC17864ja.m117090c("DiskCache: exception - " + th);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m117304b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f128517a.lastModified() <= f128513b) {
            return;
        }
        File[] fileArrListFiles = this.f128517a.listFiles(f128514c);
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile() && jCurrentTimeMillis - file.lastModified() > f128513b) {
                    AbstractC17864ja.m117087a("DiskCache: Remove expired file - " + file.getPath());
                    if (!file.delete()) {
                        AbstractC17864ja.m117087a("DiskCache: Unable to delete file - " + file.getAbsolutePath());
                    }
                }
            }
        }
        if (this.f128517a.setLastModified(jCurrentTimeMillis)) {
            return;
        }
        AbstractC17864ja.m117087a("DiskCache: Unable to set last modified to dir - " + this.f128517a.getAbsolutePath());
    }

    /* JADX INFO: renamed from: c */
    public final void m117305c() {
        File[] fileArrListFiles = this.f128517a.listFiles(f128515d);
        if (fileArrListFiles == null || fileArrListFiles.length < 10) {
            return;
        }
        Arrays.sort(fileArrListFiles, new Comparator() { // from class: com.my.target.vc
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            }
        });
        for (int length = fileArrListFiles.length - 1; length >= 10; length--) {
            String path = fileArrListFiles[length].getPath();
            AbstractC17864ja.m117087a("DiskCache: Remove redundant video - " + path);
            if (!fileArrListFiles[length].delete()) {
                AbstractC17864ja.m117087a("DiskCache: Unable to remove file - " + path);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m117306d() {
        try {
            if (!this.f128517a.exists()) {
                m117300a();
            } else {
                m117304b();
                m117305c();
            }
        } catch (Throwable th) {
            AbstractC17864ja.m117090c("DiskCache: exception - " + th);
        }
    }
}
