package com.bytedance.sdk.component.DSW.p111Sg;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT;
import com.bytedance.sdk.component.p114Sg.YFl.C5955vc;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN;
import com.mbridge.msdk.foundation.download.Command;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPInputStream;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes10.dex */
public class YFl extends AbstractC5917tN {

    /* JADX INFO: renamed from: Sg */
    public File f63862Sg;
    public File YFl;

    public YFl(AbstractC5951eT abstractC5951eT) {
        super(abstractC5951eT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AlY() {
        try {
            this.YFl.delete();
        } catch (Throwable unused) {
        }
        try {
            this.f63862Sg.delete();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean DSW(Map<String, String> map) {
        return TextUtils.equals(map.get("Content-Encoding"), "gzip");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vc */
    public static long m56726vc(Map<String, String> map) {
        String str;
        if (map.containsKey("content-length")) {
            str = map.get("content-length");
        } else {
            str = map.containsKey("Content-Length") ? map.get("Content-Length") : null;
        }
        if (TextUtils.isEmpty(str) || str == null) {
            return 0L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: wN */
    public static boolean m56727wN(Map<String, String> map) {
        if (TextUtils.equals(map.get("Accept-Ranges"), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get("Content-Range");
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        return str != null && str.startsWith("bytes");
    }

    public C5913Sg YFl() {
        RandomAccessFile randomAccessFile;
        long j3;
        InputStream inputStream;
        InputStream inputStreamMo56856tN;
        byte[] bArr;
        int i3;
        long j4;
        int i4;
        File file = this.YFl;
        if (file != null && this.f63862Sg != null) {
            long j5 = 0;
            if (file.exists() && this.YFl.length() != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C5913Sg c5913Sg = new C5913Sg(true, 200, "Success", null, null, jCurrentTimeMillis, jCurrentTimeMillis);
                c5913Sg.YFl(this.YFl);
                return c5913Sg;
            }
            long length = this.f63862Sg.length();
            if (length < 0) {
                length = 0;
            }
            AbstractC5941GA.YFl yFl = new AbstractC5941GA.YFl();
            yFl.YFl((Object) m56728Sg());
            m56730Sg(Command.HTTP_HEADER_RANGE, "bytes=" + length + "-");
            if (TextUtils.isEmpty(this.qsH)) {
                Log.e("DownloadExecutor", "execute: Url is Empty");
                return null;
            }
            try {
                yFl.m56829Sg(this.qsH);
                YFl(yFl);
                try {
                    AbstractC5940EH abstractC5940EHMo56832Sg = this.f63865tN.YFl(yFl.YFl().m56831Sg()).mo56832Sg();
                    if (abstractC5940EHMo56832Sg == null || !abstractC5940EHMo56832Sg.AlY()) {
                        return null;
                    }
                    HashMap map = new HashMap();
                    C5955vc c5955vcDSW = abstractC5940EHMo56832Sg.DSW();
                    if (c5955vcDSW != null) {
                        for (int i5 = 0; i5 < c5955vcDSW.YFl(); i5++) {
                            map.put(c5955vcDSW.YFl(i5), c5955vcDSW.m56861Sg(i5));
                        }
                    }
                    C5913Sg c5913Sg2 = new C5913Sg(abstractC5940EHMo56832Sg.AlY(), abstractC5940EHMo56832Sg.mo56822tN(), abstractC5940EHMo56832Sg.mo56824wN(), map, null, abstractC5940EHMo56832Sg.mo56821Sg(), abstractC5940EHMo56832Sg.YFl());
                    long jYFl = abstractC5940EHMo56832Sg.mo56823vc().YFl();
                    if (jYFl <= 0) {
                        jYFl = m56726vc(map);
                    }
                    long length2 = this.f63862Sg.length();
                    boolean zM56727wN = m56727wN(map);
                    int i6 = -1;
                    if (zM56727wN) {
                        jYFl += length2;
                        String str = (String) map.get("Content-Range");
                        if (!TextUtils.isEmpty(str)) {
                            if (TextUtils.indexOf(str, "bytes " + length2 + "-" + (jYFl - 1)) == -1) {
                                Objects.toString(this.f63862Sg);
                                AlY();
                                return null;
                            }
                        }
                        j5 = 0;
                    }
                    if (jYFl > j5 && this.f63862Sg.exists() && this.f63862Sg.length() == jYFl) {
                        if (!this.f63862Sg.renameTo(this.YFl)) {
                            return null;
                        }
                        c5913Sg2.YFl(this.YFl);
                        return c5913Sg2;
                    }
                    C5913Sg c5913Sg3 = c5913Sg2;
                    try {
                        try {
                            try {
                                randomAccessFile = new RandomAccessFile(this.f63862Sg, "rw");
                                try {
                                    if (zM56727wN) {
                                        randomAccessFile.seek(length);
                                        j3 = length;
                                    } else {
                                        randomAccessFile.setLength(0L);
                                        j3 = 0;
                                    }
                                    while (true) {
                                        i4 = inputStreamMo56856tN.read(bArr, i3, 16384 - i3);
                                        if (i4 == i6) {
                                            break;
                                        }
                                        i3 += i4;
                                        C5913Sg c5913Sg4 = c5913Sg3;
                                        j4 += (long) i4;
                                        if (j4 % 16384 == 0 || j4 == jYFl - length) {
                                            randomAccessFile.seek(j3);
                                            randomAccessFile.write(bArr, 0, i3);
                                            j3 += (long) i3;
                                            i3 = 0;
                                        }
                                        c5913Sg3 = c5913Sg4;
                                        i6 = -1;
                                    }
                                } catch (Throwable unused) {
                                }
                            } catch (Throwable unused2) {
                                randomAccessFile = null;
                            }
                            if (DSW(map) && !(inputStreamMo56856tN instanceof GZIPInputStream)) {
                                inputStreamMo56856tN = new GZIPInputStream(inputStreamMo56856tN);
                            }
                            bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
                            i3 = 0;
                            j4 = 0;
                            C5913Sg c5913Sg5 = c5913Sg3;
                            if (i4 != 0) {
                                randomAccessFile.seek(j3);
                                randomAccessFile.write(bArr, 0, i3);
                            }
                            if (!zM56727wN || length == 0) {
                                jYFl = this.f63862Sg.length();
                            }
                            if (jYFl <= 0 || !this.f63862Sg.exists() || this.f63862Sg.length() != jYFl) {
                                this.f63862Sg.length();
                                try {
                                    inputStreamMo56856tN.close();
                                } catch (Throwable unused3) {
                                }
                                try {
                                    randomAccessFile.close();
                                    return null;
                                } catch (Throwable unused4) {
                                    return null;
                                }
                            }
                            if (this.f63862Sg.renameTo(this.YFl)) {
                                c5913Sg5.YFl(this.YFl);
                                try {
                                    inputStreamMo56856tN.close();
                                } catch (Throwable unused5) {
                                }
                                try {
                                    randomAccessFile.close();
                                } catch (Throwable unused6) {
                                }
                                return c5913Sg5;
                            }
                            try {
                                inputStreamMo56856tN.close();
                            } catch (Throwable unused7) {
                            }
                            try {
                                randomAccessFile.close();
                                return null;
                            } catch (Throwable unused8) {
                                return null;
                            }
                        } catch (Throwable unused9) {
                            inputStream = inputStreamMo56856tN;
                            if (!zM56727wN) {
                                try {
                                    AlY();
                                } finally {
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable unused10) {
                                        }
                                    }
                                    try {
                                        randomAccessFile.close();
                                    } catch (Throwable unused11) {
                                    }
                                }
                            }
                            try {
                                return null;
                            } catch (Throwable unused12) {
                                return null;
                            }
                        }
                        inputStreamMo56856tN = abstractC5940EHMo56832Sg.mo56823vc().mo56856tN();
                    } catch (Throwable unused13) {
                        inputStream = null;
                    }
                } catch (IOException unused14) {
                    AlY();
                    return null;
                }
            } catch (IllegalArgumentException unused15) {
                Log.e("DownloadExecutor", "execute: Url is not a valid HTTP or HTTPS URL");
            }
        }
        return null;
    }

    public void YFl(final com.bytedance.sdk.component.DSW.YFl.YFl yFl) {
        File file = this.YFl;
        if (file == null || this.f63862Sg == null) {
            if (yFl != null) {
                yFl.YFl(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.YFl.length() != 0 && yFl != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C5913Sg c5913Sg = new C5913Sg(true, 200, "Success", null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            c5913Sg.YFl(this.YFl);
            yFl.YFl(this, c5913Sg);
            return;
        }
        long length = this.f63862Sg.length();
        final long j3 = length >= 0 ? length : 0L;
        AbstractC5941GA.YFl yFl2 = new AbstractC5941GA.YFl();
        yFl2.YFl((Object) m56728Sg());
        m56730Sg(Command.HTTP_HEADER_RANGE, "bytes=" + j3 + "-");
        if (TextUtils.isEmpty(this.qsH)) {
            yFl.YFl(this, new IOException("Url is Empty"));
            return;
        }
        try {
            yFl2.m56829Sg(this.qsH);
            if (!TextUtils.isEmpty(this.f63867wN)) {
                yFl2.YFl(this.f63867wN);
            }
            int i3 = this.f63866vc;
            if (i3 > 0) {
                yFl2.YFl(i3);
            }
            YFl(yFl2);
            this.f63865tN.YFl(yFl2.YFl().m56831Sg()).YFl(new InterfaceC5954tN() { // from class: com.bytedance.sdk.component.DSW.Sg.YFl.1
                @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN
                public void YFl(InterfaceC5942Sg interfaceC5942Sg, AbstractC5940EH abstractC5940EH) throws IOException {
                    RandomAccessFile randomAccessFile;
                    long j4;
                    InputStream inputStreamMo56856tN;
                    byte[] bArr;
                    long j5;
                    int i4;
                    if (yFl != null) {
                        HashMap map = new HashMap();
                        if (abstractC5940EH != null) {
                            C5955vc c5955vcDSW = abstractC5940EH.DSW();
                            if (c5955vcDSW != null) {
                                for (int i5 = 0; i5 < c5955vcDSW.YFl(); i5++) {
                                    map.put(c5955vcDSW.YFl(i5), c5955vcDSW.m56861Sg(i5));
                                }
                            }
                            C5913Sg c5913Sg2 = new C5913Sg(abstractC5940EH.AlY(), abstractC5940EH.mo56822tN(), abstractC5940EH.mo56824wN(), map, null, abstractC5940EH.mo56821Sg(), abstractC5940EH.YFl());
                            if (!abstractC5940EH.AlY()) {
                                yFl.YFl(YFl.this, c5913Sg2);
                                return;
                            }
                            long jYFl = abstractC5940EH.mo56823vc().YFl();
                            if (jYFl <= 0) {
                                jYFl = YFl.m56726vc(map);
                            }
                            boolean zM56727wN = YFl.m56727wN(map);
                            int i6 = -1;
                            if (zM56727wN) {
                                jYFl += j3;
                                String str = (String) map.get("Content-Range");
                                if (!TextUtils.isEmpty(str)) {
                                    String str2 = "bytes " + j3 + "-" + (jYFl - 1);
                                    if (TextUtils.indexOf(str, str2) == -1) {
                                        YFl.this.AlY();
                                        yFl.YFl(YFl.this, new IOException("The Content-Range Header is invalid Assume[" + str2 + "] vs Real[" + str + "], please remove the temporary file [" + YFl.this.f63862Sg + "]."));
                                        return;
                                    }
                                }
                            }
                            String str3 = "Rename fail";
                            if (jYFl > 0 && YFl.this.f63862Sg.exists() && YFl.this.f63862Sg.length() == jYFl) {
                                YFl yFl3 = YFl.this;
                                if (!yFl3.f63862Sg.renameTo(yFl3.YFl)) {
                                    yFl.YFl(YFl.this, new IOException("Rename fail"));
                                    return;
                                } else {
                                    c5913Sg2.YFl(YFl.this.YFl);
                                    yFl.YFl(YFl.this, c5913Sg2);
                                    return;
                                }
                            }
                            InputStream inputStream = null;
                            try {
                                try {
                                    randomAccessFile = new RandomAccessFile(YFl.this.f63862Sg, "rw");
                                    try {
                                        if (zM56727wN) {
                                            randomAccessFile.seek(j3);
                                            j4 = j3;
                                        } else {
                                            randomAccessFile.setLength(0L);
                                            j4 = 0;
                                        }
                                        while (true) {
                                            int i7 = inputStreamMo56856tN.read(bArr, i4, 16384 - i4);
                                            if (i7 == i6) {
                                                break;
                                            }
                                            i4 += i7;
                                            String str4 = str3;
                                            j5 += (long) i7;
                                            if (j5 % 16384 == 0 || j5 == jYFl - j3) {
                                                randomAccessFile.seek(j4);
                                                randomAccessFile.write(bArr, 0, i4);
                                                j4 += (long) i4;
                                                i4 = 0;
                                            }
                                            str3 = str4;
                                            i6 = -1;
                                        }
                                    } catch (Throwable unused) {
                                    }
                                } catch (Throwable unused2) {
                                    randomAccessFile = null;
                                }
                                inputStreamMo56856tN = abstractC5940EH.mo56823vc().mo56856tN();
                                if (YFl.DSW(map) && !(inputStreamMo56856tN instanceof GZIPInputStream)) {
                                    inputStreamMo56856tN = new GZIPInputStream(inputStreamMo56856tN);
                                }
                                bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
                                j5 = 0;
                                i4 = 0;
                                String str5 = str3;
                                if (!zM56727wN) {
                                    jYFl = YFl.this.f63862Sg.length();
                                }
                                if (jYFl > 0 && YFl.this.f63862Sg.exists() && YFl.this.f63862Sg.length() == jYFl) {
                                    YFl yFl4 = YFl.this;
                                    if (yFl4.f63862Sg.renameTo(yFl4.YFl)) {
                                        c5913Sg2.YFl(YFl.this.YFl);
                                        yFl.YFl(YFl.this, c5913Sg2);
                                    } else {
                                        yFl.YFl(YFl.this, new IOException(str5));
                                    }
                                } else {
                                    com.bytedance.sdk.component.DSW.YFl.YFl yFl5 = yFl;
                                    YFl yFl6 = YFl.this;
                                    StringBuilder sb = new StringBuilder(" tempFile.length() == fileSize is");
                                    sb.append(YFl.this.f63862Sg.length() == jYFl);
                                    yFl5.YFl(yFl6, new IOException(sb.toString()));
                                }
                                try {
                                    inputStreamMo56856tN.close();
                                } catch (Throwable unused3) {
                                }
                                try {
                                    randomAccessFile.close();
                                } catch (Throwable unused4) {
                                }
                            } catch (Throwable th) {
                                try {
                                    yFl.YFl(YFl.this, new IOException(th.getMessage()));
                                    if (!zM56727wN) {
                                        YFl.this.AlY();
                                    }
                                } finally {
                                    if (0 != 0) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable unused5) {
                                        }
                                    }
                                    try {
                                        randomAccessFile.close();
                                    } catch (Throwable unused6) {
                                    }
                                }
                            }
                        }
                    }
                }

                @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN
                public void YFl(InterfaceC5942Sg interfaceC5942Sg, IOException iOException) {
                    com.bytedance.sdk.component.DSW.YFl.YFl yFl3 = yFl;
                    if (yFl3 != null) {
                        yFl3.YFl(YFl.this, iOException);
                    }
                    YFl.this.AlY();
                }
            });
        } catch (IllegalArgumentException unused) {
            yFl.YFl(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    public void YFl(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.YFl = new File(str, str2);
        this.f63862Sg = new File(str, str2 + ".temp");
    }
}
