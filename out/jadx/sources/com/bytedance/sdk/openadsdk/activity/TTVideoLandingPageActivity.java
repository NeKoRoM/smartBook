package com.bytedance.sdk.openadsdk.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bykv.p040vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p040vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.component.p138wN.rkt;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6124Ne;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6244eT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.AlY.InterfaceC6246nc;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.DSW.C6263Sg;
import com.bytedance.sdk.openadsdk.NjR.C6277Sg;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.common.C6449GA;
import com.bytedance.sdk.openadsdk.core.C6638Sg;
import com.bytedance.sdk.openadsdk.core.C6679bZ;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6846zB;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6610tN;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6833tN;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6834vc;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.C6984tN;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class TTVideoLandingPageActivity extends TTBaseActivity implements com.bytedance.sdk.openadsdk.p182nc.AlY {
    protected TextView AlY;
    protected InterfaceC6291vc Cfr;
    private int Cqy;

    /* JADX INFO: renamed from: EH */
    protected long f65467EH;

    /* JADX INFO: renamed from: Ga */
    protected C6449GA f65470Ga;

    /* JADX INFO: renamed from: Ne */
    protected RelativeLayout f65473Ne;
    protected String NjR;

    /* JADX INFO: renamed from: Sg */
    protected ImageView f65475Sg;

    /* JADX INFO: renamed from: UI */
    protected C6244eT f65476UI;
    protected TextView UZM;

    /* JADX INFO: renamed from: VB */
    private int f65477VB;
    protected TextView VOe;
    protected com.bytedance.sdk.component.NjR.AlY YFl;

    /* JADX INFO: renamed from: YI */
    protected TextView f65478YI;
    protected FrameLayout YoT;

    /* JADX INFO: renamed from: bZ */
    protected com.bytedance.sdk.openadsdk.core.widget.YFl f65480bZ;
    protected Button dXO;

    /* JADX INFO: renamed from: eT */
    protected int f65481eT;

    /* JADX INFO: renamed from: iY */
    private ILoader f65483iY;

    /* JADX INFO: renamed from: ko */
    protected C6834vc.YFl f65484ko;

    /* JADX INFO: renamed from: lu */
    protected int f65486lu;

    /* JADX INFO: renamed from: mB */
    protected com.bytedance.sdk.openadsdk.multipro.p179Sg.YFl f65487mB;

    /* JADX INFO: renamed from: nc */
    protected C6706hQ f65489nc;
    protected C6611vc pDU;

    /* JADX INFO: renamed from: pq */
    protected String f65490pq;
    protected String qsH;
    protected Wwa rkt;

    /* JADX INFO: renamed from: tN */
    protected ImageView f65492tN;

    /* JADX INFO: renamed from: vc */
    protected int f65493vc;

    /* JADX INFO: renamed from: wN */
    protected Context f65494wN;

    /* JADX INFO: renamed from: zG */
    protected String f65496zG;

    /* JADX INFO: renamed from: GA */
    protected int f65468GA = -1;

    /* JADX INFO: renamed from: lG */
    protected int f65485lG = 0;
    protected int Wwa = 0;

    /* JADX INFO: renamed from: qO */
    protected int f65491qO = 0;
    protected int aIu = 0;
    protected String wXo = "ダウンロード";

    /* JADX INFO: renamed from: hQ */
    protected boolean f65482hQ = false;

    /* JADX INFO: renamed from: mn */
    protected boolean f65488mn = false;

    /* JADX INFO: renamed from: zB */
    protected boolean f65495zB = true;
    protected boolean Sco = false;

    /* JADX INFO: renamed from: GS */
    protected String f65469GS = null;

    /* JADX INFO: renamed from: ZU */
    protected AtomicBoolean f65479ZU = new AtomicBoolean(true);
    protected JSONArray BPI = null;

    /* JADX INFO: renamed from: Bh */
    private final AtomicInteger f65466Bh = new AtomicInteger(0);
    private final AtomicInteger dGX = new AtomicInteger(0);

    /* JADX INFO: renamed from: Ld */
    private final AtomicInteger f65472Ld = new AtomicInteger(0);
    protected com.bytedance.sdk.openadsdk.core.p165Sg.YFl fIu = null;

    /* JADX INFO: renamed from: Jc */
    private final InterfaceC5494tN.Sg f65471Jc = new InterfaceC5494tN.Sg() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.11
        @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.Sg
        public void YFl(boolean z2) {
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity.f65482hQ = z2;
            if (tTVideoLandingPageActivity.isFinishing()) {
                return;
            }
            if (!z2) {
                C6957GS.YFl((View) TTVideoLandingPageActivity.this.YFl, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.YoT.getLayoutParams();
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                marginLayoutParams.width = tTVideoLandingPageActivity2.f65491qO;
                marginLayoutParams.height = tTVideoLandingPageActivity2.aIu;
                marginLayoutParams.leftMargin = tTVideoLandingPageActivity2.Wwa;
                marginLayoutParams.topMargin = tTVideoLandingPageActivity2.f65485lG;
                tTVideoLandingPageActivity2.YoT.setLayoutParams(marginLayoutParams);
                return;
            }
            C6957GS.YFl((View) TTVideoLandingPageActivity.this.YFl, 8);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.YoT.getLayoutParams();
            TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity3.Wwa = marginLayoutParams2.leftMargin;
            tTVideoLandingPageActivity3.f65485lG = marginLayoutParams2.topMargin;
            tTVideoLandingPageActivity3.f65491qO = marginLayoutParams2.width;
            tTVideoLandingPageActivity3.aIu = marginLayoutParams2.height;
            marginLayoutParams2.width = -1;
            marginLayoutParams2.height = -1;
            marginLayoutParams2.topMargin = 0;
            marginLayoutParams2.leftMargin = 0;
            tTVideoLandingPageActivity3.YoT.setLayoutParams(marginLayoutParams2);
        }
    };

    /* JADX INFO: renamed from: RX */
    private final C6124Ne.YFl f65474RX = new C6124Ne.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2
        /* JADX INFO: Access modifiers changed from: private */
        public void YFl(int i3) {
            com.bytedance.sdk.component.NjR.AlY alY;
            String str;
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            if (tTVideoLandingPageActivity.f65486lu == 0 && i3 != 0 && (alY = tTVideoLandingPageActivity.YFl) != null && (str = tTVideoLandingPageActivity.f65469GS) != null) {
                alY.m56772a_(str);
            }
            C6611vc c6611vc = TTVideoLandingPageActivity.this.pDU;
            if (c6611vc != null && c6611vc.getNativeVideoController() != null) {
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                if (!tTVideoLandingPageActivity2.f65488mn && tTVideoLandingPageActivity2.f65486lu != i3) {
                    ((C6610tN) tTVideoLandingPageActivity2.pDU.getNativeVideoController()).m58831tN(i3);
                }
            }
            TTVideoLandingPageActivity.this.f65486lu = i3;
        }

        @Override // com.bytedance.sdk.component.utils.C6124Ne.YFl
        public void YFl(Context context, Intent intent, boolean z2, final int i3) {
            C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2.1
                @Override // java.lang.Runnable
                public void run() {
                    YFl(i3);
                }
            });
        }
    };

    /* JADX INFO: loaded from: classes13.dex */
    @SuppressLint({"StaticFieldLeak"})
    private static class YFl extends AsyncTask<Void, Void, Drawable> {

        /* JADX INFO: renamed from: Sg */
        private final WeakReference<InterfaceC5493Sg> f65500Sg;
        private final Bitmap YFl;

        private YFl(Bitmap bitmap, InterfaceC5493Sg interfaceC5493Sg) {
            this.YFl = bitmap;
            this.f65500Sg = new WeakReference<>(interfaceC5493Sg);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public Drawable doInBackground(Void... voidArr) {
            try {
                Bitmap bitmapYFl = com.bytedance.sdk.component.adexpress.AlY.YFl.YFl(C6707lG.YFl(), this.YFl, 25);
                if (bitmapYFl == null) {
                    return null;
                }
                return new BitmapDrawable(C6707lG.YFl().getResources(), bitmapYFl);
            } catch (Throwable th) {
                YoT.YFl("TTVideoLandingPage", th.getMessage());
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Drawable drawable) {
            WeakReference<InterfaceC5493Sg> weakReference;
            if (drawable == null || (weakReference = this.f65500Sg) == null || weakReference.get() == null) {
                return;
            }
            this.f65500Sg.get().YFl(drawable);
        }
    }

    /* JADX INFO: renamed from: EH */
    private void m58166EH() {
        if (this.pDU == null || rkt()) {
            return;
        }
        this.pDU.m58848GA();
    }

    /* JADX INFO: renamed from: GA */
    private void m58167GA() {
        C6706hQ c6706hQ = new C6706hQ(this);
        this.f65489nc = c6706hQ;
        c6706hQ.m59171Sg(this.YFl).m59178tN(this.qsH).AlY(this.NjR).m59170Sg(this.f65481eT).YFl(this.rkt).YFl(this.rkt.mo59248GS()).YFl(this.YFl).m59172Sg("landingpage_split_screen").m59186wN(this.rkt.mo59299cC());
    }

    private void Wwa() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.f65489nc.YFl("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    private void YFl(final int i3) {
        if (this.f65492tN == null || !m58169lG()) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                C6957GS.YFl((View) TTVideoLandingPageActivity.this.f65492tN, i3);
            }
        });
    }

    private void YFl(InterfaceC5494tN interfaceC5494tN) {
        this.f65488mn = this.f65488mn || interfaceC5494tN.mo55659EH();
        Boolean bool = Boolean.TRUE;
        com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_video_is_update_flag", bool);
        com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(this.f65488mn));
        com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(interfaceC5494tN.mo55672wN()));
        com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(interfaceC5494tN.qsH() + interfaceC5494tN.mo55671vc()));
        com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_native_video_data", "key_video_duration", Long.valueOf(interfaceC5494tN.qsH()));
    }

    private void YFl(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.dXO) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.7
            @Override // java.lang.Runnable
            public void run() {
                TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                if (tTVideoLandingPageActivity.dXO == null || tTVideoLandingPageActivity.isFinishing()) {
                    return;
                }
                TTVideoLandingPageActivity.this.dXO.setText(str);
            }
        });
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void YoT() {
        Wwa wwa = this.rkt;
        if (wwa == null || wwa.mo59320ko() != 4) {
            return;
        }
        this.f65470Ga.setVisibility(0);
        Button button = (Button) findViewById(C6956GA.AfY);
        this.dXO = button;
        if (button != null) {
            YFl(m58173Sg());
            this.dXO.setOnClickListener(this.fIu);
            this.dXO.setOnTouchListener(this.fIu);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lG */
    public boolean m58169lG() {
        return !TextUtils.isEmpty(this.f65469GS) && this.f65469GS.contains("__luban_sdk");
    }

    private void pDU() {
        C6611vc c6611vc = this.pDU;
        if (c6611vc == null || c6611vc.getNativeVideoController() == null || rkt()) {
            return;
        }
        this.pDU.m58848GA();
    }

    private boolean rkt() {
        C6611vc c6611vc = this.pDU;
        if (c6611vc == null || c6611vc.getNativeVideoController() == null) {
            return true;
        }
        return this.pDU.getNativeVideoController().mo55659EH();
    }

    protected void AlY() {
        if (mo58178wN()) {
            try {
                C6611vc c6611vc = new C6611vc(this.f65494wN, this.rkt, true, null);
                this.pDU = c6611vc;
                if (c6611vc.getNativeVideoController() != null) {
                    this.pDU.getNativeVideoController().YFl(false);
                }
                if (this.f65488mn) {
                    this.YoT.setVisibility(0);
                    this.YoT.removeAllViews();
                    this.YoT.addView(this.pDU);
                    this.pDU.m58850Sg(true);
                } else {
                    if (!this.Sco) {
                        this.f65467EH = 0L;
                    }
                    if (this.f65487mB != null && this.pDU.getNativeVideoController() != null) {
                        this.pDU.getNativeVideoController().mo55662Sg(this.f65487mB.DSW);
                        this.pDU.getNativeVideoController().mo55669tN(this.f65487mB.f67179wN);
                        this.pDU.setIsQuiet(C6707lG.AlY().mo59678tN(String.valueOf(this.rkt.mo59319kU())));
                    }
                    if (this.pDU.YFl(this.f65467EH, this.f65495zB, this.f65488mn)) {
                        this.YoT.setVisibility(0);
                        this.YoT.removeAllViews();
                        this.YoT.addView(this.pDU);
                    }
                    if (this.pDU.getNativeVideoController() != null) {
                        this.pDU.getNativeVideoController().YFl(false);
                        this.pDU.getNativeVideoController().YFl(this.f65471Jc);
                    }
                }
                String strYFl = this.rkt.mo59284VB().get(0).YFl();
                com.bytedance.sdk.openadsdk.NjR.AlY.YFl().YFl(strYFl).YFl(this.rkt.mo59284VB().get(0).m59200Sg()).mo57736Sg(this.rkt.mo59284VB().get(0).m59203tN()).mo57739wN(C6957GS.AlY(C6707lG.YFl())).AlY(C6957GS.m60089tN(C6707lG.YFl())).mo57738tN(2).YFl(new C6277Sg(this.rkt, strYFl, new rkt<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.10
                    @Override // com.bytedance.sdk.component.p138wN.rkt
                    public void YFl(int i3, String str, @Nullable Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.p138wN.rkt
                    public void YFl(InterfaceC6197eT<Bitmap> interfaceC6197eT) {
                        try {
                            new YFl(interfaceC6197eT.mo57732Sg(), TTVideoLandingPageActivity.this.pDU.getNativeVideoController().mo55660GA()).execute(new Void[0]);
                        } catch (Exception unused) {
                        }
                    }
                }), 4);
                this.pDU.findViewById(520093726).setOnTouchListener(null);
                this.pDU.findViewById(520093726).setOnClickListener(null);
            } catch (Exception e3) {
                YoT.YFl("TTVideoLandingPage", e3.getMessage());
                if (this.pDU == null) {
                    ApmHelper.reportCustomError("mNativeVideoTsView is null", "FUNCTION EXCEPTION", e3);
                }
            }
            if (this.f65486lu == 0) {
                try {
                    Toast.makeText(this, C6133qO.YFl(this, "tt_no_network"), 0).show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    protected int DSW() {
        C6611vc c6611vc = this.pDU;
        if (c6611vc == null || c6611vc.getNativeVideoController() == null) {
            return 0;
        }
        return this.pDU.getNativeVideoController().mo55667nc();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void NjR() {
        Wwa wwa = this.rkt;
        if (wwa == null) {
            return;
        }
        this.Cfr = DSW.YFl(this, wwa, this.f65490pq);
        com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl = new com.bytedance.sdk.openadsdk.core.p165Sg.YFl(this, this.rkt, this.f65490pq, this.f65481eT);
        this.fIu = yFl;
        yFl.YFl(false);
        this.fIu.m58965tN(true);
        this.f65478YI.setOnClickListener(this.fIu);
        this.f65478YI.setOnTouchListener(this.fIu);
        this.fIu.YFl(this.Cfr);
    }

    /* JADX INFO: renamed from: Sg */
    protected String m58173Sg() {
        Wwa wwa = this.rkt;
        if (wwa != null && !TextUtils.isEmpty(wwa.mo59325lL())) {
            this.wXo = this.rkt.mo59325lL();
        }
        return this.wXo;
    }

    protected abstract View YFl();

    @Override // com.bytedance.sdk.openadsdk.p182nc.AlY
    public void YFl(boolean z2, JSONArray jSONArray) {
        if (!z2 || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.BPI = jSONArray;
    }

    /* JADX INFO: renamed from: eT */
    protected void m58174eT() {
        try {
            C6124Ne.YFl(this.f65474RX);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: nc */
    protected void m58175nc() {
        C6124Ne.YFl(this.f65474RX, this.f65494wN);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        C6611vc c6611vc;
        if (this.f65482hQ && (c6611vc = this.pDU) != null && c6611vc.getNativeVideoController() != null) {
            ((com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.YFl) this.pDU.getNativeVideoController()).mo55658wN(null, null);
            this.f65482hQ = false;
        } else if (!m58169lG() || this.f65479ZU.getAndSet(true)) {
            super.onBackPressed();
        } else {
            Wwa();
            YFl(0);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        YoT();
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!pDU.m59525wN()) {
            finish();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
        try {
            C6707lG.m59191Sg(this);
        } catch (Throwable unused2) {
        }
        this.f65486lu = C6122EH.m57470tN(getApplicationContext());
        try {
            setContentView(YFl());
            this.f65494wN = this;
            Intent intent = getIntent();
            this.f65493vc = intent.getIntExtra("sdk_version", 1);
            this.qsH = intent.getStringExtra("adid");
            this.NjR = intent.getStringExtra("log_extra");
            this.f65481eT = intent.getIntExtra("source", -1);
            this.f65469GS = intent.getStringExtra("url");
            String stringExtra = intent.getStringExtra("web_title");
            this.f65490pq = intent.getStringExtra("event_tag");
            this.f65496zG = intent.getStringExtra("gecko_id");
            this.Sco = intent.getBooleanExtra("video_is_auto_play", true);
            if (bundle != null && bundle.getLong("video_play_position") > 0) {
                this.f65467EH = bundle.getLong("video_play_position", 0L);
            }
            String stringExtra2 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_DATA);
            if (C6863Sg.m59812tN()) {
                String stringExtra3 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra3 != null) {
                    try {
                        this.rkt = C6638Sg.YFl(new JSONObject(stringExtra3));
                    } catch (Exception unused3) {
                    }
                }
                Wwa wwa = this.rkt;
                if (wwa != null) {
                    this.f65468GA = wwa.ZLB();
                }
            } else {
                Wwa wwaM59084Sg = C6679bZ.YFl().m59084Sg();
                this.rkt = wwaM59084Sg;
                if (wwaM59084Sg != null) {
                    this.f65468GA = wwaM59084Sg.ZLB();
                }
                C6679bZ.YFl().m59086vc();
            }
            if (this.rkt == null) {
                finish();
                return;
            }
            if (!TextUtils.isEmpty(this.f65496zG)) {
                this.f65483iY = C6263Sg.YFl().m57970Sg();
                int iYFl = C6263Sg.YFl().YFl(this.f65483iY, this.f65496zG);
                this.Cqy = iYFl;
                this.f65477VB = iYFl > 0 ? 2 : 0;
            }
            if (stringExtra2 != null) {
                try {
                    this.f65487mB = com.bytedance.sdk.openadsdk.multipro.p179Sg.YFl.YFl(new JSONObject(stringExtra2));
                } catch (Exception unused4) {
                }
                com.bytedance.sdk.openadsdk.multipro.p179Sg.YFl yFl = this.f65487mB;
                if (yFl != null) {
                    this.f65467EH = yFl.DSW;
                }
            }
            if (bundle != null) {
                String string = bundle.getString("material_meta");
                if (this.rkt == null) {
                    try {
                        this.rkt = C6638Sg.YFl(new JSONObject(string));
                    } catch (Throwable unused5) {
                    }
                }
                long j3 = bundle.getLong("video_play_position");
                if (j3 > 0) {
                    this.f65467EH = j3;
                }
            }
            mo58176tN();
            NjR();
            m58167GA();
            YFl(4);
            if (this.YFl != null) {
                C6833tN.YFl(this.f65494wN).YFl(true).m59761Sg(false).YFl(this.YFl.getWebView());
                C6244eT c6244eTYFl = new C6244eT(this.rkt, this.YFl.getWebView(), new InterfaceC6246nc() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.1
                    @Override // com.bytedance.sdk.openadsdk.AlY.InterfaceC6246nc
                    public void YFl(int i3) {
                        C6247tN.YFl.YFl(TTVideoLandingPageActivity.this.Cqy, TTVideoLandingPageActivity.this.f65472Ld.get(), TTVideoLandingPageActivity.this.dGX.get(), TTVideoLandingPageActivity.this.f65466Bh.get() - TTVideoLandingPageActivity.this.dGX.get(), TTVideoLandingPageActivity.this.rkt, "landingpage_split_screen", i3);
                    }
                }, this.f65477VB).YFl(true);
                this.f65476UI = c6244eTYFl;
                this.f65484ko = c6244eTYFl.YFl;
                c6244eTYFl.YFl("landingpage_split_screen");
            }
            com.bytedance.sdk.component.NjR.AlY alY = this.YFl;
            if (alY != null) {
                alY.setLandingPage(true);
                this.YFl.setTag("landingpage_split_screen");
                this.YFl.setMaterialMeta(this.rkt.mo59256JT());
                this.YFl.setWebViewClient(new C6835wN(this.f65494wN, this.f65489nc, this.qsH, this.f65476UI, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.4
                    @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                        try {
                            if (TextUtils.isEmpty(TTVideoLandingPageActivity.this.f65496zG)) {
                                return super.shouldInterceptRequest(webView, str);
                            }
                            TTVideoLandingPageActivity.this.f65466Bh.incrementAndGet();
                            WebResourceResponseModel webResourceResponseModelYFl = C6263Sg.YFl().YFl(TTVideoLandingPageActivity.this.f65483iY, TTVideoLandingPageActivity.this.f65496zG, str);
                            if (webResourceResponseModelYFl != null && webResourceResponseModelYFl.getWebResourceResponse() != null) {
                                TTVideoLandingPageActivity.this.dGX.incrementAndGet();
                                return webResourceResponseModelYFl.getWebResourceResponse();
                            }
                            if (webResourceResponseModelYFl != null && webResourceResponseModelYFl.getMsg() == 2) {
                                TTVideoLandingPageActivity.this.f65472Ld.incrementAndGet();
                            }
                            return super.shouldInterceptRequest(webView, str);
                        } catch (Throwable th) {
                            YoT.YFl("TTVideoLandingPage", "shouldInterceptRequest url error", th);
                            return super.shouldInterceptRequest(webView, str);
                        }
                    }
                });
                com.bytedance.sdk.component.NjR.AlY alY2 = this.YFl;
                alY2.setUserAgentString(com.bytedance.sdk.openadsdk.utils.rkt.YFl(alY2.getWebView(), this.f65493vc));
            }
            com.bytedance.sdk.component.NjR.AlY alY3 = this.YFl;
            if (alY3 != null) {
                alY3.setMixedContentMode(0);
            }
            C6247tN.YFl(this.rkt, "landingpage_split_screen", this.f65477VB);
            com.bytedance.sdk.openadsdk.utils.Wwa.YFl(this.YFl, this.f65469GS);
            this.YFl.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.YFl.AlY(this.f65489nc, this.f65476UI) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.AlY, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i3) {
                    super.onProgressChanged(webView, i3);
                }
            });
            this.YFl.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.6
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j4) {
                    InterfaceC6291vc interfaceC6291vc = TTVideoLandingPageActivity.this.Cfr;
                    if (interfaceC6291vc != null) {
                        interfaceC6291vc.AlY();
                    }
                }
            });
            TextView textView = this.AlY;
            if (textView != null) {
                if (TextUtils.isEmpty(stringExtra)) {
                    stringExtra = C6133qO.YFl(this, "tt_web_title_default");
                }
                textView.setText(stringExtra);
            }
            m58175nc();
            AlY();
            YoT();
            C6247tN.YFl.YFl(SystemClock.elapsedRealtime() - jElapsedRealtime, this.rkt, "landingpage_split_screen", this.f65483iY, this.f65496zG);
        } catch (Throwable unused6) {
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        m58174eT();
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
            this.rkt.mo59360vc(false);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.NjR.AlY alY = this.YFl;
        if (alY != null) {
            C6846zB.YFl(alY.getWebView());
        }
        this.YFl = null;
        C6706hQ c6706hQ = this.f65489nc;
        if (c6706hQ != null) {
            c6706hQ.m59176eT();
        }
        C6611vc c6611vc = this.pDU;
        if (c6611vc != null && c6611vc.getNativeVideoController() != null) {
            this.pDU.getNativeVideoController().AlY();
        }
        this.pDU = null;
        this.rkt = null;
        C6244eT c6244eT = this.f65476UI;
        if (c6244eT != null) {
            c6244eT.m57889tN(true);
        }
        if (!TextUtils.isEmpty(this.f65496zG)) {
            C6247tN.YFl.YFl(this.dGX.get(), this.f65466Bh.get(), this.rkt);
        }
        C6263Sg.YFl().YFl(this.f65483iY);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        m58166EH();
        C6611vc c6611vc = this.pDU;
        if (c6611vc == null || c6611vc.getNativeVideoController() == null) {
            return;
        }
        YFl(this.pDU.getNativeVideoController());
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!this.f65495zB) {
            pDU();
        }
        this.f65495zB = false;
        C6706hQ c6706hQ = this.f65489nc;
        if (c6706hQ != null) {
            c6706hQ.m59177nc();
        }
        C6244eT c6244eT = this.f65476UI;
        if (c6244eT != null) {
            c6244eT.DSW();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Wwa wwa = this.rkt;
        bundle.putString("material_meta", wwa != null ? wwa.mo59336ni().toString() : null);
        bundle.putLong("video_play_position", this.f65467EH);
        bundle.putBoolean("is_complete", this.f65488mn);
        long jMo55672wN = this.f65467EH;
        C6611vc c6611vc = this.pDU;
        if (c6611vc != null && c6611vc.getNativeVideoController() != null) {
            jMo55672wN = this.pDU.getNativeVideoController().mo55672wN();
        }
        bundle.putLong("video_play_position", jMo55672wN);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        C6984tN.YFl(this, this.rkt);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        C6244eT c6244eT = this.f65476UI;
        if (c6244eT != null) {
            c6244eT.qsH();
        }
    }

    protected void qsH() {
        String strMo59371zG;
        Wwa wwa = this.rkt;
        if (wwa == null || wwa.mo59320ko() != 4) {
            return;
        }
        C6957GS.YFl((View) this.f65473Ne, 0);
        if (!TextUtils.isEmpty(this.rkt.Hjb())) {
            strMo59371zG = this.rkt.Hjb();
        } else if (TextUtils.isEmpty(this.rkt.mo59302dd())) {
            strMo59371zG = !TextUtils.isEmpty(this.rkt.mo59371zG()) ? this.rkt.mo59371zG() : "";
        } else {
            strMo59371zG = this.rkt.mo59302dd();
        }
        if (this.rkt.dGX() != null && this.rkt.dGX().YFl() != null) {
            C6957GS.YFl((View) this.f65480bZ, 0);
            C6957GS.YFl((View) this.VOe, 4);
            C6859tN.YFl().YFl(this.rkt.dGX(), this.f65480bZ, this.rkt);
        } else if (!TextUtils.isEmpty(strMo59371zG)) {
            C6957GS.YFl((View) this.f65480bZ, 4);
            C6957GS.YFl((View) this.VOe, 0);
            this.VOe.setText(strMo59371zG.substring(0, 1));
        }
        if (!TextUtils.isEmpty(this.rkt.mo59325lL())) {
            this.f65478YI.setText(this.rkt.mo59325lL());
        }
        if (!TextUtils.isEmpty(strMo59371zG)) {
            this.UZM.setText(strMo59371zG);
        }
        C6957GS.YFl((View) this.UZM, 0);
        C6957GS.YFl((View) this.f65478YI, 0);
    }

    /* JADX INFO: renamed from: tN */
    protected void mo58176tN() {
        this.f65470Ga = (C6449GA) findViewById(C6956GA.f67457RX);
        this.YFl = (com.bytedance.sdk.component.NjR.AlY) findViewById(C6956GA.fIu);
        ImageView imageView = (ImageView) findViewById(520093720);
        this.f65475Sg = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JSONObject jSONObjectYFl;
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    if (tTVideoLandingPageActivity.YFl != null) {
                        C6834vc.YFl yFl = tTVideoLandingPageActivity.f65484ko;
                        if (yFl != null) {
                            yFl.YFl();
                        }
                        if (TTVideoLandingPageActivity.this.YFl.m56779wN()) {
                            TTVideoLandingPageActivity.this.YFl.m56778vc();
                            return;
                        }
                        if (TTVideoLandingPageActivity.this.m58169lG()) {
                            TTVideoLandingPageActivity.this.onBackPressed();
                            return;
                        }
                        C6611vc c6611vc = TTVideoLandingPageActivity.this.pDU;
                        if (c6611vc == null || c6611vc.getNativeVideoController() == null) {
                            jSONObjectYFl = null;
                        } else {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                            jSONObjectYFl = Sco.YFl(tTVideoLandingPageActivity2.rkt, tTVideoLandingPageActivity2.pDU.getNativeVideoController().mo55671vc(), TTVideoLandingPageActivity.this.pDU.getNativeVideoController().YoT());
                        }
                        JSONObject jSONObject = jSONObjectYFl;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
                        C6247tN.YFl(tTVideoLandingPageActivity3.rkt, "embeded_ad", "detail_back", tTVideoLandingPageActivity3.m58177vc(), TTVideoLandingPageActivity.this.DSW(), jSONObject, (com.bytedance.sdk.openadsdk.AlY.DSW) null);
                        TTVideoLandingPageActivity.this.finish();
                    }
                }
            });
        }
        C6611vc c6611vc = this.pDU;
        if (c6611vc != null) {
            c6611vc.setIsAutoPlay(this.Sco);
        }
        ImageView imageView2 = (ImageView) findViewById(C6956GA.f67493mB);
        this.f65492tN = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JSONObject jSONObjectYFl;
                    C6611vc c6611vc2 = TTVideoLandingPageActivity.this.pDU;
                    if (c6611vc2 != null) {
                        if (c6611vc2.getNativeVideoController() != null) {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                            jSONObjectYFl = Sco.YFl(tTVideoLandingPageActivity.rkt, tTVideoLandingPageActivity.pDU.getNativeVideoController().mo55671vc(), TTVideoLandingPageActivity.this.pDU.getNativeVideoController().YoT());
                        } else {
                            jSONObjectYFl = null;
                        }
                        JSONObject jSONObject = jSONObjectYFl;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                        C6247tN.YFl(tTVideoLandingPageActivity2.rkt, "embeded_ad", "detail_skip", tTVideoLandingPageActivity2.m58177vc(), TTVideoLandingPageActivity.this.DSW(), jSONObject, (com.bytedance.sdk.openadsdk.AlY.DSW) null);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.AlY = (TextView) findViewById(C6956GA.SVa);
        this.YoT = (FrameLayout) findViewById(C6956GA.f67492lu);
        this.f65473Ne = (RelativeLayout) findViewById(C6956GA.f67459UI);
        this.VOe = (TextView) findViewById(C6956GA.BPI);
        this.UZM = (TextView) findViewById(C6956GA.f67513zG);
        this.f65478YI = (TextView) findViewById(C6956GA.f67487ko);
        this.f65480bZ = (com.bytedance.sdk.openadsdk.core.widget.YFl) findViewById(C6956GA.f67466ZU);
        qsH();
    }

    /* JADX INFO: renamed from: vc */
    protected long m58177vc() {
        C6611vc c6611vc = this.pDU;
        if (c6611vc == null || c6611vc.getNativeVideoController() == null) {
            return 0L;
        }
        return this.pDU.getNativeVideoController().qsH();
    }

    /* JADX INFO: renamed from: wN */
    protected abstract boolean mo58178wN();
}
