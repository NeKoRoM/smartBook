package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.C5469tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p044tN.C5476Sg;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p044tN.C5477tN;
import com.json.C13293am;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.util.List;
import okio.Segment;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.Sg */
/* JADX INFO: loaded from: classes10.dex */
class C5467Sg extends com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl {

    /* JADX INFO: renamed from: r */
    private final int f62087r;

    /* JADX INFO: renamed from: s */
    private final Sg f62088s;

    /* JADX INFO: renamed from: t */
    final Object f62089t;

    /* JADX INFO: renamed from: u */
    final Object f62090u;

    /* JADX INFO: renamed from: v */
    private volatile qsH.YFl f62091v;

    /* JADX INFO: renamed from: w */
    private volatile C5476Sg f62092w;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.Sg$Sg */
    /* JADX INFO: loaded from: classes6.dex */
    public interface Sg {
        /* JADX INFO: renamed from: a */
        void mo55413a(C5467Sg c5467Sg);
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.Sg$YFl */
    /* JADX INFO: loaded from: classes3.dex */
    static final class YFl {

        /* JADX INFO: renamed from: a */
        String f62093a;

        /* JADX INFO: renamed from: b */
        String f62094b;

        /* JADX INFO: renamed from: c */
        YoT f62095c;

        /* JADX INFO: renamed from: d */
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.YFl f62096d;

        /* JADX INFO: renamed from: e */
        C5469tN f62097e;

        /* JADX INFO: renamed from: f */
        List f62098f;

        /* JADX INFO: renamed from: g */
        int f62099g;

        /* JADX INFO: renamed from: h */
        NjR f62100h;

        /* JADX INFO: renamed from: i */
        Sg f62101i;

        /* JADX INFO: renamed from: j */
        Object f62102j;

        YFl() {
        }

        /* JADX INFO: renamed from: a */
        YFl m55446a(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("key == null");
            }
            this.f62094b = str;
            return this;
        }

        /* JADX INFO: renamed from: b */
        YFl m55447b(int i3) {
            this.f62099g = i3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        YFl m55448c(NjR njR) {
            this.f62100h = njR;
            return this;
        }

        /* JADX INFO: renamed from: d */
        YFl m55449d(Sg sg) {
            this.f62101i = sg;
            return this;
        }

        /* JADX INFO: renamed from: e */
        YFl m55450e(C5469tN c5469tN) {
            if (c5469tN == null) {
                throw new IllegalArgumentException("db == null");
            }
            this.f62097e = c5469tN;
            return this;
        }

        /* JADX INFO: renamed from: f */
        YFl m55451f(com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.YFl yFl) {
            if (yFl == null) {
                throw new IllegalArgumentException("cache == null");
            }
            this.f62096d = yFl;
            return this;
        }

        /* JADX INFO: renamed from: g */
        YFl m55452g(YoT yoT) {
            if (yoT == null) {
                throw new IllegalArgumentException("urls is empty");
            }
            this.f62095c = yoT;
            return this;
        }

        /* JADX INFO: renamed from: h */
        YFl m55453h(Object obj) {
            this.f62102j = obj;
            return this;
        }

        /* JADX INFO: renamed from: i */
        YFl m55454i(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("rawKey == null");
            }
            this.f62093a = str;
            return this;
        }

        /* JADX INFO: renamed from: j */
        YFl m55455j(List list) {
            this.f62098f = list;
            return this;
        }

        /* JADX INFO: renamed from: k */
        C5467Sg m55456k() {
            if (this.f62096d == null || this.f62097e == null || TextUtils.isEmpty(this.f62093a) || TextUtils.isEmpty(this.f62094b) || this.f62095c == null) {
                throw new IllegalArgumentException();
            }
            return new C5467Sg(this);
        }
    }

    C5467Sg(YFl yFl) {
        super(yFl.f62096d, yFl.f62097e);
        this.f62087r = yFl.f62099g;
        this.f62088s = yFl.f62101i;
        this.f62089t = this;
        this.f62124i = yFl.f62093a;
        this.f62125j = yFl.f62094b;
        this.f62123h = yFl.f62098f;
        this.f62127l = yFl.f62095c;
        this.f62126k = yFl.f62100h;
        this.f62090u = yFl.f62102j;
    }

    /* JADX INFO: renamed from: l */
    private void m55442l(YoT.YFl yFl) throws Throwable {
        File fileMo55477d = this.f62118b.mo55477d(this.f62125j);
        long length = fileMo55477d.length();
        int i3 = this.f62087r;
        if (i3 > 0 && length >= i3) {
            if (C5481wN.f62206d) {
                Log.i("TAG_PROXY_DownloadTask", "no necessary to download for " + this.f62125j + ", cache file size: " + length + ", max: " + this.f62087r);
                return;
            }
            return;
        }
        int iM55474i = m55474i();
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.YFl yFlM55463e = this.f62119c.m55463e(this.f62125j, iM55474i);
        if (yFlM55463e != null && length >= yFlM55463e.f62105c) {
            if (C5481wN.f62206d) {
                Log.i("TAG_PROXY_DownloadTask", "file download complete, key: " + this.f62125j);
                return;
            }
            return;
        }
        m55475j();
        int i4 = (int) length;
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl yFlM55471e = m55471e(yFl, i4, this.f62087r, C13293am.f99294a);
        if (yFlM55471e == null) {
            return;
        }
        boolean z2 = true;
        qsH qsh = null;
        try {
            m55475j();
            String strM55637m = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55637m(yFlM55471e, this.f62126k == null && C5481wN.f62209g, true);
            if (strM55637m != null) {
                throw new C5477tN(strM55637m + ", rawKey: " + this.f62124i + ", url: " + yFl);
            }
            int iM55631g = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55631g(yFlM55471e);
            if (yFlM55463e != null && yFlM55463e.f62105c != iM55631g) {
                if (C5481wN.f62206d) {
                    Log.e("TAG_PROXY_DownloadTask", "Content-Length not match, old: " + yFlM55463e.f62105c + ", " + iM55631g + ", key: " + this.f62125j);
                }
                throw new C5476Sg("Content-Length not match, old length: " + yFlM55463e.f62105c + ", new length: " + iM55631g + ", rawKey: " + this.f62124i + ", currentUrl: " + yFl + ", previousInfo: " + yFlM55463e.f62107e);
            }
            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55633i(yFlM55471e, this.f62119c, this.f62125j, iM55474i);
            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.YFl yFlM55463e2 = this.f62119c.m55463e(this.f62125j, iM55474i);
            int i5 = yFlM55463e2 == null ? 0 : yFlM55463e2.f62105c;
            InputStream inputStreamMo55553a = yFlM55471e.mo55553a();
            qsH qsh2 = new qsH(fileMo55477d, C5481wN.f62208f ? "rwd" : "rw");
            try {
                qsh2.m55504c(length);
                if (C5481wN.f62206d) {
                    Log.i("TAG_PROXY_DownloadTask", "preload start from: ".concat(String.valueOf(length)));
                }
                byte[] bArr = new byte[Segment.SIZE];
                while (true) {
                    int i6 = inputStreamMo55553a.read(bArr);
                    if (i6 >= 0) {
                        m55475j();
                        if (i6 > 0) {
                            qsh2.m55505d(bArr, 0, i6);
                            i4 += i6;
                            if (this.f62126k != null) {
                                synchronized (this.f62089t) {
                                    this.f62089t.notifyAll();
                                }
                            }
                            this.f62120d.addAndGet(i6);
                            m55472g(i5, i4);
                        }
                        int i7 = this.f62087r;
                        if (i7 > 0 && i4 >= i7) {
                            boolean z3 = C5481wN.f62206d;
                            if (z3) {
                                Log.w("TAG_PROXY_DownloadTask", "download, more data received, currentCacheFileSize: " + i4 + ", max: " + this.f62087r);
                            }
                            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55642r(yFlM55471e.mo55553a());
                            qsh2.m55503b();
                            mo55425f();
                            if (z3) {
                                Log.w("TAG_PROXY_DownloadTask", "cancel call");
                                return;
                            }
                            return;
                        }
                        m55475j();
                    } else {
                        try {
                            m55473h();
                            if (C5481wN.f62206d) {
                                Log.i("TAG_PROXY_DownloadTask", "download succeed, no need to cancel call");
                            }
                            com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55642r(yFlM55471e.mo55553a());
                            qsh2.m55503b();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            qsh = qsh2;
                            z2 = false;
                        }
                    }
                    com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55642r(yFlM55471e.mo55553a());
                    if (qsh != null) {
                        qsh.m55503b();
                    }
                    if (z2) {
                        mo55425f();
                        if (C5481wN.f62206d) {
                            Log.w("TAG_PROXY_DownloadTask", "cancel call");
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                qsh = qsh2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m55443m() {
        while (this.f62127l.m55498c()) {
            m55475j();
            YoT.YFl yFlM55497b = this.f62127l.m55497b();
            try {
                m55442l(yFlM55497b);
                return true;
            } catch (qsH.YFl e3) {
                this.f62091v = e3;
                m55469b();
                return false;
            } catch (C5476Sg e4) {
                this.f62092w = e4;
                return false;
            } catch (C5477tN unused) {
                yFlM55497b.m55500b();
                m55469b();
            } catch (IOException e5) {
                if (e5 instanceof SocketTimeoutException) {
                    yFlM55497b.m55499a();
                }
                if (!m55470c()) {
                    m55469b();
                }
            } catch (Throwable unused2) {
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    C5476Sg m55444k() {
        return this.f62092w;
    }

    /* JADX INFO: renamed from: n */
    qsH.YFl m55445n() {
        return this.f62091v;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f62118b.mo55479c(this.f62125j);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            m55443m();
        } catch (Throwable unused) {
        }
        this.f62121f.set(SystemClock.elapsedRealtime() - jElapsedRealtime);
        this.f62118b.mo55478b(this.f62125j);
        Sg sg = this.f62088s;
        if (sg != null) {
            sg.mo55413a(this);
        }
    }
}
