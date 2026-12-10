package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p040vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6244eT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.AlY.InterfaceC6246nc;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.DSW.C6263Sg;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.common.C6449GA;
import com.bytedance.sdk.openadsdk.common.C6453eT;
import com.bytedance.sdk.openadsdk.common.C6461tN;
import com.bytedance.sdk.openadsdk.common.C6462vc;
import com.bytedance.sdk.openadsdk.common.NjR;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.pDU;
import com.bytedance.sdk.openadsdk.core.C6638Sg;
import com.bytedance.sdk.openadsdk.core.C6679bZ;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6846zB;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6825vc;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6833tN;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6834vc;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.C6984tN;
import com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT;
import com.bytedance.sdk.openadsdk.utils.RunnableC6985vc;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.bytedance.sdk.openadsdk.utils.qsH;
import com.bytedance.sdk.openadsdk.utils.rkt;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TTLandingPageActivity extends TTBaseActivity {

    /* JADX INFO: renamed from: EH */
    private String f65392EH;

    /* JADX INFO: renamed from: GA */
    private C6825vc f65393GA;

    /* JADX INFO: renamed from: GS */
    private C6835wN f65394GS;

    /* JADX INFO: renamed from: Ga */
    private int f65395Ga;
    private TextView NjR;
    private C6461tN Sco;

    /* JADX INFO: renamed from: Sg */
    pDU f65397Sg;
    private String VOe;
    private String Wwa;
    C6244eT YFl;
    private Button YoT;
    private InterfaceC6291vc aIu;

    /* JADX INFO: renamed from: bZ */
    private ILoader f65399bZ;
    private int dXO;

    /* JADX INFO: renamed from: eT */
    private C6449GA f65400eT;

    /* JADX INFO: renamed from: hQ */
    private C6453eT f65401hQ;

    /* JADX INFO: renamed from: lG */
    private int f65402lG;

    /* JADX INFO: renamed from: mn */
    private InterfaceC6975eT f65404mn;

    /* JADX INFO: renamed from: nc */
    private Context f65405nc;
    private String pDU;

    /* JADX INFO: renamed from: pq */
    private boolean f65406pq;

    /* JADX INFO: renamed from: qO */
    private Wwa f65407qO;
    private ImageView qsH;
    private C6706hQ rkt;

    /* JADX INFO: renamed from: tN */
    TTAdDislikeToast f65408tN;

    /* JADX INFO: renamed from: vc */
    private com.bytedance.sdk.component.NjR.AlY f65409vc;
    private String wXo;

    /* JADX INFO: renamed from: zB */
    private C6834vc.YFl f65411zB;

    /* JADX INFO: renamed from: Ne */
    private final AtomicBoolean f65396Ne = new AtomicBoolean(true);
    private final AtomicInteger UZM = new AtomicInteger(0);

    /* JADX INFO: renamed from: YI */
    private final AtomicInteger f65398YI = new AtomicInteger(0);
    private final AtomicInteger Cfr = new AtomicInteger(0);
    final AtomicBoolean AlY = new AtomicBoolean(false);

    /* JADX INFO: renamed from: wN */
    final AtomicBoolean f65410wN = new AtomicBoolean(false);

    /* JADX INFO: renamed from: lu */
    private String f65403lu = "ダウンロード";

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity$Sg */
    /* JADX INFO: loaded from: classes6.dex */
    private static class ViewOnScrollChangeListenerC6358Sg implements View.OnScrollChangeListener {
        private final WeakReference<C6244eT> YFl;

        public ViewOnScrollChangeListenerC6358Sg(C6244eT c6244eT) {
            this.YFl = new WeakReference<>(c6244eT);
        }

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i3, int i4, int i5, int i6) {
            C6244eT c6244eT = this.YFl.get();
            if (c6244eT != null) {
                c6244eT.m57885Sg(i4);
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static class YFl implements InterfaceC6246nc {
        private final WeakReference<TTLandingPageActivity> AlY;

        /* JADX INFO: renamed from: Sg */
        private final Wwa f65414Sg;
        private final int YFl;

        /* JADX INFO: renamed from: tN */
        private final String f65415tN;

        public YFl(int i3, Wwa wwa, String str, TTLandingPageActivity tTLandingPageActivity) {
            this.YFl = i3;
            this.f65414Sg = wwa;
            this.f65415tN = str;
            this.AlY = new WeakReference<>(tTLandingPageActivity);
        }

        @Override // com.bytedance.sdk.openadsdk.AlY.InterfaceC6246nc
        public void YFl(int i3) {
            TTLandingPageActivity tTLandingPageActivity = this.AlY.get();
            if (tTLandingPageActivity != null) {
                C6247tN.YFl.YFl(this.YFl, tTLandingPageActivity.f65398YI.get(), tTLandingPageActivity.Cfr.get(), tTLandingPageActivity.UZM.get() - tTLandingPageActivity.Cfr.get(), this.f65414Sg, this.f65415tN, i3);
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity$tN */
    /* JADX INFO: loaded from: classes.dex */
    private static class ViewOnTouchListenerC6359tN implements View.OnTouchListener {

        /* JADX INFO: renamed from: Sg */
        private final WeakReference<C6461tN> f65416Sg;
        private final WeakReference<C6244eT> YFl;

        public ViewOnTouchListenerC6359tN(C6244eT c6244eT, C6461tN c6461tN) {
            this.YFl = new WeakReference<>(c6244eT);
            this.f65416Sg = new WeakReference<>(c6461tN);
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            C6244eT c6244eT = this.YFl.get();
            if (c6244eT != null) {
                c6244eT.YFl(motionEvent);
            }
            C6461tN c6461tN = this.f65416Sg.get();
            if (c6461tN == null) {
                return false;
            }
            c6461tN.YFl(motionEvent);
            return false;
        }
    }

    private String AlY() {
        Wwa wwa = this.f65407qO;
        if (wwa != null && !TextUtils.isEmpty(wwa.mo59325lL())) {
            this.f65403lu = this.f65407qO.mo59325lL();
        }
        return this.f65403lu;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean DSW() {
        return !TextUtils.isEmpty(this.wXo) && this.wXo.contains("__luban_sdk");
    }

    private void NjR() {
        try {
            if (this.f65397Sg == null) {
                pDU pdu = new pDU(this.f65405nc, this.f65407qO);
                this.f65397Sg = pdu;
                pdu.setDislikeSource("landing_page");
                this.f65397Sg.setCallback(new pDU.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.4
                    @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                    /* JADX INFO: renamed from: Sg */
                    public void mo58110Sg(View view) {
                        TTLandingPageActivity.this.AlY.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                    public void YFl(View view) {
                        TTLandingPageActivity.this.AlY.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                    public void YFl(FilterWord filterWord) {
                        if (TTLandingPageActivity.this.f65410wN.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTLandingPageActivity.this.f65410wN.set(true);
                        TTLandingPageActivity.this.m58132eT();
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.f65397Sg);
            if (this.f65408tN == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.f65405nc);
                this.f65408tN = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "LandingPageActivity", th);
        }
    }

    /* JADX INFO: renamed from: Sg */
    private View m58128Sg() {
        C6824tN c6824tN = new C6824tN(this);
        c6824tN.setFitsSystemWindows(true);
        C6826wN c6826wN = new C6826wN(this);
        c6826wN.setOrientation(1);
        c6824tN.addView(c6826wN, new FrameLayout.LayoutParams(-1, -1));
        View c6449ga = new C6449GA(this, new C6449GA.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.8
            @Override // com.bytedance.sdk.openadsdk.common.C6449GA.YFl
            public View YFl(Context context) {
                return new NjR(context);
            }
        });
        c6449ga.setId(C6956GA.f67480ib);
        c6826wN.addView(c6449ga, new LinearLayout.LayoutParams(-1, C6957GS.m60090tN(this, 44.0f)));
        C6824tN c6824tN2 = new C6824tN(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        c6826wN.addView(c6824tN2, layoutParams);
        com.bytedance.sdk.component.NjR.AlY alY = new com.bytedance.sdk.component.NjR.AlY(this);
        alY.setId(C6956GA.fIu);
        c6824tN2.addView(alY, new FrameLayout.LayoutParams(-1, -1));
        C6449GA c6449ga2 = new C6449GA(this, new C6449GA.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.9
            @Override // com.bytedance.sdk.openadsdk.common.C6449GA.YFl
            public View YFl(Context context) {
                return new C6462vc(context);
            }
        });
        c6449ga2.setId(C6956GA.f67457RX);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 81;
        c6824tN2.addView(c6449ga2, layoutParams2);
        C6825vc c6825vc = new C6825vc(this, null, R.style.Widget.ProgressBar.Horizontal);
        c6825vc.setId(C6956GA.f67490lL);
        c6825vc.setProgress(1);
        c6825vc.setVisibility(8);
        c6825vc.setProgressDrawable(qsH.YFl(this, "tt_browser_progress_style"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, C6957GS.m60090tN(this, 3.0f));
        layoutParams3.gravity = 49;
        c6824tN2.addView(c6825vc, layoutParams3);
        View c6453eT = new C6453eT(this);
        c6453eT.setId(520093721);
        c6824tN.addView(c6453eT, new FrameLayout.LayoutParams(-1, -1));
        return c6824tN;
    }

    /* JADX INFO: renamed from: Sg */
    private void m58130Sg(final int i3) {
        if (this.qsH == null || !DSW()) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                C6957GS.YFl((View) TTLandingPageActivity.this.qsH, i3);
            }
        });
    }

    private void YFl(int i3) {
        int i4;
        if (i3 == 1 || (i4 = Build.VERSION.SDK_INT) == 26) {
            return;
        }
        if (i4 != 27) {
            setRequestedOrientation(i3);
        } else {
            try {
                setRequestedOrientation(i3);
            } catch (Throwable unused) {
            }
        }
    }

    private void YFl(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.YoT) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.10
            @Override // java.lang.Runnable
            public void run() {
                if (TTLandingPageActivity.this.YoT == null || TTLandingPageActivity.this.isFinishing()) {
                    return;
                }
                TTLandingPageActivity.this.YoT.setText(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: eT */
    public void m58132eT() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.f65408tN) == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* JADX INFO: renamed from: nc */
    private void m58134nc() {
        TTAdDislikeToast tTAdDislikeToast = this.f65408tN;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    private void qsH() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.rkt.YFl("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: tN */
    private void m58136tN() {
        Wwa wwa = this.f65407qO;
        if (wwa == null || wwa.mo59320ko() != 4) {
            return;
        }
        C6449GA c6449ga = this.f65400eT;
        if (c6449ga != null) {
            c6449ga.setVisibility(0);
        }
        Button button = (Button) findViewById(C6956GA.AfY);
        this.YoT = button;
        if (button != null) {
            YFl(AlY());
            if (this.aIu == null) {
                this.aIu = DSW.YFl(this, this.f65407qO, TextUtils.isEmpty(this.Wwa) ? Sco.m60107Sg(this.f65402lG) : this.Wwa);
            }
            com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl = new com.bytedance.sdk.openadsdk.core.p165Sg.YFl(this, this.f65407qO, this.Wwa, this.f65402lG);
            yFl.YFl(false);
            this.YoT.setOnClickListener(yFl);
            this.YoT.setOnTouchListener(yFl);
            yFl.m58965tN(true);
            yFl.YFl(this.aIu);
        }
    }

    /* JADX INFO: renamed from: vc */
    private void m58138vc() {
        C6706hQ c6706hQ = new C6706hQ(this);
        this.rkt = c6706hQ;
        c6706hQ.m59171Sg(this.f65409vc).m59178tN(this.pDU).AlY(this.f65392EH).YFl(this.f65407qO).m59170Sg(this.f65402lG).YFl(this.f65407qO.mo59248GS()).m59186wN(this.f65407qO.mo59299cC()).YFl(this.f65409vc).m59172Sg("landingpage");
    }

    /* JADX INFO: renamed from: wN */
    private void m58140wN() {
        com.bytedance.sdk.component.NjR.AlY alY = (com.bytedance.sdk.component.NjR.AlY) findViewById(C6956GA.fIu);
        this.f65409vc = alY;
        Sco.YFl(this.f65407qO, alY);
        this.f65400eT = (C6449GA) findViewById(C6956GA.f67457RX);
        C6449GA c6449ga = (C6449GA) findViewById(C6956GA.f67480ib);
        C6453eT c6453eT = (C6453eT) findViewById(520093721);
        this.f65401hQ = c6453eT;
        if (c6453eT != null) {
            c6453eT.YFl(this.f65407qO);
            this.f65401hQ.YFl();
        }
        if (c6449ga != null) {
            c6449ga.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(520093720);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTLandingPageActivity.this.f65409vc != null) {
                        if (TTLandingPageActivity.this.f65411zB != null) {
                            TTLandingPageActivity.this.f65411zB.YFl();
                        }
                        if (TTLandingPageActivity.this.f65409vc.m56779wN()) {
                            TTLandingPageActivity.this.f65409vc.m56778vc();
                        } else if (TTLandingPageActivity.this.DSW()) {
                            TTLandingPageActivity.this.onBackPressed();
                        } else {
                            TTLandingPageActivity.this.finish();
                        }
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(520093716);
        this.qsH = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.finish();
                }
            });
        }
        this.NjR = (TextView) findViewById(C6956GA.SVa);
        C6825vc c6825vc = (C6825vc) findViewById(C6956GA.f67490lL);
        this.f65393GA = c6825vc;
        if (c6825vc != null) {
            c6825vc.setVisibility(0);
        }
        View viewFindViewById = findViewById(C6956GA.f67485kA);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.YFl();
                }
            });
        }
    }

    protected void YFl() {
        if (isFinishing()) {
            return;
        }
        if (this.f65410wN.get()) {
            m58134nc();
            return;
        }
        if (this.f65397Sg == null) {
            NjR();
        }
        pDU pdu = this.f65397Sg;
        if (pdu != null) {
            pdu.YFl();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (DSW() && !this.f65396Ne.getAndSet(true)) {
            qsH();
            m58130Sg(0);
        } else {
            try {
                super.onBackPressed();
            } catch (Throwable th) {
                YoT.YFl("TTAD.LandingPageAct", "onBackPressed: ", th.getMessage());
            }
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m58136tN();
    }

    @Override // android.app.Activity
    @SuppressLint({"ClickableViewAccessibility"})
    protected void onCreate(@Nullable Bundle bundle) {
        YFl(3);
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.pDU.m59525wN()) {
            finish();
            return;
        }
        try {
            C6707lG.m59191Sg(this);
        } catch (Throwable unused) {
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            setContentView(m58128Sg());
            Intent intent = getIntent();
            int intExtra = intent.getIntExtra("sdk_version", 1);
            this.pDU = intent.getStringExtra("adid");
            this.f65392EH = intent.getStringExtra("log_extra");
            this.f65402lG = intent.getIntExtra("source", -1);
            String stringExtra = intent.getStringExtra("url");
            this.wXo = stringExtra;
            m58130Sg(4);
            String stringExtra2 = intent.getStringExtra("web_title");
            this.Wwa = intent.getStringExtra("event_tag");
            this.VOe = intent.getStringExtra("gecko_id");
            if (C6863Sg.m59812tN()) {
                String stringExtra3 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra3 != null) {
                    try {
                        this.f65407qO = C6638Sg.YFl(new JSONObject(stringExtra3));
                    } catch (Exception e3) {
                        YoT.YFl("TTAD.LandingPageAct", "TTLandingPageActivity - onCreate MultiGlobalInfo : ", e3);
                    }
                }
            } else {
                this.f65407qO = C6679bZ.YFl().m59084Sg();
                C6679bZ.YFl().m59086vc();
            }
            if (this.f65407qO == null) {
                finish();
                return;
            }
            m58140wN();
            if (!TextUtils.isEmpty(this.VOe)) {
                this.f65399bZ = C6263Sg.YFl().m57970Sg();
                int iYFl = C6263Sg.YFl().YFl(this.f65399bZ, this.VOe);
                this.f65395Ga = iYFl;
                this.dXO = iYFl > 0 ? 2 : 0;
            }
            this.f65405nc = this;
            if (this.f65409vc != null) {
                C6833tN.YFl(this).YFl(false).m59761Sg(false).YFl(this.f65409vc.getWebView());
            }
            com.bytedance.sdk.component.NjR.AlY alY = this.f65409vc;
            if (alY != null && alY.getWebView() != null) {
                C6244eT c6244eTYFl = new C6244eT(this.f65407qO, this.f65409vc.getWebView(), new YFl(this.f65395Ga, this.f65407qO, "landingpage", this), this.dXO).YFl(true);
                this.YFl = c6244eTYFl;
                this.f65411zB = c6244eTYFl.YFl;
                this.Sco = Sco.YFl(this.f65407qO, this.f65409vc, this.f65405nc, this.Wwa);
            }
            m58138vc();
            this.f65409vc.setLandingPage(true);
            this.f65409vc.setTag("landingpage");
            this.f65409vc.setMaterialMeta(this.f65407qO.mo59256JT());
            C6835wN c6835wN = new C6835wN(this.f65405nc, this.rkt, this.pDU, this.Sco, this.YFl, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    try {
                        if (TTLandingPageActivity.this.f65393GA != null && !TTLandingPageActivity.this.isFinishing()) {
                            TTLandingPageActivity.this.f65393GA.setVisibility(8);
                        }
                    } catch (Throwable unused2) {
                    }
                    if (TTLandingPageActivity.this.f65401hQ != null) {
                        TTLandingPageActivity.this.f65401hQ.m58262Sg();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(TTLandingPageActivity.this.VOe)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        TTLandingPageActivity.this.UZM.incrementAndGet();
                        WebResourceResponseModel webResourceResponseModelYFl = C6263Sg.YFl().YFl(TTLandingPageActivity.this.f65399bZ, TTLandingPageActivity.this.VOe, str);
                        if (webResourceResponseModelYFl != null && webResourceResponseModelYFl.getWebResourceResponse() != null) {
                            TTLandingPageActivity.this.Cfr.incrementAndGet();
                            return webResourceResponseModelYFl.getWebResourceResponse();
                        }
                        if (webResourceResponseModelYFl != null && webResourceResponseModelYFl.getMsg() == 2) {
                            TTLandingPageActivity.this.f65398YI.incrementAndGet();
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        YoT.YFl("TTAD.LandingPageAct", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }
            };
            this.f65394GS = c6835wN;
            c6835wN.YFl(this.f65407qO);
            this.f65409vc.setWebViewClient(this.f65394GS);
            com.bytedance.sdk.component.NjR.AlY alY2 = this.f65409vc;
            if (alY2 != null) {
                alY2.setUserAgentString(rkt.YFl(alY2.getWebView(), intExtra));
            }
            int i3 = Build.VERSION.SDK_INT;
            com.bytedance.sdk.component.NjR.AlY alY3 = this.f65409vc;
            if (alY3 != null) {
                alY3.setMixedContentMode(0);
            }
            C6247tN.YFl(this.f65407qO, "landingpage", this.dXO);
            com.bytedance.sdk.openadsdk.utils.Wwa.YFl(this.f65409vc, stringExtra);
            this.f65409vc.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.YFl.AlY(this.rkt, this.YFl, this.Sco) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.AlY, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i4) {
                    super.onProgressChanged(webView, i4);
                    if (TTLandingPageActivity.this.f65401hQ != null) {
                        TTLandingPageActivity.this.f65401hQ.YFl(i4);
                    }
                    if (TTLandingPageActivity.this.f65393GA == null || TTLandingPageActivity.this.isFinishing()) {
                        return;
                    }
                    if (i4 == 100 && TTLandingPageActivity.this.f65393GA.isShown()) {
                        TTLandingPageActivity.this.f65393GA.setVisibility(8);
                    } else {
                        TTLandingPageActivity.this.f65393GA.setProgress(i4);
                    }
                }
            });
            if (this.f65409vc.getWebView() != null) {
                if (i3 >= 23) {
                    this.f65409vc.getWebView().setOnScrollChangeListener(new ViewOnScrollChangeListenerC6358Sg(this.YFl));
                }
                this.f65409vc.getWebView().setOnTouchListener(new ViewOnTouchListenerC6359tN(this.YFl, this.Sco));
            }
            this.f65409vc.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.6
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j3) {
                    if (TTLandingPageActivity.this.aIu != null) {
                        TTLandingPageActivity.this.aIu.AlY();
                    }
                }
            });
            TextView textView = this.NjR;
            if (textView != null) {
                if (TextUtils.isEmpty(stringExtra2)) {
                    stringExtra2 = C6133qO.YFl(this, "tt_web_title_default");
                }
                textView.setText(stringExtra2);
            }
            m58136tN();
            InterfaceC6975eT interfaceC6975eTYFl = RunnableC6985vc.YFl(this, new RunnableC6985vc.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.7
                @Override // com.bytedance.sdk.openadsdk.utils.RunnableC6985vc.YFl
                /* JADX INFO: renamed from: Sg */
                public void mo58077Sg() {
                }

                @Override // com.bytedance.sdk.openadsdk.utils.RunnableC6985vc.YFl
                public View YFl() {
                    return TTLandingPageActivity.this.qsH;
                }
            });
            this.f65404mn = interfaceC6975eTYFl;
            interfaceC6975eTYFl.YFl(0L);
            C6247tN.YFl.YFl(SystemClock.elapsedRealtime() - jElapsedRealtime, this.f65407qO, "landingpage", this.f65399bZ, this.VOe);
        } catch (Throwable unused2) {
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        com.bytedance.sdk.component.NjR.AlY alY;
        super.onDestroy();
        C6244eT c6244eT = this.YFl;
        if (c6244eT != null && (alY = this.f65409vc) != null) {
            c6244eT.YFl(alY);
        }
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.NjR.AlY alY2 = this.f65409vc;
        if (alY2 != null) {
            C6846zB.YFl(alY2.getWebView());
        }
        this.f65409vc = null;
        C6706hQ c6706hQ = this.rkt;
        if (c6706hQ != null) {
            c6706hQ.m59176eT();
        }
        C6244eT c6244eT2 = this.YFl;
        if (c6244eT2 != null) {
            c6244eT2.m57889tN(true);
        }
        if (!TextUtils.isEmpty(this.VOe)) {
            C6247tN.YFl.YFl(this.Cfr.get(), this.UZM.get(), this.f65407qO);
        }
        C6263Sg.YFl().YFl(this.f65399bZ);
        InterfaceC6975eT interfaceC6975eT = this.f65404mn;
        if (interfaceC6975eT != null) {
            interfaceC6975eT.mo60168tN();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        InterfaceC6975eT interfaceC6975eT = this.f65404mn;
        if (interfaceC6975eT != null) {
            interfaceC6975eT.mo60167Sg();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        C6706hQ c6706hQ = this.rkt;
        if (c6706hQ != null) {
            c6706hQ.m59177nc();
        }
        C6244eT c6244eT = this.YFl;
        if (c6244eT != null) {
            c6244eT.DSW();
        }
        if (!this.f65406pq) {
            this.f65406pq = true;
            YFl(4);
        }
        InterfaceC6975eT interfaceC6975eT = this.f65404mn;
        if (interfaceC6975eT != null) {
            interfaceC6975eT.YFl();
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        C6984tN.YFl(this, this.f65407qO);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        C6244eT c6244eT = this.YFl;
        if (c6244eT != null) {
            c6244eT.qsH();
        }
    }
}
