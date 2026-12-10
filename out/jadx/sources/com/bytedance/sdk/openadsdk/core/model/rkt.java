package com.bytedance.sdk.openadsdk.core.model;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bykv.p040vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p040vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.openadsdk.AlY.C6244eT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.AlY.InterfaceC6246nc;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.DSW.C6263Sg;
import com.bytedance.sdk.openadsdk.NjR.C6277Sg;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.common.C6453eT;
import com.bytedance.sdk.openadsdk.common.C6461tN;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6846zB;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6833tN;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class rkt implements Handler.Callback {
    FrameLayout AlY;
    private boolean BPI;
    private long Cfr;
    private int Cqy;
    final Wwa DSW;

    /* JADX INFO: renamed from: EH */
    private Handler f66778EH;

    /* JADX INFO: renamed from: GA */
    com.bytedance.sdk.openadsdk.core.p165Sg.YFl f66779GA;

    /* JADX INFO: renamed from: GS */
    private int f66780GS;

    /* JADX INFO: renamed from: Ga */
    private ImageView f66781Ga;

    /* JADX INFO: renamed from: Ld */
    private int f66782Ld;

    /* JADX INFO: renamed from: Ne */
    private C6706hQ f66783Ne;
    ObjectAnimator NjR;
    private final View Sco;

    /* JADX INFO: renamed from: Sg */
    FrameLayout f66784Sg;

    /* JADX INFO: renamed from: UI */
    private boolean f66785UI;
    private C6453eT UZM;

    /* JADX INFO: renamed from: VB */
    private C6461tN f66786VB;
    private com.bytedance.sdk.component.NjR.AlY VOe;
    private TextView Wwa;
    ImageView YFl;

    /* JADX INFO: renamed from: YI */
    private View f66787YI;
    InterfaceC5494tN.YFl YoT;
    private C6839lG aIu;

    /* JADX INFO: renamed from: bZ */
    private FrameLayout f66789bZ;
    private View dXO;

    /* JADX INFO: renamed from: eT */
    ObjectAnimator f66790eT;
    private ILoader fIu;

    /* JADX INFO: renamed from: ko */
    private String f66793ko;

    /* JADX INFO: renamed from: lG */
    private View f66794lG;

    /* JADX INFO: renamed from: lu */
    private InterfaceC6291vc f66795lu;

    /* JADX INFO: renamed from: mB */
    private C6244eT f66796mB;

    /* JADX INFO: renamed from: mn */
    private String f66797mn;

    /* JADX INFO: renamed from: nc */
    ObjectAnimator f66798nc;
    C6639Sg pDU;

    /* JADX INFO: renamed from: pq */
    private final Activity f66799pq;

    /* JADX INFO: renamed from: qO */
    private TextView f66800qO;
    FrameLayout qsH;
    private View rkt;

    /* JADX INFO: renamed from: tN */
    TextView f66801tN;

    /* JADX INFO: renamed from: vc */
    RelativeLayout f66802vc;

    /* JADX INFO: renamed from: wN */
    View f66803wN;
    private TextView wXo;

    /* JADX INFO: renamed from: zB */
    private final InterfaceC6596Sg f66804zB;

    /* JADX INFO: renamed from: zG */
    private C6835wN f66805zG;

    /* JADX INFO: renamed from: hQ */
    private final AtomicBoolean f66791hQ = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ZU */
    private final AtomicBoolean f66788ZU = new AtomicBoolean(false);

    /* JADX INFO: renamed from: iY */
    private volatile int f66792iY = 0;

    /* JADX INFO: renamed from: Bh */
    private volatile int f66777Bh = 0;
    private volatile int dGX = 0;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.rkt$Sg */
    /* JADX INFO: loaded from: classes14.dex */
    public static class C6733Sg implements InterfaceC6246nc {
        private final WeakReference<rkt> AlY;

        /* JADX INFO: renamed from: Sg */
        private final Wwa f66807Sg;
        private final int YFl;

        /* JADX INFO: renamed from: tN */
        private final String f66808tN;

        public C6733Sg(int i3, Wwa wwa, String str, rkt rktVar) {
            this.YFl = i3;
            this.f66807Sg = wwa;
            this.f66808tN = str;
            this.AlY = new WeakReference<>(rktVar);
        }

        @Override // com.bytedance.sdk.openadsdk.AlY.InterfaceC6246nc
        public void YFl(int i3) {
            rkt rktVar = this.AlY.get();
            if (rktVar != null) {
                C6247tN.YFl.YFl(this.YFl, rktVar.dGX, rktVar.f66777Bh, rktVar.f66792iY - rktVar.f66777Bh, this.f66807Sg, this.f66808tN, i3);
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class YFl implements com.bytedance.sdk.component.p138wN.qsH {
        @Override // com.bytedance.sdk.component.p138wN.qsH
        public Bitmap YFl(Bitmap bitmap) {
            return com.bytedance.sdk.component.adexpress.AlY.YFl.YFl(C6707lG.YFl(), bitmap, 25);
        }
    }

    public rkt(Activity activity, final Wwa wwa, String str, FrameLayout frameLayout, InterfaceC6596Sg interfaceC6596Sg, View view) {
        this.f66799pq = activity;
        this.DSW = wwa;
        this.f66797mn = str;
        this.f66804zB = interfaceC6596Sg;
        this.Sco = view;
        this.f66780GS = Sco.YFl(str);
        if (wwa != null) {
            this.f66793ko = wwa.DjU();
        }
        if (!TextUtils.isEmpty(this.f66793ko)) {
            this.fIu = C6263Sg.YFl().m57970Sg();
            int iYFl = C6263Sg.YFl().YFl(this.fIu, this.f66793ko);
            this.f66782Ld = iYFl;
            this.Cqy = iYFl > 0 ? 2 : 0;
        }
        boolean zM59493tN = m59493tN(wwa);
        boolean zAlY = AlY(wwa);
        if (m59483Sg(wwa)) {
            this.f66797mn = "landingpage_split_screen";
        } else if (zM59493tN) {
            this.f66797mn = "landingpage_direct";
        } else if (zAlY) {
            this.f66797mn = "aggregate_page";
        }
        this.f66779GA = new com.bytedance.sdk.openadsdk.core.p165Sg.YFl(C6707lG.YFl(), wwa, this.f66797mn, Sco.YFl(str));
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        this.f66779GA.YFl(map);
        View viewFindViewById = activity.findViewById(R.id.content);
        this.f66779GA.YFl(viewFindViewById);
        C6639Sg c6639Sg = new C6639Sg(activity, wwa, this.f66797mn, Sco.YFl(str), true) { // from class: com.bytedance.sdk.openadsdk.core.model.rkt.1
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg
            public boolean YFl(C6717nc c6717nc, Map<String, Object> map2) {
                if (rkt.DSW(wwa) && rkt.this.f66805zG != null) {
                    rkt.this.f66805zG.YFl(c6717nc);
                    rkt.this.f66805zG.YFl(map2);
                    if (rkt.m59495vc(rkt.this.DSW) || rkt.this.BPI) {
                        return true;
                    }
                }
                return super.YFl(c6717nc, map2);
            }
        };
        this.pDU = c6639Sg;
        c6639Sg.YFl(map);
        this.pDU.YFl(viewFindViewById);
        this.qsH = frameLayout;
        if (zM59493tN || zAlY) {
            try {
                Handler handler = new Handler(Looper.getMainLooper(), this);
                this.f66778EH = handler;
                handler.sendMessage(handler.obtainMessage(100, 0, 0));
            } catch (Exception e3) {
                Log.e("LandingPageModel", "LandingPageModel: ", e3);
            }
        }
    }

    public static boolean AlY(Wwa wwa) {
        return wwa != null && wwa.rkt() == 33;
    }

    public static boolean DSW(Wwa wwa) {
        if (wwa != null) {
            return wwa.rkt() == 19 || wwa.rkt() == 20;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: EH */
    public boolean m59479EH() {
        return Wwa.m59383wN(this.DSW);
    }

    /* JADX INFO: renamed from: GA */
    static /* synthetic */ int m59480GA(rkt rktVar) {
        int i3 = rktVar.dGX;
        rktVar.dGX = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: GA */
    private void m59481GA() {
        if ((m59493tN(this.DSW) || AlY(this.DSW)) && (this.f66799pq instanceof InterfaceC6596Sg)) {
            this.f66804zB.mo58116eT();
            this.f66804zB.YoT();
        }
    }

    private void NjR() {
        C6706hQ c6706hQ = new C6706hQ(this.f66799pq);
        this.f66783Ne = c6706hQ;
        c6706hQ.m59171Sg(this.VOe).m59178tN(this.DSW.mo59374zz()).AlY(this.DSW.uGS()).YFl(this.DSW).m59170Sg(AlY(this.DSW) ? this.f66780GS : -1).YFl(this.DSW.mo59248GS()).m59172Sg(this.f66797mn).m59186wN(this.DSW.mo59299cC()).YFl(this.VOe).YFl(new InterfaceC6844vc() { // from class: com.bytedance.sdk.openadsdk.core.model.rkt.12
            @Override // com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc
            public void YFl() {
                if (rkt.AlY(rkt.this.DSW) && (rkt.this.f66799pq instanceof InterfaceC6596Sg)) {
                    ((InterfaceC6596Sg) rkt.this.f66799pq).mo58056c_();
                } else if (rkt.this.f66805zG != null) {
                    rkt.this.f66805zG.m59774Sg();
                }
            }
        });
    }

    public static boolean NjR(Wwa wwa) {
        return (wwa == null || !C6707lG.AlY().mo59634Ne() || !wwa.Sco() || m59483Sg(wwa) || m59493tN(wwa) || AlY(wwa)) ? false : true;
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m59483Sg(Wwa wwa) {
        return wwa != null && wwa.mo59320ko() == 3 && wwa.rkt() == 6 && !C6711Ne.m59213Sg(wwa) && wwa.SVa() == 1 && (wwa.qjy() == 0.0f || wwa.qjy() == 100.0f);
    }

    public static boolean YFl(Wwa wwa) {
        if (wwa == null || qsH(wwa)) {
            return false;
        }
        return m59493tN(wwa) || m59483Sg(wwa) || AlY(wwa);
    }

    static /* synthetic */ int YoT(rkt rktVar) {
        int i3 = rktVar.f66777Bh;
        rktVar.f66777Bh = i3 + 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void YoT() {
        if (this.f66791hQ.get()) {
            return;
        }
        m59481GA();
        this.f66788ZU.set(true);
        this.f66804zB.qsH();
        C6453eT c6453eT = this.UZM;
        if (c6453eT != null) {
            c6453eT.m58262Sg();
        }
        if (AlY(this.DSW)) {
            C6247tN.YFl(System.currentTimeMillis(), this.DSW, this.f66797mn, "show_agg_backup");
            View view = this.f66794lG;
            if (view != null) {
                view.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f66794lG.getLayoutParams();
                layoutParams.addRule(13);
                layoutParams.addRule(10, 0);
                this.f66794lG.setLayoutParams(layoutParams);
                RelativeLayout relativeLayout = this.f66802vc;
                if (relativeLayout != null) {
                    relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.rkt.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        this.rkt.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.rkt.getLayoutParams();
        layoutParams2.addRule(13);
        layoutParams2.addRule(10, 0);
        this.rkt.setLayoutParams(layoutParams2);
        if (this.DSW.dGX() != null && !TextUtils.isEmpty(this.DSW.dGX().YFl())) {
            C6859tN.YFl().YFl(this.DSW.dGX().YFl(), this.DSW.dGX().m59200Sg(), this.DSW.dGX().m59203tN(), this.aIu, this.DSW);
        }
        this.Wwa.setText(this.DSW.mo59371zG());
        this.f66800qO.setText(this.DSW.mo59302dd());
        if (this.wXo != null) {
            m59498Sg();
            this.wXo.setClickable(true);
            this.wXo.setOnClickListener(this.f66779GA);
            this.wXo.setOnTouchListener(this.f66779GA);
        }
    }

    /* JADX INFO: renamed from: eT */
    private void m59487eT() {
        this.f66802vc.setVisibility(8);
        if (m59493tN(this.DSW) || AlY(this.DSW) || !m59499tN()) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "timeVisible", 0.0f, 1.0f);
        this.f66790eT = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(100L);
        this.f66790eT.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.rkt.13
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) rkt.this.f66789bZ.getLayoutParams();
                layoutParams.weight = (float) (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.25d);
                rkt.this.YFl((float) (1.0d - (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.2d)));
                rkt.this.f66789bZ.setLayoutParams(layoutParams);
            }
        });
        this.f66790eT.start();
    }

    /* JADX INFO: renamed from: nc */
    static /* synthetic */ int m59489nc(rkt rktVar) {
        int i3 = rktVar.f66792iY;
        rktVar.f66792iY = i3 + 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: nc */
    public void m59490nc() {
        if (this.f66791hQ.get() || this.f66788ZU.get()) {
            return;
        }
        this.f66791hQ.set(true);
        C6247tN.YFl(this.DSW, this.f66797mn, System.currentTimeMillis() - this.Cfr, true);
        m59487eT();
    }

    private void pDU() {
        if (m59499tN()) {
            this.f66787YI.setVisibility(0);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.f66781Ga, "translationY", 16.0f, 0.0f).setDuration(500L);
            this.NjR = duration;
            duration.setRepeatMode(2);
            this.NjR.setRepeatCount(-1);
            this.NjR.start();
            this.f66787YI.setClickable(true);
            this.f66787YI.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.rkt.3
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!rkt.this.BPI) {
                        rkt.this.pDU.onTouch(view, motionEvent);
                    }
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
                        return false;
                    }
                    rkt.this.f66798nc = ObjectAnimator.ofFloat(this, "timeSlide", 0.0f, 1.0f);
                    rkt.this.f66798nc.setDuration(200L);
                    rkt.this.f66798nc.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.rkt.3.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) rkt.this.f66789bZ.getLayoutParams();
                            layoutParams.weight = (float) (((double) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f)) + 0.25d);
                            rkt.this.YFl((float) (0.800000011920929d - (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.5d)));
                            rkt.this.f66789bZ.setLayoutParams(layoutParams);
                        }
                    });
                    if (rkt.this.pDU.DSW()) {
                        rkt.this.f66787YI.performClick();
                        rkt.this.BPI = true;
                    }
                    rkt.this.f66798nc.start();
                    rkt.this.f66787YI.setVisibility(8);
                    return true;
                }
            });
            this.f66787YI.setOnClickListener(this.pDU);
        }
        if (!m59479EH()) {
            this.qsH.setVisibility(8);
            this.f66784Sg.setVisibility(0);
            this.YFl.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.YFl.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.rkt.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    rkt rktVar = rkt.this;
                    C6247tN.m57905Sg(rktVar.DSW, rktVar.f66797mn);
                }
            });
            Wwa wwa = this.DSW;
            if (wwa != null && wwa.mo59284VB() != null && this.DSW.mo59284VB().size() > 0 && this.DSW.mo59284VB().get(0) != null && !TextUtils.isEmpty(this.DSW.mo59284VB().get(0).YFl())) {
                C6859tN.YFl().YFl(this.DSW.mo59284VB().get(0), this.YFl, this.DSW);
            }
        }
        try {
            String strYFl = this.DSW.mo59284VB().get(0).YFl();
            com.bytedance.sdk.openadsdk.NjR.AlY.YFl().YFl(strYFl).YFl(this.DSW.mo59284VB().get(0).m59200Sg()).mo57736Sg(this.DSW.mo59284VB().get(0).m59203tN()).mo57739wN(C6957GS.AlY(C6707lG.YFl())).AlY(C6957GS.m60089tN(C6707lG.YFl())).mo57738tN(2).YFl(new YFl()).YFl(new C6277Sg(this.DSW, strYFl, new com.bytedance.sdk.component.p138wN.rkt<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.model.rkt.5
                @Override // com.bytedance.sdk.component.p138wN.rkt
                public void YFl(int i3, String str, @Nullable Throwable th) {
                }

                @Override // com.bytedance.sdk.component.p138wN.rkt
                public void YFl(InterfaceC6197eT<Bitmap> interfaceC6197eT) {
                    try {
                        Bitmap bitmapMo57732Sg = interfaceC6197eT.mo57732Sg();
                        if (bitmapMo57732Sg != null && interfaceC6197eT.mo57733tN() != null) {
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(C6707lG.YFl().getResources(), bitmapMo57732Sg);
                            if (!rkt.this.m59479EH()) {
                                rkt.this.f66784Sg.setBackground(bitmapDrawable);
                                return;
                            }
                            rkt.this.AlY.setBackground(bitmapDrawable);
                            View viewMo58118nc = rkt.this.f66804zB.mo58118nc();
                            if (viewMo58118nc == null || !(viewMo58118nc.getParent() instanceof View)) {
                                return;
                            }
                            ((View) viewMo58118nc.getParent()).setBackground(bitmapDrawable);
                        }
                    } catch (Exception unused) {
                    }
                }
            }));
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void qsH() {
        C6453eT c6453eT;
        com.bytedance.sdk.component.NjR.AlY alY = this.VOe;
        if (alY != null && alY.getWebView() != null) {
            C6833tN.YFl(C6707lG.YFl()).YFl(false).m59761Sg(false).YFl(this.VOe.getWebView());
            com.bytedance.sdk.component.NjR.AlY alY2 = this.VOe;
            if (alY2 != null && alY2.getWebView() != null) {
                C6244eT c6244eTYFl = new C6244eT(this.DSW, this.VOe.getWebView(), new C6733Sg(this.f66782Ld, this.DSW, this.f66797mn, this), this.Cqy).YFl(true);
                this.f66796mB = c6244eTYFl;
                c6244eTYFl.YFl(this.f66797mn);
                C6461tN c6461tNYFl = Sco.YFl(this.DSW, this.VOe, this.f66799pq, this.f66797mn);
                this.f66786VB = c6461tNYFl;
                if (c6461tNYFl != null) {
                    c6461tNYFl.YFl(this.f66797mn);
                }
                Sco.YFl(this.DSW, this.VOe);
            }
            NjR();
            this.VOe.setLandingPage(true);
            this.VOe.setTag(this.f66797mn);
            this.VOe.setMaterialMeta(this.DSW.mo59256JT());
            C6835wN c6835wN = new C6835wN(C6707lG.YFl(), this.f66783Ne, this.DSW.mo59374zz(), this.f66786VB, this.f66796mB, true) { // from class: com.bytedance.sdk.openadsdk.core.model.rkt.7
                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    rkt.this.m59490nc();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    rkt.this.f66804zB.mo58116eT();
                    rkt.this.Cfr = System.currentTimeMillis();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i3, String str, String str2) {
                    super.onReceivedError(webView, i3, str, str2);
                    String strAlY = C6835wN.AlY(str2);
                    boolean z2 = false;
                    if (this.f67121vc != null) {
                        this.f67121vc.YFl(webView, i3, str, str2, C6835wN.AlY(str2), (webView == null || str2 == null || !str2.equals(webView.getUrl())) ? false : true);
                    }
                    boolean z3 = strAlY != null && strAlY.startsWith("image");
                    if (strAlY != null && strAlY.startsWith("mp4")) {
                        z2 = true;
                    }
                    if (z3 || z2 || rkt.this.f66791hQ.get()) {
                        return;
                    }
                    rkt.this.YoT();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (sslErrorHandler != null) {
                        rkt.this.YoT();
                    }
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(rkt.this.f66793ko)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        rkt.m59489nc(rkt.this);
                        WebResourceResponseModel webResourceResponseModelYFl = C6263Sg.YFl().YFl(rkt.this.fIu, rkt.this.f66793ko, str);
                        if (webResourceResponseModelYFl != null && webResourceResponseModelYFl.getWebResourceResponse() != null) {
                            rkt.YoT(rkt.this);
                            return webResourceResponseModelYFl.getWebResourceResponse();
                        }
                        if (webResourceResponseModelYFl != null && webResourceResponseModelYFl.getMsg() == 2) {
                            rkt.m59480GA(rkt.this);
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.YoT.YFl("LandingPageModel", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }
            };
            this.f66805zG = c6835wN;
            this.VOe.setWebViewClient(c6835wN);
            this.f66805zG.YFl(this.DSW);
            this.f66805zG.YFl(this.f66797mn);
            this.VOe.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.YFl.AlY(this.f66783Ne, this.f66796mB, this.f66786VB) { // from class: com.bytedance.sdk.openadsdk.core.model.rkt.8
                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.AlY, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i3) {
                    super.onProgressChanged(webView, i3);
                    if (rkt.this.f66799pq != null && !rkt.this.f66799pq.isFinishing() && i3 == 100) {
                        rkt.this.m59490nc();
                    }
                    if (rkt.this.UZM != null) {
                        rkt.this.UZM.YFl(i3);
                    }
                }
            });
            if (this.f66795lu == null) {
                this.f66795lu = com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW.YFl(C6707lG.YFl(), this.DSW, this.f66797mn);
            }
            this.VOe.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.core.model.rkt.9
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j3) {
                    if (rkt.this.f66795lu != null) {
                        rkt.this.f66795lu.AlY();
                    }
                }
            });
            com.bytedance.sdk.component.NjR.AlY alY3 = this.VOe;
            alY3.setUserAgentString(com.bytedance.sdk.openadsdk.utils.rkt.YFl(alY3.getWebView(), BuildConfig.VERSION_CODE));
            int i3 = Build.VERSION.SDK_INT;
            this.VOe.setMixedContentMode(0);
            if (i3 >= 23) {
                this.VOe.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.model.rkt.10
                    @Override // android.view.View.OnScrollChangeListener
                    public void onScrollChange(View view, int i4, int i5, int i6, int i7) {
                        if (rkt.this.f66796mB != null) {
                            rkt.this.f66796mB.m57885Sg(i5);
                        }
                    }
                });
            }
            this.VOe.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.rkt.11
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if ((!rkt.this.BPI || rkt.DSW(rkt.this.DSW)) && !rkt.AlY(rkt.this.DSW)) {
                        rkt.this.pDU.onTouch(view, motionEvent);
                    }
                    if ((!rkt.this.BPI || rkt.DSW(rkt.this.DSW)) && !rkt.AlY(rkt.this.DSW) && motionEvent.getAction() == 1 && rkt.this.pDU.DSW()) {
                        rkt.this.VOe.getWebView().performClick();
                        rkt.this.BPI = true;
                    }
                    if (rkt.this.f66796mB != null) {
                        rkt.this.f66796mB.YFl(motionEvent);
                    }
                    if (rkt.this.f66786VB == null) {
                        return false;
                    }
                    rkt.this.f66786VB.YFl(motionEvent);
                    return false;
                }
            });
            this.VOe.getWebView().setOnClickListener(this.pDU);
            C6247tN.YFl(this.DSW, this.f66797mn, this.Cqy);
            com.bytedance.sdk.openadsdk.utils.Wwa.YFl(this.VOe, this.DSW.Cqy());
            this.f66785UI = true;
        }
        if (this.VOe == null || (c6453eT = this.UZM) == null) {
            return;
        }
        c6453eT.YFl();
    }

    public static boolean qsH(Wwa wwa) {
        return wwa != null && wwa.rkt() == 19;
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m59493tN(Wwa wwa) {
        if (wwa == null) {
            return false;
        }
        if (qsH(wwa)) {
            return true;
        }
        return wwa.mo59320ko() == 3 && wwa.rkt() == 5 && !C6711Ne.m59213Sg(wwa) && (wwa.qjy() == 0.0f || wwa.qjy() == 100.0f);
    }

    /* JADX INFO: renamed from: vc */
    public static boolean m59495vc(Wwa wwa) {
        return (wwa == null || wwa.toy() == 1 || !DSW(wwa)) ? false : true;
    }

    /* JADX INFO: renamed from: wN */
    public static boolean m59497wN(Wwa wwa) {
        return m59493tN(wwa) && !qsH(wwa);
    }

    public void AlY() {
        FrameLayout frameLayout = this.f66789bZ;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            View view = this.dXO;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public void DSW() {
        C6244eT c6244eT = this.f66796mB;
        if (c6244eT != null) {
            c6244eT.qsH();
        }
    }

    /* JADX INFO: renamed from: Sg */
    protected void m59498Sg() {
        Wwa wwa = this.DSW;
        if (wwa == null || TextUtils.isEmpty(wwa.mo59325lL())) {
            return;
        }
        this.wXo.setText(this.DSW.mo59325lL());
    }

    public void YFl() {
        View view;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.NjR.AlY alY = (com.bytedance.sdk.component.NjR.AlY) this.Sco.findViewById(C6956GA.wXo);
        this.VOe = alY;
        if (alY == null || Wwa.YFl(this.DSW)) {
            C6957GS.YFl((View) this.VOe, 8);
        } else {
            this.VOe.m56775f_();
        }
        this.f66789bZ = (FrameLayout) this.Sco.findViewById(C6956GA.aIu);
        this.UZM = (C6453eT) this.Sco.findViewById(C6956GA.UZM);
        this.f66787YI = this.Sco.findViewById(C6956GA.f67454Ne);
        this.f66781Ga = (ImageView) this.Sco.findViewById(C6956GA.VOe);
        this.dXO = this.Sco.findViewById(C6956GA.f67512zB);
        this.f66784Sg = (FrameLayout) this.Sco.findViewById(C6956GA.Wwa);
        this.YFl = (ImageView) this.Sco.findViewById(C6956GA.f67502qO);
        this.f66802vc = (RelativeLayout) this.Sco.findViewById(C6956GA.f67468bZ);
        this.f66801tN = (TextView) this.Sco.findViewById(C6956GA.f67453NZ);
        this.AlY = (FrameLayout) this.Sco.findViewById(C6956GA.f67495nc);
        View viewFindViewById = this.Sco.findViewById(C6956GA.f67463YI);
        this.rkt = viewFindViewById;
        if (viewFindViewById == null) {
            this.rkt = this.Sco.findViewById(C6956GA.f67443GS);
        }
        this.f66794lG = this.f66799pq.findViewById(C6956GA.f67444Ga);
        this.Wwa = (TextView) this.Sco.findViewById(C6956GA.Cfr);
        this.f66800qO = (TextView) this.Sco.findViewById(C6956GA.f67477hQ);
        this.aIu = (C6839lG) this.Sco.findViewById(C6956GA.dXO);
        this.wXo = (TextView) this.Sco.findViewById(C6956GA.f67501pq);
        if (this.f66801tN != null && this.DSW.NjR() != null) {
            this.f66801tN.setText(this.DSW.NjR().m59427wN());
        }
        this.f66803wN = this.Sco.findViewById(C6956GA.f67494mn);
        if ((m59493tN(this.DSW) || m59483Sg(this.DSW) || AlY(this.DSW)) && this.DSW.NjR() != null) {
            View view2 = this.f66803wN;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            com.bytedance.sdk.openadsdk.core.pDU.m59523tN().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.rkt.6
                @Override // java.lang.Runnable
                public void run() {
                    if (rkt.this.f66791hQ.get()) {
                        return;
                    }
                    rkt rktVar = rkt.this;
                    C6247tN.YFl(rktVar.DSW, rktVar.f66797mn, System.currentTimeMillis() - rkt.this.Cfr, false);
                    rkt.this.YoT();
                }
            }, (AlY(this.DSW) ? this.DSW.NjR().m59425tN() : this.DSW.NjR().YFl()) * 1000);
        }
        qsH();
        if (m59483Sg(this.DSW)) {
            pDU();
            if (!m59499tN()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f66789bZ.getLayoutParams();
                layoutParams.weight = 2.33f;
                this.f66789bZ.setLayoutParams(layoutParams);
            }
        }
        if ((m59493tN(this.DSW) || AlY(this.DSW)) && (view = this.dXO) != null) {
            view.setVisibility(8);
        }
        C6453eT c6453eT = this.UZM;
        if (c6453eT != null) {
            c6453eT.YFl(this.DSW);
        }
        C6247tN.YFl.YFl(SystemClock.elapsedRealtime() - jElapsedRealtime, this.DSW, this.f66797mn, this.fIu, this.f66793ko);
    }

    public void YFl(float f3) {
        try {
            this.f66804zB.NjR();
        } catch (Throwable unused) {
        }
    }

    public void YFl(InterfaceC5494tN.YFl yFl) {
        this.YoT = yFl;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        long jAlY;
        Wwa wwa;
        Wwa wwa2;
        if (message.what == 100) {
            int i3 = message.arg1;
            if (!m59493tN(this.DSW) || (wwa2 = this.DSW) == null || wwa2.NjR() == null) {
                jAlY = (!AlY(this.DSW) || (wwa = this.DSW) == null || wwa.NjR() == null) ? 20L : this.DSW.NjR().AlY();
            } else {
                jAlY = this.DSW.NjR().m59423Sg();
            }
            InterfaceC5494tN.YFl yFl = this.YoT;
            if (yFl != null) {
                yFl.YFl(((long) i3) * 1000, jAlY * 1000);
            }
            long j3 = i3;
            if (j3 >= jAlY) {
                InterfaceC5494tN.YFl yFl2 = this.YoT;
                if (yFl2 != null) {
                    yFl2.YFl(jAlY * 1000, 100);
                }
            } else if (j3 < jAlY && this.f66778EH != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 100;
                messageObtain.arg1 = i3 + 1;
                this.f66778EH.sendMessageDelayed(messageObtain, 1000L);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: tN */
    public boolean m59499tN() {
        return this.DSW.ZLB() == 15 || this.DSW.ZLB() == 16;
    }

    /* JADX INFO: renamed from: vc */
    public void m59500vc() {
        C6706hQ c6706hQ = this.f66783Ne;
        if (c6706hQ != null) {
            c6706hQ.m59177nc();
        }
        C6244eT c6244eT = this.f66796mB;
        if (c6244eT != null) {
            c6244eT.DSW();
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m59501wN() {
        com.bytedance.sdk.component.NjR.AlY alY;
        C6244eT c6244eT = this.f66796mB;
        if (c6244eT != null && (alY = this.VOe) != null) {
            c6244eT.YFl(alY);
        }
        Handler handler = this.f66778EH;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ObjectAnimator objectAnimator = this.f66798nc;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.f66798nc.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f66790eT;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.f66790eT.cancel();
        }
        C6453eT c6453eT = this.UZM;
        if (c6453eT != null) {
            c6453eT.m58262Sg();
        }
        ObjectAnimator objectAnimator3 = this.NjR;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        com.bytedance.sdk.component.NjR.AlY alY2 = this.VOe;
        if (alY2 != null) {
            C6846zB.YFl(alY2.getWebView());
        }
        this.VOe = null;
        C6706hQ c6706hQ = this.f66783Ne;
        if (c6706hQ != null) {
            c6706hQ.m59176eT();
        }
        C6244eT c6244eT2 = this.f66796mB;
        if (c6244eT2 != null) {
            c6244eT2.m57889tN(true);
        }
        if (!TextUtils.isEmpty(this.f66793ko) && this.f66785UI) {
            C6247tN.YFl.YFl(this.f66777Bh, this.f66792iY, this.DSW);
        }
        C6263Sg.YFl().YFl(this.fIu);
    }
}
