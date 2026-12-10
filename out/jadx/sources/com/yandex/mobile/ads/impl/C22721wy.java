package com.yandex.mobile.ads.impl;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wy */
/* JADX INFO: loaded from: classes4.dex */
public final class C22721wy implements InterfaceC22194ok {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap f160680a = new LinkedHashMap(16, 0.75f, true);

    /* JADX INFO: renamed from: b */
    private long f160681b = 0;

    /* JADX INFO: renamed from: c */
    private final d f160682c;

    /* JADX INFO: renamed from: d */
    private final int f160683d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wy$a */
    /* JADX INFO: loaded from: classes11.dex */
    final class a implements d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ File f160684a;

        a(File file) {
            this.f160684a = file;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wy$b */
    /* JADX INFO: loaded from: classes8.dex */
    @VisibleForTesting
    static class b {

        /* JADX INFO: renamed from: a */
        long f160685a;

        /* JADX INFO: renamed from: b */
        final String f160686b;

        /* JADX INFO: renamed from: c */
        final String f160687c;

        /* JADX INFO: renamed from: d */
        final long f160688d;

        /* JADX INFO: renamed from: e */
        final long f160689e;

        /* JADX INFO: renamed from: f */
        final long f160690f;

        /* JADX INFO: renamed from: g */
        final long f160691g;

        /* JADX INFO: renamed from: h */
        final List<hb0> f160692h;

        private b(String str, String str2, long j3, long j4, long j5, long j6, List<hb0> list) {
            this.f160686b = str;
            this.f160687c = "".equals(str2) ? null : str2;
            this.f160688d = j3;
            this.f160689e = j4;
            this.f160690f = j5;
            this.f160691g = j6;
            this.f160692h = list;
        }

        /* JADX INFO: renamed from: a */
        static b m142584a(c cVar) throws IOException {
            if (C22721wy.m142577a(cVar) != 538247942) {
                throw new IOException();
            }
            String str = new String(C22721wy.m142580a(cVar, C22721wy.m142581b(cVar)), C16907C.UTF8_NAME);
            String str2 = new String(C22721wy.m142580a(cVar, C22721wy.m142581b(cVar)), C16907C.UTF8_NAME);
            long jM142581b = C22721wy.m142581b(cVar);
            long jM142581b2 = C22721wy.m142581b(cVar);
            long jM142581b3 = C22721wy.m142581b(cVar);
            long jM142581b4 = C22721wy.m142581b(cVar);
            int iM142577a = C22721wy.m142577a(cVar);
            if (iM142577a < 0) {
                throw new IOException(C22550uc.m141386a("readHeaderList size=", iM142577a));
            }
            List listEmptyList = iM142577a == 0 ? Collections.emptyList() : new ArrayList();
            int i3 = 0;
            while (i3 < iM142577a) {
                listEmptyList.add(new hb0(new String(C22721wy.m142580a(cVar, C22721wy.m142581b(cVar)), C16907C.UTF8_NAME).intern(), new String(C22721wy.m142580a(cVar, C22721wy.m142581b(cVar)), C16907C.UTF8_NAME).intern()));
                i3++;
                jM142581b4 = jM142581b4;
                jM142581b3 = jM142581b3;
            }
            return new b(str, str2, jM142581b, jM142581b2, jM142581b3, jM142581b4, listEmptyList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static List<hb0> m142585a(InterfaceC22194ok.a aVar) {
            List<hb0> list = aVar.f156359h;
            if (list != null) {
                return list;
            }
            Map<String, String> map = aVar.f156358g;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(new hb0(entry.getKey(), entry.getValue()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: a */
        final InterfaceC22194ok.a m142587a(byte[] bArr) {
            InterfaceC22194ok.a aVar = new InterfaceC22194ok.a();
            aVar.f156352a = bArr;
            aVar.f156353b = this.f160687c;
            aVar.f156354c = this.f160688d;
            aVar.f156355d = this.f160689e;
            aVar.f156356e = this.f160690f;
            aVar.f156357f = this.f160691g;
            List<hb0> list = this.f160692h;
            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            for (hb0 hb0Var : list) {
                treeMap.put(hb0Var.m136943a(), hb0Var.m136944b());
            }
            aVar.f156358g = treeMap;
            aVar.f156359h = Collections.unmodifiableList(this.f160692h);
            return aVar;
        }

        /* JADX INFO: renamed from: a */
        final boolean m142588a(BufferedOutputStream bufferedOutputStream) {
            try {
                C22721wy.m142578a(bufferedOutputStream, 538247942);
                byte[] bytes = this.f160686b.getBytes(C16907C.UTF8_NAME);
                C22721wy.m142579a(bufferedOutputStream, bytes.length);
                bufferedOutputStream.write(bytes, 0, bytes.length);
                String str = this.f160687c;
                if (str == null) {
                    str = "";
                }
                byte[] bytes2 = str.getBytes(C16907C.UTF8_NAME);
                C22721wy.m142579a(bufferedOutputStream, bytes2.length);
                bufferedOutputStream.write(bytes2, 0, bytes2.length);
                C22721wy.m142579a(bufferedOutputStream, this.f160688d);
                C22721wy.m142579a(bufferedOutputStream, this.f160689e);
                C22721wy.m142579a(bufferedOutputStream, this.f160690f);
                C22721wy.m142579a(bufferedOutputStream, this.f160691g);
                List<hb0> list = this.f160692h;
                if (list != null) {
                    C22721wy.m142578a(bufferedOutputStream, list.size());
                    for (hb0 hb0Var : list) {
                        byte[] bytes3 = hb0Var.m136943a().getBytes(C16907C.UTF8_NAME);
                        C22721wy.m142579a(bufferedOutputStream, bytes3.length);
                        bufferedOutputStream.write(bytes3, 0, bytes3.length);
                        byte[] bytes4 = hb0Var.m136944b().getBytes(C16907C.UTF8_NAME);
                        C22721wy.m142579a(bufferedOutputStream, bytes4.length);
                        bufferedOutputStream.write(bytes4, 0, bytes4.length);
                    }
                } else {
                    C22721wy.m142578a(bufferedOutputStream, 0);
                }
                bufferedOutputStream.flush();
                return true;
            } catch (IOException e3) {
                Object[] objArr = {e3.toString()};
                boolean z2 = ta2.f158706a;
                dl0.m135495a(objArr);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wy$c */
    /* JADX INFO: loaded from: classes11.dex */
    @VisibleForTesting
    static class c extends FilterInputStream {

        /* JADX INFO: renamed from: b */
        private final long f160693b;

        /* JADX INFO: renamed from: c */
        private long f160694c;

        c(BufferedInputStream bufferedInputStream, long j3) {
            super(bufferedInputStream);
            this.f160693b = j3;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read() throws IOException {
            int i3 = super.read();
            if (i3 != -1) {
                this.f160694c++;
            }
            return i3;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read(byte[] bArr, int i3, int i4) throws IOException {
            int i5 = super.read(bArr, i3, i4);
            if (i5 != -1) {
                this.f160694c += (long) i5;
            }
            return i5;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wy$d */
    /* JADX INFO: loaded from: classes11.dex */
    public interface d {
    }

    public C22721wy(File file, int i3) {
        this.f160682c = new a(file);
        this.f160683d = i3;
    }

    /* JADX INFO: renamed from: a */
    static int m142577a(InputStream inputStream) throws IOException {
        int i3 = inputStream.read();
        if (i3 == -1) {
            throw new EOFException();
        }
        int i4 = inputStream.read();
        if (i4 == -1) {
            throw new EOFException();
        }
        int i5 = i3 | (i4 << 8);
        int i6 = inputStream.read();
        if (i6 == -1) {
            throw new EOFException();
        }
        int i7 = i5 | (i6 << 16);
        int i8 = inputStream.read();
        if (i8 != -1) {
            return (i8 << 24) | i7;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: a */
    static void m142578a(BufferedOutputStream bufferedOutputStream, int i3) throws IOException {
        bufferedOutputStream.write(i3 & 255);
        bufferedOutputStream.write((i3 >> 8) & 255);
        bufferedOutputStream.write((i3 >> 16) & 255);
        bufferedOutputStream.write((i3 >> 24) & 255);
    }

    /* JADX INFO: renamed from: a */
    static void m142579a(BufferedOutputStream bufferedOutputStream, long j3) throws IOException {
        bufferedOutputStream.write((byte) j3);
        bufferedOutputStream.write((byte) (j3 >>> 8));
        bufferedOutputStream.write((byte) (j3 >>> 16));
        bufferedOutputStream.write((byte) (j3 >>> 24));
        bufferedOutputStream.write((byte) (j3 >>> 32));
        bufferedOutputStream.write((byte) (j3 >>> 40));
        bufferedOutputStream.write((byte) (j3 >>> 48));
        bufferedOutputStream.write((byte) (j3 >>> 56));
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    static byte[] m142580a(c cVar, long j3) throws IOException {
        long j4 = cVar.f160693b - cVar.f160694c;
        if (j3 >= 0 && j3 <= j4) {
            int i3 = (int) j3;
            if (i3 == j3) {
                byte[] bArr = new byte[i3];
                new DataInputStream(cVar).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j3 + ", maxLength=" + j4);
    }

    /* JADX INFO: renamed from: b */
    static long m142581b(InputStream inputStream) throws IOException {
        int i3 = inputStream.read();
        if (i3 == -1) {
            throw new EOFException();
        }
        long j3 = ((long) i3) & 255;
        int i4 = inputStream.read();
        if (i4 == -1) {
            throw new EOFException();
        }
        long j4 = j3 | ((((long) i4) & 255) << 8);
        int i5 = inputStream.read();
        if (i5 == -1) {
            throw new EOFException();
        }
        long j5 = j4 | ((((long) i5) & 255) << 16);
        int i6 = inputStream.read();
        if (i6 == -1) {
            throw new EOFException();
        }
        long j6 = j5 | ((((long) i6) & 255) << 24);
        int i7 = inputStream.read();
        if (i7 == -1) {
            throw new EOFException();
        }
        long j7 = j6 | ((((long) i7) & 255) << 32);
        int i8 = inputStream.read();
        if (i8 == -1) {
            throw new EOFException();
        }
        long j8 = j7 | ((((long) i8) & 255) << 40);
        int i9 = inputStream.read();
        if (i9 == -1) {
            throw new EOFException();
        }
        long j9 = j8 | ((((long) i9) & 255) << 48);
        int i10 = inputStream.read();
        if (i10 != -1) {
            return ((((long) i10) & 255) << 56) | j9;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: b */
    private void m142582b() {
        int i3;
        if (this.f160681b < this.f160683d) {
            return;
        }
        if (ta2.f158706a) {
            dl0.m135500e(new Object[0]);
        }
        long j3 = this.f160681b;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator it = this.f160680a.entrySet().iterator();
        int i4 = 0;
        while (it.hasNext()) {
            b bVar = (b) ((Map.Entry) it.next()).getValue();
            String str = bVar.f160686b;
            File file = ((a) this.f160682c).f160684a;
            int length = str.length() / 2;
            if (new File(file, String.valueOf(str.substring(0, length).hashCode()) + String.valueOf(str.substring(length).hashCode())).delete()) {
                this.f160681b -= bVar.f160685a;
                i3 = 1;
            } else {
                String str2 = bVar.f160686b;
                int length2 = str2.length() / 2;
                String strValueOf = String.valueOf(str2.substring(0, length2).hashCode());
                i3 = 1;
                dl0.m135495a(str2, strValueOf + String.valueOf(str2.substring(length2).hashCode()));
            }
            it.remove();
            i4 += i3;
            if (this.f160681b < this.f160683d * 0.9f) {
                break;
            }
        }
        if (ta2.f158706a) {
            dl0.m135500e(Integer.valueOf(i4), Long.valueOf(this.f160681b - j3), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22194ok
    /* JADX INFO: renamed from: a */
    public final synchronized void mo139488a() {
        synchronized (this) {
            File file = ((a) this.f160682c).f160684a;
            if (!file.exists()) {
                if (!file.mkdirs()) {
                    Object[] objArr = {file.getAbsolutePath()};
                    boolean z2 = ta2.f158706a;
                    dl0.m135497b(objArr);
                }
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                try {
                    long length = file2.length();
                    c cVar = new c(new BufferedInputStream(new FileInputStream(file2)), length);
                    try {
                        b bVarM142584a = b.m142584a(cVar);
                        bVarM142584a.f160685a = length;
                        String str = bVarM142584a.f160686b;
                        if (this.f160680a.containsKey(str)) {
                            this.f160681b = (bVarM142584a.f160685a - ((b) this.f160680a.get(str)).f160685a) + this.f160681b;
                        } else {
                            this.f160681b += bVarM142584a.f160685a;
                        }
                        this.f160680a.put(str, bVarM142584a);
                        cVar.close();
                    } catch (Throwable th) {
                        cVar.close();
                        throw th;
                    }
                } catch (IOException unused) {
                    file2.delete();
                } catch (Throwable unused2) {
                    Intrinsics.m151744j(file2, "<this>");
                    try {
                        file2.delete();
                    } catch (Throwable unused3) {
                    }
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22194ok
    /* JADX INFO: renamed from: a */
    public final synchronized void mo139489a(String str) {
        InterfaceC22194ok.a aVar = get(str);
        if (aVar != null) {
            aVar.f156357f = 0L;
            aVar.f156356e = 0L;
            mo139490a(str, aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00f9 A[Catch: all -> 0x0024, TryCatch #2 {, blocks: (B:4:0x0008, B:6:0x0016, B:13:0x0027, B:14:0x005f, B:16:0x008c, B:18:0x0095, B:20:0x00b1, B:24:0x00ce, B:23:0x00bc, B:25:0x00d7, B:27:0x00e0, B:29:0x00e3, B:30:0x00ef, B:32:0x00f3, B:34:0x00f9, B:35:0x0106, B:37:0x0112), top: B:48:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0112 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0008, B:6:0x0016, B:13:0x0027, B:14:0x005f, B:16:0x008c, B:18:0x0095, B:20:0x00b1, B:24:0x00ce, B:23:0x00bc, B:25:0x00d7, B:27:0x00e0, B:29:0x00e3, B:30:0x00ef, B:32:0x00f3, B:34:0x00f9, B:35:0x0106, B:37:0x0112), top: B:48:0x0008 }] */
    @Override // com.yandex.mobile.ads.impl.InterfaceC22194ok
    /* JADX INFO: renamed from: a */
    public final synchronized void mo139490a(String str, InterfaceC22194ok.a aVar) {
        File file;
        int i3;
        int i4;
        long j3 = this.f160681b;
        byte[] bArr = aVar.f156352a;
        long length = j3 + ((long) bArr.length);
        int i5 = this.f160683d;
        if (length > i5 && bArr.length > i5 * 0.9f) {
            return;
        }
        File file2 = ((a) this.f160682c).f160684a;
        int length2 = str.length() / 2;
        File file3 = new File(file2, String.valueOf(str.substring(0, length2).hashCode()) + String.valueOf(str.substring(length2).hashCode()));
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file3));
            file = file3;
            try {
                b bVar = new b(str, aVar.f156353b, aVar.f156354c, aVar.f156355d, aVar.f156356e, aVar.f156357f, b.m142585a(aVar));
                if (bVar.m142588a(bufferedOutputStream)) {
                    bufferedOutputStream.write(aVar.f156352a);
                    bufferedOutputStream.close();
                    bVar.f160685a = file.length();
                    if (this.f160680a.containsKey(str)) {
                        this.f160681b = (bVar.f160685a - ((b) this.f160680a.get(str)).f160685a) + this.f160681b;
                    } else {
                        this.f160681b += bVar.f160685a;
                    }
                    this.f160680a.put(str, bVar);
                    m142582b();
                }
                bufferedOutputStream.close();
                i3 = 1;
                try {
                    Object[] objArr = new Object[1];
                    i4 = 0;
                    try {
                        objArr[0] = file.getAbsolutePath();
                        boolean z2 = ta2.f158706a;
                        dl0.m135495a(objArr);
                        throw new IOException();
                    } catch (IOException unused) {
                        if (!file.delete()) {
                            Object[] objArr2 = new Object[i3];
                            objArr2[i4] = file.getAbsolutePath();
                            boolean z3 = ta2.f158706a;
                            dl0.m135495a(objArr2);
                        }
                        if (!((a) this.f160682c).f160684a.exists()) {
                            boolean z4 = ta2.f158706a;
                            dl0.m135495a(new Object[i4]);
                            this.f160680a.clear();
                            this.f160681b = 0L;
                            mo139488a();
                        }
                    }
                } catch (IOException unused2) {
                    i4 = 0;
                    if (!file.delete()) {
                        Object[] objArr3 = new Object[i3];
                        objArr3[i4] = file.getAbsolutePath();
                        boolean z5 = ta2.f158706a;
                        dl0.m135495a(objArr3);
                    }
                    if (!((a) this.f160682c).f160684a.exists()) {
                        boolean z6 = ta2.f158706a;
                        dl0.m135495a(new Object[i4]);
                        this.f160680a.clear();
                        this.f160681b = 0L;
                        mo139488a();
                    }
                }
            } catch (IOException unused3) {
                i3 = 1;
                i4 = 0;
                if (!file.delete()) {
                    Object[] objArr4 = new Object[i3];
                    objArr4[i4] = file.getAbsolutePath();
                    boolean z7 = ta2.f158706a;
                    dl0.m135495a(objArr4);
                }
                if (!((a) this.f160682c).f160684a.exists()) {
                    boolean z8 = ta2.f158706a;
                    dl0.m135495a(new Object[i4]);
                    this.f160680a.clear();
                    this.f160681b = 0L;
                    mo139488a();
                }
            }
        } catch (IOException unused4) {
            file = file3;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m142583b(String str) {
        try {
            File file = ((a) this.f160682c).f160684a;
            int length = str.length() / 2;
            boolean zDelete = new File(file, String.valueOf(str.substring(0, length).hashCode()) + String.valueOf(str.substring(length).hashCode())).delete();
            b bVar = (b) this.f160680a.remove(str);
            if (bVar != null) {
                this.f160681b -= bVar.f160685a;
            }
            if (!zDelete) {
                int length2 = str.length() / 2;
                Object[] objArr = {str, String.valueOf(str.substring(0, length2).hashCode()) + String.valueOf(str.substring(length2).hashCode())};
                boolean z2 = ta2.f158706a;
                dl0.m135495a(objArr);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22194ok
    public final synchronized InterfaceC22194ok.a get(String str) {
        b bVar = (b) this.f160680a.get(str);
        if (bVar == null) {
            return null;
        }
        File file = ((a) this.f160682c).f160684a;
        int length = str.length() / 2;
        File file2 = new File(file, String.valueOf(str.substring(0, length).hashCode()) + String.valueOf(str.substring(length).hashCode()));
        try {
            c cVar = new c(new BufferedInputStream(new FileInputStream(file2)), file2.length());
            try {
                b bVarM142584a = b.m142584a(cVar);
                if (TextUtils.equals(str, bVarM142584a.f160686b)) {
                    InterfaceC22194ok.a aVarM142587a = bVar.m142587a(m142580a(cVar, cVar.f160693b - cVar.f160694c));
                    cVar.close();
                    return aVarM142587a;
                }
                Object[] objArr = {file2.getAbsolutePath(), str, bVarM142584a.f160686b};
                boolean z2 = ta2.f158706a;
                dl0.m135495a(objArr);
                b bVar2 = (b) this.f160680a.remove(str);
                if (bVar2 != null) {
                    this.f160681b -= bVar2.f160685a;
                }
                cVar.close();
                return null;
            } catch (Throwable th) {
                cVar.close();
                throw th;
            }
        } catch (IOException e3) {
            Object[] objArr2 = {file2.getAbsolutePath(), e3.toString()};
            boolean z3 = ta2.f158706a;
            dl0.m135495a(objArr2);
            m142583b(str);
            return null;
        }
    }
}
