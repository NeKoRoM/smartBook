package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.YFl;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.C5499tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p049wN.C5492Sg;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN;
import com.bytedance.sdk.component.p114Sg.YFl.rkt;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import okio.Segment;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.YFl.YFl.Sg */
/* JADX INFO: loaded from: classes6.dex */
public class C5488Sg implements InterfaceC5490tN {

    /* JADX INFO: renamed from: c */
    private File f62246c;

    /* JADX INFO: renamed from: d */
    private File f62247d;

    /* JADX INFO: renamed from: e */
    private long f62248e;

    /* JADX INFO: renamed from: i */
    private RandomAccessFile f62252i;

    /* JADX INFO: renamed from: j */
    private final C5501tN f62253j;

    /* JADX INFO: renamed from: a */
    private volatile long f62244a = -2147483648L;

    /* JADX INFO: renamed from: b */
    private final Object f62245b = new Object();

    /* JADX INFO: renamed from: f */
    private volatile long f62249f = -1;

    /* JADX INFO: renamed from: g */
    private volatile boolean f62250g = false;

    /* JADX INFO: renamed from: h */
    private volatile boolean f62251h = false;

    public C5488Sg(Context context, C5501tN c5501tN) {
        this.f62248e = 0L;
        this.f62252i = null;
        this.f62253j = c5501tN;
        try {
            this.f62246c = C5492Sg.m55649a(c5501tN.m55752Sg(), c5501tN.pDU());
            this.f62247d = C5492Sg.m55652d(c5501tN.m55752Sg(), c5501tN.pDU());
            if (m55600c()) {
                this.f62252i = new RandomAccessFile(this.f62247d, "r");
            } else {
                this.f62252i = new RandomAccessFile(this.f62246c, "rw");
            }
            if (m55600c()) {
                return;
            }
            this.f62248e = this.f62246c.length();
            m55615h();
        } catch (Throwable unused) {
            c5501tN.m55751GA();
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m55600c() {
        return this.f62247d.exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m55610n() {
        synchronized (this.f62245b) {
            if (m55600c()) {
                this.f62253j.m55751GA();
                this.f62253j.pDU();
                return;
            }
            try {
                if (!this.f62246c.renameTo(this.f62247d)) {
                    throw new IOException("Error renaming file " + this.f62246c + " to " + this.f62247d + " for completion!");
                }
                RandomAccessFile randomAccessFile = this.f62252i;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f62252i = new RandomAccessFile(this.f62247d, "rw");
                this.f62253j.pDU();
                this.f62253j.m55751GA();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private long m55611o() {
        return m55600c() ? this.f62247d.length() : this.f62246c.length();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.YFl.InterfaceC5490tN
    /* JADX INFO: renamed from: Sg */
    public void mo55613Sg() {
        try {
            if (!this.f62250g) {
                this.f62252i.close();
            }
            File file = this.f62246c;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.f62247d;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
        this.f62250g = true;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.YFl.InterfaceC5490tN
    /* JADX INFO: renamed from: a */
    public int mo55614a(long j3, byte[] bArr, int i3, int i4) throws IOException {
        try {
            if (j3 == this.f62244a) {
                return -1;
            }
            int i5 = 0;
            int i6 = 0;
            while (!this.f62250g) {
                synchronized (this.f62245b) {
                    try {
                        if (j3 < m55611o()) {
                            this.f62252i.seek(j3);
                            i6 = this.f62252i.read(bArr, i3, i4);
                        } else {
                            i5 += 33;
                            this.f62245b.wait(33L);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i6 > 0) {
                    return i6;
                }
                if (i5 >= 20000) {
                    throw new SocketTimeoutException();
                }
            }
            return -1;
        } catch (Throwable th2) {
            if (th2 instanceof IOException) {
                throw th2;
            }
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m55615h() {
        AbstractC5951eT.YFl yFlM56858Sg = C5499tN.m55696a() != null ? C5499tN.m55696a().m56858Sg() : new AbstractC5951eT.YFl("v_cache");
        long jRkt = this.f62253j.rkt();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        yFlM56858Sg.YFl(jRkt, timeUnit).m56859Sg(this.f62253j.m55756lG(), timeUnit).m56860tN(this.f62253j.Wwa(), timeUnit);
        AbstractC5951eT abstractC5951eTYFl = yFlM56858Sg.YFl();
        this.f62253j.pDU();
        abstractC5951eTYFl.YFl(new AbstractC5941GA.YFl().YFl("RANGE", "bytes=" + this.f62248e + "-").m56829Sg(this.f62253j.m55751GA()).YFl().YFl("videoLoadWhenPlaying").YFl(9).m56831Sg()).YFl(new InterfaceC5954tN() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.YFl.YFl.Sg.1
            /* JADX WARN: Code duplicated, block: B:77:0x018f A[Catch: all -> 0x01b6, TryCatch #0 {all -> 0x01b6, blocks: (B:75:0x018a, B:77:0x018f, B:78:0x0192, B:80:0x019d, B:82:0x01b1), top: B:91:0x018a }] */
            @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN
            public void YFl(InterfaceC5942Sg interfaceC5942Sg, AbstractC5940EH abstractC5940EH) {
                rkt rktVarMo56823vc;
                InputStream inputStream;
                long length;
                long j3;
                if (abstractC5940EH == null) {
                    C5488Sg.this.f62251h = false;
                    C5488Sg c5488Sg = C5488Sg.this;
                    c5488Sg.f62244a = c5488Sg.f62249f;
                    return;
                }
                InputStream inputStreamMo56856tN = null;
                try {
                    C5488Sg.this.f62251h = abstractC5940EH.AlY();
                    if (C5488Sg.this.f62251h) {
                        rktVarMo56823vc = abstractC5940EH.mo56823vc();
                        try {
                            if (C5488Sg.this.f62251h && rktVarMo56823vc != null) {
                                C5488Sg.this.f62244a = rktVarMo56823vc.YFl() + C5488Sg.this.f62248e;
                                inputStreamMo56856tN = rktVarMo56823vc.mo56856tN();
                            }
                            inputStream = inputStreamMo56856tN;
                            if (inputStream == null) {
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable unused) {
                                        return;
                                    }
                                }
                                if (rktVarMo56823vc != null) {
                                    rktVarMo56823vc.close();
                                }
                                abstractC5940EH.close();
                                if (C5488Sg.this.f62251h && C5488Sg.this.f62246c.length() == C5488Sg.this.f62244a) {
                                    C5488Sg.this.m55610n();
                                    return;
                                }
                                return;
                            }
                            try {
                                byte[] bArr = new byte[Segment.SIZE];
                                long j4 = C5488Sg.this.f62248e;
                                long j5 = 0;
                                loop0: while (true) {
                                    int i3 = 0;
                                    while (true) {
                                        int i4 = inputStream.read(bArr, i3, 8192 - i3);
                                        if (i4 == -1) {
                                            break loop0;
                                        }
                                        i3 += i4;
                                        j5 += (long) i4;
                                        boolean z2 = j5 % PlaybackStateCompat.ACTION_PLAY_FROM_URI == 0 || j5 == C5488Sg.this.f62244a - C5488Sg.this.f62248e;
                                        long unused2 = C5488Sg.this.f62244a;
                                        long unused3 = C5488Sg.this.f62248e;
                                        C5488Sg.this.f62253j.pDU();
                                        C5488Sg.this.f62253j.m55751GA();
                                        if (z2) {
                                            synchronized (C5488Sg.this.f62245b) {
                                                C5492Sg.m55651c(C5488Sg.this.f62252i, bArr, Long.valueOf(j4).intValue(), i3, C5488Sg.this.f62253j.pDU());
                                            }
                                            j4 += (long) i3;
                                        }
                                    }
                                }
                                long unused4 = C5488Sg.this.f62248e;
                                long unused5 = C5488Sg.this.f62244a;
                                long unused6 = C5488Sg.this.f62244a;
                                long unused7 = C5488Sg.this.f62248e;
                                C5488Sg.this.f62253j.m55751GA();
                                inputStreamMo56856tN = inputStream;
                            } catch (Throwable unused8) {
                                try {
                                    C5488Sg.this.f62251h = false;
                                    C5488Sg c5488Sg2 = C5488Sg.this;
                                    c5488Sg2.f62244a = c5488Sg2.f62249f;
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable unused9) {
                                            return;
                                        }
                                    }
                                    if (rktVarMo56823vc != null) {
                                        rktVarMo56823vc.close();
                                    }
                                    abstractC5940EH.close();
                                    if (C5488Sg.this.f62251h) {
                                        if (length == j3) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    return;
                                } finally {
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                            if (rktVarMo56823vc != null) {
                                                rktVarMo56823vc.close();
                                            }
                                            abstractC5940EH.close();
                                            if (C5488Sg.this.f62251h && C5488Sg.this.f62246c.length() == C5488Sg.this.f62244a) {
                                                C5488Sg.this.m55610n();
                                            }
                                        } catch (Throwable unused10) {
                                        }
                                    } else {
                                        if (rktVarMo56823vc != null) {
                                            rktVarMo56823vc.close();
                                        }
                                        abstractC5940EH.close();
                                        if (C5488Sg.this.f62251h) {
                                            C5488Sg.this.m55610n();
                                        }
                                    }
                                }
                            }
                        } catch (Throwable unused11) {
                            inputStream = null;
                        }
                    } else {
                        C5488Sg.this.f62251h = false;
                        C5488Sg c5488Sg3 = C5488Sg.this;
                        c5488Sg3.f62244a = c5488Sg3.f62249f;
                        rktVarMo56823vc = null;
                    }
                    if (inputStreamMo56856tN != null) {
                        try {
                            inputStreamMo56856tN.close();
                        } catch (Throwable unused12) {
                            return;
                        }
                    }
                    if (rktVarMo56823vc != null) {
                        rktVarMo56823vc.close();
                    }
                    abstractC5940EH.close();
                    if (C5488Sg.this.f62251h && C5488Sg.this.f62246c.length() == C5488Sg.this.f62244a) {
                        C5488Sg.this.m55610n();
                    }
                } catch (Throwable unused13) {
                    rktVarMo56823vc = null;
                    inputStream = null;
                }
            }

            @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN
            public void YFl(InterfaceC5942Sg interfaceC5942Sg, IOException iOException) {
                C5488Sg.this.f62251h = false;
                C5488Sg.this.f62244a = -1L;
            }
        });
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.YFl.InterfaceC5490tN
    /* JADX INFO: renamed from: tN */
    public long mo55616tN() {
        if (m55600c()) {
            this.f62244a = this.f62247d.length();
        } else {
            synchronized (this.f62245b) {
                int i3 = 0;
                while (this.f62244a == -2147483648L) {
                    try {
                        i3 += 15;
                        try {
                            this.f62245b.wait(5L);
                            if (i3 > 20000) {
                                return -1L;
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("total length InterruptException");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return this.f62244a;
    }
}
