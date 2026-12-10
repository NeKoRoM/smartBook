package com.bytedance.sdk.openadsdk.core.p174tN;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5987tN;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6958Ne;
import com.bytedance.sdk.openadsdk.utils.C6963Sg;
import com.bytedance.sdk.openadsdk.utils.C6978lu;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.bytedance.sdk.openadsdk.utils.dXO;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AlY extends PAGBannerAd {
    protected AdSlot AlY;
    private final boolean DSW;
    private InterfaceC6291vc NjR;

    /* JADX INFO: renamed from: Sg */
    protected final Context f67022Sg;
    protected C6818tN YFl;
    private boolean YoT;

    /* JADX INFO: renamed from: eT */
    private boolean f67023eT;
    private C6766qO pDU;
    private PAGBannerAdWrapperListener qsH;
    private boolean rkt;

    /* JADX INFO: renamed from: tN */
    protected Wwa f67025tN;

    /* JADX INFO: renamed from: wN */
    TTDislikeDialogAbstract f67027wN;

    /* JADX INFO: renamed from: nc */
    private final Queue<Long> f67024nc = new LinkedList();

    /* JADX INFO: renamed from: GA */
    private String f67021GA = "banner_ad";

    /* JADX INFO: renamed from: EH */
    private final AtomicBoolean f67020EH = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vc */
    protected final View.OnAttachStateChangeListener f67026vc = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.tN.AlY.1
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (AlY.this.rkt) {
                return;
            }
            AlY alY = AlY.this;
            alY.YFl(alY.YFl.getCurView(), AlY.this.f67025tN);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            AlY.this.YFl.m59734tN();
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.tN.AlY$Sg */
    /* JADX INFO: loaded from: classes8.dex */
    private static class C6808Sg extends qsH {

        /* JADX INFO: renamed from: Sg */
        Wwa f67037Sg;
        boolean YFl;

        /* JADX INFO: renamed from: tN */
        WeakReference<AlY> f67038tN;

        C6808Sg(boolean z2, Wwa wwa, AlY alY) {
            super("ReportWindowFocusChangedAdShow");
            this.YFl = z2;
            this.f67037Sg = wwa;
            this.f67038tN = new WeakReference<>(alY);
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<AlY> weakReference = this.f67038tN;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f67038tN.get().m59710Sg(this.YFl, this.f67037Sg);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface YFl {
        void YFl();
    }

    public AlY(Context context, Wwa wwa, AdSlot adSlot) {
        this.f67022Sg = context;
        this.f67025tN = wwa;
        this.AlY = adSlot;
        YFl(context, wwa, adSlot);
        this.DSW = false;
        this.rkt = false;
    }

    /* JADX INFO: renamed from: Sg */
    private void m59708Sg(Wwa wwa) {
        Queue<Long> queue = this.f67024nc;
        if (queue == null || queue.size() <= 0 || wwa == null) {
            return;
        }
        try {
            long jLongValue = this.f67024nc.poll().longValue();
            if (jLongValue <= 0 || this.pDU == null) {
                return;
            }
            C6247tN.YFl(String.valueOf(System.currentTimeMillis() - jLongValue), wwa, this.f67021GA, this.pDU.getAdShowTime());
        } catch (Exception e3) {
            YoT.YFl("PAGBannerAdImpl", e3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59710Sg(boolean z2, Wwa wwa) {
        Long lPoll;
        try {
            if (z2) {
                this.f67024nc.offer(Long.valueOf(System.currentTimeMillis()));
            } else {
                if (this.f67024nc.size() <= 0 || this.pDU == null || (lPoll = this.f67024nc.poll()) == null) {
                    return;
                }
                C6247tN.YFl(String.valueOf(System.currentTimeMillis() - lPoll.longValue()), wwa, this.f67021GA, this.pDU.getAdShowTime());
            }
        } catch (Exception e3) {
            YoT.YFl("PAGBannerAdImpl", e3.getMessage());
        }
    }

    private InterfaceC6291vc YFl(Wwa wwa) {
        if (wwa.mo59320ko() == 4) {
            return DSW.YFl(this.f67022Sg, wwa, this.f67021GA);
        }
        return null;
    }

    private com.bytedance.sdk.openadsdk.core.DSW YFl(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            try {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt instanceof com.bytedance.sdk.openadsdk.core.DSW) {
                    return (com.bytedance.sdk.openadsdk.core.DSW) childAt;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(View view, C6766qO c6766qO, Wwa wwa, String str, YFl yFl) {
        NjR.m58904Sg().YFl(str, yFl);
        Queue<Long> queue = this.f67024nc;
        if (queue != null) {
            queue.offer(Long.valueOf(System.currentTimeMillis()));
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (c6766qO != null) {
                jSONObject.put("dynamic_show_type", c6766qO.getDynamicShowType());
                c6766qO.YFl(jSONObject, wwa);
            }
            if (view != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("width", view.getWidth());
                    jSONObject2.put("height", view.getHeight());
                    jSONObject2.put("alpha", view.getAlpha());
                } catch (Throwable unused) {
                }
                jSONObject.put("root_view", jSONObject2.toString());
            }
            C6247tN.YFl(wwa, this.f67021GA, jSONObject);
        } catch (JSONException unused2) {
            YoT.YFl("PAGBannerAdImpl", "onShowFun json error");
        }
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.qsH;
        if (pAGBannerAdWrapperListener != null) {
            pAGBannerAdWrapperListener.onAdShow(view, wwa.mo59320ko());
        }
        if (wwa.mo59348rE()) {
            Sco.YFl(wwa, view);
        }
        C6818tN c6818tN = this.YFl;
        if (c6818tN == null || c6818tN.getCurView() == null) {
            return;
        }
        this.YFl.getCurView().m59583nc();
        this.YFl.getCurView().qsH();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(com.bytedance.sdk.openadsdk.core.DSW dsw, boolean z2, Wwa wwa) {
        m59708Sg(wwa);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(boolean z2, Wwa wwa) {
        if (z2 && this.f67025tN.xSx() && !this.f67025tN.VRF()) {
            this.f67025tN.DSW(true);
            Wwa wwa2 = this.f67025tN;
            C6247tN.YFl(wwa2, this.f67021GA, wwa2.mo59243EQ());
        }
        C6979mn.m60175Sg(new C6808Sg(z2, wwa, this), 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public void m59712tN() {
        m59715Sg();
    }

    /* JADX INFO: renamed from: Sg */
    public void m59715Sg() {
        this.f67025tN.YFl(SystemClock.elapsedRealtime());
        this.YFl.m59733Sg();
    }

    public YFl YFl() {
        return new YFl() { // from class: com.bytedance.sdk.openadsdk.core.tN.AlY.7
            private View YFl(boolean z2) {
                C6824tN c6824tN = new C6824tN(AlY.this.f67022Sg);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                c6824tN.setBackgroundColor(-1);
                c6824tN.setLayoutParams(layoutParams);
                View view = new View(AlY.this.f67022Sg);
                ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                view.setAlpha(0.3f);
                view.setBackgroundColor(Color.parseColor("#F3F7F8"));
                c6824tN.addView(view, layoutParams2);
                C6824tN c6824tN2 = new C6824tN(AlY.this.f67022Sg);
                ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                if (z2) {
                    c6824tN2.setBackground(C6133qO.m57505tN(AlY.this.f67022Sg, "tt_ad_closed_background_300_250"));
                } else {
                    c6824tN2.setBackground(C6133qO.m57505tN(AlY.this.f67022Sg, "tt_ad_closed_background_320_50"));
                }
                c6824tN.addView(c6824tN2, layoutParams3);
                com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(AlY.this.f67022Sg);
                alY.setId(520093739);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                if (z2) {
                    int iM60090tN = C6957GS.m60090tN(AlY.this.f67022Sg, 16.0f);
                    layoutParams4.width = C6957GS.m60090tN(AlY.this.f67022Sg, 77.0f);
                    layoutParams4.height = C6957GS.m60090tN(AlY.this.f67022Sg, 14.0f);
                    layoutParams4.leftMargin = iM60090tN;
                    layoutParams4.topMargin = iM60090tN;
                } else {
                    int iM60090tN2 = C6957GS.m60090tN(AlY.this.f67022Sg, 8.0f);
                    layoutParams4.width = C6957GS.m60090tN(AlY.this.f67022Sg, 45.0f);
                    layoutParams4.height = C6957GS.m60090tN(AlY.this.f67022Sg, 8.18f);
                    layoutParams4.leftMargin = iM60090tN2;
                    layoutParams4.topMargin = iM60090tN2;
                }
                alY.setImageResource(C6133qO.AlY(AlY.this.f67022Sg, "tt_ad_closed_logo_red"));
                c6824tN2.addView(alY, layoutParams4);
                com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(AlY.this.f67022Sg);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams5.gravity = 17;
                qsh.setAlpha(0.5f);
                qsh.setLines(1);
                qsh.setText(C6133qO.YFl(AlY.this.f67022Sg, "tt_ad_is_closed"));
                if (z2) {
                    qsh.setTextSize(18.0f);
                } else {
                    qsh.setTextSize(12.0f);
                }
                c6824tN2.addView(qsh, layoutParams5);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.tN.AlY.7.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        AlY alY2 = AlY.this;
                        TTWebsiteActivity.YFl(alY2.f67022Sg, alY2.f67025tN, alY2.f67021GA);
                    }
                };
                alY.setOnClickListener(onClickListener);
                qsh.setOnClickListener(onClickListener);
                return c6824tN;
            }

            @Override // com.bytedance.sdk.openadsdk.core.tN.AlY.YFl
            public void YFl() {
                int width = AlY.this.pDU.getWidth();
                int height = AlY.this.pDU.getHeight();
                View viewYFl = YFl(((double) height) >= Math.floor((((double) width) * 450.0d) / 600.0d));
                AlY.this.pDU.pDU();
                AlY.this.pDU.removeAllViews();
                AlY.this.pDU.addView(viewYFl, new ViewGroup.LayoutParams(width, height));
                AlY.this.pDU.setClickCreativeListener(null);
                AlY.this.pDU.setClickListener(null);
                if (AlY.this.qsH != null) {
                    AlY.this.qsH.onAdDismissed();
                }
                AlY.this.rkt = true;
            }
        };
    }

    public void YFl(Context context, Wwa wwa, AdSlot adSlot) {
        C6818tN c6818tN = new C6818tN(context, wwa, adSlot);
        this.YFl = c6818tN;
        c6818tN.addOnAttachStateChangeListener(this.f67026vc);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    protected void YFl(@NonNull final C6766qO c6766qO, @NonNull final Wwa wwa) {
        final com.bytedance.sdk.openadsdk.core.DSW dsw;
        if (c6766qO == null || wwa == null) {
            return;
        }
        this.f67025tN = wwa;
        this.NjR = YFl(wwa);
        this.pDU = c6766qO;
        final String strYFl = C6958Ne.YFl();
        final YFl YFl2 = YFl();
        c6766qO.setClosedListenerKey(strYFl);
        c6766qO.setBannerClickClosedListener(YFl2);
        c6766qO.setBackupListener(new InterfaceC5987tN() { // from class: com.bytedance.sdk.openadsdk.core.tN.AlY.2
            @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5987tN
            public boolean YFl(ViewGroup viewGroup, int i3) {
                try {
                    c6766qO.YoT();
                    if (!AlY.this.f67025tN.mo59368yn()) {
                        com.bytedance.sdk.openadsdk.core.p174tN.YFl yFl = new com.bytedance.sdk.openadsdk.core.p174tN.YFl(c6766qO.getContext());
                        yFl.setClosedListenerKey(strYFl);
                        AlY alY = AlY.this;
                        yFl.YFl(alY.f67025tN, c6766qO, alY.NjR);
                        yFl.setDislikeOuter(AlY.this.f67027wN);
                        yFl.setAdInteractionListener(AlY.this.qsH);
                        return true;
                    }
                    DSW dsw2 = new DSW(c6766qO.getContext());
                    dsw2.setClosedListenerKey(strYFl);
                    AlY alY2 = AlY.this;
                    dsw2.YFl(alY2.f67025tN, c6766qO, alY2.NjR);
                    dsw2.setDislikeOuter(AlY.this.f67027wN);
                    dsw2.setAdInteractionListener(AlY.this.qsH);
                    c6766qO.setVastVideoHelper(dsw2);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
        if (this.DSW) {
            C6978lu.YFl(c6766qO, true, 1, new C6978lu.Sg() { // from class: com.bytedance.sdk.openadsdk.core.tN.AlY.4
                @Override // com.bytedance.sdk.openadsdk.utils.C6978lu.Sg
                /* JADX INFO: renamed from: Sg */
                public void mo59610Sg() {
                    AlY.this.YFl((com.bytedance.sdk.openadsdk.core.DSW) null, true, wwa);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.C6978lu.Sg
                public void YFl() {
                    AlY.this.m59712tN();
                }

                @Override // com.bytedance.sdk.openadsdk.utils.C6978lu.Sg
                public void YFl(View view, boolean z2) {
                    if (z2 && AlY.this.f67020EH.compareAndSet(false, true)) {
                        AlY.this.YFl(view, c6766qO, wwa, strYFl, YFl2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.utils.C6978lu.Sg
                public void YFl(boolean z2) {
                    AlY.this.YFl(z2, wwa);
                }
            }, null);
            dsw = null;
        } else {
            com.bytedance.sdk.openadsdk.core.DSW dswYFl = YFl(c6766qO);
            if (dswYFl == null) {
                dswYFl = new com.bytedance.sdk.openadsdk.core.DSW(this.f67022Sg, c6766qO);
                c6766qO.addView(dswYFl);
            }
            dsw = dswYFl;
            dsw.setCallback(new com.bytedance.sdk.openadsdk.core.DSW.YFl() { // from class: com.bytedance.sdk.openadsdk.core.tN.AlY.3
                @Override // com.bytedance.sdk.openadsdk.core.DSW.YFl
                /* JADX INFO: renamed from: Sg */
                public void mo58660Sg() {
                    AlY.this.YFl(dsw, false, wwa);
                }

                @Override // com.bytedance.sdk.openadsdk.core.DSW.YFl
                public void YFl() {
                    AlY.this.m59712tN();
                }

                @Override // com.bytedance.sdk.openadsdk.core.DSW.YFl
                public void YFl(View view) {
                    if (AlY.this.f67020EH.compareAndSet(false, true)) {
                        AlY.this.YFl(view, c6766qO, wwa, strYFl, YFl2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.DSW.YFl
                public void YFl(boolean z2) {
                    AlY.this.YFl(z2, wwa);
                }
            });
        }
        Context contextYFl = C6125Sg.YFl(c6766qO);
        if (contextYFl == null) {
            contextYFl = this.f67022Sg;
        }
        com.bytedance.sdk.openadsdk.core.qsH.NjR njR = new com.bytedance.sdk.openadsdk.core.qsH.NjR(contextYFl, wwa, this.f67021GA, 2);
        njR.YFl(c6766qO);
        njR.YFl(this);
        njR.YFl(this.NjR);
        njR.YFl(new C6639Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.core.tN.AlY.5
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg.YFl
            public void YFl(View view, int i3) {
                if (AlY.this.qsH != null) {
                    AlY.this.qsH.onAdClicked();
                }
            }
        });
        c6766qO.setClickListener(njR);
        com.bytedance.sdk.openadsdk.core.qsH.qsH qsh = new com.bytedance.sdk.openadsdk.core.qsH.qsH(this.f67022Sg, wwa, this.f67021GA, 2);
        qsh.YFl((View) c6766qO);
        qsh.YFl(this);
        qsh.YFl(new C6639Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.core.tN.AlY.6
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg.YFl
            public void YFl(View view, int i3) {
                if (AlY.this.qsH != null) {
                    AlY.this.qsH.onAdClicked();
                }
            }
        });
        C6766qO c6766qO2 = this.pDU;
        if (c6766qO2 instanceof com.bytedance.sdk.openadsdk.core.qsH.Wwa) {
            qsh.YFl(((com.bytedance.sdk.openadsdk.core.qsH.Wwa) c6766qO2).getVideoController());
        }
        qsh.YFl(this.NjR);
        c6766qO.setClickCreativeListener(qsh);
        if (this.DSW) {
            return;
        }
        dsw.setNeedCheckingShow(true);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void destroy() {
        C6818tN c6818tN = this.YFl;
        if (c6818tN != null) {
            try {
                c6818tN.m59734tN();
                this.YFl.removeOnAttachStateChangeListener(this.f67026vc);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public View getBannerView() {
        C6963Sg.YFl(this.f67025tN);
        IPMiBroadcastReceiver.YFl(this.f67022Sg, this.f67025tN);
        return this.YFl;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        Wwa wwa = this.f67025tN;
        if (wwa == null || wwa.AfY() == null) {
            return null;
        }
        try {
            return this.f67025tN.AfY().get(str);
        } catch (Throwable th) {
            YoT.YFl("PAGBannerAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        Wwa wwa = this.f67025tN;
        if (wwa != null) {
            return wwa.AfY();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d3, String str, String str2) {
        if (this.YoT) {
            return;
        }
        dXO.YFl(this.f67025tN, d3, str, str2);
        this.YoT = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionCallback(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        C6820wN c6820wN = new C6820wN(pAGBannerAdInteractionCallback);
        this.qsH = c6820wN;
        this.YFl.setExpressInteractionListener(c6820wN);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionListener(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        C6820wN c6820wN = new C6820wN(pAGBannerAdInteractionListener);
        this.qsH = c6820wN;
        this.YFl.setExpressInteractionListener(c6820wN);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d3) {
        if (this.f67023eT) {
            return;
        }
        dXO.YFl(this.f67025tN, d3);
        this.f67023eT = true;
    }
}
