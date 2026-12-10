package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg;

import android.os.SystemClock;
import android.util.Log;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.C5469tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p044tN.AlY;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p044tN.C5476Sg;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p044tN.C5477tN;
import com.bytedance.sdk.component.qsH.C6119vc;
import com.bytedance.sdk.component.qsH.qsH;
import com.json.C13293am;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
class DSW extends com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl {

    /* JADX INFO: renamed from: r */
    private final Socket f62057r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC5464tN f62058s;

    /* JADX INFO: renamed from: t */
    private final AlY f62059t;

    /* JADX INFO: renamed from: u */
    private volatile C5467Sg f62060u;

    /* JADX INFO: renamed from: v */
    private volatile boolean f62061v;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.DSW$Sg */
    /* JADX INFO: loaded from: classes14.dex */
    private static class C5463Sg {

        /* JADX INFO: renamed from: a */
        private final OutputStream f62065a;

        /* JADX INFO: renamed from: b */
        private int f62066b;

        /* JADX INFO: renamed from: c */
        private boolean f62067c;

        C5463Sg(OutputStream outputStream, int i3) {
            this.f62065a = outputStream;
            this.f62066b = i3;
        }

        /* JADX INFO: renamed from: a */
        int m55426a() {
            return this.f62066b;
        }

        /* JADX INFO: renamed from: b */
        void m55427b(byte[] bArr, int i3, int i4) throws AlY {
            try {
                this.f62065a.write(bArr, i3, i4);
                this.f62066b += i4;
            } catch (IOException e3) {
                throw new AlY(e3);
            }
        }

        /* JADX INFO: renamed from: c */
        void m55428c(byte[] bArr, int i3, int i4) throws AlY {
            if (this.f62067c) {
                return;
            }
            try {
                this.f62065a.write(bArr, i3, i4);
                this.f62067c = true;
            } catch (IOException e3) {
                throw new AlY(e3);
            }
        }

        /* JADX INFO: renamed from: d */
        boolean m55429d() {
            return this.f62067c;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class YFl {

        /* JADX INFO: renamed from: a */
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.YFl f62068a;

        /* JADX INFO: renamed from: b */
        C5469tN f62069b;

        /* JADX INFO: renamed from: c */
        Socket f62070c;

        /* JADX INFO: renamed from: d */
        InterfaceC5464tN f62071d;

        YFl() {
        }

        /* JADX INFO: renamed from: a */
        YFl m55430a(InterfaceC5464tN interfaceC5464tN) {
            this.f62071d = interfaceC5464tN;
            return this;
        }

        /* JADX INFO: renamed from: b */
        YFl m55431b(C5469tN c5469tN) {
            if (c5469tN == null) {
                throw new IllegalArgumentException("db == null");
            }
            this.f62069b = c5469tN;
            return this;
        }

        /* JADX INFO: renamed from: c */
        YFl m55432c(Socket socket) {
            if (socket == null) {
                throw new IllegalArgumentException("socket == null");
            }
            this.f62070c = socket;
            return this;
        }

        /* JADX INFO: renamed from: d */
        DSW m55433d() {
            if (this.f62069b == null || this.f62070c == null) {
                throw new IllegalArgumentException();
            }
            return new DSW(this);
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.DSW$tN */
    /* JADX INFO: loaded from: classes6.dex */
    public interface InterfaceC5464tN {
        /* JADX INFO: renamed from: a */
        void mo55434a(DSW dsw);

        /* JADX INFO: renamed from: b */
        void mo55435b(DSW dsw);
    }

    DSW(YFl yFl) {
        super(yFl.f62068a, yFl.f62069b);
        this.f62061v = true;
        this.f62057r = yFl.f62070c;
        this.f62058s = yFl.f62071d;
        this.f62059t = AlY.m55401o();
    }

    /* JADX INFO: renamed from: k */
    private void m55415k(C5463Sg c5463Sg, YoT.YFl yFl) throws Throwable {
        qsH qsh;
        m55416l();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int iM55426a = c5463Sg.m55426a();
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl yFlM55471e = m55471e(yFl, iM55426a, this.f62126k.f62074c.f62081e, C13293am.f99294a);
        if (yFlM55471e == null) {
            return;
        }
        qsH qsh2 = null;
        int i3 = 0;
        try {
            String strM55637m = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55637m(yFlM55471e, false, true);
            if (strM55637m != null) {
                throw new C5477tN(strM55637m + ", rawKey: " + this.f62124i + ", url: " + yFl);
            }
            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.YFl yFlM55463e = this.f62119c.m55463e(this.f62125j, m55474i());
            int iM55631g = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55631g(yFlM55471e);
            if (yFlM55463e != null && yFlM55463e.f62105c != iM55631g) {
                if (C5481wN.f62206d) {
                    Log.e("TAG_PROXY_ProxyTask", "Content-Length not match, old: " + yFlM55463e.f62105c + ", " + iM55631g + ", key: " + this.f62125j);
                }
                throw new C5476Sg("Content-Length not match, old length: " + yFlM55463e.f62105c + ", new length: " + iM55631g + ", rawKey: " + this.f62124i + ", currentUrl: " + yFl + ", previousInfo: " + yFlM55463e.f62107e);
            }
            if (!c5463Sg.m55429d()) {
                String strM55636l = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55636l(yFlM55471e, iM55426a);
                m55475j();
                byte[] bytes = strM55636l.getBytes(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.f62265b);
                c5463Sg.m55428c(bytes, 0, bytes.length);
            }
            m55475j();
            File fileMo55476a = this.f62118b.mo55476a(this.f62125j);
            if (!this.f62061v || fileMo55476a == null || fileMo55476a.length() < c5463Sg.m55426a()) {
                if (C5481wN.f62206d) {
                    Log.w("TAG_PROXY_ProxyTask", "can't write to cache file in network task, cache file size: " + fileMo55476a.length() + ", from: " + c5463Sg.m55426a());
                }
                qsh = null;
            } else {
                com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55633i(yFlM55471e, this.f62119c, this.f62125j, this.f62126k.f62074c.f62077a);
                try {
                    qsh = new qsH(fileMo55476a, "rwd");
                    try {
                        qsh.m55504c(c5463Sg.m55426a());
                        if (C5481wN.f62206d) {
                            Log.i("TAG_PROXY_ProxyTask", "can write to cache file in network task, cache file size: " + fileMo55476a.length() + ", from: " + c5463Sg.m55426a());
                        }
                    } catch (Throwable th) {
                        th = th;
                        qsh2 = qsh;
                    }
                } catch (qsH.YFl unused) {
                    qsh = null;
                }
            }
            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.YFl yFlM55463e2 = this.f62119c.m55463e(this.f62125j, m55474i());
            int i4 = yFlM55463e2 == null ? 0 : yFlM55463e2.f62105c;
            byte[] bArr = new byte[Segment.SIZE];
            InputStream inputStreamMo55553a = yFlM55471e.mo55553a();
            int i5 = 0;
            while (true) {
                try {
                    int i6 = inputStreamMo55553a.read(bArr);
                    if (i6 < 0) {
                        break;
                    }
                    m55475j();
                    if (i6 > 0) {
                        c5463Sg.m55427b(bArr, 0, i6);
                        i5 += i6;
                        if (qsh != null) {
                            try {
                                qsh.m55505d(bArr, 0, i6);
                            } catch (Throwable th2) {
                                qsh.m55503b();
                                try {
                                    if (C5481wN.f62206d) {
                                        Log.e("TAG_PROXY_ProxyTask", "append to cache file error in network task!!! " + Log.getStackTraceString(th2));
                                    }
                                    qsh = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        }
                        m55472g(i4, c5463Sg.m55426a());
                    }
                    m55475j();
                } catch (Throwable th4) {
                    th = th4;
                    qsh2 = qsh;
                }
                th = th4;
                qsh2 = qsh;
                i3 = i5;
                com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55642r(yFlM55471e.mo55553a());
                if (qsh2 != null) {
                    qsh2.m55503b();
                }
                this.f62120d.addAndGet(i3);
                this.f62121f.addAndGet(SystemClock.elapsedRealtime() - jElapsedRealtime);
                throw th;
            }
            if (C5481wN.f62206d) {
                Log.i("TAG_PROXY_ProxyTask", "read from net complete!");
            }
            m55473h();
            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55642r(yFlM55471e.mo55553a());
            if (qsh != null) {
                qsh.m55503b();
            }
            this.f62120d.addAndGet(i5);
            this.f62121f.addAndGet(SystemClock.elapsedRealtime() - jElapsedRealtime);
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX INFO: renamed from: l */
    private void m55416l() {
        C5467Sg c5467Sg = this.f62060u;
        this.f62060u = null;
        if (c5467Sg != null) {
            c5467Sg.mo55425f();
        }
    }

    /* JADX INFO: renamed from: m */
    private void m55417m(C5463Sg c5463Sg, YoT.YFl yFl) throws AlY {
        byte[] bArrM55422r = m55422r(this.f62119c.m55463e(this.f62125j, this.f62126k.f62074c.f62077a), c5463Sg, yFl);
        if (bArrM55422r == null) {
            return;
        }
        c5463Sg.m55428c(bArrM55422r, 0, bArrM55422r.length);
    }

    /* JADX INFO: renamed from: o */
    private void m55419o(C5463Sg c5463Sg, YoT.YFl yFl) throws Throwable {
        if ("HEAD".equalsIgnoreCase(this.f62126k.f62072a.f62084a)) {
            m55417m(c5463Sg, yFl);
        } else {
            m55424t(c5463Sg, yFl);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m55420p(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.YFl yFl, File file, C5463Sg c5463Sg, YoT.YFl yFl2) throws Throwable {
        final com.bytedance.sdk.component.qsH.DSW dsw;
        C5467Sg c5467Sg;
        if (!c5463Sg.m55429d()) {
            byte[] bArrM55422r = m55422r(yFl, c5463Sg, yFl2);
            m55475j();
            if (bArrM55422r == null) {
                return;
            } else {
                c5463Sg.m55428c(bArrM55422r, 0, bArrM55422r.length);
            }
        }
        qsH qsh = null;
        if (yFl == null && (yFl = this.f62119c.m55463e(this.f62125j, this.f62126k.f62074c.f62077a)) == null) {
            if (C5481wN.f62206d) {
                Log.e("TAG_PROXY_ProxyTask", "failed to get video header info from db");
            }
            m55422r(null, c5463Sg, yFl2);
            yFl = this.f62119c.m55463e(this.f62125j, this.f62126k.f62074c.f62077a);
            if (yFl == null) {
                throw new C5477tN("failed to get header, rawKey: " + this.f62124i + ", url: " + yFl2);
            }
        }
        if (file.length() >= yFl.f62105c || !((c5467Sg = this.f62060u) == null || c5467Sg.m55470c() || c5467Sg.m55468a())) {
            dsw = null;
        } else {
            C5467Sg c5467SgM55456k = new C5467Sg.YFl().m55451f(this.f62118b).m55450e(this.f62119c).m55454i(this.f62124i).m55446a(this.f62125j).m55452g(new YoT(yFl2.f62160a)).m55455j(this.f62123h).m55448c(this.f62126k).m55449d(new C5467Sg.Sg() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.DSW.1
                @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.C5467Sg.Sg
                /* JADX INFO: renamed from: a */
                public void mo55413a(C5467Sg c5467Sg2) throws Throwable {
                    DSW.this.f62120d.addAndGet(c5467Sg2.f62120d.get());
                    DSW.this.f62121f.addAndGet(c5467Sg2.f62121f.get());
                    synchronized (c5467Sg2.f62089t) {
                        c5467Sg2.f62089t.notifyAll();
                    }
                    if (c5467Sg2.m55468a()) {
                        DSW.this.f62059t.m55409k(DSW.this.m55469b(), null);
                    }
                }
            }).m55456k();
            this.f62060u = c5467SgM55456k;
            dsw = new com.bytedance.sdk.component.qsH.DSW(c5467SgM55456k, null, 10, 1);
            C6119vc.m57448Sg(new qsH("processCacheNetWorkConcurrent") { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.DSW.2
                @Override // java.lang.Runnable
                public void run() {
                    dsw.run();
                }
            });
            if (C5481wN.f62206d) {
                Log.e("TAG_PROXY_ProxyTask", "fire download in process cache task");
            }
        }
        byte[] bArr = new byte[Segment.SIZE];
        try {
            qsH qsh2 = new qsH(file, "r");
            try {
                qsh2.m55504c(c5463Sg.m55426a());
                int iMin = this.f62126k.f62074c.f62081e > 0 ? Math.min(yFl.f62105c, this.f62126k.f62074c.f62081e) : yFl.f62105c;
                while (c5463Sg.m55426a() < iMin) {
                    m55475j();
                    int iM55502a = qsh2.m55502a(bArr);
                    if (iM55502a <= 0) {
                        C5467Sg c5467Sg2 = this.f62060u;
                        if (c5467Sg2 != null) {
                            C5476Sg c5476SgM55444k = c5467Sg2.m55444k();
                            if (c5476SgM55444k != null) {
                                throw c5476SgM55444k;
                            }
                            qsH.YFl yFlM55445n = c5467Sg2.m55445n();
                            if (yFlM55445n != null) {
                                throw yFlM55445n;
                            }
                        }
                        if (c5467Sg2 != null && !c5467Sg2.m55470c() && !c5467Sg2.m55468a()) {
                            m55475j();
                            synchronized (c5467Sg2.f62089t) {
                                try {
                                    c5467Sg2.f62089t.wait(1000L);
                                } catch (InterruptedException unused) {
                                }
                            }
                        }
                        if (C5481wN.f62206d) {
                            Log.e("TAG_PROXY_ProxyTask", "download task has finished!!!");
                        }
                        throw new C5477tN("illegal state download task has finished, rawKey: " + this.f62124i + ", url: " + yFl2);
                    }
                    c5463Sg.m55427b(bArr, 0, iM55502a);
                    m55475j();
                }
                if (C5481wN.f62206d) {
                    Log.i("TAG_PROXY_ProxyTask", "read cache file complete: " + c5463Sg.m55426a() + ", " + iMin);
                }
                m55473h();
                qsh2.m55503b();
                if (dsw != null) {
                    try {
                        dsw.get();
                    } catch (Throwable unused2) {
                    }
                }
            } catch (Throwable th) {
                th = th;
                qsh = qsh2;
                if (qsh != null) {
                    qsh.m55503b();
                }
                if (dsw != null) {
                    try {
                        dsw.get();
                    } catch (Throwable unused3) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: q */
    private boolean m55421q(C5463Sg c5463Sg) throws Throwable {
        while (this.f62127l.m55498c()) {
            m55475j();
            YoT.YFl yFlM55497b = this.f62127l.m55497b();
            try {
                m55419o(c5463Sg, yFlM55497b);
                return true;
            } catch (qsH.YFl e3) {
                if (C5481wN.f62206d) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e3));
                }
                this.f62061v = false;
                m55469b();
            } catch (AlY e4) {
                if (C5481wN.f62206d) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e4));
                }
                return true;
            } catch (C5476Sg e5) {
                if (C5481wN.f62206d) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e5));
                }
                return false;
            } catch (C5477tN unused) {
                yFlM55497b.m55500b();
                m55469b();
            } catch (IOException e6) {
                if (e6 instanceof SocketTimeoutException) {
                    yFlM55497b.m55499a();
                }
                if (!m55470c()) {
                    m55469b();
                } else if (C5481wN.f62206d) {
                    if ("Canceled".equalsIgnoreCase(e6.getMessage())) {
                        Log.w("TAG_PROXY_ProxyTask", "okhttp call canceled");
                    } else {
                        Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e6));
                    }
                }
            } catch (Exception e7) {
                if (C5481wN.f62206d) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e7));
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    private byte[] m55422r(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.YFl yFl, C5463Sg c5463Sg, YoT.YFl yFl2) {
        if (yFl != null) {
            if (C5481wN.f62206d) {
                Log.i("TAG_PROXY_ProxyTask", "get header from db");
            }
            return com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55635k(yFl, c5463Sg.m55426a()).getBytes(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.f62265b);
        }
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl yFlM55471e = m55471e(yFl2, 0, -1, "HEAD");
        if (yFlM55471e == null) {
            return null;
        }
        try {
            String strM55637m = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55637m(yFlM55471e, false, false);
            if (strM55637m == null) {
                com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.YFl yFlM55633i = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55633i(yFlM55471e, this.f62119c, this.f62125j, this.f62126k.f62074c.f62077a);
                if (C5481wN.f62206d) {
                    Log.w("TAG_PROXY_ProxyTask", "get header from network");
                }
                byte[] bytes = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55635k(yFlM55633i, c5463Sg.m55426a()).getBytes(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.f62265b);
                com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55642r(yFlM55471e.mo55553a());
                return bytes;
            }
            throw new C5477tN(strM55637m + ", rawKey: " + this.f62124i + ", url: " + yFl2);
        } catch (Throwable th) {
            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55642r(yFlM55471e.mo55553a());
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    private C5463Sg m55423s() {
        try {
            this.f62126k = NjR.m55436a(this.f62057r.getInputStream());
            OutputStream outputStream = this.f62057r.getOutputStream();
            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.YFl yFl = this.f62126k.f62074c.f62077a == 1 ? C5481wN.f62203a : C5481wN.f62204b;
            if (yFl == null) {
                if (C5481wN.f62206d) {
                    Log.e("TAG_PROXY_ProxyTask", "cache is null");
                }
                return null;
            }
            this.f62118b = yFl;
            this.f62124i = this.f62126k.f62074c.f62078b;
            this.f62125j = this.f62126k.f62074c.f62079c;
            this.f62127l = new YoT(this.f62126k.f62074c.f62083g);
            this.f62123h = this.f62126k.f62073b;
            if (C5481wN.f62206d) {
                Log.i("TAG_PROXY_ProxyTask", "request from MediaPlayer:    " + this.f62126k.toString());
            }
            return new C5463Sg(outputStream, this.f62126k.f62074c.f62080d);
        } catch (NjR.AlY e3) {
            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55646v(this.f62057r);
            if (C5481wN.f62206d) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e3));
            }
            if (this.f62118b != null) {
                m55469b();
            }
            return null;
        } catch (IOException e4) {
            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55646v(this.f62057r);
            if (C5481wN.f62206d) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e4));
            }
            if (this.f62118b != null) {
                m55469b();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    private void m55424t(C5463Sg c5463Sg, YoT.YFl yFl) throws Throwable {
        if (this.f62061v) {
            File fileMo55477d = this.f62118b.mo55477d(this.f62125j);
            long length = fileMo55477d.length();
            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.YFl yFlM55463e = this.f62119c.m55463e(this.f62125j, this.f62126k.f62074c.f62077a);
            int iM55426a = c5463Sg.m55426a();
            if (length > c5463Sg.m55426a()) {
                if (C5481wN.f62206d) {
                    Log.i("TAG_PROXY_ProxyTask", "cache hit, remainSize: " + (length - ((long) iM55426a)));
                }
                m55420p(yFlM55463e, fileMo55477d, c5463Sg, yFl);
                return;
            }
        } else {
            c5463Sg.m55426a();
        }
        m55415k(c5463Sg, yFl);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl
    /* JADX INFO: renamed from: f */
    public void mo55425f() {
        super.mo55425f();
        m55416l();
    }

    @Override // java.lang.Runnable
    public void run() {
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.YFl yFlM55463e;
        C5463Sg c5463SgM55423s = m55423s();
        if (c5463SgM55423s == null) {
            return;
        }
        InterfaceC5464tN interfaceC5464tN = this.f62058s;
        if (interfaceC5464tN != null) {
            interfaceC5464tN.mo55434a(this);
        }
        this.f62118b.mo55479c(this.f62125j);
        if (C5481wN.f62212j != 0 && ((yFlM55463e = this.f62119c.m55463e(this.f62125j, this.f62126k.f62074c.f62077a)) == null || this.f62118b.mo55477d(this.f62125j).length() < yFlM55463e.f62105c)) {
            this.f62059t.m55409k(m55469b(), this.f62125j);
        }
        try {
            m55421q(c5463SgM55423s);
        } catch (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p044tN.YFl e3) {
            if (C5481wN.f62206d) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e3));
            }
        } catch (Throwable th) {
            if (C5481wN.f62206d) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(th));
            }
        }
        this.f62118b.mo55478b(this.f62125j);
        this.f62059t.m55409k(m55469b(), null);
        mo55425f();
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55646v(this.f62057r);
        InterfaceC5464tN interfaceC5464tN2 = this.f62058s;
        if (interfaceC5464tN2 != null) {
            interfaceC5464tN2.mo55435b(this);
        }
    }
}
