package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.p047Sg;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.C5499tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p053wN.YFl;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p049wN.C5492Sg;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN;
import com.bytedance.sdk.component.p114Sg.YFl.rkt;
import com.json.mediationsdk.logger.IronSourceError;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okio.Segment;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.YFl.Sg.Sg */
/* JADX INFO: loaded from: classes10.dex */
public class C5486Sg {

    /* JADX INFO: renamed from: a */
    private Context f62229a;

    /* JADX INFO: renamed from: b */
    private C5501tN f62230b;

    /* JADX INFO: renamed from: d */
    private File f62232d;

    /* JADX INFO: renamed from: e */
    private File f62233e;

    /* JADX INFO: renamed from: c */
    private volatile boolean f62231c = false;

    /* JADX INFO: renamed from: f */
    private final List f62234f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private volatile boolean f62235g = false;

    public C5486Sg(Context context, C5501tN c5501tN) {
        this.f62232d = null;
        this.f62233e = null;
        this.f62229a = context;
        this.f62230b = c5501tN;
        this.f62232d = C5492Sg.m55649a(c5501tN.m55752Sg(), c5501tN.pDU());
        this.f62233e = C5492Sg.m55652d(c5501tN.m55752Sg(), c5501tN.pDU());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m55574a() {
        try {
            this.f62233e.delete();
            this.f62232d.delete();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m55578e(C5501tN c5501tN, int i3) {
        synchronized (YFl.InterfaceC28253YFl.class) {
            try {
                for (YFl.InterfaceC28253YFl interfaceC28253YFl : this.f62234f) {
                    if (interfaceC28253YFl != null) {
                        interfaceC28253YFl.mo55771Sg(c5501tN, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m55579f() {
        if (this.f62233e.exists()) {
            return true;
        }
        if (!this.f62230b.m55757nc()) {
            if (this.f62232d.length() >= this.f62230b.m55759tN()) {
                return true;
            }
            if (this.f62230b.YFl() > 0 && this.f62232d.length() >= this.f62230b.YFl()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m55584l(C5501tN c5501tN, int i3) {
        synchronized (YFl.InterfaceC28253YFl.class) {
            try {
                for (YFl.InterfaceC28253YFl interfaceC28253YFl : this.f62234f) {
                    if (interfaceC28253YFl != null) {
                        interfaceC28253YFl.YFl(c5501tN, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m55585m(C5501tN c5501tN, int i3, String str) {
        synchronized (YFl.InterfaceC28253YFl.class) {
            try {
                for (YFl.InterfaceC28253YFl interfaceC28253YFl : this.f62234f) {
                    if (interfaceC28253YFl != null) {
                        interfaceC28253YFl.YFl(c5501tN, i3, str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m55586o(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private void m55587q() {
        AbstractC5951eT.YFl yFlM56858Sg = C5499tN.m55696a() != null ? C5499tN.m55696a().m56858Sg() : new AbstractC5951eT.YFl("v_preload");
        long jRkt = this.f62230b.rkt();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        yFlM56858Sg.YFl(jRkt, timeUnit).m56859Sg(this.f62230b.m55756lG(), timeUnit).m56860tN(this.f62230b.Wwa(), timeUnit);
        AbstractC5951eT abstractC5951eTYFl = yFlM56858Sg.YFl();
        AbstractC5941GA.YFl yFl = new AbstractC5941GA.YFl();
        final long length = this.f62232d.length();
        int iM55759tN = this.f62230b.m55759tN();
        boolean zM55757nc = this.f62230b.m55757nc();
        int iYFl = this.f62230b.YFl();
        if (iYFl > 0) {
            if (iYFl >= this.f62230b.NjR()) {
                zM55757nc = true;
            } else {
                iM55759tN = iYFl;
            }
        }
        yFl.YFl("videoPreload").YFl(6);
        if (zM55757nc) {
            yFl.YFl("RANGE", "bytes=" + length + "-").m56829Sg(this.f62230b.m55751GA()).YFl().m56831Sg();
        } else {
            yFl.YFl("RANGE", "bytes=" + length + "-" + iM55759tN).m56829Sg(this.f62230b.m55751GA()).YFl().m56831Sg();
        }
        abstractC5951eTYFl.YFl(yFl.m56831Sg()).YFl(new InterfaceC5954tN() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.YFl.Sg.Sg.1
            /* JADX WARN: Code duplicated, block: B:65:0x0159 A[Catch: all -> 0x015e, TryCatch #6 {all -> 0x015e, blocks: (B:63:0x014c, B:65:0x0159, B:68:0x0160), top: B:83:0x014c }] */
            @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN
            public void YFl(InterfaceC5942Sg interfaceC5942Sg, AbstractC5940EH abstractC5940EH) {
                int iMo56822tN;
                InputStream inputStreamMo56856tN;
                RandomAccessFile randomAccessFile;
                rkt rktVarMo56823vc;
                long jYFl;
                long j3 = length;
                rkt rktVar = null;
                rktVar = null;
                randomAccessFile = null;
                randomAccessFile = null;
                rktVar = null;
                RandomAccessFile randomAccessFile2 = null;
                if (abstractC5940EH != null) {
                    try {
                        boolean zAlY = abstractC5940EH.AlY();
                        if (!zAlY) {
                            C5486Sg c5486Sg = C5486Sg.this;
                            c5486Sg.m55585m(c5486Sg.f62230b, abstractC5940EH.mo56822tN(), abstractC5940EH.mo56824wN());
                            C5486Sg.this.m55586o(null);
                            C5486Sg.this.m55586o(null);
                            C5486Sg.this.m55586o(rktVar);
                        }
                        rktVarMo56823vc = abstractC5940EH.mo56823vc();
                        try {
                            rktVarMo56823vc = abstractC5940EH.mo56823vc();
                            if (!zAlY || rktVarMo56823vc == null) {
                                inputStreamMo56856tN = null;
                                jYFl = 0;
                            } else {
                                jYFl = length + rktVarMo56823vc.YFl();
                                inputStreamMo56856tN = rktVarMo56823vc.mo56856tN();
                            }
                            try {
                                if (inputStreamMo56856tN == null) {
                                    C5486Sg c5486Sg2 = C5486Sg.this;
                                    c5486Sg2.m55585m(c5486Sg2.f62230b, abstractC5940EH.mo56822tN(), abstractC5940EH.mo56824wN());
                                } else {
                                    randomAccessFile = new RandomAccessFile(C5486Sg.this.f62232d, "rw");
                                    try {
                                        byte[] bArr = new byte[Segment.SIZE];
                                        long j4 = 0;
                                        while (true) {
                                            int i3 = 0;
                                            while (true) {
                                                int i4 = inputStreamMo56856tN.read(bArr, i3, 8192 - i3);
                                                if (i4 == -1) {
                                                    if (C5486Sg.this.f62230b.m55757nc() && jYFl == C5486Sg.this.f62232d.length()) {
                                                        C5486Sg.this.m55589s();
                                                    }
                                                    C5486Sg c5486Sg3 = C5486Sg.this;
                                                    c5486Sg3.m55584l(c5486Sg3.f62230b, abstractC5940EH.mo56822tN());
                                                    randomAccessFile2 = randomAccessFile;
                                                } else if (C5486Sg.this.f62231c) {
                                                    C5486Sg c5486Sg4 = C5486Sg.this;
                                                    c5486Sg4.m55578e(c5486Sg4.f62230b, abstractC5940EH.mo56822tN());
                                                    C5486Sg.this.m55586o(randomAccessFile);
                                                } else {
                                                    i3 += i4;
                                                    j4 += (long) i4;
                                                    if (j4 % PlaybackStateCompat.ACTION_PLAY_FROM_URI == 0 || j4 == jYFl - length) {
                                                        C5492Sg.m55651c(randomAccessFile, bArr, Long.valueOf(j3).intValue(), i3, C5486Sg.this.f62230b.pDU());
                                                        j3 += (long) i3;
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        rktVar = rktVarMo56823vc;
                                        iMo56822tN = IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION;
                                        try {
                                            C5486Sg.this.m55574a();
                                            C5486Sg c5486Sg5 = C5486Sg.this;
                                            C5501tN c5501tN = c5486Sg5.f62230b;
                                            if (abstractC5940EH != null) {
                                                iMo56822tN = abstractC5940EH.mo56822tN();
                                            }
                                            c5486Sg5.m55585m(c5501tN, iMo56822tN, th.getMessage());
                                            C5486Sg.this.m55586o(randomAccessFile);
                                            C5486Sg.this.m55586o(inputStreamMo56856tN);
                                            C5486Sg.this.m55586o(rktVar);
                                        } finally {
                                            C5486Sg.this.m55586o(randomAccessFile);
                                            C5486Sg.this.m55586o(inputStreamMo56856tN);
                                            C5486Sg.this.m55586o(rktVar);
                                            C5486Sg.this.m55586o(abstractC5940EH);
                                            C5486Sg.this.f62230b.m55751GA();
                                            C5486Sg.this.f62230b.m55759tN();
                                            C5487tN.m55596b(C5486Sg.this.f62230b);
                                        }
                                    }
                                }
                                C5486Sg.this.m55586o(randomAccessFile2);
                            } catch (Throwable th2) {
                                th = th2;
                                randomAccessFile = randomAccessFile2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStreamMo56856tN = null;
                            randomAccessFile = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        inputStreamMo56856tN = null;
                        randomAccessFile = null;
                    }
                } else {
                    try {
                        C5486Sg c5486Sg6 = C5486Sg.this;
                        C5501tN c5501tN2 = c5486Sg6.f62230b;
                        iMo56822tN = IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION;
                        try {
                            c5486Sg6.m55585m(c5501tN2, IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, "Network link failed.");
                            rktVarMo56823vc = null;
                            inputStreamMo56856tN = null;
                            C5486Sg.this.m55586o(randomAccessFile2);
                        } catch (Throwable th5) {
                            th = th5;
                            inputStreamMo56856tN = null;
                            randomAccessFile = null;
                            C5486Sg.this.m55574a();
                            C5486Sg c5486Sg7 = C5486Sg.this;
                            C5501tN c5501tN3 = c5486Sg7.f62230b;
                            if (abstractC5940EH != null) {
                                iMo56822tN = abstractC5940EH.mo56822tN();
                            }
                            c5486Sg7.m55585m(c5501tN3, iMo56822tN, th.getMessage());
                            C5486Sg.this.m55586o(randomAccessFile);
                            C5486Sg.this.m55586o(inputStreamMo56856tN);
                            C5486Sg.this.m55586o(rktVar);
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        iMo56822tN = IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION;
                    }
                }
                C5486Sg.this.m55586o(inputStreamMo56856tN);
                C5486Sg.this.m55586o(rktVarMo56823vc);
            }

            @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN
            public void YFl(InterfaceC5942Sg interfaceC5942Sg, IOException iOException) {
                C5486Sg c5486Sg = C5486Sg.this;
                c5486Sg.m55585m(c5486Sg.f62230b, IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, iOException.getMessage());
                C5487tN.m55596b(C5486Sg.this.f62230b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public void m55589s() {
        try {
            if (this.f62232d.renameTo(this.f62233e)) {
                return;
            }
            throw new IOException("Error renaming file " + this.f62232d + " to " + this.f62233e + " for completion!");
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: g */
    public C5501tN m55591g() {
        return this.f62230b;
    }

    /* JADX INFO: renamed from: n */
    public void m55592n(YFl.InterfaceC28253YFl interfaceC28253YFl) {
        if (this.f62235g) {
            synchronized (YFl.InterfaceC28253YFl.class) {
                this.f62234f.add(interfaceC28253YFl);
            }
            return;
        }
        this.f62234f.add(interfaceC28253YFl);
        if (m55579f()) {
            this.f62230b.DSW(1);
            m55584l(this.f62230b, 200);
            C5487tN.m55596b(this.f62230b);
        } else {
            this.f62235g = true;
            this.f62230b.DSW(0);
            m55587q();
        }
    }

    /* JADX INFO: renamed from: p */
    public void m55593p(boolean z2) {
        this.f62231c = z2;
    }
}
