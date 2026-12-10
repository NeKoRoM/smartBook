package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.AlY.C6244eT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.C6448EH;
import com.bytedance.sdk.openadsdk.common.C6449GA;
import com.bytedance.sdk.openadsdk.common.C6453eT;
import com.bytedance.sdk.openadsdk.common.C6461tN;
import com.bytedance.sdk.openadsdk.common.C6462vc;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.pDU;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6610tN;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.p176wN.DSW;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.core.widget.C6827EH;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public class TTVideoLandingPageLink2Activity extends TTVideoLandingPageActivity implements com.bytedance.sdk.openadsdk.p182nc.AlY {

    /* JADX INFO: renamed from: Bh */
    TTAdDislikeToast f65501Bh;

    /* JADX INFO: renamed from: Bn */
    private PAGLogoView f65502Bn;
    private C6453eT Cqy;
    private long Hjb;

    /* JADX INFO: renamed from: Jc */
    private View f65503Jc;

    /* JADX INFO: renamed from: RX */
    private boolean f65505RX;

    /* JADX INFO: renamed from: VB */
    private View f65506VB;
    private LinearLayout Vmj;

    /* JADX INFO: renamed from: iY */
    pDU f65508iY;

    /* JADX INFO: renamed from: ib */
    private TextView f65509ib;

    /* JADX INFO: renamed from: in */
    private C6461tN f65510in;

    /* JADX INFO: renamed from: lL */
    private boolean f65511lL;

    /* JADX INFO: renamed from: tQ */
    private TextView f65512tQ;
    private C6835wN uGS;

    /* JADX INFO: renamed from: zz */
    private C6448EH f65513zz;

    /* JADX INFO: renamed from: dd */
    private boolean f65507dd = false;
    final AtomicBoolean dGX = new AtomicBoolean(false);

    /* JADX INFO: renamed from: Ld */
    final AtomicBoolean f65504Ld = new AtomicBoolean(false);

    /* JADX INFO: renamed from: EH */
    private void m58179EH() {
        TTAdDislikeToast tTAdDislikeToast = this.f65501Bh;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: GA */
    public void m58181GA() {
        C6247tN.YFl(this.rkt, "landingpage_split_screen", "click_video", (JSONObject) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lG */
    public void m58186lG() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.f65501Bh) == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pDU() {
        C6453eT c6453eT = this.Cqy;
        if (c6453eT != null) {
            c6453eT.m58262Sg();
        }
    }

    private void rkt() {
        try {
            if (this.f65508iY == null) {
                pDU pdu = new pDU(this.f65494wN, this.rkt);
                this.f65508iY = pdu;
                pdu.setDislikeSource("landing_page");
                this.f65508iY.setCallback(new pDU.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.6
                    @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                    /* JADX INFO: renamed from: Sg */
                    public void mo58110Sg(View view) {
                        TTVideoLandingPageLink2Activity.this.dGX.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                    public void YFl(View view) {
                        TTVideoLandingPageLink2Activity.this.dGX.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                    public void YFl(FilterWord filterWord) {
                        if (TTVideoLandingPageLink2Activity.this.f65504Ld.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTVideoLandingPageLink2Activity.this.f65504Ld.set(true);
                        TTVideoLandingPageLink2Activity.this.m58186lG();
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.f65508iY);
            if (this.f65501Bh == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.f65494wN);
                this.f65501Bh = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "TTVideoLandingPageLink2Activity", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    protected void AlY() {
        if (!mo58178wN()) {
            try {
                ImageView imageView = new ImageView(this);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                C6859tN.YFl().YFl(this.rkt.mo59284VB().get(0), imageView, this.rkt);
                this.YoT.setVisibility(0);
                this.YoT.removeAllViews();
                this.YoT.addView(imageView);
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        C6247tN.m57905Sg(TTVideoLandingPageLink2Activity.this.rkt, "landingpage_split_screen");
                    }
                });
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.AlY();
        C6611vc c6611vc = this.pDU;
        if (c6611vc != null) {
            if (c6611vc.getNativeVideoController() != null) {
                this.pDU.getNativeVideoController().YFl(false);
                ((C6610tN) this.pDU.getNativeVideoController()).DSW(false);
                this.YoT.setClickable(true);
                this.YoT.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.3
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() != 0) {
                            return false;
                        }
                        TTVideoLandingPageLink2Activity.this.m58181GA();
                        return false;
                    }
                });
            }
            this.pDU.getNativeVideoController().YFl(new InterfaceC5494tN.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.4
                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
                /* JADX INFO: renamed from: Sg */
                public void mo55674Sg(long j3, int i3) {
                }

                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
                public void YFl() {
                }

                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
                public void YFl(long j3, int i3) {
                }

                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
                public void YFl(long j3, long j4) {
                    if (TTVideoLandingPageLink2Activity.this.f65512tQ != null) {
                        int iMax = (int) Math.max(0L, (j4 - j3) / 1000);
                        TTVideoLandingPageLink2Activity.this.f65512tQ.setText(String.valueOf(iMax));
                        if (iMax <= 0) {
                            TTVideoLandingPageLink2Activity.this.f65512tQ.setVisibility(8);
                        }
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void NjR() {
        super.NjR();
        Wwa wwa = this.rkt;
        if (wwa != null) {
            wwa.mo59360vc(true);
        }
        TextView textView = this.f65509ib;
        if (textView != null) {
            textView.setText(m58173Sg());
            this.f65509ib.setClickable(true);
            this.f65509ib.setOnClickListener(this.fIu);
            this.f65509ib.setOnTouchListener(this.fIu);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    protected View YFl() {
        C6826wN c6826wN = new C6826wN(this);
        c6826wN.setFitsSystemWindows(true);
        c6826wN.setOrientation(1);
        c6826wN.setBackgroundColor(-1);
        C6824tN c6824tN = new C6824tN(this);
        c6826wN.addView(c6824tN, new LinearLayout.LayoutParams(-1, C6957GS.m60090tN(this, 220.0f)));
        View c6824tN2 = new C6824tN(this);
        c6824tN2.setId(C6956GA.f67492lu);
        c6824tN.addView(c6824tN2, new FrameLayout.LayoutParams(-1, -1));
        C6826wN c6826wN2 = new C6826wN(this);
        c6826wN2.setOrientation(0);
        c6826wN2.setPadding(0, C6957GS.m60090tN(this, 20.0f), 0, 0);
        c6824tN.addView(c6826wN2, new FrameLayout.LayoutParams(-1, -2));
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        c6826wN2.addView(view, layoutParams);
        C6827EH c6827eh = new C6827EH(this);
        c6827eh.setId(520093713);
        c6827eh.setGravity(17);
        c6827eh.setText(C6133qO.YFl(this, "tt_reward_feedback"));
        c6827eh.setTextColor(-1);
        c6827eh.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, C6957GS.m60090tN(this, 28.0f));
        int iM60090tN = C6957GS.m60090tN(this, 16.0f);
        layoutParams2.rightMargin = iM60090tN;
        layoutParams2.leftMargin = iM60090tN;
        c6826wN2.addView(c6827eh, layoutParams2);
        com.bytedance.sdk.openadsdk.core.widget.pDU pdu = new com.bytedance.sdk.openadsdk.core.widget.pDU(this);
        pdu.setId(C6956GA.f67493mB);
        pdu.setPadding(C6957GS.m60090tN(this, 7.0f), C6957GS.m60090tN(this, 7.0f), C6957GS.m60090tN(this, 7.0f), C6957GS.m60090tN(this, 7.0f));
        pdu.setImageResource(C6133qO.AlY(this, "tt_video_close_drawable"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(C6957GS.m60090tN(this, 28.0f), C6957GS.m60090tN(this, 28.0f));
        layoutParams3.rightMargin = C6957GS.m60090tN(this, 12.0f);
        c6826wN2.addView(pdu, layoutParams3);
        DSW dsw = new DSW(this);
        dsw.setVisibility(8);
        dsw.setId(C6956GA.f67459UI);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = C6957GS.m60090tN(this, 10.0f);
        c6826wN.addView(dsw, layoutParams4);
        com.bytedance.sdk.openadsdk.core.widget.YFl yFl = new com.bytedance.sdk.openadsdk.core.widget.YFl(this);
        yFl.setId(C6956GA.f67466ZU);
        yFl.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        yFl.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(C6957GS.m60090tN(this, 44.0f), C6957GS.m60090tN(this, 44.0f));
        layoutParams5.addRule(9);
        layoutParams5.leftMargin = C6957GS.m60090tN(this, 5.0f);
        dsw.addView(yFl, layoutParams5);
        qsH qsh = new qsH(this);
        int i3 = C6956GA.BPI;
        qsh.setId(i3);
        qsh.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(this, "tt_circle_solid_mian"));
        qsh.setGravity(17);
        qsh.setTextColor(-1);
        qsh.setTextSize(2, 19.0f);
        qsh.setTypeface(Typeface.DEFAULT_BOLD);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(C6957GS.m60090tN(this, 44.0f), C6957GS.m60090tN(this, 44.0f));
        layoutParams6.addRule(9);
        layoutParams6.leftMargin = C6957GS.m60090tN(this, 5.0f);
        dsw.addView(qsh, layoutParams6);
        qsH qsh2 = new qsH(this);
        qsh2.setId(C6956GA.f67513zG);
        qsh2.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        qsh2.setEllipsize(truncateAt);
        qsh2.setTextColor(Color.parseColor("#e5000000"));
        qsh2.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(15);
        layoutParams7.leftMargin = C6957GS.m60090tN(this, 5.0f);
        layoutParams7.rightMargin = C6957GS.m60090tN(this, 80.0f);
        layoutParams7.addRule(1, i3);
        dsw.addView(qsh2, layoutParams7);
        qsH qsh3 = new qsH(this);
        qsh3.setId(C6956GA.f67487ko);
        qsh3.setClickable(true);
        qsh3.setMaxLines(1);
        qsh3.setEllipsize(truncateAt);
        qsh3.setFocusable(true);
        qsh3.setGravity(17);
        qsh3.setText(C6133qO.YFl(this, "tt_video_mobile_go_detail"));
        qsh3.setTextColor(-1);
        qsh3.setTextSize(2, 14.0f);
        qsh3.setPadding(C6957GS.m60090tN(this, 2.0f), C6957GS.m60090tN(this, 2.0f), C6957GS.m60090tN(this, 2.0f), C6957GS.m60090tN(this, 2.0f));
        qsh3.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(this, "tt_ad_cover_btn_begin_bg"));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(C6957GS.m60090tN(this, 90.0f), C6957GS.m60090tN(this, 36.0f));
        layoutParams8.addRule(11);
        layoutParams8.addRule(15);
        layoutParams8.rightMargin = C6957GS.m60090tN(this, 5.0f);
        dsw.addView(qsh3, layoutParams8);
        C6824tN c6824tN3 = new C6824tN(this);
        c6826wN.addView(c6824tN3, new LinearLayout.LayoutParams(-1, -1));
        View alY = new com.bytedance.sdk.component.NjR.AlY(this);
        alY.setId(C6956GA.fIu);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams9.topMargin = C6957GS.m60090tN(this, 2.0f);
        c6824tN3.addView(alY, layoutParams9);
        DSW dsw2 = new DSW(this);
        dsw2.setId(C6956GA.f67479iY);
        dsw2.setBackgroundColor(Color.parseColor("#F8F8F8"));
        c6824tN3.addView(dsw2, new FrameLayout.LayoutParams(-1, -1));
        View c6453eT = new C6453eT(this);
        c6453eT.setId(C6956GA.f67437Bh);
        dsw2.addView(c6453eT, new RelativeLayout.LayoutParams(-1, -1));
        C6826wN c6826wN3 = new C6826wN(this);
        c6826wN3.setId(C6956GA.f67443GS);
        c6826wN3.setOrientation(1);
        c6826wN3.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams10.addRule(13);
        dsw2.addView(c6826wN3, layoutParams10);
        C6839lG c6839lG = new C6839lG(this);
        c6839lG.setId(C6956GA.dGX);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(C6957GS.m60090tN(this, 80.0f), C6957GS.m60090tN(this, 80.0f));
        layoutParams11.gravity = 17;
        c6826wN3.addView(c6839lG, layoutParams11);
        qsH qsh4 = new qsH(this);
        qsh4.setId(C6956GA.f67450Ld);
        qsh4.setTextColor(Color.parseColor("#161823"));
        qsh4.setTextSize(0, C6957GS.m60090tN(this, 24.0f));
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams12.gravity = 17;
        layoutParams12.topMargin = C6957GS.m60090tN(this, 12.0f);
        c6826wN3.addView(qsh4, layoutParams12);
        qsH qsh5 = new qsH(this);
        qsh5.setId(C6956GA.Cqy);
        qsh5.setTextColor(Color.parseColor("#80161823"));
        qsh5.setTextSize(0, C6957GS.m60090tN(this, 16.0f));
        qsh5.setTextAlignment(4);
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams13.gravity = 17;
        int iM60090tN2 = C6957GS.m60090tN(this, 60.0f);
        layoutParams13.rightMargin = iM60090tN2;
        layoutParams13.leftMargin = iM60090tN2;
        layoutParams13.topMargin = C6957GS.m60090tN(this, 8.0f);
        c6826wN3.addView(qsh5, layoutParams13);
        qsH qsh6 = new qsH(this);
        qsh6.setId(C6956GA.f67462VB);
        qsh6.setGravity(17);
        qsh6.setTextColor(-1);
        qsh6.setText(C6133qO.YFl(this, "tt_video_mobile_go_detail"));
        qsh6.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(this, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(C6957GS.m60090tN(this, 255.0f), C6957GS.m60090tN(this, 44.0f));
        layoutParams14.gravity = 17;
        layoutParams14.topMargin = C6957GS.m60090tN(this, 32.0f);
        c6826wN3.addView(qsh6, layoutParams14);
        PAGLogoView pAGLogoView = new PAGLogoView(this);
        this.f65502Bn = pAGLogoView;
        pAGLogoView.setId(C6956GA.f67448Jc);
        this.f65502Bn.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, C6957GS.m60090tN(this, 14.0f));
        layoutParams15.addRule(12);
        layoutParams15.leftMargin = C6957GS.m60090tN(this, 18.0f);
        layoutParams15.bottomMargin = C6957GS.m60090tN(this, 61.0f);
        dsw2.addView(this.f65502Bn, layoutParams15);
        View c6449ga = new C6449GA(this, new C6449GA.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.10
            @Override // com.bytedance.sdk.openadsdk.common.C6449GA.YFl
            public View YFl(Context context) {
                return new C6462vc(context);
            }
        });
        c6449ga.setId(C6956GA.f67457RX);
        FrameLayout.LayoutParams layoutParams16 = new FrameLayout.LayoutParams(-1, C6957GS.m60090tN(this, 48.0f));
        layoutParams16.gravity = 81;
        c6824tN3.addView(c6449ga, layoutParams16);
        View c6449ga2 = new C6449GA(this, new C6449GA.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.11
            @Override // com.bytedance.sdk.openadsdk.common.C6449GA.YFl
            public View YFl(Context context) {
                return new com.bytedance.sdk.openadsdk.common.DSW(context);
            }
        });
        c6449ga2.setId(C6956GA.f67506tQ);
        FrameLayout.LayoutParams layoutParams17 = new FrameLayout.LayoutParams(-1, C6957GS.m60090tN(this, 44.0f));
        layoutParams17.gravity = 80;
        c6824tN3.addView(c6449ga2, layoutParams17);
        return c6826wN;
    }

    protected void YoT() {
        if (isFinishing()) {
            return;
        }
        if (this.f65504Ld.get()) {
            m58179EH();
            return;
        }
        if (this.f65508iY == null) {
            rkt();
        }
        pDU pdu = this.f65508iY;
        if (pdu != null) {
            pdu.YFl();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C6453eT c6453eT = this.Cqy;
        if (c6453eT != null) {
            c6453eT.YFl();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        Wwa wwa;
        com.bytedance.sdk.component.NjR.AlY alY;
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.pDU.m59525wN() || (wwa = this.rkt) == null || (alY = this.YFl) == null) {
            finish();
            return;
        }
        C6461tN c6461tNYFl = Sco.YFl(wwa, alY, this.f65494wN, this.f65490pq);
        this.f65510in = c6461tNYFl;
        if (c6461tNYFl != null) {
            c6461tNYFl.YFl("landingpage_split_screen");
        }
        this.f65511lL = C6707lG.AlY().mo59634Ne();
        if (this.YFl.getWebView() != null && Build.VERSION.SDK_INT >= 23) {
            this.YFl.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.1
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i3, int i4, int i5, int i6) {
                    C6244eT c6244eT = TTVideoLandingPageLink2Activity.this.f65476UI;
                    if (c6244eT != null) {
                        c6244eT.m57885Sg(i4);
                    }
                }
            });
        }
        C6835wN c6835wN = new C6835wN(this.f65494wN, this.f65489nc, this.qsH, this.f65510in, this.f65476UI, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.7
            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                try {
                    if (TTVideoLandingPageLink2Activity.this.f65506VB != null && !TTVideoLandingPageLink2Activity.this.f65505RX) {
                        TTVideoLandingPageLink2Activity.this.f65506VB.setVisibility(8);
                    }
                    if (TTVideoLandingPageLink2Activity.this.Vmj != null) {
                        TTVideoLandingPageLink2Activity.this.Vmj.setVisibility(0);
                    }
                    TTVideoLandingPageLink2Activity.this.f65507dd = true;
                    TTVideoLandingPageLink2Activity.this.pDU();
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    C6247tN.YFl(tTVideoLandingPageLink2Activity.rkt, tTVideoLandingPageLink2Activity.f65490pq, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.Hjb, true);
                } catch (Throwable unused) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                TTVideoLandingPageLink2Activity.this.Hjb = System.currentTimeMillis();
            }
        };
        this.uGS = c6835wN;
        c6835wN.YFl(this.rkt);
        this.YFl.setWebViewClient(this.uGS);
        this.YFl.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.YFl.AlY(this.f65489nc, this.f65476UI, this.f65510in) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.8
            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.AlY, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i3) {
                super.onProgressChanged(webView, i3);
                if (TTVideoLandingPageLink2Activity.this.f65511lL && TTVideoLandingPageLink2Activity.this.f65513zz != null && i3 == 100) {
                    TTVideoLandingPageLink2Activity.this.f65513zz.YFl(webView, TTVideoLandingPageLink2Activity.this.f65484ko);
                }
                if (TTVideoLandingPageLink2Activity.this.Cqy != null) {
                    TTVideoLandingPageLink2Activity.this.Cqy.YFl(i3);
                }
            }
        });
        TextView textView = (TextView) findViewById(C6956GA.f67453NZ);
        if (textView != null && this.rkt.NjR() != null) {
            textView.setText(this.rkt.NjR().m59427wN());
        }
        Wwa wwa2 = this.rkt;
        com.bytedance.sdk.openadsdk.core.pDU.m59523tN().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTVideoLandingPageLink2Activity.this.f65505RX = true;
                    if (TTVideoLandingPageLink2Activity.this.Cqy != null) {
                        TTVideoLandingPageLink2Activity.this.Cqy.m58262Sg();
                    }
                    TTVideoLandingPageLink2Activity.this.f65503Jc.setVisibility(0);
                    if (TTVideoLandingPageLink2Activity.this.f65502Bn != null) {
                        TTVideoLandingPageLink2Activity.this.f65502Bn.setVisibility(0);
                    }
                    if (TTVideoLandingPageLink2Activity.this.f65507dd) {
                        return;
                    }
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    C6247tN.YFl(tTVideoLandingPageLink2Activity.rkt, tTVideoLandingPageLink2Activity.f65490pq, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.Hjb, false);
                } catch (Exception unused) {
                }
            }
        }, (wwa2 == null || wwa2.NjR() == null) ? 10000L : this.rkt.NjR().YFl() * 1000);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, android.app.Activity
    protected void onDestroy() {
        pDU();
        if (!this.f65505RX && this.f65476UI != null && this.YFl != null && this.Cqy.getVisibility() == 8) {
            this.f65476UI.YFl(this.YFl);
        }
        super.onDestroy();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: tN */
    protected void mo58176tN() {
        super.mo58176tN();
        TextView textView = (TextView) findViewById(520093713);
        if (textView != null) {
            textView.setText(C6133qO.YFl(C6707lG.YFl(), "tt_reward_feedback"));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTVideoLandingPageLink2Activity.this.YoT();
                }
            });
        }
        this.f65512tQ = (TextView) findViewById(520093714);
        this.Cqy = (C6453eT) findViewById(C6956GA.f67437Bh);
        this.f65506VB = findViewById(C6956GA.f67479iY);
        this.f65503Jc = findViewById(C6956GA.f67443GS);
        TextView textView2 = (TextView) findViewById(C6956GA.f67450Ld);
        TextView textView3 = (TextView) findViewById(C6956GA.Cqy);
        C6839lG c6839lG = (C6839lG) findViewById(C6956GA.dGX);
        this.f65509ib = (TextView) findViewById(C6956GA.f67462VB);
        if (this.rkt.dGX() != null && !TextUtils.isEmpty(this.rkt.dGX().YFl())) {
            C6859tN.YFl().YFl(this.rkt.dGX(), c6839lG, this.rkt);
        }
        textView2.setText(this.rkt.mo59371zG());
        textView3.setText(this.rkt.mo59302dd());
        findViewById(C6956GA.f67448Jc).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                TTWebsiteActivity.YFl(tTVideoLandingPageLink2Activity.f65494wN, tTVideoLandingPageLink2Activity.rkt, tTVideoLandingPageLink2Activity.f65490pq);
            }
        });
        com.bytedance.sdk.component.NjR.AlY alY = this.YFl;
        if (alY != null && alY.getWebView() != null) {
            Sco.YFl(this.rkt, this.YFl);
        }
        boolean zMo59634Ne = C6707lG.AlY().mo59634Ne();
        this.f65511lL = zMo59634Ne;
        if (zMo59634Ne) {
            ((C6449GA) findViewById(C6956GA.f67506tQ)).setVisibility(0);
            LinearLayout linearLayout = (LinearLayout) findViewById(C6956GA.ZLB);
            this.Vmj = linearLayout;
            linearLayout.setVisibility(8);
            this.f65513zz = new C6448EH(this, this.Vmj, this.YFl, this.rkt, "landingpage_split_screen");
            if (this.YFl.getWebView() != null) {
                this.YFl.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.14
                    float YFl = 0.0f;

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() == 0) {
                            this.YFl = motionEvent.getY();
                        }
                        C6244eT c6244eT = TTVideoLandingPageLink2Activity.this.f65476UI;
                        if (c6244eT != null) {
                            c6244eT.YFl(motionEvent);
                        }
                        if (TTVideoLandingPageLink2Activity.this.f65510in != null) {
                            TTVideoLandingPageLink2Activity.this.f65510in.YFl(motionEvent);
                        }
                        if (motionEvent.getAction() == 2) {
                            float y2 = motionEvent.getY();
                            float f3 = this.YFl;
                            if (y2 - f3 > 8.0f) {
                                if (TTVideoLandingPageLink2Activity.this.f65513zz != null) {
                                    TTVideoLandingPageLink2Activity.this.f65513zz.YFl();
                                }
                                return false;
                            }
                            if (y2 - f3 < -8.0f && TTVideoLandingPageLink2Activity.this.f65513zz != null) {
                                TTVideoLandingPageLink2Activity.this.f65513zz.m58249Sg();
                            }
                        }
                        return false;
                    }
                });
            }
        } else if (this.YFl.getWebView() != null) {
            this.YFl.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.2
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    C6244eT c6244eT = TTVideoLandingPageLink2Activity.this.f65476UI;
                    if (c6244eT != null) {
                        c6244eT.YFl(motionEvent);
                    }
                    if (TTVideoLandingPageLink2Activity.this.f65510in == null) {
                        return false;
                    }
                    TTVideoLandingPageLink2Activity.this.f65510in.YFl(motionEvent);
                    return false;
                }
            });
        }
        C6453eT c6453eT = this.Cqy;
        if (c6453eT != null) {
            c6453eT.YFl(this.rkt);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    /* JADX INFO: renamed from: wN */
    protected boolean mo58178wN() {
        int i3 = this.f65468GA;
        return i3 == 5 || i3 == 15 || i3 == 50;
    }
}
