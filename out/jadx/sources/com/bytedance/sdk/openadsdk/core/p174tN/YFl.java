package com.bytedance.sdk.openadsdk.core.p174tN;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.model.C6709EH;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.pDU;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc;
import com.bytedance.sdk.openadsdk.core.qsH.C6764lG;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.core.qsH.qsH;
import com.bytedance.sdk.openadsdk.core.widget.C6828GA;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YoT;
import com.bytedance.sdk.openadsdk.core.widget.rkt;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.p188tN.C6947tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class YFl extends com.bytedance.sdk.openadsdk.core.qsH.YFl {
    public static C6764lG[] YFl = {new C6764lG(1, 6.4f, 320, 50), new C6764lG(4, 1.2f, 300, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED)};

    /* JADX INFO: renamed from: EH */
    private String f67047EH;

    /* JADX INFO: renamed from: GA */
    private C28311YFl f67048GA;
    private C6766qO pDU;
    private PAGBannerAdWrapperListener rkt;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.tN.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes5.dex */
    private static class C28311YFl {
        rkt AlY;
        TextView DSW;

        /* JADX INFO: renamed from: Sg */
        public TextView f67049Sg;
        public C6828GA YFl;
        private YoT qsH;

        /* JADX INFO: renamed from: tN */
        ImageView f67050tN;

        /* JADX INFO: renamed from: vc */
        View f67051vc;

        /* JADX INFO: renamed from: wN */
        FrameLayout f67052wN;

        public C28311YFl(ImageView imageView, View view, TextView textView, TextView textView2, C6828GA c6828ga, rkt rktVar, FrameLayout frameLayout) {
            this.f67050tN = imageView;
            this.f67051vc = view;
            this.DSW = textView;
            this.f67049Sg = textView2;
            this.YFl = c6828ga;
            this.AlY = rktVar;
            this.f67052wN = frameLayout;
        }

        public C28311YFl(ImageView imageView, View view, TextView textView, TextView textView2, YoT yoT, rkt rktVar, FrameLayout frameLayout) {
            this.f67050tN = imageView;
            this.f67051vc = view;
            this.DSW = textView;
            this.f67049Sg = textView2;
            this.qsH = yoT;
            this.AlY = rktVar;
            this.f67052wN = frameLayout;
        }

        C28311YFl(ImageView imageView, TextView textView, rkt rktVar, View view, TextView textView2) {
            this.f67050tN = imageView;
            this.f67049Sg = textView;
            this.AlY = rktVar;
            this.f67051vc = view;
            this.DSW = textView2;
        }
    }

    public YFl(@NonNull Context context) {
        super(context);
        this.f66857Sg = context;
    }

    private void AlY() {
        Wwa wwa = this.f66860tN;
        if (wwa != null) {
            int iZLB = wwa.ZLB();
            float fM60090tN = (this.qsH * 1.0f) / C6957GS.m60090tN(this.f66857Sg, 250.0f);
            if (this.f66860tN.BPI() == null) {
                C28311YFl c28311YFlM59729vc = m59729vc();
                this.f67048GA = c28311YFlM59729vc;
                C6828GA c6828ga = c28311YFlM59729vc.YFl;
                ImageView imageView = c28311YFlM59729vc.f67050tN;
                TextView textView = c28311YFlM59729vc.f67049Sg;
                TextView textView2 = c28311YFlM59729vc.DSW;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = (int) (C6957GS.m60090tN(this.f66857Sg, 45.0f) * fM60090tN);
                    layoutParams.height = (int) (C6957GS.m60090tN(this.f66857Sg, 45.0f) * fM60090tN);
                }
                textView.setTextSize(2, C6957GS.m60078Sg(this.f66857Sg, textView.getTextSize()) * fM60090tN);
                textView2.setTextSize(2, C6957GS.m60078Sg(this.f66857Sg, textView2.getTextSize()) * fM60090tN);
                View view = this.f67048GA.f67051vc;
                if (view != null) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.tN.YFl.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            TTWebsiteActivity.YFl(((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66857Sg, ((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66860tN, ((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66861vc);
                        }
                    });
                }
                if (iZLB == 33) {
                    c6828ga.setRatio(1.0f);
                } else {
                    c6828ga.setRatio(1.91f);
                }
                List<C6709EH> listMo59284VB = this.f66860tN.mo59284VB();
                if (listMo59284VB != null && !listMo59284VB.isEmpty()) {
                    C6859tN.YFl().YFl(listMo59284VB.get(0), c6828ga, this.f66860tN);
                    C6859tN.YFl().YFl(listMo59284VB.get(0).YFl(), this.f67048GA.f67052wN);
                }
                if (this.f66860tN.dGX() != null && !TextUtils.isEmpty(this.f66860tN.dGX().YFl())) {
                    C6859tN.YFl().YFl(this.f66860tN.dGX().YFl(), this.f66860tN.dGX().m59200Sg(), this.f66860tN.dGX().m59203tN(), imageView, this.f66860tN);
                }
                textView.setText(this.f66860tN.Hjb());
                if (TextUtils.isEmpty(this.f66860tN.mo59325lL())) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setText(this.f66860tN.mo59325lL());
                }
                C6957GS.YFl((TextView) null, this.f67048GA.AlY, this.f66860tN);
                YFl((View) c6828ga, true);
                c6828ga.setTag(520093762, Boolean.TRUE);
                YFl((View) this, true);
                YFl((View) textView2, true);
                return;
            }
            C28311YFl c28311YFlDSW = DSW();
            this.f67048GA = c28311YFlDSW;
            TextView textView3 = c28311YFlDSW.f67049Sg;
            TextView textView4 = c28311YFlDSW.DSW;
            YoT yoT = c28311YFlDSW.qsH;
            textView3.setTextSize(2, C6957GS.m60078Sg(this.f66857Sg, textView3.getTextSize()) * fM60090tN);
            textView4.setTextSize(2, C6957GS.m60078Sg(this.f66857Sg, textView4.getTextSize()) * fM60090tN);
            C6859tN.YFl().YFl(this.f66860tN.BPI().m55743x(), this.f67048GA.f67052wN);
            View view2 = this.f67048GA.f67051vc;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.tN.YFl.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        TTWebsiteActivity.YFl(((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66857Sg, ((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66860tN, ((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66861vc);
                    }
                });
            }
            if (iZLB == 15) {
                yoT.setRatio(0.5625f);
            } else if (iZLB == 5) {
                yoT.setRatio(1.7777778f);
            } else {
                yoT.setRatio(1.0f);
            }
            yoT.removeAllViews();
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            C6611vc videoView = getVideoView();
            if (videoView != null) {
                C6766qO c6766qO = this.pDU;
                if (c6766qO instanceof com.bytedance.sdk.openadsdk.core.qsH.Wwa) {
                    videoView.setVideoAdInteractionListener((com.bytedance.sdk.openadsdk.core.qsH.Wwa) c6766qO);
                }
                yoT.addView(videoView, layoutParams2);
                videoView.setAdCreativeClickListener(new C6611vc.YFl() { // from class: com.bytedance.sdk.openadsdk.core.tN.YFl.4
                    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc.YFl
                    public void YFl(View view3, int i3) {
                        if (YFl.this.rkt != null) {
                            YFl.this.rkt.onAdClicked();
                        }
                    }
                });
                qsH clickCreativeListener = this.pDU.getClickCreativeListener();
                if (clickCreativeListener != null) {
                    clickCreativeListener.YFl(videoView.getNativeVideoController());
                }
            }
            if (this.f66860tN.dGX() != null && !TextUtils.isEmpty(this.f66860tN.dGX().YFl())) {
                C6859tN.YFl().YFl(this.f66860tN.dGX().YFl(), this.f66860tN.dGX().m59200Sg(), this.f66860tN.dGX().m59203tN(), this.f67048GA.f67050tN, this.f66860tN);
            }
            textView3.setText(this.f66860tN.Hjb());
            C6957GS.YFl((TextView) null, this.f67048GA.AlY, this.f66860tN);
            if (TextUtils.isEmpty(this.f66860tN.mo59325lL())) {
                textView4.setVisibility(8);
            } else {
                textView4.setText(this.f66860tN.mo59325lL());
            }
            YFl((View) videoView, true);
            if (videoView != null) {
                videoView.setTag(520093762, Boolean.TRUE);
            }
            YFl((View) this, true);
            YFl((View) textView4, true);
            YFl(yoT);
        }
    }

    private C28311YFl DSW() {
        int iM60090tN = C6957GS.m60090tN(this.f66857Sg, 8.0f);
        int iM60090tN2 = C6957GS.m60090tN(this.f66857Sg, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.f66857Sg);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(iM60090tN, iM60090tN, iM60090tN, iM60090tN2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.f66857Sg);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        C6839lG c6839lG = new C6839lG(this.f66857Sg);
        c6839lG.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(C6957GS.m60090tN(this.f66857Sg, 52.0f), C6957GS.m60090tN(this.f66857Sg, 52.0f));
        c6839lG.setScaleType(ImageView.ScaleType.FIT_XY);
        c6839lG.setLayoutParams(layoutParams3);
        linearLayout.addView(c6839lG);
        LinearLayout linearLayout2 = new LinearLayout(this.f66857Sg);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = iM60090tN;
        layoutParams4.rightMargin = iM60090tN;
        layoutParams4.setMarginStart(iM60090tN);
        layoutParams4.setMarginEnd(iM60090tN);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.f66857Sg);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        rkt rktVar = new rkt(this.f66857Sg);
        rktVar.setId(520093735);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = C6957GS.m60090tN(this.f66857Sg, 4.0f);
        linearLayout2.addView(rktVar, layoutParams6);
        TextView textView2 = new TextView(this.f66857Sg);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(C6957GS.m60090tN(this.f66857Sg, 76.0f), C6957GS.m60090tN(this.f66857Sg, 36.0f));
        textView2.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(this.f66857Sg, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(C6133qO.YFl(this.f66857Sg, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams7);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.f66857Sg);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams8.addRule(2, linearLayout.getId());
        layoutParams8.bottomMargin = iM60090tN2;
        frameLayout.setLayoutParams(layoutParams8);
        relativeLayout.addView(frameLayout);
        YoT yoT = new YoT(this.f66857Sg);
        yoT.setId(520093736);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams9.gravity = 17;
        yoT.setLayoutParams(layoutParams9);
        frameLayout.addView(yoT);
        View pAGLogoView = new PAGLogoView(this.f66857Sg);
        pAGLogoView.setId(520093739);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(10);
        layoutParams10.addRule(9);
        layoutParams10.setMargins(iM60090tN, iM60090tN, 0, 0);
        pAGLogoView.setLayoutParams(layoutParams10);
        relativeLayout.addView(pAGLogoView);
        return new C28311YFl(c6839lG, pAGLogoView, textView2, textView, yoT, rktVar, frameLayout);
    }

    /* JADX INFO: renamed from: Sg */
    private void m59725Sg() {
        C6764lG c6764lGYFl = YFl(this.pDU.getExpectExpressWidth(), this.pDU.getExpectExpressHeight());
        if (this.pDU.getExpectExpressWidth() <= 0 || this.pDU.getExpectExpressHeight() <= 0) {
            int iM60089tN = C6957GS.m60089tN(this.f66857Sg);
            this.DSW = iM60089tN;
            this.qsH = Float.valueOf(iM60089tN / c6764lGYFl.f66869Sg).intValue();
        } else {
            this.DSW = C6957GS.m60090tN(this.f66857Sg, this.pDU.getExpectExpressWidth());
            this.qsH = C6957GS.m60090tN(this.f66857Sg, this.pDU.getExpectExpressHeight());
        }
        int i3 = this.DSW;
        if (i3 > 0 && i3 > C6957GS.m60089tN(this.f66857Sg)) {
            float fM60089tN = C6957GS.m60089tN(this.f66857Sg) / this.DSW;
            this.DSW = C6957GS.m60089tN(this.f66857Sg);
            this.qsH = Float.valueOf(this.qsH * fM60089tN).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.DSW, this.qsH);
        }
        layoutParams.width = this.DSW;
        layoutParams.height = this.qsH;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        if (c6764lGYFl.YFl == 1) {
            m59728tN();
        } else {
            AlY();
        }
    }

    public static C6764lG YFl(int i3, int i4) {
        try {
            return ((double) i4) >= Math.floor((((double) i3) * 450.0d) / 600.0d) ? YFl[1] : YFl[0];
        } catch (Throwable unused) {
            return YFl[0];
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m59728tN() {
        float fM60090tN = (this.qsH * 1.0f) / C6957GS.m60090tN(this.f66857Sg, 50.0f);
        float f3 = this.qsH * 1.0f;
        int i3 = this.DSW;
        if (f3 / i3 > 0.21875f) {
            fM60090tN = (i3 * 1.0f) / C6957GS.m60090tN(this.f66857Sg, 320.0f);
        }
        C28311YFl c28311YFlM59732wN = m59732wN();
        this.f67048GA = c28311YFlM59732wN;
        ImageView imageView = c28311YFlM59732wN.f67050tN;
        TextView textView = c28311YFlM59732wN.f67049Sg;
        rkt rktVar = c28311YFlM59732wN.AlY;
        TextView textView2 = c28311YFlM59732wN.DSW;
        textView.setTextSize(2, C6957GS.m60078Sg(this.f66857Sg, textView.getTextSize()) * fM60090tN);
        textView2.setTextSize(2, C6957GS.m60078Sg(this.f66857Sg, textView2.getTextSize()) * fM60090tN);
        View view = this.f67048GA.f67051vc;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.tN.YFl.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TTWebsiteActivity.YFl(((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66857Sg, ((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66860tN, ((com.bytedance.sdk.openadsdk.core.qsH.YFl) YFl.this).f66861vc);
                }
            });
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) (C6957GS.m60090tN(this.f66857Sg, 38.0f) * fM60090tN);
            layoutParams.height = (int) (C6957GS.m60090tN(this.f66857Sg, 38.0f) * fM60090tN);
        }
        if (this.f66860tN.dGX() != null && !TextUtils.isEmpty(this.f66860tN.dGX().YFl())) {
            C6859tN.YFl().YFl(this.f66860tN.dGX().YFl(), this.f66860tN.dGX().m59200Sg(), this.f66860tN.dGX().m59203tN(), imageView, this.f66860tN);
        }
        textView.setText(this.f66860tN.Hjb());
        if (TextUtils.isEmpty(this.f66860tN.mo59325lL())) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(this.f66860tN.mo59325lL());
        }
        C6957GS.YFl((TextView) null, rktVar, this.f66860tN);
        YFl((View) imageView, true);
        imageView.setTag(520093762, Boolean.TRUE);
        YFl((View) this, true);
        YFl((View) textView2, true);
    }

    /* JADX INFO: renamed from: vc */
    private C28311YFl m59729vc() {
        int iM60090tN = C6957GS.m60090tN(this.f66857Sg, 8.0f);
        int iM60090tN2 = C6957GS.m60090tN(this.f66857Sg, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.f66857Sg);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(iM60090tN, iM60090tN, iM60090tN, iM60090tN2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.f66857Sg);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        C6839lG c6839lG = new C6839lG(this.f66857Sg);
        c6839lG.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(C6957GS.m60090tN(this.f66857Sg, 52.0f), C6957GS.m60090tN(this.f66857Sg, 52.0f));
        c6839lG.setScaleType(ImageView.ScaleType.FIT_XY);
        c6839lG.setLayoutParams(layoutParams3);
        linearLayout.addView(c6839lG);
        LinearLayout linearLayout2 = new LinearLayout(this.f66857Sg);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = iM60090tN;
        layoutParams4.rightMargin = iM60090tN;
        layoutParams4.setMarginStart(iM60090tN);
        layoutParams4.setMarginEnd(iM60090tN);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.f66857Sg);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        rkt rktVar = new rkt(this.f66857Sg);
        rktVar.setId(520093735);
        linearLayout2.addView(rktVar, new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = new TextView(this.f66857Sg);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(C6957GS.m60090tN(this.f66857Sg, 76.0f), C6957GS.m60090tN(this.f66857Sg, 36.0f));
        textView2.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(this.f66857Sg, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(C6133qO.YFl(this.f66857Sg, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams6);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.f66857Sg);
        frameLayout.setLayoutDirection(3);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams7.addRule(2, linearLayout.getId());
        layoutParams7.bottomMargin = iM60090tN2;
        frameLayout.setLayoutParams(layoutParams7);
        relativeLayout.addView(frameLayout);
        C6828GA c6828ga = new C6828GA(this.f66857Sg);
        c6828ga.setId(520093736);
        c6828ga.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams8.gravity = 17;
        frameLayout.addView(c6828ga, layoutParams8);
        View pAGLogoView = new PAGLogoView(this.f66857Sg);
        pAGLogoView.setId(520093739);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams9.addRule(10);
        layoutParams9.addRule(9);
        layoutParams9.setMargins(iM60090tN, iM60090tN, 0, 0);
        pAGLogoView.setLayoutParams(layoutParams9);
        relativeLayout.addView(pAGLogoView);
        return new C28311YFl(c6839lG, pAGLogoView, textView2, textView, c6828ga, rktVar, frameLayout);
    }

    /* JADX INFO: renamed from: wN */
    private C28311YFl m59732wN() {
        int iM60090tN = C6957GS.m60090tN(this.f66857Sg, 38.0f);
        int iM60090tN2 = (int) (((double) C6957GS.m60090tN(this.f66857Sg, 25.0f)) / 5.0d);
        int iM60090tN3 = C6957GS.m60090tN(this.f66857Sg, 10.0f);
        int iM60090tN4 = C6957GS.m60090tN(this.f66857Sg, 2.0f);
        int iM60090tN5 = C6957GS.m60090tN(this.f66857Sg, 6.0f);
        int iM60090tN6 = C6957GS.m60090tN(this.f66857Sg, 8.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.f66857Sg);
        addView(relativeLayout, -1, -1);
        C6839lG c6839lG = new C6839lG(this.f66857Sg);
        c6839lG.setId(520093738);
        TextView textView = new TextView(this.f66857Sg);
        textView.setId(520093730);
        rkt rktVar = new rkt(this.f66857Sg);
        rktVar.setId(520093735);
        View pAGLogoView = new PAGLogoView(this.f66857Sg);
        pAGLogoView.setId(520093739);
        TextView textView2 = new TextView(this.f66857Sg);
        textView2.setId(520093703);
        C28311YFl c28311YFl = new C28311YFl(c6839lG, textView, rktVar, pAGLogoView, textView2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM60090tN, iM60090tN);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        layoutParams.addRule(20);
        layoutParams.setMarginStart(iM60090tN5);
        layoutParams.setMargins(iM60090tN5, 0, 0, 0);
        c6839lG.setLayoutParams(layoutParams);
        c6839lG.setBackgroundColor(-1);
        c6839lG.setScaleType(ImageView.ScaleType.FIT_XY);
        relativeLayout.addView(c6839lG);
        LinearLayout linearLayout = new LinearLayout(this.f66857Sg);
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(16, textView2.getId());
        layoutParams2.addRule(17, c6839lG.getId());
        layoutParams2.setMarginStart(iM60090tN6);
        layoutParams2.setMarginEnd(iM60090tN6);
        layoutParams2.addRule(0, textView2.getId());
        layoutParams2.addRule(1, c6839lG.getId());
        layoutParams2.setMargins(iM60090tN6, 0, iM60090tN6, 0);
        relativeLayout.addView(linearLayout, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        textView.setTextDirection(5);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(80);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF333333"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams3);
        linearLayout.addView(textView);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = iM60090tN4;
        rktVar.setLayoutParams(layoutParams4);
        linearLayout.addView(rktVar);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(20);
        layoutParams5.addRule(9);
        layoutParams5.addRule(12);
        pAGLogoView.setLayoutParams(layoutParams5);
        relativeLayout.addView(pAGLogoView);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(11);
        layoutParams6.addRule(15);
        layoutParams6.setMarginEnd(iM60090tN5);
        layoutParams6.addRule(21);
        layoutParams6.rightMargin = iM60090tN5;
        textView2.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(this.f66857Sg, 12));
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setMaxLines(1);
        textView2.setPadding(iM60090tN3, iM60090tN2, iM60090tN3, iM60090tN2);
        textView2.setText(C6133qO.YFl(this.f66857Sg, "tt_video_download_apk"));
        textView2.setTextColor(Color.parseColor("#f0f0f0"));
        textView2.setTextSize(10.0f);
        textView2.setLayoutParams(layoutParams6);
        relativeLayout.addView(textView2);
        return c28311YFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.YFl
    public void YFl() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.f66862wN;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        C6947tN c6947tN = this.AlY;
        if (c6947tN != null) {
            c6947tN.YFl();
        } else {
            TTDelegateActivity.YFl(this.f66860tN, this.f67047EH);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.YFl
    protected void YFl(View view, int i3, pDU pdu) {
        C6766qO c6766qO = this.pDU;
        if (c6766qO != null) {
            c6766qO.YFl(view, i3, pdu);
        }
    }

    void YFl(Wwa wwa, C6766qO c6766qO, InterfaceC6291vc interfaceC6291vc) {
        setBackgroundColor(-1);
        this.f66860tN = wwa;
        this.pDU = c6766qO;
        this.f66861vc = "banner_ad";
        c6766qO.addView(this, new ViewGroup.LayoutParams(-2, -2));
        m59725Sg();
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.rkt = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.f67047EH = str;
    }
}
