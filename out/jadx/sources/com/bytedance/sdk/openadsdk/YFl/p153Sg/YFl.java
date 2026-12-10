package com.bytedance.sdk.openadsdk.YFl.p153Sg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.NjR.AlY;
import com.bytedance.sdk.openadsdk.NjR.C6278tN;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl.C6305Sg;
import com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl.C6306tN;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.YoT.C6661vc;
import com.bytedance.sdk.openadsdk.core.model.C6709EH;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.core.qsH.NjR;
import com.bytedance.sdk.openadsdk.core.qsH.qsH;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6963Sg;
import com.bytedance.sdk.openadsdk.utils.C6984tN;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class YFl {
    private boolean AlY;
    private C6306tN DSW;

    /* JADX INFO: renamed from: GA */
    private boolean f65283GA = false;
    private C6766qO NjR;

    /* JADX INFO: renamed from: Sg */
    private final Context f65284Sg;
    protected final Wwa YFl;
    private C6639Sg YoT;

    /* JADX INFO: renamed from: eT */
    private com.bytedance.sdk.openadsdk.core.p165Sg.YFl f65285eT;

    /* JADX INFO: renamed from: nc */
    private PAGMediaView f65286nc;
    private WeakReference<C6661vc> pDU;
    private PAGMediaView qsH;

    /* JADX INFO: renamed from: tN */
    private final String f65287tN;

    /* JADX INFO: renamed from: vc */
    private C6299Sg f65288vc;

    /* JADX INFO: renamed from: wN */
    private WeakReference<C6611vc> f65289wN;

    public YFl(Context context, Wwa wwa, String str) {
        this.f65284Sg = context;
        this.YFl = wwa;
        this.f65287tN = str;
    }

    /* JADX INFO: renamed from: Sg */
    private InterfaceC6308tN m58020Sg(final PAGVideoAdListener pAGVideoAdListener) {
        return new InterfaceC6308tN() { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.YFl.5
            @Override // com.bytedance.sdk.openadsdk.YFl.p153Sg.InterfaceC6308tN
            /* JADX INFO: renamed from: Sg */
            public void mo58029Sg(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.YFl.p153Sg.InterfaceC6308tN
            public void YFl(int i3, int i4) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.YFl.p153Sg.InterfaceC6308tN
            public void YFl(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.YFl.p153Sg.InterfaceC6308tN
            /* JADX INFO: renamed from: tN */
            public void mo58030tN(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }
        };
    }

    /* JADX INFO: renamed from: Sg */
    private String m58021Sg(Wwa wwa) {
        if (TextUtils.isEmpty(wwa.Hjb())) {
            return !TextUtils.isEmpty(wwa.mo59302dd()) ? wwa.mo59302dd() : "";
        }
        return wwa.Hjb();
    }

    private PAGMediaView YFl(final View view) {
        int i3;
        if (view == null) {
            return null;
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        C6766qO c6766qO = this.NjR;
        if (c6766qO != null) {
            c6766qO.setClickListener(null);
            this.NjR.setClickCreativeListener(null);
        }
        C6639Sg c6639Sg = this.YoT;
        if (c6639Sg != null && (c6639Sg instanceof NjR) && (view instanceof C6766qO)) {
            ((C6766qO) view).setClickListener((NjR) c6639Sg);
        }
        com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl = this.f65285eT;
        if (yFl != null && (yFl instanceof qsH) && (view instanceof C6766qO)) {
            ((C6766qO) view).setClickCreativeListener((qsH) yFl);
        }
        PAGMediaView pAGMediaView = new PAGMediaView(this.f65284Sg) { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.YFl.3
            private void YFl(boolean z2) {
                Integer num = this.YFl;
                if (num != null) {
                    C6287wN.YFl(C6287wN.YFl(num), z2 ? 4 : 8);
                }
            }

            @Override // android.view.ViewGroup, android.view.View
            protected void onAttachedToWindow() {
                super.onAttachedToWindow();
                C6984tN.YFl(this, YFl.this.YFl);
            }

            @Override // android.view.View
            public void onWindowFocusChanged(boolean z2) {
                super.onWindowFocusChanged(z2);
                if (view instanceof C6766qO) {
                    return;
                }
                YFl(z2);
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
            public void setVideoAdListener(PAGVideoAdListener pAGVideoAdListener) {
                super.setVideoAdListener(pAGVideoAdListener);
                YFl.this.YFl(pAGVideoAdListener);
            }
        };
        int i4 = -1;
        pAGMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i4 = layoutParams.width;
            i3 = layoutParams.height;
        } else {
            i3 = -1;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i4, i3);
        layoutParams2.gravity = 17;
        pAGMediaView.addView(view, layoutParams2);
        if (view instanceof C6766qO) {
            this.NjR = (C6766qO) view;
        }
        return pAGMediaView;
    }

    private String YFl(Wwa wwa) {
        if (wwa.mo59314in() != null && !TextUtils.isEmpty(wwa.mo59314in().m59502Sg())) {
            return wwa.mo59314in().m59502Sg();
        }
        if (TextUtils.isEmpty(wwa.mo59371zG())) {
            return !TextUtils.isEmpty(wwa.Hjb()) ? wwa.Hjb() : "";
        }
        return wwa.mo59371zG();
    }

    private void YFl(PAGMediaView pAGMediaView) {
        if (pAGMediaView == null) {
            return;
        }
        try {
            pAGMediaView.setBackgroundColor(-16777216);
        } catch (Exception unused) {
        }
    }

    private PAGMediaView pDU() {
        if (!Wwa.m59383wN(this.YFl)) {
            C6306tN c6306tN = this.DSW;
            if (c6306tN == null) {
                return null;
            }
            C6766qO c6766qOAlY = c6306tN.AlY();
            c6766qOAlY.setTag(520093762, Boolean.TRUE);
            if (!this.f65283GA) {
                this.DSW.m58038wN();
            }
            this.f65283GA = true;
            return YFl(c6766qOAlY);
        }
        C6306tN c6306tN2 = this.DSW;
        if (c6306tN2 == null || !(c6306tN2 instanceof C6305Sg)) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.qsH.Wwa wwa = (com.bytedance.sdk.openadsdk.core.qsH.Wwa) c6306tN2.AlY();
        wwa.setTag(520093762, Boolean.TRUE);
        if (!this.f65283GA) {
            this.DSW.m58038wN();
        }
        this.f65283GA = true;
        return YFl(wwa);
    }

    public String AlY() {
        Wwa wwa = this.YFl;
        if (wwa != null) {
            return YFl(wwa);
        }
        return null;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public PAGMediaView DSW() {
        PAGMediaView pAGMediaViewNjR;
        C6963Sg.YFl(this.YFl);
        if (this.YFl.mo59266Ne() == 2) {
            pAGMediaViewNjR = pDU();
            YFl(pAGMediaViewNjR);
        } else {
            pAGMediaViewNjR = NjR();
        }
        if (pAGMediaViewNjR != null) {
            pAGMediaViewNjR.setMrcTrackerKey(C6287wN.m58003Sg(this.YFl));
        } else {
            pAGMediaViewNjR = new PAGMediaView(this.f65284Sg) { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.YFl.1
                @Override // android.view.ViewGroup, android.view.View
                protected void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    C6984tN.YFl(this, YFl.this.YFl);
                }
            };
        }
        if (pAGMediaViewNjR instanceof PAGVideoMediaView) {
            ((PAGVideoMediaView) pAGMediaViewNjR).setMaterialMeta(this.YFl);
        }
        this.f65286nc = pAGMediaViewNjR;
        return pAGMediaViewNjR;
    }

    /* JADX INFO: renamed from: GA */
    public void m58022GA() {
        C6661vc c6661vc;
        WeakReference<C6661vc> weakReference = this.pDU;
        if (weakReference == null || (c6661vc = weakReference.get()) == null) {
            return;
        }
        c6661vc.YFl(13);
    }

    public PAGMediaView NjR() {
        if (!Wwa.m59383wN(this.YFl)) {
            List<C6709EH> listMo59284VB = this.YFl.mo59284VB();
            if (listMo59284VB == null || listMo59284VB.isEmpty()) {
                ApmHelper.reportCustomError("images empty", "getMediaView return null", new RuntimeException());
                return null;
            }
            ImageView imageView = new ImageView(this.f65284Sg);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            C6709EH c6709eh = listMo59284VB.get(0);
            if (c6709eh != null) {
                AlY.YFl(c6709eh).mo57738tN(2).YFl(C6278tN.YFl(this.YFl, c6709eh.YFl(), imageView));
            }
            PAGMediaView pAGMediaViewYFl = YFl(imageView);
            if (this.f65285eT == null || !rkt.JwO().AlY(String.valueOf(this.YFl.mo59319kU()))) {
                pAGMediaViewYFl.setOnClickListener(null);
                pAGMediaViewYFl.setOnTouchListener(null);
            } else {
                pAGMediaViewYFl.setOnClickListener(this.f65285eT);
                pAGMediaViewYFl.setOnTouchListener(this.f65285eT);
            }
            pAGMediaViewYFl.setTag(520093762, Boolean.TRUE);
            PAGMediaView pAGMediaView = this.qsH;
            if (pAGMediaView != null) {
                pAGMediaView.setOnClickListener(null);
                this.qsH.setOnTouchListener(null);
            }
            this.qsH = pAGMediaViewYFl;
            return pAGMediaViewYFl;
        }
        C6299Sg c6299Sg = this.f65288vc;
        if (c6299Sg == null) {
            ApmHelper.reportCustomError("mPAGFeedVideoAdImpl null", "getMediaView return null", new RuntimeException());
            return null;
        }
        View viewM58019wN = c6299Sg.m58019wN();
        if (viewM58019wN == null) {
            ApmHelper.reportCustomError("adVideoView null", "getMediaView return null", new RuntimeException());
            return null;
        }
        if (viewM58019wN.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewM58019wN.getParent()).removeView(viewM58019wN);
        }
        PAGMediaView pAGMediaView2 = this.qsH;
        if (pAGMediaView2 != null) {
            pAGMediaView2.setOnClickListener(null);
            this.qsH.setOnTouchListener(null);
        }
        PAGVideoMediaView pAGVideoMediaView = new PAGVideoMediaView(this.f65284Sg, viewM58019wN, this);
        pAGVideoMediaView.setTag(520093762, Boolean.TRUE);
        if (this.f65285eT == null || !rkt.JwO().AlY(String.valueOf(this.YFl.mo59319kU()))) {
            AbstractViewOnClickListenerC6640tN abstractViewOnClickListenerC6640tN = new AbstractViewOnClickListenerC6640tN() { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.YFl.2
                @Override // com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
                protected void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
                    try {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    } catch (Exception unused) {
                    }
                }
            };
            pAGVideoMediaView.setOnClickListener(abstractViewOnClickListenerC6640tN);
            pAGVideoMediaView.setOnTouchListener(abstractViewOnClickListenerC6640tN);
        } else {
            pAGVideoMediaView.setOnClickListener(this.f65285eT);
            pAGVideoMediaView.setOnTouchListener(this.f65285eT);
        }
        this.qsH = pAGVideoMediaView;
        pAGVideoMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return pAGVideoMediaView;
    }

    /* JADX INFO: renamed from: Sg */
    public C6766qO m58023Sg() {
        return this.NjR;
    }

    public PAGMediaView YFl() {
        return this.qsH;
    }

    public void YFl(C6299Sg c6299Sg) {
        this.f65288vc = c6299Sg;
    }

    public void YFl(C6306tN c6306tN) {
        this.DSW = c6306tN;
    }

    public void YFl(PAGVideoAdListener pAGVideoAdListener) {
        C6306tN c6306tN;
        if (this.YFl.mo59266Ne() == 2 && Wwa.m59383wN(this.YFl) && (c6306tN = this.DSW) != null && (c6306tN instanceof C6305Sg)) {
            com.bytedance.sdk.openadsdk.core.qsH.Wwa wwa = (com.bytedance.sdk.openadsdk.core.qsH.Wwa) c6306tN.AlY();
            if (wwa != null) {
                wwa.setVideoAdListener(m58020Sg(pAGVideoAdListener));
                return;
            }
            return;
        }
        C6299Sg c6299Sg = this.f65288vc;
        if (c6299Sg != null) {
            c6299Sg.YFl(m58020Sg(pAGVideoAdListener));
        }
    }

    public void YFl(C6611vc c6611vc) {
        this.f65289wN = new WeakReference<>(c6611vc);
    }

    public void YFl(C6639Sg c6639Sg) {
        this.YoT = c6639Sg;
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl) {
        this.f65285eT = yFl;
    }

    public void YFl(C6661vc c6661vc) {
        this.pDU = new WeakReference<>(c6661vc);
    }

    public void YFl(boolean z2) {
        this.AlY = z2;
    }

    public void YoT() {
        Context context = this.f65284Sg;
        if (context != null) {
            TTWebsiteActivity.YFl(context, this.YFl, this.f65287tN);
        }
    }

    /* JADX INFO: renamed from: eT */
    public View m58024eT() {
        Wwa wwa;
        if (C6707lG.YFl() == null || (wwa = this.YFl) == null) {
            YoT.YFl("TTNativeAdImpl", "getAdChoicesView mContext == null");
            return null;
        }
        if (!wwa.mo59368yn() || !this.YFl.qsH()) {
            return null;
        }
        ImageView imageView = new ImageView(C6707lG.YFl());
        C6859tN.YFl().YFl((int) C6957GS.YFl(C6707lG.YFl(), 14.0f, true), imageView, this.YFl);
        return imageView;
    }

    /* JADX INFO: renamed from: nc */
    public View m58025nc() {
        if (C6707lG.YFl() == null) {
            YoT.YFl("TTNativeAdImpl", "getAdLogoView mContext == null");
            return null;
        }
        ImageView imageView = new ImageView(C6707lG.YFl());
        imageView.setImageResource(C6133qO.AlY(C6707lG.YFl(), "tt_ad_logo_new"));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.YFl.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                YFl.this.YoT();
            }
        });
        return imageView;
    }

    public PAGMediaView qsH() {
        return this.f65286nc;
    }

    /* JADX INFO: renamed from: tN */
    public PAGImageItem m58026tN() {
        Wwa wwa = this.YFl;
        if (wwa == null || wwa.dGX() == null) {
            return null;
        }
        return new PAGImageItem(this.YFl.dGX().m59203tN(), this.YFl.dGX().m59200Sg(), this.YFl.dGX().YFl(), (float) this.YFl.dGX().AlY());
    }

    /* JADX INFO: renamed from: vc */
    public String m58027vc() {
        Wwa wwa = this.YFl;
        if (wwa != null) {
            return wwa.mo59325lL();
        }
        return null;
    }

    /* JADX INFO: renamed from: wN */
    public String m58028wN() {
        Wwa wwa = this.YFl;
        if (wwa != null) {
            return m58021Sg(wwa);
        }
        return null;
    }
}
