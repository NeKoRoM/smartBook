package com.bytedance.sdk.openadsdk.core.p161GA.p162Sg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.DSW;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6250EH;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6740pq;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.YoT.C6661vc;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p161GA.YFl.C6613Sg;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.core.qsH.VOe;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.C6980nc;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.GA.Sg.vc */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public class C6611vc extends C6824tN implements InterfaceC5494tN.YFl, HandlerC6128bZ.YFl, C6610tN.YFl {
    protected boolean AlY;
    private boolean BPI;
    private final boolean Cfr;
    protected RelativeLayout DSW;

    /* JADX INFO: renamed from: EH */
    public Sg f66152EH;

    /* JADX INFO: renamed from: GA */
    protected int f66153GA;

    /* JADX INFO: renamed from: GS */
    private View f66154GS;

    /* JADX INFO: renamed from: Ga */
    private boolean f66155Ga;
    protected ImageView NjR;
    private final String Sco;

    /* JADX INFO: renamed from: Sg */
    protected InterfaceC5494tN f66156Sg;

    /* JADX INFO: renamed from: UI */
    private final AtomicBoolean f66157UI;
    private boolean UZM;
    private String VOe;
    private boolean Wwa;
    protected final Wwa YFl;

    /* JADX INFO: renamed from: YI */
    private boolean f66158YI;
    protected String YoT;

    /* JADX INFO: renamed from: ZU */
    private final Runnable f66159ZU;
    private String aIu;

    /* JADX INFO: renamed from: bZ */
    private boolean f66160bZ;
    private long dXO;

    /* JADX INFO: renamed from: eT */
    protected boolean f66161eT;

    /* JADX INFO: renamed from: hQ */
    private final Handler f66162hQ;

    /* JADX INFO: renamed from: ko */
    private final ViewTreeObserver.OnScrollChangedListener f66163ko;

    /* JADX INFO: renamed from: lG */
    private ViewGroup f66164lG;

    /* JADX INFO: renamed from: lu */
    private InterfaceC5494tN.tN f66165lu;

    /* JADX INFO: renamed from: mB */
    private ViewTreeObserver.OnGlobalLayoutListener f66166mB;

    /* JADX INFO: renamed from: mn */
    private long f66167mn;

    /* JADX INFO: renamed from: nc */
    protected ImageView f66168nc;
    boolean pDU;

    /* JADX INFO: renamed from: pq */
    private boolean f66169pq;

    /* JADX INFO: renamed from: qO */
    private boolean f66170qO;
    protected ImageView qsH;
    private final Context rkt;

    /* JADX INFO: renamed from: tN */
    protected FrameLayout f66171tN;

    /* JADX INFO: renamed from: vc */
    public DSW f66172vc;

    /* JADX INFO: renamed from: wN */
    public boolean f66173wN;

    /* JADX INFO: renamed from: zB */
    private boolean f66174zB;

    /* JADX INFO: renamed from: zG */
    private final AtomicBoolean f66175zG;
    private static final Integer wXo = 0;

    /* JADX INFO: renamed from: Ne */
    private static final Integer f66151Ne = 1;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.GA.Sg.vc$Sg */
    /* JADX INFO: loaded from: classes4.dex */
    public interface Sg {
        void YFl(boolean z2, long j3, long j4, long j5, boolean z3);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.GA.Sg.vc$YFl */
    /* JADX INFO: loaded from: classes5.dex */
    public interface YFl {
        void YFl(View view, int i3);
    }

    public C6611vc(@NonNull Context context, @NonNull Wwa wwa, DSW dsw) {
        this(context, wwa, false, dsw);
    }

    public C6611vc(@NonNull Context context, @NonNull Wwa wwa, String str, boolean z2, boolean z3, DSW dsw) {
        this(context, wwa, false, str, z2, z3, dsw);
    }

    public C6611vc(@NonNull Context context, @NonNull Wwa wwa, boolean z2, DSW dsw) {
        this(context, wwa, z2, "embeded_ad", false, false, dsw);
    }

    public C6611vc(@NonNull Context context, @NonNull Wwa wwa, boolean z2, String str, boolean z3, boolean z4, DSW dsw) {
        super(context);
        this.Wwa = true;
        this.AlY = true;
        this.f66170qO = false;
        this.f66173wN = false;
        this.f66160bZ = true;
        this.UZM = false;
        this.f66158YI = true;
        this.f66161eT = true;
        this.YoT = "embeded_ad";
        this.f66153GA = 50;
        this.f66155Ga = true;
        this.Cfr = false;
        this.f66162hQ = new HandlerC6128bZ(pDU.m59522Sg().getLooper(), this);
        this.f66174zB = false;
        this.Sco = Build.MODEL;
        this.pDU = false;
        this.f66157UI = new AtomicBoolean(false);
        this.f66159ZU = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.vc.4
            @Override // java.lang.Runnable
            public void run() {
                C6611vc c6611vc = C6611vc.this;
                c6611vc.YFl(c6611vc.f66169pq, C6611vc.wXo.intValue());
            }
        };
        this.BPI = true;
        this.f66175zG = new AtomicBoolean(false);
        this.f66163ko = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.vc.6
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                C6611vc.this.m58841lG();
            }
        };
        try {
            if (wwa.mo59313id()) {
                if (Build.VERSION.SDK_INT >= 23) {
                    this.VOe = CacheDirFactory.getICacheDir(0).mo55621Sg();
                } else {
                    this.VOe = C6980nc.YFl();
                }
            }
        } catch (Throwable unused) {
        }
        if (dsw != null) {
            this.f66172vc = dsw;
        }
        this.YoT = str;
        this.rkt = context;
        this.YFl = wwa;
        this.f66170qO = z2;
        setContentDescription("NativeVideoTsView");
        this.UZM = z3;
        this.f66158YI = z4;
        mo58849Sg();
        m58846wN();
    }

    private void AlY() {
        YFl(0L, 0);
        this.f66165lu = null;
    }

    private boolean Cfr() {
        return 2 == C6707lG.AlY().mo59637Sg(this.YFl.mo59319kU());
    }

    /* JADX INFO: renamed from: Ga */
    private void m58834Ga() {
        this.f66162hQ.removeMessages(1);
        pDU.m59523tN().removeCallbacks(this.f66159ZU);
    }

    /* JADX INFO: renamed from: Ne */
    private void m58835Ne() {
        if (!this.f66157UI.get()) {
            this.f66157UI.set(true);
            InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
            if (interfaceC5494tN != null) {
                interfaceC5494tN.YFl(true, 3);
            }
        }
        this.f66175zG.set(false);
    }

    /* JADX INFO: renamed from: Sg */
    private RelativeLayout m58837Sg(Context context) {
        com.bytedance.sdk.openadsdk.core.p176wN.DSW dsw = new com.bytedance.sdk.openadsdk.core.p176wN.DSW(context);
        dsw.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        dsw.setVisibility(8);
        AlY alY = new AlY(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        alY.setLayoutParams(layoutParams);
        alY.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.qsH = alY;
        AlY alY2 = new AlY(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        alY2.setLayoutParams(layoutParams2);
        alY2.setVisibility(8);
        alY2.setBackground(C6133qO.m57505tN(context, "tt_new_play_video"));
        this.f66168nc = alY2;
        dsw.addView(alY);
        dsw.addView(alY2);
        return dsw;
    }

    private boolean UZM() {
        if (m58843pq() || !m58839bZ()) {
            return false;
        }
        return com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_video_is_from_detail_page", false) || com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
    }

    private void VOe() {
        this.f66169pq = m58851eT();
        C6979mn.YFl(this.f66159ZU);
    }

    private void Wwa() {
        this.f66156Sg = new C6610tN(this.rkt, this.f66171tN, this.YFl, this.YoT, !m58843pq(), this.UZM, this.f66158YI, this.f66172vc);
        m58844qO();
        if (this.f66166mB == null) {
            this.f66166mB = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.vc.3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    C6611vc c6611vc;
                    InterfaceC5494tN interfaceC5494tN;
                    if (C6611vc.this.f66164lG == null || C6611vc.this.f66164lG.getViewTreeObserver() == null || (interfaceC5494tN = (c6611vc = C6611vc.this).f66156Sg) == null) {
                        return;
                    }
                    ((C6610tN) interfaceC5494tN).YFl(c6611vc.f66164lG.getWidth(), C6611vc.this.f66164lG.getHeight());
                    C6611vc.this.f66164lG.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    C6611vc.this.f66166mB = null;
                }
            };
            this.f66164lG.getViewTreeObserver().addOnGlobalLayoutListener(this.f66166mB);
        }
    }

    private View YFl(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        new FrameLayout.LayoutParams(-1, -1).gravity = 17;
        frameLayout.setVisibility(8);
        this.f66164lG = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams);
        frameLayout.addView(frameLayout2);
        this.f66171tN = frameLayout2;
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(view);
        this.f66154GS = view;
        return frameLayout;
    }

    private void YFl(View view, ViewGroup viewGroup, View view2) {
        int iIndexOfChild = viewGroup.indexOfChild(view2);
        viewGroup.removeViewInLayout(view2);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
    }

    private void YFl(C5501tN c5501tN) {
        try {
            if (this.YFl.mo59313id()) {
                c5501tN.YFl(this.VOe);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(boolean z2, int i3) {
        if (this.YFl == null || this.f66156Sg == null) {
            return;
        }
        boolean zUZM = UZM();
        m58838YI();
        if (zUZM && this.f66156Sg.mo55659EH()) {
            this.f66156Sg.mo55659EH();
            m58850Sg(true);
            AlY();
            return;
        }
        if (!z2 || !this.f66160bZ || this.f66156Sg.mo55659EH() || this.f66156Sg.mo55665eT()) {
            if (this.f66156Sg.YoT() == null || !this.f66156Sg.YoT().mo55361vc()) {
                return;
            }
            this.f66156Sg.YFl();
            YFl(true);
            InterfaceC5494tN.tN tNVar = this.f66165lu;
            if (tNVar != null) {
                tNVar.mo55676g_();
                return;
            }
            return;
        }
        if (this.f66156Sg.YoT() == null || !this.f66156Sg.YoT().DSW()) {
            if (this.Wwa && this.f66156Sg.YoT() == null) {
                if (!this.f66157UI.get()) {
                    this.f66157UI.set(true);
                }
                this.f66175zG.set(false);
                aIu();
                return;
            }
            return;
        }
        if (this.Wwa || i3 == 1) {
            InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
            if (interfaceC5494tN != null) {
                setIsQuiet(interfaceC5494tN.pDU());
            }
            if ("ALP-AL00".equals(this.Sco)) {
                this.f66156Sg.mo55661Sg();
            } else {
                if (!NjR.m58904Sg().m58910EH()) {
                    zUZM = true;
                }
                ((C6610tN) this.f66156Sg).qsH(zUZM);
            }
            YFl(false);
            InterfaceC5494tN.tN tNVar2 = this.f66165lu;
            if (tNVar2 != null) {
                tNVar2.mo55677h_();
            }
        }
    }

    /* JADX INFO: renamed from: YI */
    private void m58838YI() {
        if (m58843pq() || !m58839bZ()) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_video_is_from_detail_page", bool);
    }

    private void aIu() {
        InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
        if (interfaceC5494tN == null) {
            Wwa();
        } else if ((interfaceC5494tN instanceof C6610tN) && !m58843pq()) {
            ((C6610tN) this.f66156Sg).Wwa();
        }
        if (this.f66156Sg == null || !this.f66157UI.get()) {
            return;
        }
        this.f66157UI.set(false);
        mo58849Sg();
        if (!qsH()) {
            if (this.f66156Sg.mo55659EH()) {
                this.f66156Sg.mo55659EH();
                m58850Sg(true);
                return;
            } else {
                DSW();
                C6957GS.YFl((View) this.DSW, 0);
                return;
            }
        }
        C6957GS.YFl((View) this.DSW, 8);
        ImageView imageView = this.NjR;
        if (imageView != null) {
            C6957GS.YFl((View) imageView, 8);
        }
        Wwa wwa = this.YFl;
        if (wwa == null || wwa.BPI() == null) {
            YoT.YFl("NativeVideoTsView", "attachTask materialMeta.getVideo() is null !!");
            return;
        }
        C6613Sg c6613SgYFl = Wwa.YFl(CacheDirFactory.getICacheDir(this.YFl.dBO()).mo55623tN(), this.YFl);
        c6613SgYFl.m55754Sg(this.YFl.mo59374zz());
        c6613SgYFl.YFl(this.f66164lG.getWidth());
        c6613SgYFl.m55753Sg(this.f66164lG.getHeight());
        c6613SgYFl.m55761tN(this.YFl.uGS());
        c6613SgYFl.YFl(0L);
        c6613SgYFl.YFl(NjR());
        YFl(c6613SgYFl);
        this.f66156Sg.YFl(c6613SgYFl);
        this.f66156Sg.mo55670tN(false);
    }

    /* JADX INFO: renamed from: bZ */
    private boolean m58839bZ() {
        Wwa wwa = this.YFl;
        if (wwa == null) {
            return false;
        }
        return wwa.mo59338oc();
    }

    private void dXO() {
        if (this.f66156Sg == null || m58843pq()) {
            return;
        }
        boolean zYFl = false;
        if (!m58839bZ() || com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_video_is_update_flag", false)) {
            long jQsH = this.f66156Sg.qsH() + this.f66156Sg.mo55671vc();
            long jQsH2 = this.f66156Sg.qsH();
            long jYFl = 0;
            if (m58839bZ()) {
                zYFl = com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_native_video_complete", false);
                jYFl = com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_video_current_play_position", 0L);
                jQsH = com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_video_total_play_duration", this.f66156Sg.qsH() + this.f66156Sg.mo55671vc());
                jQsH2 = com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_video_duration", this.f66156Sg.qsH());
                com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_video_is_update_flag", Boolean.FALSE);
                this.f66156Sg.mo55670tN(zYFl);
                this.f66156Sg.YFl(jYFl);
                this.f66156Sg.mo55662Sg(jQsH);
                this.f66156Sg.mo55669tN(jQsH2);
            }
            YoT.YFl("MultiProcess", "onResumeFeedNativeVideoControllerData-isComplete=" + zYFl + ",position=" + jYFl + ",totalPlayDuration=" + jQsH + ",duration=" + jQsH2);
        }
    }

    /* JADX INFO: renamed from: hQ */
    private boolean m58840hQ() {
        return 5 == C6707lG.AlY().mo59637Sg(this.YFl.mo59319kU());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lG */
    public void m58841lG() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Handler handler = this.f66162hQ;
        if (handler == null || jElapsedRealtime - this.f66167mn <= 500) {
            return;
        }
        this.f66167mn = jElapsedRealtime;
        handler.sendEmptyMessageDelayed(1, 500L);
    }

    /* JADX INFO: renamed from: mn */
    private void m58842mn() {
        C6957GS.m60097wN(this.NjR);
        C6957GS.m60097wN(this.DSW);
    }

    /* JADX INFO: renamed from: pq */
    private boolean m58843pq() {
        return this.f66170qO;
    }

    /* JADX INFO: renamed from: qO */
    private void m58844qO() {
        InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
        if (interfaceC5494tN == null) {
            return;
        }
        interfaceC5494tN.AlY(this.Wwa);
        ((C6610tN) this.f66156Sg).YFl((C6610tN.YFl) this);
        this.f66156Sg.YFl(this);
    }

    /* JADX INFO: renamed from: wN */
    private void m58846wN() {
        addView(YFl(this.rkt));
        Wwa();
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.vc.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                C6611vc.this.m58841lG();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                C6611vc.this.m58841lG();
            }
        });
    }

    private void wXo() {
        this.f66152EH = null;
        if ((this.f66156Sg instanceof C6610tN) && !m58843pq()) {
            ((C6610tN) this.f66156Sg).m58830mn();
        }
        m58852nc();
        YFl(false);
        m58835Ne();
    }

    public void DSW() {
        View view;
        if (this.rkt == null || (view = this.f66154GS) == null || view.getParent() == null || this.YFl == null || this.DSW != null) {
            return;
        }
        ViewParent parent = this.f66154GS.getParent();
        RelativeLayout relativeLayoutM58837Sg = m58837Sg(this.rkt);
        if (parent != null && (parent instanceof ViewGroup)) {
            YFl(relativeLayoutM58837Sg, (ViewGroup) parent, this.f66154GS);
        }
        this.DSW = relativeLayoutM58837Sg;
        if (this.f66161eT) {
            C6957GS.YFl((View) this.f66168nc, 0);
        }
        if (this.YFl.BPI() != null && this.YFl.BPI().m55743x() != null) {
            C6859tN.YFl().YFl(this.YFl.BPI().m55743x(), this.YFl.BPI().m55710E(), this.YFl.BPI().m55730k(), this.qsH, this.YFl);
        }
        ImageView imageView = this.f66168nc;
        if (imageView != null) {
            imageView.setClickable(true);
            this.f66168nc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.vc.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C6611vc.this.mo58853tN();
                }
            });
        }
    }

    /* JADX INFO: renamed from: EH */
    public void m58847EH() {
        Wwa wwa = this.YFl;
        if (wwa == null || wwa.mo59235Af() == null) {
            return;
        }
        this.YFl.mo59235Af().m59008EH();
        this.YFl.mo59235Af().YFl().m58993wN(this.dXO);
    }

    /* JADX INFO: renamed from: GA */
    public void m58848GA() {
        if (getNativeVideoController() == null || !(getNativeVideoController() instanceof C6610tN)) {
            return;
        }
        C6610tN c6610tN = (C6610tN) getNativeVideoController();
        c6610tN.YFl(c6610tN.mo55660GA(), this);
    }

    public boolean NjR() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    protected void mo58849Sg() {
        Wwa wwa = this.YFl;
        if (wwa == null) {
            return;
        }
        int iMo59319kU = wwa.mo59319kU();
        int iMo59637Sg = C6707lG.AlY().mo59637Sg(iMo59319kU);
        int iM57470tN = C6122EH.m57470tN(C6707lG.YFl());
        if (iMo59637Sg == 1) {
            this.Wwa = Sco.AlY(iM57470tN);
        } else if (iMo59637Sg == 2) {
            this.Wwa = Sco.m60134wN(iM57470tN) || Sco.AlY(iM57470tN) || Sco.m60129vc(iM57470tN);
        } else if (iMo59637Sg == 3) {
            this.Wwa = false;
        } else if (iMo59637Sg == 4) {
            this.pDU = true;
        } else if (iMo59637Sg == 5) {
            this.Wwa = Sco.AlY(iM57470tN) || Sco.m60129vc(iM57470tN);
        }
        if (this.f66170qO) {
            this.AlY = false;
        } else if (!this.f66173wN || !VOe.m59549Sg(this.YoT)) {
            this.AlY = C6707lG.AlY().mo59678tN(String.valueOf(iMo59319kU));
        }
        if ("open_ad".equals(this.YoT)) {
            this.Wwa = true;
            this.AlY = true;
        }
        InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
        if (interfaceC5494tN != null) {
            interfaceC5494tN.AlY(this.Wwa);
        }
        this.f66173wN = true;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo55674Sg(long j3, int i3) {
    }

    /* JADX INFO: renamed from: Sg */
    public void m58850Sg(boolean z2) {
        InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
        if (interfaceC5494tN != null) {
            interfaceC5494tN.mo55670tN(z2);
            InterfaceC5493Sg interfaceC5493SgMo55660GA = this.f66156Sg.mo55660GA();
            if (interfaceC5493SgMo55660GA != null) {
                interfaceC5493SgMo55660GA.mo55656Sg();
                View viewMo55657tN = interfaceC5493SgMo55660GA.mo55657tN();
                if (viewMo55657tN != null) {
                    if (viewMo55657tN.getParent() != null) {
                        ((ViewGroup) viewMo55657tN.getParent()).removeView(viewMo55657tN);
                    }
                    viewMo55657tN.setVisibility(0);
                    addView(viewMo55657tN);
                    interfaceC5493SgMo55660GA.YFl(this.YFl, new WeakReference(this.rkt), false);
                }
            }
        }
    }

    public C6661vc YFl(List<Pair<View, FriendlyObstructionPurpose>> list) {
        InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
        if (interfaceC5494tN instanceof C6610tN) {
            return ((C6610tN) interfaceC5494tN).YFl(this, list);
        }
        return null;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
    public void YFl() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6610tN.YFl
    public void YFl(int i3) {
        mo58849Sg();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
    public void YFl(long j3, int i3) {
        InterfaceC5494tN.tN tNVar = this.f66165lu;
        if (tNVar != null) {
            tNVar.mo55678i_();
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
    public void YFl(long j3, long j4) {
        InterfaceC5494tN.tN tNVar = this.f66165lu;
        if (tNVar != null) {
            tNVar.YFl(j3, j4);
        }
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
        if (message.what == 1) {
            VOe();
        }
    }

    protected void YFl(boolean z2) {
        if (this.NjR == null) {
            this.NjR = new ImageView(getContext());
            if (NjR.m58904Sg().rkt() != null) {
                this.NjR.setImageBitmap(NjR.m58904Sg().rkt());
            } else {
                this.NjR.setImageResource(C6133qO.AlY(C6707lG.YFl(), "tt_new_play_video"));
            }
            this.NjR.setScaleType(ImageView.ScaleType.FIT_XY);
            int iM60090tN = C6957GS.m60090tN(getContext(), this.f66153GA);
            int iM60090tN2 = C6957GS.m60090tN(getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM60090tN, iM60090tN);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = iM60090tN2;
            layoutParams.bottomMargin = iM60090tN2;
            this.f66164lG.addView(this.NjR, layoutParams);
            this.NjR.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.GA.Sg.vc.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C6611vc.this.pDU();
                }
            });
        }
        if (z2) {
            this.NjR.setVisibility(0);
        } else {
            this.NjR.setVisibility(8);
        }
    }

    public boolean YFl(long j3, boolean z2, boolean z3) {
        boolean zYFl = false;
        this.f66164lG.setVisibility(0);
        this.dXO = j3;
        if (!m58843pq()) {
            return true;
        }
        this.f66156Sg.YFl(false);
        Wwa wwa = this.YFl;
        if (wwa != null && wwa.BPI() != null) {
            C6613Sg c6613SgYFl = Wwa.YFl(CacheDirFactory.getICacheDir(this.YFl.dBO()).mo55623tN(), this.YFl);
            c6613SgYFl.m55754Sg(this.YFl.mo59374zz());
            c6613SgYFl.YFl(this.f66164lG.getWidth());
            c6613SgYFl.m55753Sg(this.f66164lG.getHeight());
            c6613SgYFl.m55761tN(this.YFl.uGS());
            c6613SgYFl.YFl(j3);
            c6613SgYFl.YFl(NjR());
            YFl(c6613SgYFl);
            if (z3) {
                this.f66156Sg.mo55663Sg(c6613SgYFl);
                return true;
            }
            zYFl = this.f66156Sg.YFl(c6613SgYFl);
        }
        if (((j3 > 0 && !z2 && !z3) || (j3 > 0 && z2)) && this.f66156Sg != null) {
            C6250EH.YFl yFl = new C6250EH.YFl();
            yFl.YFl(this.f66156Sg.mo55672wN());
            yFl.m57933tN(this.f66156Sg.qsH());
            yFl.m57928Sg(this.f66156Sg.mo55671vc());
            com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.m57952Sg(this.f66156Sg.mo55660GA(), yFl);
        }
        return zYFl;
    }

    public boolean YoT() {
        boolean z2 = false;
        if (C6122EH.m57470tN(C6707lG.YFl()) == 0) {
            return false;
        }
        if (this.f66156Sg.YoT() != null && this.f66156Sg.YoT().mo55361vc()) {
            YFl(false, wXo.intValue());
            Handler handler = this.f66162hQ;
            z2 = true;
            if (handler != null) {
                handler.removeMessages(1);
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: eT */
    boolean m58851eT() {
        return C6740pq.YFl(this, 50, VOe.m59549Sg(this.YoT) ? 1 : 5);
    }

    public double getCurrentPlayTime() {
        InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
        if (interfaceC5494tN != null) {
            return (interfaceC5494tN.mo55672wN() * 1.0d) / 1000.0d;
        }
        return 0.0d;
    }

    public InterfaceC5494tN getNativeVideoController() {
        return this.f66156Sg;
    }

    /* JADX INFO: renamed from: nc */
    public void m58852nc() {
        InterfaceC5493Sg interfaceC5493SgMo55660GA;
        InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
        if (interfaceC5494tN == null || (interfaceC5493SgMo55660GA = interfaceC5494tN.mo55660GA()) == null) {
            return;
        }
        interfaceC5493SgMo55660GA.YFl();
        View viewMo55657tN = interfaceC5493SgMo55660GA.mo55657tN();
        if (viewMo55657tN != null) {
            viewMo55657tN.setVisibility(8);
            if (viewMo55657tN.getParent() != null) {
                ((ViewGroup) viewMo55657tN.getParent()).removeView(viewMo55657tN);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        aIu();
        getViewTreeObserver().addOnScrollChangedListener(this.f66163ko);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wXo();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnScrollChangedListener(this.f66163ko);
        }
        ViewGroup viewGroup = this.f66164lG;
        if (viewGroup == null || this.f66166mB == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver2 = viewGroup.getViewTreeObserver();
        if (viewTreeObserver2.isAlive()) {
            viewTreeObserver2.removeOnGlobalLayoutListener(this.f66166mB);
            this.f66166mB = null;
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        aIu();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Sg sg;
        InterfaceC5494tN interfaceC5494tN;
        if (!this.f66170qO && (sg = this.f66152EH) != null && (interfaceC5494tN = this.f66156Sg) != null) {
            sg.YFl(interfaceC5494tN.mo55659EH(), this.f66156Sg.qsH(), this.f66156Sg.NjR(), this.f66156Sg.mo55672wN(), this.Wwa);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        wXo();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        InterfaceC5494tN interfaceC5494tN;
        InterfaceC5494tN interfaceC5494tN2;
        InterfaceC5494tN interfaceC5494tN3;
        InterfaceC5494tN interfaceC5494tN4;
        if ("open_ad".equals(this.YoT)) {
            m58834Ga();
            return;
        }
        this.f66160bZ = z2;
        super.onWindowFocusChanged(z2);
        dXO();
        if (UZM() && (interfaceC5494tN4 = this.f66156Sg) != null && interfaceC5494tN4.mo55659EH()) {
            m58838YI();
            C6957GS.YFl((View) this.DSW, 8);
            m58850Sg(true);
            AlY();
            return;
        }
        mo58849Sg();
        if (!m58843pq() && qsH() && (interfaceC5494tN2 = this.f66156Sg) != null && !interfaceC5494tN2.mo55665eT()) {
            if (this.f66162hQ != null) {
                if (z2 && (interfaceC5494tN3 = this.f66156Sg) != null && !interfaceC5494tN3.mo55659EH()) {
                    this.f66162hQ.obtainMessage(1).sendToTarget();
                    return;
                } else {
                    m58834Ga();
                    YFl(false, wXo.intValue());
                    return;
                }
            }
            return;
        }
        if (qsH()) {
            return;
        }
        if (!z2 && (interfaceC5494tN = this.f66156Sg) != null && interfaceC5494tN.YoT() != null && this.f66156Sg.YoT().mo55361vc()) {
            m58834Ga();
            YFl(false, wXo.intValue());
        } else if (z2) {
            this.f66162hQ.obtainMessage(1).sendToTarget();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i3) {
        InterfaceC5494tN interfaceC5494tN;
        Wwa wwa;
        InterfaceC5494tN interfaceC5494tN2;
        InterfaceC5494tN interfaceC5494tN3;
        super.onWindowVisibilityChanged(i3);
        dXO();
        if (this.BPI) {
            this.BPI = i3 == 0;
        }
        if (UZM() && (interfaceC5494tN3 = this.f66156Sg) != null && interfaceC5494tN3.mo55659EH()) {
            m58838YI();
            C6957GS.YFl((View) this.DSW, 8);
            m58850Sg(true);
            AlY();
            return;
        }
        mo58849Sg();
        if (m58843pq() || !qsH() || (interfaceC5494tN = this.f66156Sg) == null || interfaceC5494tN.mo55665eT() || (wwa = this.YFl) == null) {
            return;
        }
        if (!this.f66155Ga || wwa.BPI() == null) {
            YoT.YFl("NativeVideoTsView", "attachTask materialMeta.getVideo() is null !!");
        } else {
            this.YFl.BPI();
            C6613Sg c6613SgYFl = Wwa.YFl(CacheDirFactory.getICacheDir(this.YFl.dBO()).mo55623tN(), this.YFl);
            c6613SgYFl.m55754Sg(this.YFl.mo59374zz());
            c6613SgYFl.YFl(this.f66164lG.getWidth());
            c6613SgYFl.m55753Sg(this.f66164lG.getHeight());
            c6613SgYFl.m55761tN(this.YFl.uGS());
            c6613SgYFl.YFl(this.dXO);
            c6613SgYFl.YFl(NjR());
            YFl(c6613SgYFl);
            this.f66156Sg.YFl(c6613SgYFl);
            this.f66155Ga = false;
            C6957GS.YFl((View) this.DSW, 8);
        }
        if (i3 != 0 || this.f66162hQ == null || (interfaceC5494tN2 = this.f66156Sg) == null || interfaceC5494tN2.mo55659EH()) {
            return;
        }
        this.f66162hQ.obtainMessage(1).sendToTarget();
    }

    public void pDU() {
        if (C6122EH.m57470tN(C6707lG.YFl()) != 0 && m58851eT()) {
            if (this.f66156Sg.YoT() != null && this.f66156Sg.YoT().DSW()) {
                YFl(true, f66151Ne.intValue());
                mo58849Sg();
                Handler handler = this.f66162hQ;
                if (handler != null) {
                    handler.sendEmptyMessageDelayed(1, 500L);
                    return;
                }
                return;
            }
            if (qsH() || this.f66175zG.get()) {
                return;
            }
            this.f66175zG.set(true);
            m58842mn();
            Wwa wwa = this.YFl;
            if (wwa != null && wwa.BPI() != null) {
                m58842mn();
                this.YFl.BPI();
                C6613Sg c6613SgYFl = Wwa.YFl(CacheDirFactory.getICacheDir(this.YFl.dBO()).mo55623tN(), this.YFl);
                c6613SgYFl.m55754Sg(this.YFl.mo59374zz());
                c6613SgYFl.YFl(this.f66164lG.getWidth());
                c6613SgYFl.m55753Sg(this.f66164lG.getHeight());
                c6613SgYFl.m55761tN(this.YFl.uGS());
                c6613SgYFl.YFl(this.dXO);
                c6613SgYFl.YFl(NjR());
                c6613SgYFl.YFl(CacheDirFactory.getICacheDir(this.YFl.dBO()).mo55623tN());
                YFl(c6613SgYFl);
                this.f66156Sg.YFl(c6613SgYFl);
            }
            Handler handler2 = this.f66162hQ;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(1, 500L);
            }
            YFl(false);
        }
    }

    public boolean qsH() {
        return this.Wwa;
    }

    public void setAdCreativeClickListener(YFl yFl) {
        InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
        if (interfaceC5494tN != null) {
            ((C6610tN) interfaceC5494tN).YFl(yFl);
        }
    }

    public void setControllerStatusCallBack(Sg sg) {
        this.f66152EH = sg;
    }

    public void setIsAutoPlay(boolean z2) {
        if (this.f66174zB) {
            return;
        }
        int iMo59637Sg = C6707lG.AlY().mo59637Sg(this.YFl.mo59319kU());
        if (z2 && iMo59637Sg != 4 && (!C6122EH.m57472wN(this.rkt) ? !(!C6122EH.m57471vc(this.rkt) ? C6122EH.AlY(this.rkt) : Cfr() || m58840hQ()) : !Cfr())) {
            z2 = false;
        }
        this.Wwa = z2;
        InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
        if (interfaceC5494tN != null) {
            interfaceC5494tN.AlY(z2);
        }
        if (this.Wwa) {
            C6957GS.YFl((View) this.DSW, 8);
        } else {
            DSW();
            RelativeLayout relativeLayout = this.DSW;
            if (relativeLayout != null) {
                C6957GS.YFl((View) relativeLayout, 0);
                Wwa wwa = this.YFl;
                if (wwa != null && wwa.BPI() != null) {
                    C6859tN.YFl().YFl(this.YFl.BPI().m55743x(), this.YFl.BPI().m55710E(), this.YFl.BPI().m55730k(), this.qsH, this.YFl);
                }
            }
        }
        this.f66174zB = true;
    }

    public void setIsQuiet(boolean z2) {
        this.AlY = z2;
        InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
        if (interfaceC5494tN != null) {
            interfaceC5494tN.mo55664Sg(z2);
        }
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z2) {
        this.f66161eT = z2;
    }

    public void setVideoAdClickListenerTTNativeAd(PAGNativeAd pAGNativeAd) {
        InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
        if (interfaceC5494tN != null) {
            ((C6610tN) interfaceC5494tN).YFl(pAGNativeAd);
        }
    }

    public void setVideoAdInteractionListener(InterfaceC5494tN.tN tNVar) {
        this.f66165lu = tNVar;
    }

    public void setVideoAdLoadListener(InterfaceC5494tN.AlY alY) {
        InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
        if (interfaceC5494tN != null) {
            interfaceC5494tN.YFl(alY);
        }
    }

    public void setVideoCacheUrl(String str) {
        this.aIu = str;
    }

    public void setVideoPlayCallback(InterfaceC6609Sg interfaceC6609Sg) {
        InterfaceC5494tN interfaceC5494tN = this.f66156Sg;
        if (interfaceC5494tN != null) {
            ((C6610tN) interfaceC5494tN).YFl(interfaceC6609Sg);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        if (i3 == 4 || i3 == 8) {
            m58835Ne();
        }
    }

    /* JADX INFO: renamed from: tN */
    protected void mo58853tN() {
        if (YoT()) {
            return;
        }
        pDU();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6610tN.YFl
    /* JADX INFO: renamed from: vc */
    public void mo58833vc() {
        InterfaceC5494tN.tN tNVar = this.f66165lu;
        if (tNVar != null) {
            tNVar.mo55675d_();
        }
    }
}
