package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY;

import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.C5497Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.C5499tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bytedance.sdk.component.qsH.NjR;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes11.dex */
public class AlY implements InterfaceC5454tN.AlY, InterfaceC5454tN.DSW, InterfaceC5454tN.Sg, InterfaceC5454tN.YFl, InterfaceC5454tN.tN, InterfaceC5454tN.vc, InterfaceC5454tN.wN, com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl, HandlerC6128bZ.YFl {

    /* JADX INFO: renamed from: bZ */
    private static final SparseIntArray f61968bZ = new SparseIntArray();
    private int AlY;

    /* JADX INFO: renamed from: GA */
    private HandlerC6128bZ f61970GA;

    /* JADX INFO: renamed from: GS */
    private volatile boolean f61971GS;
    private boolean NjR;

    /* JADX INFO: renamed from: Sg */
    private SurfaceHolder f61974Sg;
    private boolean UZM;
    private SurfaceTexture YFl;
    private boolean aIu;

    /* JADX INFO: renamed from: nc */
    private boolean f61983nc;
    private ArrayList<Runnable> wXo;

    /* JADX INFO: renamed from: tN */
    private int f61986tN = 0;

    /* JADX INFO: renamed from: wN */
    private boolean f61988wN = false;

    /* JADX INFO: renamed from: vc */
    private volatile InterfaceC5454tN f61987vc = null;
    private final boolean DSW = false;
    private boolean qsH = false;

    /* JADX INFO: renamed from: eT */
    private volatile int f61977eT = InterfaceC13347c3.c.b.f99503b;
    private long YoT = -1;
    private boolean pDU = false;

    /* JADX INFO: renamed from: EH */
    private long f61969EH = 0;
    private long rkt = Long.MIN_VALUE;

    /* JADX INFO: renamed from: lG */
    private long f61979lG = 0;
    private long Wwa = 0;

    /* JADX INFO: renamed from: qO */
    private long f61985qO = 0;

    /* JADX INFO: renamed from: Ne */
    private int f61973Ne = 0;
    private String VOe = "0";

    /* JADX INFO: renamed from: YI */
    private final List<WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl>> f61976YI = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: Ga */
    private C5501tN f61972Ga = null;
    private boolean dXO = false;
    private CountDownLatch Cfr = new CountDownLatch(1);

    /* JADX INFO: renamed from: hQ */
    private volatile int f61978hQ = 200;

    /* JADX INFO: renamed from: pq */
    private AtomicBoolean f61984pq = new AtomicBoolean(false);

    /* JADX INFO: renamed from: mn */
    private Surface f61982mn = null;

    /* JADX INFO: renamed from: zB */
    private final Runnable f61989zB = new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.AlY.1
        @Override // java.lang.Runnable
        public void run() {
            if (AlY.this.f61987vc == null) {
                return;
            }
            long jMo55356lG = AlY.this.mo55356lG();
            if (jMo55356lG > 0 && Build.VERSION.SDK_INT >= 23 && AlY.this.mo55361vc() && AlY.this.rkt != Long.MIN_VALUE) {
                try {
                    if (AlY.this.rkt == jMo55356lG) {
                        if (!AlY.this.pDU && AlY.this.f61979lG >= 400) {
                            AlY.this.m55324d(IronSourceError.ERROR_NT_LOAD_AFTER_LONG_INITIATION, 800);
                            AlY.this.pDU = true;
                        }
                        AlY.this.f61979lG += (long) AlY.this.f61978hQ;
                    } else {
                        if (AlY.this.pDU) {
                            AlY.this.f61969EH += AlY.this.f61979lG;
                            AlY.this.m55324d(IronSourceError.ERROR_NT_INIT_FAILED_AFTER_LOAD, 800);
                            long unused = AlY.this.f61969EH;
                            int unused2 = AlY.this.f61986tN;
                        }
                        AlY.this.f61979lG = 0L;
                        AlY.this.pDU = false;
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            if (AlY.this.rkt() > 0) {
                if (AlY.this.rkt != jMo55356lG) {
                    if (C5499tN.m55705j()) {
                        long unused3 = AlY.this.rkt;
                    }
                    AlY alY = AlY.this;
                    alY.m55332k(jMo55356lG, alY.rkt());
                }
                AlY.this.rkt = jMo55356lG;
            }
            if (AlY.this.mo55353Sg()) {
                AlY alY2 = AlY.this;
                alY2.m55332k(alY2.rkt(), AlY.this.rkt());
            } else if (AlY.this.f61970GA != null) {
                AlY.this.f61970GA.postDelayed(this, AlY.this.f61978hQ);
            }
        }
    };
    private final YFl Sco = new YFl();

    /* JADX INFO: renamed from: lu */
    private long f61980lu = 0;

    /* JADX INFO: renamed from: mB */
    private long f61981mB = 0;

    /* JADX INFO: renamed from: UI */
    private boolean f61975UI = false;

    /* JADX INFO: loaded from: classes14.dex */
    class YFl implements Runnable {

        /* JADX INFO: renamed from: b */
        private long f62010b;

        /* JADX INFO: renamed from: c */
        private boolean f62011c;

        YFl() {
        }

        /* JADX INFO: renamed from: a */
        public void m55363a(long j3) {
            this.f62010b = j3;
        }

        /* JADX INFO: renamed from: b */
        public void m55364b(boolean z2) {
            this.f62011c = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AlY.this.f61987vc != null) {
                try {
                    if (!this.f62011c) {
                        long jNjR = AlY.this.f61987vc.NjR();
                        AlY.this.YoT = Math.max(this.f62010b, jNjR);
                    }
                    long unused = AlY.this.YoT;
                } catch (Throwable th) {
                    th.toString();
                }
            }
            if (AlY.this.f61970GA != null) {
                AlY.this.f61970GA.sendEmptyMessageDelayed(100, 0L);
            }
        }
    }

    public AlY() {
        m55334m("SSMediaPlayerWrapper");
    }

    /* JADX INFO: renamed from: a */
    private void m55321a() {
        ArrayList<Runnable> arrayList = this.wXo;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        m55340r();
    }

    /* JADX INFO: renamed from: b */
    private void m55322b() {
        HandlerC6128bZ handlerC6128bZ = this.f61970GA;
        if (handlerC6128bZ != null) {
            handlerC6128bZ.post(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.AlY.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AlY.this.f61987vc.DSW();
                        AlY.this.f61977eT = 207;
                        AlY.this.f61971GS = false;
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    private void m55323c() {
        m55327f(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.AlY.14
            @Override // java.lang.Runnable
            public void run() {
                if (AlY.this.f61970GA != null) {
                    AlY.this.f61970GA.sendEmptyMessage(104);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m55324d(int i3, int i4) {
        if (i3 == 701) {
            this.f61980lu = SystemClock.elapsedRealtime();
            this.f61986tN++;
            for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference : this.f61976YI) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().YFl(this, Integer.MAX_VALUE, 0, 0);
                }
            }
            return;
        }
        if (i3 != 702) {
            if (this.f61975UI && i3 == 3) {
                m55321a();
                m55337o();
                m55352Sg(this.dXO);
                return;
            }
            return;
        }
        if (this.f61980lu > 0) {
            this.f61981mB += SystemClock.elapsedRealtime() - this.f61980lu;
            this.f61980lu = 0L;
        }
        for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference2 : this.f61976YI) {
            if (weakReference2 != null && weakReference2.get() != null) {
                weakReference2.get().YFl((com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl) this, Integer.MAX_VALUE);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m55325e(long j3) {
        this.Sco.m55363a(j3);
        if (this.UZM) {
            m55327f(this.Sco);
        } else if (m55329h(this.f61972Ga)) {
            m55327f(this.Sco);
        } else {
            m55333l(this.Sco);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m55327f(Runnable runnable) {
        if (runnable == null || qsH()) {
            return;
        }
        if (this.f61983nc) {
            m55333l(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m55328g(String str) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.f61987vc.mo55374g(fileInputStream.getFD());
        fileInputStream.close();
    }

    /* JADX INFO: renamed from: h */
    private boolean m55329h(C5501tN c5501tN) {
        return c5501tN != null && c5501tN.AlY();
    }

    /* JADX INFO: renamed from: i */
    private void m55330i() {
        SparseIntArray sparseIntArray = f61968bZ;
        sparseIntArray.put(this.f61973Ne, sparseIntArray.get(this.f61973Ne) + 1);
    }

    /* JADX INFO: renamed from: j */
    private void m55331j() {
        if (this.f61987vc == null) {
            return;
        }
        try {
            this.f61987vc.YoT();
        } catch (Throwable unused) {
        }
        this.f61987vc.mo55384i(null);
        this.f61987vc.mo55382f(null);
        this.f61987vc.mo55379a(null);
        this.f61987vc.mo55385j(null);
        this.f61987vc.mo55381d(null);
        this.f61987vc.mo55383h(null);
        this.f61987vc.mo55380b(null);
        try {
            this.f61987vc.mo55373eT();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m55332k(long j3, long j4) {
        for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference : this.f61976YI) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().YFl(this, j3, j4);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m55333l(Runnable runnable) {
        try {
            if (this.wXo == null) {
                this.wXo = new ArrayList<>();
            }
            this.wXo.add(runnable);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: m */
    private void m55334m(String str) {
        this.f61973Ne = 0;
        this.f61970GA = com.bytedance.sdk.component.qsH.YFl.YFl.YFl().YFl(this, NjR.THREAD_NAME_PRE.concat(String.valueOf(str)));
        this.f61975UI = true;
        m55342t();
    }

    /* JADX INFO: renamed from: n */
    private boolean m55335n(int i3, int i4) {
        boolean z2 = i3 == -1010 || i3 == -1007 || i3 == -1004 || i3 == -110 || i3 == 100 || i3 == 200;
        if (i4 == 1 || i4 == 700 || i4 == 800) {
            return true;
        }
        return z2;
    }

    /* JADX INFO: renamed from: o */
    private void m55337o() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f61985qO;
        for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference : this.f61976YI) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().YFl(this, jElapsedRealtime);
            }
        }
        this.f61988wN = true;
    }

    /* JADX INFO: renamed from: p */
    private void m55338p() {
        this.f61969EH = 0L;
        this.f61986tN = 0;
        this.f61979lG = 0L;
        this.pDU = false;
        this.rkt = Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: q */
    private void m55339q() {
        HandlerC6128bZ handlerC6128bZ = this.f61970GA;
        if (handlerC6128bZ == null || handlerC6128bZ.getLooper() == null) {
            return;
        }
        this.f61970GA.post(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.AlY.6
            @Override // java.lang.Runnable
            public void run() {
                if (AlY.this.f61970GA == null || AlY.this.f61970GA.getLooper() == null) {
                    return;
                }
                try {
                    com.bytedance.sdk.component.qsH.YFl.YFl.YFl().YFl(AlY.this.f61970GA);
                    AlY.this.f61970GA = null;
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: r */
    private void m55340r() {
        if (this.NjR) {
            return;
        }
        this.NjR = true;
        Iterator it = new ArrayList(this.wXo).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.wXo.clear();
        this.NjR = false;
    }

    /* JADX INFO: renamed from: s */
    private void m55341s() {
        ArrayList<Runnable> arrayList = this.wXo;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.wXo.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m55342t() {
        HandlerC6128bZ handlerC6128bZ = this.f61970GA;
        if (handlerC6128bZ != null) {
            handlerC6128bZ.post(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.AlY.10
                @Override // java.lang.Runnable
                public void run() {
                    if (AlY.this.f61987vc == null) {
                        try {
                            AlY.this.f61987vc = new C5449Sg();
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                        if (AlY.this.f61987vc == null) {
                            return;
                        }
                        InterfaceC5454tN unused = AlY.this.f61987vc;
                        AlY.this.VOe = "0";
                        AlY.this.f61987vc.mo55383h(AlY.this);
                        AlY.this.f61987vc.mo55384i(AlY.this);
                        AlY.this.f61987vc.mo55381d(AlY.this);
                        AlY.this.f61987vc.mo55379a(AlY.this);
                        AlY.this.f61987vc.mo55380b(AlY.this);
                        AlY.this.f61987vc.mo55385j(AlY.this);
                        AlY.this.f61987vc.mo55382f(AlY.this);
                        try {
                            AlY.this.f61987vc.mo55376tN(false);
                        } catch (Throwable unused2) {
                        }
                        AlY.this.qsH = false;
                    }
                }
            });
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
    public int AlY() {
        if (this.f61987vc == null || qsH()) {
            return 0;
        }
        return this.f61987vc.mo55369GA();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
    public boolean DSW() {
        HandlerC6128bZ handlerC6128bZ;
        return ((this.f61977eT != 207 && !this.f61971GS) || (handlerC6128bZ = this.f61970GA) == null || handlerC6128bZ.hasMessages(100)) ? false : true;
    }

    /* JADX INFO: renamed from: EH */
    public int m55348EH() {
        return this.f61986tN;
    }

    /* JADX INFO: renamed from: GA */
    public boolean m55349GA() {
        return this.f61977eT == 205;
    }

    public void NjR() {
        if (qsH() || this.f61987vc == null) {
            return;
        }
        this.f61984pq.set(true);
        if (this.f61977eT != 206) {
            m55338p();
            this.f61971GS = false;
            this.Sco.m55364b(true);
            m55325e(0L);
            HandlerC6128bZ handlerC6128bZ = this.f61970GA;
            if (handlerC6128bZ != null) {
                handlerC6128bZ.removeCallbacks(this.f61989zB);
                this.f61970GA.postDelayed(this.f61989zB, this.f61978hQ);
            }
        }
        this.Cfr.countDown();
    }

    /* JADX INFO: renamed from: Sg */
    public void m55350Sg(int i3) {
        this.AlY = i3;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN.wN
    /* JADX INFO: renamed from: Sg */
    public void mo55351Sg(InterfaceC5454tN interfaceC5454tN) {
        if (qsH()) {
            return;
        }
        this.f61977eT = InterfaceC13347c3.c.b.f99507f;
        try {
            C5501tN c5501tN = this.f61972Ga;
            if (c5501tN != null) {
                float fYoT = c5501tN.YoT();
                if (fYoT > 0.0f) {
                    C5497Sg c5497Sg = new C5497Sg();
                    c5497Sg.m55689b(fYoT);
                    this.f61987vc.mo55371c(c5497Sg);
                }
            }
        } catch (Throwable unused) {
        }
        if (this.f61970GA != null) {
            if (this.f61971GS) {
                m55322b();
            } else {
                HandlerC6128bZ handlerC6128bZ = this.f61970GA;
                handlerC6128bZ.sendMessage(handlerC6128bZ.obtainMessage(100, -1, -1));
            }
        }
        f61968bZ.delete(this.f61973Ne);
        boolean z2 = this.f61975UI;
        boolean z3 = this.aIu;
        if (!z2 && !z3) {
            m55337o();
            this.aIu = true;
        }
        for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference : this.f61976YI) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().mo55690Sg(this);
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m55352Sg(final boolean z2) {
        HandlerC6128bZ handlerC6128bZ;
        if (qsH() || (handlerC6128bZ = this.f61970GA) == null) {
            return;
        }
        handlerC6128bZ.post(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.AlY.8
            @Override // java.lang.Runnable
            public void run() {
                if (AlY.this.qsH() || AlY.this.f61987vc == null) {
                    return;
                }
                try {
                    AlY.this.dXO = z2;
                    AlY.this.f61987vc.AlY(z2);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
    /* JADX INFO: renamed from: Sg */
    public boolean mo55353Sg() {
        return this.f61977eT == 209;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN.AlY
    /* JADX INFO: renamed from: Sg */
    public boolean mo55354Sg(InterfaceC5454tN interfaceC5454tN, int i3, int i4) {
        if (this.f61987vc != interfaceC5454tN) {
            return false;
        }
        if (i4 == -1004) {
            com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.YFl yFl = new com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.YFl(i3, i4);
            for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference : this.f61976YI) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().YFl(this, yFl);
                }
            }
        }
        m55324d(i3, i4);
        return false;
    }

    public SurfaceHolder Wwa() {
        return this.f61974Sg;
    }

    public void YFl(int i3) {
        if (qsH()) {
            return;
        }
        this.f61978hQ = i3;
    }

    public void YFl(final long j3) {
        if (qsH()) {
            return;
        }
        if (this.f61977eT == 207 || this.f61977eT == 206 || this.f61977eT == 209) {
            m55327f(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.AlY.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AlY.this.f61970GA != null) {
                        AlY.this.f61970GA.obtainMessage(106, Long.valueOf(j3)).sendToTarget();
                    }
                }
            });
        }
    }

    public void YFl(final SurfaceTexture surfaceTexture) {
        if (qsH()) {
            return;
        }
        this.YFl = surfaceTexture;
        YFl(true);
        m55327f(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.AlY.3
            @Override // java.lang.Runnable
            public void run() {
                AlY.this.m55342t();
                if (AlY.this.f61970GA != null) {
                    AlY.this.f61970GA.obtainMessage(InterfaceC13347c3.d.b.f99518i, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
        int i3 = this.f61977eT;
        int i4 = message.what;
        if (this.f61987vc != null) {
            try {
                switch (message.what) {
                    case 100:
                        if (this.f61977eT == 205 || this.f61977eT == 207 || this.f61977eT == 209) {
                            this.f61987vc.mo55378wN();
                            this.f61985qO = SystemClock.elapsedRealtime();
                            this.f61977eT = InterfaceC13347c3.c.b.f99508g;
                            if (this.YoT > 0) {
                                this.f61987vc.YFl(this.YoT, this.AlY);
                                this.YoT = -1L;
                            }
                            if (this.f61972Ga != null) {
                                m55352Sg(this.dXO);
                                return;
                            }
                            return;
                        }
                        break;
                    case 101:
                        if (this.pDU) {
                            this.f61969EH += this.f61979lG;
                        }
                        this.pDU = false;
                        this.f61979lG = 0L;
                        this.rkt = Long.MIN_VALUE;
                        if (this.f61977eT == 206 || this.f61977eT == 207 || this.f61977eT == 209) {
                            this.f61987vc.DSW();
                            this.f61977eT = 207;
                            this.f61971GS = false;
                            for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference : this.f61976YI) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get().AlY(this);
                                }
                            }
                            return;
                        }
                        break;
                    case 102:
                        this.f61987vc.YoT();
                        this.f61977eT = InterfaceC13347c3.c.b.f99503b;
                        return;
                    case InterfaceC13347c3.d.b.f99513d /* 103 */:
                        try {
                            m55331j();
                            break;
                        } catch (Throwable unused) {
                        }
                        for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference2 : this.f61976YI) {
                            if (weakReference2 != null && weakReference2.get() != null) {
                                weakReference2.get().mo55692tN(this);
                            }
                        }
                        this.f61977eT = InterfaceC13347c3.c.b.f99505d;
                        return;
                    case 104:
                        if (this.f61977eT == 202 || this.f61977eT == 208) {
                            this.f61987vc.qsH();
                            return;
                        }
                        break;
                    case 105:
                        if (this.f61977eT == 205 || this.f61977eT == 206 || this.f61977eT == 208 || this.f61977eT == 207 || this.f61977eT == 209) {
                            this.f61987vc.mo55377vc();
                            this.f61977eT = 208;
                            return;
                        }
                        break;
                    case 106:
                        if (this.f61977eT == 206 || this.f61977eT == 207 || this.f61977eT == 209) {
                            this.f61987vc.YFl(((Long) message.obj).longValue(), this.AlY);
                            return;
                        }
                        break;
                    case 107:
                        m55338p();
                        if (this.f61977eT == 201 || this.f61977eT == 203) {
                            C5501tN c5501tN = (C5501tN) message.obj;
                            if (TextUtils.isEmpty(c5501tN.m55752Sg())) {
                                c5501tN.YFl(C5499tN.m55697b());
                            }
                            File file = new File(c5501tN.m55752Sg(), c5501tN.pDU());
                            if (file.exists()) {
                                file.getAbsolutePath();
                                if (C5499tN.m55703h()) {
                                    m55328g(file.getAbsolutePath());
                                } else {
                                    this.f61987vc.YFl(file.getAbsolutePath());
                                }
                            } else {
                                c5501tN.m55751GA();
                                if (c5501tN.f62309Sg == 1 && Build.VERSION.SDK_INT < 23) {
                                    this.f61987vc.YFl(c5501tN.m55751GA());
                                    c5501tN.m55751GA();
                                } else if (Build.VERSION.SDK_INT >= 23) {
                                    this.f61987vc.YFl(c5501tN);
                                    c5501tN.m55751GA();
                                } else {
                                    String strM55534a = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p045vc.YFl.m55532c().m55534a(c5501tN);
                                    if (strM55534a != null && C5499tN.m55703h() && strM55534a.startsWith(C14170v8.h.f104164b)) {
                                        m55328g(Uri.parse(strM55534a).getPath());
                                    } else {
                                        this.f61987vc.YFl(strM55534a);
                                    }
                                }
                            }
                            this.f61977eT = InterfaceC13347c3.c.b.f99504c;
                            return;
                        }
                        break;
                    case 108:
                    case InterfaceC13347c3.d.b.f99516g /* 109 */:
                    default:
                        return;
                    case InterfaceC13347c3.d.b.f99517h /* 110 */:
                        this.f61987vc.YFl((SurfaceHolder) message.obj);
                        this.f61987vc.mo55370Sg(true);
                        this.Cfr.await(1L, TimeUnit.SECONDS);
                        m55321a();
                        return;
                    case InterfaceC13347c3.d.b.f99518i /* 111 */:
                        this.f61982mn = new Surface((SurfaceTexture) message.obj);
                        this.f61987vc.mo55372e(this.f61982mn);
                        this.f61987vc.mo55370Sg(true);
                        this.Cfr.await(1L, TimeUnit.SECONDS);
                        m55321a();
                        return;
                }
                this.f61977eT = 200;
                if (this.qsH) {
                    return;
                }
                com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.YFl yFl = new com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.YFl(308, i4);
                yFl.m55748c(i3 + StringUtils.COMMA + i4);
                for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference3 : this.f61976YI) {
                    if (weakReference3 != null && weakReference3.get() != null) {
                        weakReference3.get().YFl(this, yFl);
                    }
                }
                this.qsH = true;
            } catch (Throwable unused2) {
            }
        }
    }

    public void YFl(final SurfaceHolder surfaceHolder) {
        if (qsH()) {
            return;
        }
        this.f61974Sg = surfaceHolder;
        YFl(true);
        m55327f(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.AlY.4
            @Override // java.lang.Runnable
            public void run() {
                AlY.this.m55342t();
                if (AlY.this.f61970GA != null) {
                    AlY.this.f61970GA.obtainMessage(InterfaceC13347c3.d.b.f99517h, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN.Sg
    public void YFl(InterfaceC5454tN interfaceC5454tN) {
        this.f61977eT = 209;
        f61968bZ.delete(this.f61973Ne);
        HandlerC6128bZ handlerC6128bZ = this.f61970GA;
        if (handlerC6128bZ != null) {
            handlerC6128bZ.removeCallbacks(this.f61989zB);
        }
        for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference : this.f61976YI) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().YFl(this);
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN.YFl
    public void YFl(InterfaceC5454tN interfaceC5454tN, int i3) {
        if (this.f61987vc != interfaceC5454tN) {
            return;
        }
        for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference : this.f61976YI) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().mo55691Sg(this, i3);
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN.DSW
    public void YFl(InterfaceC5454tN interfaceC5454tN, int i3, int i4, int i5, int i6) {
        for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference : this.f61976YI) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().YFl((com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl) this, i3, i4);
            }
        }
    }

    public void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl interfaceC28252YFl) {
        if (interfaceC28252YFl == null) {
            return;
        }
        for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference : this.f61976YI) {
            if (weakReference != null && weakReference.get() == interfaceC28252YFl) {
                return;
            }
        }
        this.f61976YI.add(new WeakReference<>(interfaceC28252YFl));
    }

    public void YFl(final C5501tN c5501tN) {
        if (qsH()) {
            return;
        }
        this.f61972Ga = c5501tN;
        if (c5501tN != null) {
            this.f61975UI = this.f61975UI && !c5501tN.AlY();
        }
        m55327f(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.AlY.5
            @Override // java.lang.Runnable
            public void run() {
                AlY.this.m55342t();
                if (AlY.this.f61970GA != null) {
                    AlY.this.f61970GA.obtainMessage(107, c5501tN).sendToTarget();
                }
            }
        });
    }

    public void YFl(final boolean z2) {
        if (qsH()) {
            return;
        }
        this.UZM = z2;
        if (this.f61987vc != null) {
            this.f61987vc.YFl(z2);
            return;
        }
        HandlerC6128bZ handlerC6128bZ = this.f61970GA;
        if (handlerC6128bZ != null) {
            handlerC6128bZ.post(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.AlY.9
                @Override // java.lang.Runnable
                public void run() {
                    if (AlY.this.f61987vc != null) {
                        AlY.this.f61987vc.YFl(z2);
                    }
                }
            });
        }
    }

    public void YFl(boolean z2, long j3, boolean z3) {
        if (qsH()) {
            return;
        }
        m55342t();
        this.dXO = z3;
        this.f61984pq.set(true);
        this.f61971GS = false;
        m55352Sg(z3);
        if (z2) {
            this.YoT = j3;
            m55323c();
        } else {
            m55325e(j3);
        }
        HandlerC6128bZ handlerC6128bZ = this.f61970GA;
        if (handlerC6128bZ != null) {
            handlerC6128bZ.removeCallbacks(this.f61989zB);
            this.f61970GA.postDelayed(this.f61989zB, this.f61978hQ);
        }
        this.Cfr.countDown();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
    public boolean YFl() {
        return this.f61988wN;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN.tN
    public boolean YFl(InterfaceC5454tN interfaceC5454tN, int i3, int i4) {
        m55330i();
        this.f61977eT = 200;
        HandlerC6128bZ handlerC6128bZ = this.f61970GA;
        if (handlerC6128bZ != null) {
            handlerC6128bZ.removeCallbacks(this.f61989zB);
        }
        if (m55335n(i3, i4)) {
            m55339q();
        }
        if (!this.f61984pq.get()) {
            return true;
        }
        this.f61984pq.set(false);
        com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.YFl yFl = new com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.YFl(i3, i4);
        for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference : this.f61976YI) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().YFl(this, yFl);
            }
        }
        return true;
    }

    public void YoT() {
        if (qsH()) {
            return;
        }
        this.f61983nc = true;
        m55341s();
        HandlerC6128bZ handlerC6128bZ = this.f61970GA;
        if (handlerC6128bZ != null) {
            try {
                handlerC6128bZ.removeCallbacksAndMessages(null);
                if (this.f61987vc != null) {
                    this.f61970GA.sendEmptyMessage(InterfaceC13347c3.d.b.f99513d);
                }
                m55339q();
            } catch (Throwable unused) {
                m55339q();
            }
        }
    }

    /* JADX INFO: renamed from: eT */
    public void m55355eT() {
        HandlerC6128bZ handlerC6128bZ;
        if (qsH() || (handlerC6128bZ = this.f61970GA) == null) {
            return;
        }
        handlerC6128bZ.removeMessages(100);
        this.f61971GS = true;
        if (this.f61975UI) {
            if (!this.f61988wN && !m55329h(this.f61972Ga)) {
                m55333l(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.AlY.13
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AlY.this.f61970GA != null) {
                            AlY.this.f61970GA.sendEmptyMessage(101);
                        }
                    }
                });
                return;
            }
            HandlerC6128bZ handlerC6128bZ2 = this.f61970GA;
            if (handlerC6128bZ2 != null) {
                handlerC6128bZ2.sendEmptyMessage(101);
                return;
            }
            return;
        }
        if (!this.aIu && !m55329h(this.f61972Ga)) {
            m55333l(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.AlY.12
                @Override // java.lang.Runnable
                public void run() {
                    if (AlY.this.f61970GA != null) {
                        AlY.this.f61970GA.sendEmptyMessage(101);
                    }
                }
            });
            return;
        }
        HandlerC6128bZ handlerC6128bZ3 = this.f61970GA;
        if (handlerC6128bZ3 != null) {
            handlerC6128bZ3.sendEmptyMessage(101);
        }
    }

    /* JADX INFO: renamed from: lG */
    public long mo55356lG() {
        if (qsH()) {
            return 0L;
        }
        if (this.f61977eT == 206 || this.f61977eT == 207) {
            try {
                return this.f61987vc.NjR();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: nc */
    public void m55357nc() {
        if (qsH() || this.f61970GA == null) {
            return;
        }
        this.f61984pq.set(true);
        this.f61970GA.post(new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.AlY.11
            @Override // java.lang.Runnable
            public void run() {
                if (!AlY.this.DSW() || AlY.this.f61987vc == null) {
                    return;
                }
                try {
                    AlY.this.f61987vc.mo55378wN();
                    for (WeakReference weakReference : AlY.this.f61976YI) {
                        if (weakReference != null && weakReference.get() != null) {
                            ((com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl) weakReference.get()).mo55693wN(AlY.this);
                        }
                    }
                    AlY.this.f61977eT = InterfaceC13347c3.c.b.f99508g;
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        });
    }

    public long pDU() {
        if (Build.VERSION.SDK_INT < 23) {
            return this.f61981mB;
        }
        if (this.pDU) {
            long j3 = this.f61979lG;
            if (j3 > 0) {
                return this.f61969EH + j3;
            }
        }
        return this.f61969EH;
    }

    /* JADX INFO: renamed from: qO */
    public SurfaceTexture m55358qO() {
        return this.YFl;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
    public boolean qsH() {
        return this.f61983nc;
    }

    public long rkt() {
        long j3 = this.Wwa;
        if (j3 != 0) {
            return j3;
        }
        if (this.f61977eT == 206 || this.f61977eT == 207) {
            try {
                this.Wwa = this.f61987vc.mo55375nc();
            } catch (Throwable unused) {
            }
        }
        return this.Wwa;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN.vc
    /* JADX INFO: renamed from: tN */
    public void mo55359tN(InterfaceC5454tN interfaceC5454tN) {
        for (WeakReference<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC28252YFl> weakReference : this.f61976YI) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().YFl((com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl) this, true);
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
    /* JADX INFO: renamed from: tN */
    public boolean mo55360tN() {
        return m55349GA() || mo55361vc() || DSW();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
    /* JADX INFO: renamed from: vc */
    public boolean mo55361vc() {
        HandlerC6128bZ handlerC6128bZ;
        return (this.f61977eT == 206 || ((handlerC6128bZ = this.f61970GA) != null && handlerC6128bZ.hasMessages(100))) && !this.f61971GS;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
    /* JADX INFO: renamed from: wN */
    public int mo55362wN() {
        if (this.f61987vc == null || qsH()) {
            return 0;
        }
        return this.f61987vc.pDU();
    }
}
