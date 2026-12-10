package com.group_ib.sdk;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.group_ib.sdk.h */
/* JADX INFO: loaded from: classes9.dex */
public final class C12542h {

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ boolean f94253r = true;

    /* JADX INFO: renamed from: a */
    public Context f94254a = null;

    /* JADX INFO: renamed from: b */
    public FileOutputStream f94255b = null;

    /* JADX INFO: renamed from: c */
    public String f94256c = null;

    /* JADX INFO: renamed from: d */
    public RandomAccessFile f94257d = null;

    /* JADX INFO: renamed from: e */
    public String f94258e = null;

    /* JADX INFO: renamed from: f */
    public RandomAccessFile f94259f = null;

    /* JADX INFO: renamed from: g */
    public long f94260g = 0;

    /* JADX INFO: renamed from: h */
    public final ByteBuffer f94261h = ByteBuffer.allocate(8);

    /* JADX INFO: renamed from: i */
    public final ByteBuffer f94262i = ByteBuffer.allocate(4);

    /* JADX INFO: renamed from: j */
    public File f94263j = null;

    /* JADX INFO: renamed from: k */
    public String f94264k = null;

    /* JADX INFO: renamed from: l */
    public long f94265l = 0;

    /* JADX INFO: renamed from: m */
    public long f94266m = PlaybackStateCompat.ACTION_PREPARE_FROM_URI;

    /* JADX INFO: renamed from: n */
    public long f94267n = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;

    /* JADX INFO: renamed from: o */
    public long f94268o = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;

    /* JADX INFO: renamed from: p */
    public String f94269p;

    /* JADX INFO: renamed from: q */
    public int f94270q;

    /* JADX INFO: renamed from: com.group_ib.sdk.h$a */
    /* JADX INFO: loaded from: classes10.dex */
    public class a implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.endsWith(".log") || str.endsWith(".cached");
        }
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.h$b */
    public class b implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.endsWith(".cached");
        }
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.h$c */
    /* JADX INFO: loaded from: classes14.dex */
    public class c implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.endsWith(".log") || str.endsWith(".cached");
        }
    }

    public C12542h(Context context, String str, int i3) {
        m89030c(context, str, i3);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m89028a(C12604v1 c12604v1) {
        String str;
        int i3;
        int iM89028a = 0;
        try {
            try {
                if (this.f94257d == null) {
                    String strM89035h = m89035h();
                    this.f94258e = strM89035h;
                    if (strM89035h == null) {
                        return 0;
                    }
                    this.f94260g = m89032e(this.f94258e + ".pos");
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.f94258e, "r");
                    this.f94257d = randomAccessFile;
                    randomAccessFile.seek(this.f94260g);
                }
                c12604v1.m89167a(4);
                if (this.f94257d.read(c12604v1.f94472a, c12604v1.f94473b, 4) == 4) {
                    byte[] bArr = c12604v1.f94472a;
                    if (bArr != null) {
                        int length = bArr.length;
                        int i4 = c12604v1.f94473b;
                        i3 = length - i4 < 4 ? 0 : ((bArr[i4] & 255) << 24) + ((bArr[i4 + 1] & 255) << 16) + ((bArr[i4 + 2] & 255) << 8) + (bArr[i4 + 3] & 255);
                    }
                    c12604v1.f94473b += 4;
                    if (i3 > 0 && i3 <= 102400) {
                        c12604v1.m89167a(i3);
                        if (this.f94257d.read(c12604v1.f94472a, c12604v1.f94473b, i3) == i3) {
                            c12604v1.f94473b += i3;
                            iM89028a = i3 + 4;
                        }
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            if (iM89028a == 0 && ((str = this.f94256c) == null || !this.f94258e.matches(str))) {
                m89031d(this.f94258e);
                this.f94258e = null;
                iM89028a = m89028a(c12604v1);
            }
            return iM89028a;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m89029b() {
        try {
            RandomAccessFile randomAccessFile = this.f94257d;
            if (randomAccessFile != null) {
                long filePointer = randomAccessFile.getFilePointer();
                if (!f94253r && this.f94259f == null) {
                    throw new AssertionError();
                }
                RandomAccessFile randomAccessFile2 = this.f94259f;
                if (randomAccessFile2 != null) {
                    randomAccessFile2.seek(0L);
                    this.f94261h.clear();
                    this.f94261h.putLong(filePointer);
                    this.f94259f.write(this.f94261h.array(), 0, 8);
                }
                this.f94260g = filePointer;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m89030c(Context context, String str, int i3) {
        boolean z2 = f94253r;
        if (!z2 && context == null) {
            throw new AssertionError();
        }
        if (!z2 && str == null) {
            throw new AssertionError();
        }
        this.f94254a = context;
        this.f94269p = str;
        this.f94270q = i3;
        this.f94268o = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        this.f94267n = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        this.f94266m = PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        File file = new File(this.f94254a.getCacheDir() + File.separator + "logs");
        this.f94263j = file;
        if (!file.exists() || !this.f94263j.isDirectory()) {
            this.f94263j.mkdirs();
        }
        this.f94264k = this.f94263j.getAbsolutePath();
    }

    /* JADX INFO: renamed from: d */
    public final void m89031d(String str) {
        if (!f94253r && str == null) {
            throw new AssertionError();
        }
        try {
            RandomAccessFile randomAccessFile = this.f94257d;
            if (randomAccessFile != null) {
                randomAccessFile.close();
                this.f94257d = null;
            }
            RandomAccessFile randomAccessFile2 = this.f94259f;
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
                this.f94259f = null;
            }
        } catch (Exception unused) {
        }
        try {
            File file = new File(str);
            long length = file.length();
            file.delete();
            this.f94267n -= length;
            new File(str + ".pos").delete();
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: e */
    public final long m89032e(String str) throws IOException {
        if (this.f94259f == null) {
            this.f94259f = new RandomAccessFile(new File(str), "rwd");
        }
        this.f94261h.clear();
        this.f94259f.seek(0L);
        if (this.f94259f.read(this.f94261h.array(), 0, 8) == 8) {
            return this.f94261h.getLong();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m89033f() {
        try {
            FileOutputStream fileOutputStream = this.f94255b;
            if (fileOutputStream != null) {
                fileOutputStream.close();
                this.f94255b = null;
            }
            File[] fileArrListFiles = this.f94263j.listFiles(new c());
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    if (!name.endsWith(".cached")) {
                        m89031d(name);
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m89034g(C12604v1 c12604v1) {
        if (c12604v1 != null) {
            try {
                if (!c12604v1.m89168b()) {
                    if (this.f94265l + ((long) c12604v1.f94473b) + 4 > this.f94266m) {
                        FileOutputStream fileOutputStream = this.f94255b;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                            this.f94255b = null;
                        }
                        this.f94265l = 0L;
                    }
                    long j3 = this.f94267n;
                    int i3 = c12604v1.f94473b;
                    if (j3 + ((long) i3) + 4 > this.f94268o) {
                        long j4 = (i3 << 1) + 4;
                        String strM89035h = m89035h();
                        while (this.f94267n + j4 > this.f94268o) {
                            if (strM89035h != null) {
                                m89031d(strM89035h);
                            }
                            strM89035h = m89035h();
                        }
                    }
                    if (this.f94255b == null) {
                        this.f94256c = this.f94264k + File.separator + this.f94269p + "." + System.currentTimeMillis() + ".log";
                        if (this.f94270q == 1) {
                            this.f94256c += ".cached";
                        }
                        this.f94255b = new FileOutputStream(new File(this.f94256c), true);
                        this.f94265l = 0L;
                    }
                    this.f94262i.clear();
                    this.f94262i.putInt(c12604v1.f94473b);
                    this.f94255b.write(this.f94262i.array());
                    this.f94255b.write(c12604v1.f94472a, 0, c12604v1.f94473b);
                    this.f94255b.flush();
                    long j5 = this.f94265l;
                    long j6 = c12604v1.f94473b + 4;
                    this.f94265l = j5 + j6;
                    this.f94267n += j6;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m89035h() {
        String name;
        File[] fileArrListFiles = this.f94263j.listFiles(new a());
        long j3 = 0;
        if (fileArrListFiles != null) {
            long j4 = Long.MAX_VALUE;
            name = null;
            for (File file : fileArrListFiles) {
                String name2 = file.getName();
                if (!name2.endsWith(".cached")) {
                    long jLastModified = file.lastModified();
                    long length = file.length() + j3;
                    if (jLastModified < j4) {
                        name = file.getName();
                        j4 = jLastModified;
                    }
                    j3 = length;
                } else if (!name2.startsWith(this.f94269p)) {
                    file.delete();
                }
            }
        } else {
            name = null;
        }
        this.f94267n = j3;
        if (name == null) {
            return null;
        }
        return this.f94264k + File.separator + name;
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m89036i() {
        try {
            if (this.f94270q == 2) {
                return;
            }
            this.f94270q = 2;
            File[] fileArrListFiles = this.f94263j.listFiles(new b());
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    if (name.startsWith(this.f94269p)) {
                        String str = this.f94256c;
                        boolean z2 = str != null && str.endsWith(name);
                        if (z2) {
                            FileOutputStream fileOutputStream = this.f94255b;
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                                this.f94255b = null;
                            }
                            this.f94256c = null;
                        }
                        String strSubstring = name.substring(0, name.length() - 7);
                        StringBuilder sb = new StringBuilder();
                        sb.append(this.f94264k);
                        String str2 = File.separator;
                        sb.append(str2);
                        sb.append(strSubstring);
                        if (!file.renameTo(new File(sb.toString()))) {
                            this.f94267n -= file.length();
                            file.delete();
                        }
                        if (z2) {
                            this.f94256c = this.f94264k + str2 + strSubstring;
                            this.f94255b = new FileOutputStream(new File(this.f94256c), true);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
