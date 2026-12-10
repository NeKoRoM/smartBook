package com.bytedance.sdk.component.p138wN.p140tN.YFl.YFl;

import android.util.Log;
import com.bytedance.sdk.component.p138wN.p140tN.p143tN.C6215Sg;
import com.json.C14170v8;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class YFl implements Closeable {
    static final Pattern YFl = Pattern.compile("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: tN */
    public static final OutputStream f64837tN = new OutputStream() { // from class: com.bytedance.sdk.component.wN.tN.YFl.YFl.YFl.2
        @Override // java.io.OutputStream
        public void write(int i3) throws IOException {
        }
    };
    private final File AlY;
    private final File DSW;
    private long NjR;

    /* JADX INFO: renamed from: Sg */
    final ExecutorService f64840Sg;
    private Writer YoT;

    /* JADX INFO: renamed from: nc */
    private final int f64843nc;
    private int pDU;
    private final int qsH;

    /* JADX INFO: renamed from: vc */
    private final File f64844vc;

    /* JADX INFO: renamed from: wN */
    private final File f64845wN;

    /* JADX INFO: renamed from: eT */
    private long f64841eT = 0;

    /* JADX INFO: renamed from: GA */
    private final LinkedHashMap<String, C6210Sg> f64839GA = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: EH */
    private long f64838EH = -1;
    private long rkt = 0;

    /* JADX INFO: renamed from: lG */
    private final Callable<Void> f64842lG = new Callable<Void>() { // from class: com.bytedance.sdk.component.wN.tN.YFl.YFl.YFl.1
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (YFl.this) {
                try {
                    if (YFl.this.YoT == null) {
                        return null;
                    }
                    YFl.this.qsH();
                    if (YFl.this.m57749vc()) {
                        YFl.this.m57751wN();
                        YFl.this.pDU = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.YFl.YFl.YFl$Sg */
    /* JADX INFO: loaded from: classes3.dex */
    private final class C6210Sg {
        private boolean AlY;

        /* JADX INFO: renamed from: Sg */
        private final String f64846Sg;

        /* JADX INFO: renamed from: tN */
        private final long[] f64847tN;

        /* JADX INFO: renamed from: vc */
        private long f64848vc;

        /* JADX INFO: renamed from: wN */
        private C28289YFl f64849wN;

        private C6210Sg(String str) {
            this.f64846Sg = str;
            this.f64847tN = new long[YFl.this.f64843nc];
        }

        /* JADX INFO: renamed from: Sg */
        private IOException m57756Sg(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void YFl(String[] strArr) throws IOException {
            if (strArr.length != YFl.this.f64843nc) {
                throw m57756Sg(strArr);
            }
            for (int i3 = 0; i3 < strArr.length; i3++) {
                try {
                    this.f64847tN[i3] = Long.parseLong(strArr[i3]);
                } catch (NumberFormatException unused) {
                    throw m57756Sg(strArr);
                }
            }
        }

        /* JADX INFO: renamed from: Sg */
        public File m57760Sg(int i3) {
            return new File(YFl.this.AlY, this.f64846Sg + "." + i3 + ".tmp");
        }

        public File YFl(int i3) {
            return new File(YFl.this.AlY, this.f64846Sg + "." + i3);
        }

        public String YFl() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j3 : this.f64847tN) {
                sb.append(' ');
                sb.append(j3);
            }
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.YFl.YFl.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes14.dex */
    public final class C28289YFl {
        private boolean AlY;

        /* JADX INFO: renamed from: Sg */
        private final C6210Sg f64850Sg;

        /* JADX INFO: renamed from: tN */
        private final boolean[] f64851tN;

        /* JADX INFO: renamed from: wN */
        private boolean f64852wN;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.YFl.YFl.YFl$YFl$YFl, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes10.dex */
        private class C28290YFl extends FilterOutputStream {
            private C28290YFl(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    C28289YFl.this.AlY = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    C28289YFl.this.AlY = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i3) {
                try {
                    ((FilterOutputStream) this).out.write(i3);
                } catch (IOException unused) {
                    C28289YFl.this.AlY = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i3, int i4) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i3, i4);
                } catch (IOException unused) {
                    C28289YFl.this.AlY = true;
                }
            }
        }

        private C28289YFl(C6210Sg c6210Sg) {
            this.f64850Sg = c6210Sg;
            this.f64851tN = c6210Sg.AlY ? null : new boolean[YFl.this.f64843nc];
        }

        /* JADX INFO: renamed from: Sg */
        public void m57762Sg() throws IOException {
            YFl.this.YFl(this, false);
        }

        public OutputStream YFl(int i3) throws IOException {
            FileOutputStream fileOutputStream;
            C28290YFl c28290YFl;
            if (i3 < 0 || i3 >= YFl.this.f64843nc) {
                throw new IllegalArgumentException("Expected index " + i3 + " to be greater than 0 and less than the maximum value count of " + YFl.this.f64843nc);
            }
            synchronized (YFl.this) {
                try {
                    if (this.f64850Sg.f64849wN != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f64850Sg.AlY) {
                        this.f64851tN[i3] = true;
                    }
                    File fileM57760Sg = this.f64850Sg.m57760Sg(i3);
                    try {
                        fileOutputStream = new FileOutputStream(fileM57760Sg);
                    } catch (FileNotFoundException unused) {
                        YFl.this.AlY.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileM57760Sg);
                        } catch (FileNotFoundException unused2) {
                            return YFl.f64837tN;
                        }
                    }
                    c28290YFl = new C28290YFl(fileOutputStream);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c28290YFl;
        }

        public void YFl() throws IOException {
            if (this.AlY) {
                YFl.this.YFl(this, false);
                YFl.this.m57755tN(this.f64850Sg.f64846Sg);
            } else {
                YFl.this.YFl(this, true);
            }
            this.f64852wN = true;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.YFl.YFl.YFl$tN */
    /* JADX INFO: loaded from: classes6.dex */
    public final class C6211tN implements Closeable {
        private final InputStream[] AlY;

        /* JADX INFO: renamed from: Sg */
        private final String f64853Sg;

        /* JADX INFO: renamed from: tN */
        private final long f64854tN;

        /* JADX INFO: renamed from: wN */
        private final long[] f64855wN;

        private C6211tN(String str, long j3, InputStream[] inputStreamArr, long[] jArr) {
            this.f64853Sg = str;
            this.f64854tN = j3;
            this.AlY = inputStreamArr;
            this.f64855wN = jArr;
        }

        public InputStream YFl(int i3) {
            return this.AlY[i3];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.AlY) {
                C6215Sg.YFl(inputStream);
            }
        }
    }

    private YFl(File file, int i3, int i4, long j3, ExecutorService executorService) {
        this.AlY = file;
        this.qsH = i3;
        this.f64845wN = new File(file, "journal");
        this.f64844vc = new File(file, "journal.tmp");
        this.DSW = new File(file, "journal.bkp");
        this.f64843nc = i4;
        this.NjR = j3;
        this.f64840Sg = executorService;
    }

    private void AlY() throws IOException {
        YFl(this.f64844vc);
        Iterator<C6210Sg> it = this.f64839GA.values().iterator();
        while (it.hasNext()) {
            C6210Sg next = it.next();
            int i3 = 0;
            if (next.f64849wN == null) {
                while (i3 < this.f64843nc) {
                    this.f64841eT += next.f64847tN[i3];
                    i3++;
                }
            } else {
                next.f64849wN = null;
                while (i3 < this.f64843nc) {
                    YFl(next.YFl(i3));
                    YFl(next.m57760Sg(i3));
                    i3++;
                }
                it.remove();
            }
        }
    }

    private void AlY(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i3 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i3);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i3);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f64839GA.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i3, iIndexOf2);
        }
        C6210Sg c6210Sg = this.f64839GA.get(strSubstring);
        if (c6210Sg == null) {
            c6210Sg = new C6210Sg(strSubstring);
            this.f64839GA.put(strSubstring, c6210Sg);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            c6210Sg.AlY = true;
            c6210Sg.f64849wN = null;
            c6210Sg.YFl(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            c6210Sg.f64849wN = new C28289YFl(c6210Sg);
        } else if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    private void DSW() {
        if (this.YoT == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private synchronized C28289YFl YFl(String str, long j3) throws IOException {
        DSW();
        m57752wN(str);
        C6210Sg c6210Sg = this.f64839GA.get(str);
        if (j3 != -1 && (c6210Sg == null || c6210Sg.f64848vc != j3)) {
            return null;
        }
        if (c6210Sg == null) {
            c6210Sg = new C6210Sg(str);
            this.f64839GA.put(str, c6210Sg);
        } else if (c6210Sg.f64849wN != null) {
            return null;
        }
        C28289YFl c28289YFl = new C28289YFl(c6210Sg);
        c6210Sg.f64849wN = c28289YFl;
        this.YoT.write("DIRTY " + str + '\n');
        this.YoT.flush();
        return c28289YFl;
    }

    public static YFl YFl(File file, int i3, int i4, long j3, ExecutorService executorService) throws IOException {
        if (j3 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i4 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                YFl(file2, file3, false);
            }
        }
        YFl yFl = new YFl(file, i3, i4, j3, executorService);
        if (yFl.f64845wN.exists()) {
            try {
                yFl.m57746tN();
                yFl.AlY();
                return yFl;
            } catch (IOException e3) {
                Log.w("DiskLruCache ", file + " is corrupt: " + e3.getMessage() + ", removing");
                yFl.m57754Sg();
            }
        }
        file.mkdirs();
        YFl yFl2 = new YFl(file, i3, i4, j3, executorService);
        yFl2.m57751wN();
        return yFl2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void YFl(C28289YFl c28289YFl, boolean z2) throws IOException {
        C6210Sg c6210Sg = c28289YFl.f64850Sg;
        if (c6210Sg.f64849wN != c28289YFl) {
            throw new IllegalStateException();
        }
        if (z2 && !c6210Sg.AlY) {
            for (int i3 = 0; i3 < this.f64843nc; i3++) {
                if (!c28289YFl.f64851tN[i3]) {
                    c28289YFl.m57762Sg();
                    throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i3)));
                }
                if (!c6210Sg.m57760Sg(i3).exists()) {
                    c28289YFl.m57762Sg();
                    return;
                }
            }
        }
        for (int i4 = 0; i4 < this.f64843nc; i4++) {
            File fileM57760Sg = c6210Sg.m57760Sg(i4);
            if (!z2) {
                YFl(fileM57760Sg);
            } else if (fileM57760Sg.exists()) {
                File fileYFl = c6210Sg.YFl(i4);
                fileM57760Sg.renameTo(fileYFl);
                long j3 = c6210Sg.f64847tN[i4];
                long length = fileYFl.length();
                c6210Sg.f64847tN[i4] = length;
                this.f64841eT = (this.f64841eT - j3) + length;
            }
        }
        this.pDU++;
        c6210Sg.f64849wN = null;
        if (c6210Sg.AlY || z2) {
            c6210Sg.AlY = true;
            this.YoT.write("CLEAN " + c6210Sg.f64846Sg + c6210Sg.YFl() + '\n');
            if (z2) {
                long j4 = this.rkt;
                this.rkt = 1 + j4;
                c6210Sg.f64848vc = j4;
            }
        } else {
            this.f64839GA.remove(c6210Sg.f64846Sg);
            this.YoT.write("REMOVE " + c6210Sg.f64846Sg + '\n');
        }
        this.YoT.flush();
        if (this.f64841eT > this.NjR || m57749vc()) {
            this.f64840Sg.submit(this.f64842lG);
        }
    }

    private static void YFl(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void YFl(File file, File file2, boolean z2) throws IOException {
        if (z2) {
            YFl(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qsH() throws IOException {
        long j3 = this.NjR;
        long j4 = this.f64838EH;
        if (j4 >= 0) {
            j3 = j4;
        }
        while (this.f64841eT > j3) {
            m57755tN(this.f64839GA.entrySet().iterator().next().getKey());
        }
        this.f64838EH = -1L;
    }

    /* JADX INFO: renamed from: tN */
    private void m57746tN() throws IOException {
        C6212tN c6212tN = new C6212tN(new FileInputStream(this.f64845wN), AlY.YFl);
        try {
            String strYFl = c6212tN.YFl();
            String strYFl2 = c6212tN.YFl();
            String strYFl3 = c6212tN.YFl();
            String strYFl4 = c6212tN.YFl();
            String strYFl5 = c6212tN.YFl();
            if (!"libcore.io.DiskLruCache".equals(strYFl) || !"1".equals(strYFl2) || !Integer.toString(this.qsH).equals(strYFl3) || !Integer.toString(this.f64843nc).equals(strYFl4) || !"".equals(strYFl5)) {
                throw new IOException("unexpected journal header: [" + strYFl + ", " + strYFl2 + ", " + strYFl4 + ", " + strYFl5 + C14170v8.i.f104248e);
            }
            int i3 = 0;
            while (true) {
                try {
                    AlY(c6212tN.YFl());
                    i3++;
                } catch (EOFException unused) {
                    this.pDU = i3 - this.f64839GA.size();
                    if (c6212tN.m57764Sg()) {
                        m57751wN();
                    } else {
                        this.YoT = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f64845wN, true), AlY.YFl));
                    }
                    C6215Sg.YFl(c6212tN);
                    return;
                }
            }
        } catch (Throwable th) {
            C6215Sg.YFl(c6212tN);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vc */
    public boolean m57749vc() {
        int i3 = this.pDU;
        return i3 >= 2000 && i3 >= this.f64839GA.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: wN */
    public synchronized void m57751wN() throws IOException {
        try {
            Writer writer = this.YoT;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f64844vc), AlY.YFl));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.qsH));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f64843nc));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (C6210Sg c6210Sg : this.f64839GA.values()) {
                    if (c6210Sg.f64849wN != null) {
                        bufferedWriter.write("DIRTY " + c6210Sg.f64846Sg + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + c6210Sg.f64846Sg + c6210Sg.YFl() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.f64845wN.exists()) {
                    YFl(this.f64845wN, this.DSW, true);
                }
                YFl(this.f64844vc, this.f64845wN, false);
                this.DSW.delete();
                this.YoT = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f64845wN, true), AlY.YFl));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: wN */
    private void m57752wN(String str) {
        if (YFl.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    /* JADX INFO: renamed from: Sg */
    public C28289YFl m57753Sg(String str) throws IOException {
        return YFl(str, -1L);
    }

    /* JADX INFO: renamed from: Sg */
    public void m57754Sg() throws IOException {
        close();
        AlY.YFl(this.AlY);
    }

    public synchronized C6211tN YFl(String str) throws IOException {
        InputStream inputStream;
        DSW();
        m57752wN(str);
        C6210Sg c6210Sg = this.f64839GA.get(str);
        if (c6210Sg == null) {
            return null;
        }
        if (!c6210Sg.AlY) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f64843nc];
        for (int i3 = 0; i3 < this.f64843nc; i3++) {
            try {
                inputStreamArr[i3] = new FileInputStream(c6210Sg.YFl(i3));
            } catch (FileNotFoundException unused) {
                for (int i4 = 0; i4 < this.f64843nc && (inputStream = inputStreamArr[i4]) != null; i4++) {
                    C6215Sg.YFl(inputStream);
                }
                return null;
            }
        }
        this.pDU++;
        this.YoT.append((CharSequence) ("READ " + str + '\n'));
        if (m57749vc()) {
            this.f64840Sg.submit(this.f64842lG);
        }
        return new C6211tN(str, c6210Sg.f64848vc, inputStreamArr, c6210Sg.f64847tN);
    }

    public synchronized void YFl() throws IOException {
        DSW();
        qsH();
        this.YoT.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.YoT == null) {
                return;
            }
            for (C6210Sg c6210Sg : new ArrayList(this.f64839GA.values())) {
                if (c6210Sg.f64849wN != null) {
                    c6210Sg.f64849wN.m57762Sg();
                }
            }
            qsH();
            this.YoT.close();
            this.YoT = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: tN */
    public synchronized boolean m57755tN(String str) throws IOException {
        try {
            DSW();
            m57752wN(str);
            C6210Sg c6210Sg = this.f64839GA.get(str);
            if (c6210Sg != null && c6210Sg.f64849wN == null) {
                for (int i3 = 0; i3 < this.f64843nc; i3++) {
                    File fileYFl = c6210Sg.YFl(i3);
                    if (fileYFl.exists() && !fileYFl.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileYFl)));
                    }
                    this.f64841eT -= c6210Sg.f64847tN[i3];
                    c6210Sg.f64847tN[i3] = 0;
                }
                this.pDU++;
                this.YoT.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f64839GA.remove(str);
                if (m57749vc()) {
                    this.f64840Sg.submit(this.f64842lG);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }
}
