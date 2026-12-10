package com.bytedance.sdk.openadsdk.core.p161GA.YFl;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p052vc.AlY;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.openadsdk.AlY.DSW;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6250EH;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.YoT.C6661vc;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.C6601tN;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6612wN;
import com.bytedance.sdk.openadsdk.core.widget.C6841qO;
import com.bytedance.sdk.openadsdk.p189vc.C6988Sg;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes11.dex */
public abstract class YFl implements InterfaceC5494tN, HandlerC6128bZ.YFl, com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl {
    protected SurfaceHolder AlY;
    protected long Cfr;
    protected C6612wN DSW;

    /* JADX INFO: renamed from: Ga */
    protected InterfaceC5494tN.YFl f66205Ga;
    protected final ViewGroup UZM;
    protected C6613Sg VOe;

    /* JADX INFO: renamed from: YI */
    protected WeakReference<InterfaceC5494tN.Sg> f66208YI;

    /* JADX INFO: renamed from: bZ */
    protected boolean f66209bZ;
    protected C6661vc dXO;

    /* JADX INFO: renamed from: eT */
    @NonNull
    protected final Context f66210eT;

    /* JADX INFO: renamed from: pq */
    private long f66215pq;

    @NonNull
    protected final Wwa qsH;
    protected boolean rkt;

    /* JADX INFO: renamed from: vc */
    protected C6601tN f66218vc;

    /* JADX INFO: renamed from: wN */
    protected SurfaceTexture f66219wN;
    protected boolean wXo;
    protected String YFl = "TTAD.VideoController";

    /* JADX INFO: renamed from: Sg */
    protected final int f66207Sg = 100;

    /* JADX INFO: renamed from: tN */
    protected final HandlerC6128bZ f66217tN = new HandlerC6128bZ(Looper.getMainLooper(), this);
    protected long NjR = 0;

    /* JADX INFO: renamed from: nc */
    protected long f66214nc = 0;
    protected final List<Runnable> YoT = new ArrayList();

    /* JADX INFO: renamed from: GA */
    protected boolean f66203GA = false;
    protected boolean pDU = false;

    /* JADX INFO: renamed from: EH */
    protected boolean f66202EH = true;

    /* JADX INFO: renamed from: lG */
    protected boolean f66212lG = false;
    protected boolean Wwa = false;

    /* JADX INFO: renamed from: qO */
    protected boolean f66216qO = false;
    protected AtomicBoolean aIu = new AtomicBoolean(false);

    /* JADX INFO: renamed from: Ne */
    protected boolean f66206Ne = true;

    /* JADX INFO: renamed from: hQ */
    protected Runnable f66211hQ = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.YFl.YFl.1
        @Override // java.lang.Runnable
        public void run() {
            boolean z2 = YFl.this.f66203GA;
            YFl.this.wXo();
        }
    };

    /* JADX INFO: renamed from: mn */
    private long f66213mn = 0;

    /* JADX INFO: renamed from: zB */
    private boolean f66220zB = true;
    private int Sco = 1;

    /* JADX INFO: renamed from: GS */
    private final AtomicBoolean f66204GS = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.GA.YFl.YFl$4 */
    /* JADX INFO: loaded from: classes8.dex */
    static /* synthetic */ class C66174 {
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[C6841qO.YFl.values().length];
            YFl = iArr;
            try {
                iArr[C6841qO.YFl.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                YFl[C6841qO.YFl.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                YFl[C6841qO.YFl.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public YFl(Context context, @NonNull Wwa wwa, ViewGroup viewGroup) {
        this.qsH = wwa;
        this.f66210eT = context;
        this.UZM = viewGroup;
        this.YFl += hashCode();
    }

    private boolean Wwa() {
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            return c6612wN.m58857GA() instanceof AlY;
        }
        return false;
    }

    private void YFl(long j3, boolean z2) {
        if (this.f66218vc == null) {
            return;
        }
        if (z2) {
            m58869mn();
        }
        this.f66218vc.YFl(j3);
    }

    /* JADX INFO: renamed from: mn */
    private void m58869mn() {
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            c6612wN.AlY(0);
            this.DSW.YFl(false, false);
            this.DSW.mo58758tN(false);
            this.DSW.mo58760wN();
            this.DSW.DSW();
        }
    }

    /* JADX INFO: renamed from: tN */
    private boolean m58870tN(int i3) {
        return this.DSW.mo58755Sg(i3);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public abstract /* synthetic */ void AlY();

    public final void AlY(long j3) {
        this.NjR = j3;
        this.f66214nc = Math.max(this.f66214nc, j3);
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            c6612wN.YFl();
        }
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN != null) {
            c6601tN.YFl(true, this.NjR, this.rkt);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl
    public final void AlY(InterfaceC5493Sg interfaceC5493Sg, View view) {
        if (!this.f66216qO) {
            YFl(true, 3);
            return;
        }
        m58881vc(false);
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            c6612wN.mo58753Sg(this.UZM);
        }
        YFl(1);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public final void AlY(boolean z2) {
        this.f66220zB = z2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void Cfr() {
        com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl(this.qsH, this.DSW, this.VOe);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public final int DSW() {
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN == null) {
            return 0;
        }
        return c6601tN.m55348EH();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: EH */
    public boolean mo55659EH() {
        return this.pDU;
    }

    /* JADX INFO: renamed from: Ga */
    protected final void m58871Ga() {
        C6250EH.YFl yFl = new C6250EH.YFl();
        yFl.YFl(mo55672wN());
        yFl.m57933tN(qsH() / ((long) m58878hQ()));
        yFl.m57928Sg(mo55671vc());
        com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.m57952Sg(mo55660GA(), yFl);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: Ne, reason: merged with bridge method [inline-methods] */
    public final C6612wN mo55660GA() {
        return this.DSW;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public final long NjR() {
        return mo55672wN() + mo55671vc();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: Sg */
    public abstract /* synthetic */ void mo55661Sg();

    /* JADX INFO: renamed from: Sg */
    public void m58873Sg(int i3) {
        this.Sco = i3;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: Sg */
    public void mo55662Sg(long j3) {
        this.f66213mn = j3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public final void mo58761Sg(InterfaceC5493Sg interfaceC5493Sg, int i3) {
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            c6612wN.mo58759vc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo58762Sg(InterfaceC5493Sg interfaceC5493Sg, SurfaceTexture surfaceTexture) {
        this.f66203GA = false;
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN != null) {
            c6601tN.YFl(false);
        }
        this.f66219wN = null;
        aIu();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo58763Sg(InterfaceC5493Sg interfaceC5493Sg, SurfaceHolder surfaceHolder) {
        this.f66203GA = false;
        this.AlY = null;
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN != null) {
            c6601tN.YFl(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public final void mo58764Sg(InterfaceC5493Sg interfaceC5493Sg, View view) {
        m58874Sg(interfaceC5493Sg, view, false, false);
    }

    /* JADX INFO: renamed from: Sg */
    public final void m58874Sg(InterfaceC5493Sg interfaceC5493Sg, View view, boolean z2, boolean z3) {
        m58881vc(!this.f66216qO);
        Context context = this.f66210eT;
        if (context != null && (context instanceof Activity)) {
            if (this.f66216qO) {
                YFl(z2 ? 8 : 0);
                C6612wN c6612wN = this.DSW;
                if (c6612wN != null) {
                    c6612wN.YFl(this.UZM);
                    this.DSW.mo58758tN(false);
                }
            } else {
                YFl(1);
                C6612wN c6612wN2 = this.DSW;
                if (c6612wN2 != null) {
                    c6612wN2.mo58753Sg(this.UZM);
                    this.DSW.mo58758tN(false);
                }
            }
            WeakReference<InterfaceC5494tN.Sg> weakReference = this.f66208YI;
            InterfaceC5494tN.Sg sg = weakReference != null ? weakReference.get() : null;
            if (sg != null) {
                sg.YFl(this.f66216qO);
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: Sg */
    public void mo55663Sg(C5501tN c5501tN) {
        C6613Sg c6613Sg = (C6613Sg) c5501tN;
        this.VOe = c6613Sg;
        this.rkt = c6613Sg.qsH();
        c5501tN.AlY(String.valueOf(this.qsH.mo59319kU()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: Sg */
    public final void m58875Sg(DSW dsw) {
        C6250EH.YFl yFl = new C6250EH.YFl();
        yFl.YFl(mo55672wN());
        yFl.m57933tN(qsH() / ((long) m58878hQ()));
        yFl.m57928Sg(mo55671vc());
        yFl.AlY(DSW());
        com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.m57953Sg(this.DSW, yFl, dsw);
    }

    /* JADX INFO: renamed from: Sg */
    protected void m58876Sg(Runnable runnable) {
        this.YoT.add(runnable);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: Sg */
    public final void mo55664Sg(final boolean z2) {
        this.rkt = z2;
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN != null) {
            c6601tN.m55352Sg(z2);
        }
        if (this.dXO != null) {
            if (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p048tN.YFl.m55629e()) {
                this.dXO.YFl(z2);
            } else {
                this.f66217tN.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.YFl.YFl.3
                    @Override // java.lang.Runnable
                    public void run() {
                        YFl.this.dXO.YFl(z2);
                    }
                });
            }
        }
    }

    public final boolean UZM() {
        C6601tN c6601tN = this.f66218vc;
        return c6601tN == null || c6601tN.mo55353Sg();
    }

    public boolean VOe() {
        return this.f66202EH;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public final void YFl() {
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN != null) {
            c6601tN.m55355eT();
        }
        if (this.wXo || !this.aIu.get()) {
            return;
        }
        dXO();
    }

    public final void YFl(int i3) {
        Context context = this.f66210eT;
        if (context == null) {
            return;
        }
        boolean z2 = i3 == 0 || i3 == 8;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            try {
                activity.setRequestedOrientation(i3);
            } catch (Throwable unused) {
            }
            if (z2) {
                activity.getWindow().clearFlags(1024);
            } else {
                activity.getWindow().setFlags(1024, 1024);
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void YFl(long j3) {
        this.NjR = j3;
        this.f66214nc = Math.max(this.f66214nc, j3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void YFl(long j3, long j4) {
        if (!this.f66204GS.get() && com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().m60221tN() && (j3 * 1.0d) / j4 > 0.3d) {
            this.f66204GS.set(true);
            if (this.qsH != null) {
                C6988Sg.YFl().YFl("videoPercent30", this.qsH);
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl
    public final void YFl(InterfaceC5493Sg interfaceC5493Sg, int i3) {
        if (this.f66218vc == null) {
            return;
        }
        YFl(this.f66215pq, m58870tN(i3));
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl
    public final void YFl(InterfaceC5493Sg interfaceC5493Sg, int i3, boolean z2) {
        if (this.f66210eT == null) {
            return;
        }
        long j3 = this.Cfr;
        long j4 = (long) (((((long) i3) * j3) * 1.0f) / 100.0f);
        if (j3 > 0) {
            this.f66215pq = (int) j4;
        } else {
            this.f66215pq = 0L;
        }
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            c6612wN.YFl(this.f66215pq);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl
    public void YFl(InterfaceC5493Sg interfaceC5493Sg, SurfaceTexture surfaceTexture) {
        this.f66203GA = true;
        this.f66219wN = surfaceTexture;
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN != null) {
            c6601tN.YFl(surfaceTexture);
            this.f66218vc.YFl(this.f66203GA);
        }
        aIu();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl
    public void YFl(InterfaceC5493Sg interfaceC5493Sg, SurfaceHolder surfaceHolder) {
        this.f66203GA = true;
        this.AlY = surfaceHolder;
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN == null) {
            return;
        }
        c6601tN.YFl(surfaceHolder);
        aIu();
    }

    public abstract /* synthetic */ void YFl(InterfaceC5493Sg interfaceC5493Sg, View view);

    public void YFl(InterfaceC5493Sg interfaceC5493Sg, View view, boolean z2) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl
    public final void YFl(InterfaceC5493Sg interfaceC5493Sg, View view, boolean z2, boolean z3) {
        if (this.f66202EH) {
            YFl();
        }
        if (z2 && !this.f66202EH && !UZM()) {
            this.DSW.m58860Sg(!m58877YI(), false);
            this.DSW.YFl(z3, true, false);
        }
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN == null || !c6601tN.mo55361vc()) {
            this.DSW.mo58759vc();
        } else {
            this.DSW.mo58759vc();
            this.DSW.mo58760wN();
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void YFl(InterfaceC5494tN.AlY alY) {
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public final void YFl(InterfaceC5494tN.Sg sg) {
        this.f66208YI = new WeakReference<>(sg);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public final void YFl(InterfaceC5494tN.YFl yFl) {
        this.f66205Ga = yFl;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void YFl(com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.YFl yFl) {
        C6250EH.YFl yFl2 = new C6250EH.YFl();
        yFl2.m57928Sg(mo55671vc());
        yFl2.m57933tN(qsH() / ((long) m58878hQ()));
        yFl2.YFl(mo55672wN());
        yFl2.YFl(yFl);
        com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.m57956tN(mo55660GA(), yFl2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void YFl(DSW dsw) {
        if (this.aIu.compareAndSet(false, true)) {
            C6661vc c6661vc = this.dXO;
            if (c6661vc != null) {
                c6661vc.YFl(qsH(), pDU());
            }
            C6250EH.YFl yFl = new C6250EH.YFl();
            yFl.YFl(mo58744bZ());
            yFl.m57933tN(qsH());
            com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl(C6707lG.YFl(), this.DSW, yFl, dsw);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl
    public final void YFl(C6841qO.YFl yFl, String str) {
        int i3 = C66174.YFl[yFl.ordinal()];
        if (i3 == 1) {
            YFl();
            return;
        }
        if (i3 == 2) {
            mo55668tN();
        } else {
            if (i3 != 3) {
                return;
            }
            mo55661Sg();
            this.f66212lG = false;
            this.Wwa = true;
        }
    }

    protected void YFl(Runnable runnable) {
        if (this.DSW.m58858Ne() && this.f66203GA) {
            runnable.run();
        } else {
            m58876Sg(runnable);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void YFl(boolean z2) {
        this.f66202EH = z2;
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            c6612wN.AlY(z2);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public abstract /* synthetic */ void YFl(boolean z2, int i3);

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public abstract /* synthetic */ boolean YFl(C5501tN c5501tN);

    /* JADX INFO: renamed from: YI */
    public final boolean m58877YI() {
        C6601tN c6601tN = this.f66218vc;
        return c6601tN != null && c6601tN.mo55361vc();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl YoT() {
        return this.f66218vc;
    }

    protected void aIu() {
        if (this.YoT.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.YoT).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.YoT.clear();
    }

    /* JADX INFO: renamed from: bZ */
    public boolean mo58744bZ() {
        return this.f66220zB;
    }

    protected final void dXO() {
        C6250EH.YFl yFl = new C6250EH.YFl();
        yFl.YFl(mo55672wN());
        yFl.m57933tN(qsH() / ((long) m58878hQ()));
        yFl.m57928Sg(mo55671vc());
        com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl(this.DSW, yFl);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: eT */
    public boolean mo55665eT() {
        return this.f66212lG;
    }

    /* JADX INFO: renamed from: hQ */
    public int m58878hQ() {
        return this.Sco;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: lG */
    public boolean mo55666lG() {
        return true;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: nc */
    public final int mo55667nc() {
        return com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p049wN.YFl.m55653a(this.f66214nc, this.Cfr);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public boolean pDU() {
        return this.rkt;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: pq */
    public final void m58879pq() {
        com.bytedance.sdk.openadsdk.AlY.YFl.AlY.YFl(com.bytedance.sdk.openadsdk.VOe.YFl.YFl(this.qsH.mo59312ib(), true, this.qsH), 5, this.qsH.mo59374zz());
    }

    /* JADX INFO: renamed from: qO */
    protected void m58880qO() {
        if (this.f66218vc == null) {
            return;
        }
        if (Wwa()) {
            SurfaceTexture surfaceTexture = this.f66219wN;
            if (surfaceTexture == null || surfaceTexture == this.f66218vc.m55358qO()) {
                return;
            }
            this.f66218vc.YFl(this.f66219wN);
            return;
        }
        SurfaceHolder surfaceHolder = this.AlY;
        if (surfaceHolder == null || surfaceHolder == this.f66218vc.Wwa()) {
            return;
        }
        this.f66218vc.YFl(this.AlY);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public final long qsH() {
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN == null) {
            return 0L;
        }
        return c6601tN.rkt();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public final boolean rkt() {
        return this.f66209bZ;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: tN */
    public abstract /* synthetic */ void mo55668tN();

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: tN */
    public void mo55669tN(long j3) {
        this.Cfr = j3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl
    /* JADX INFO: renamed from: tN */
    public final void mo58765tN(InterfaceC5493Sg interfaceC5493Sg, View view) {
        C6612wN c6612wN = this.DSW;
        if (c6612wN != null) {
            c6612wN.NjR();
        }
        YFl(true, 3);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: tN */
    public final void mo55670tN(boolean z2) {
        this.pDU = z2;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: vc */
    public final long mo55671vc() {
        C6601tN c6601tN = this.f66218vc;
        if (c6601tN == null) {
            return 0L;
        }
        return c6601tN.pDU();
    }

    /* JADX INFO: renamed from: vc */
    protected void m58881vc(boolean z2) {
        this.f66216qO = z2;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: wN */
    public long mo55672wN() {
        return this.NjR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.YFl
    /* JADX INFO: renamed from: wN */
    public final void mo55658wN(InterfaceC5493Sg interfaceC5493Sg, View view) {
        YFl(interfaceC5493Sg, view, false);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: wN */
    public void mo55673wN(boolean z2) {
        this.f66206Ne = z2;
    }

    protected void wXo() {
        this.f66217tN.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.YFl.YFl.2
            @Override // java.lang.Runnable
            public void run() {
                YFl yFl = YFl.this;
                if (yFl.f66218vc != null) {
                    boolean z2 = yFl.f66203GA;
                    YFl.this.f66218vc.m55357nc();
                }
            }
        });
    }
}
