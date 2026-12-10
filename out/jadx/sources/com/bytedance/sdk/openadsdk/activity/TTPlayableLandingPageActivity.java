package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bykv.p040vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p040vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.YFl.AbstractC5974wN;
import com.bytedance.sdk.component.YFl.C5973vc;
import com.bytedance.sdk.component.adexpress.AlY.C5976nc;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6225wN;
import com.bytedance.sdk.openadsdk.AlY.C6244eT;
import com.bytedance.sdk.openadsdk.AlY.C6245lG;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.AlY.InterfaceC6246nc;
import com.bytedance.sdk.openadsdk.DSW.C6263Sg;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.YoT.DSW;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.C6638Sg;
import com.bytedance.sdk.openadsdk.core.C6679bZ;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6846zB;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.UZM;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6825vc;
import com.bytedance.sdk.openadsdk.core.widget.C6827EH;
import com.bytedance.sdk.openadsdk.core.widget.C6838eT;
import com.bytedance.sdk.openadsdk.core.widget.C6840nc;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6833tN;
import com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN;
import com.bytedance.sdk.openadsdk.core.widget.pDU;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.p185qO.InterfaceC6920tN;
import com.bytedance.sdk.openadsdk.p185qO.qsH;
import com.bytedance.sdk.openadsdk.p188tN.C6947tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.rkt;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class TTPlayableLandingPageActivity extends TTBaseActivity implements HandlerC6128bZ.YFl, DSW, com.bytedance.sdk.openadsdk.core.p165Sg.AlY {
    private static final com.bytedance.sdk.openadsdk.qO.DSW.YFl fIu = new com.bytedance.sdk.openadsdk.qO.DSW.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.1
        @Override // com.bytedance.sdk.openadsdk.qO.DSW.YFl
        public void YFl(String str, String str2, Throwable th) {
            YoT.YFl(str, str2, th);
        }
    };

    /* JADX INFO: renamed from: Bh */
    private boolean f65417Bh;
    private boolean Cfr;

    /* JADX INFO: renamed from: EH */
    private C6825vc f65418EH;

    /* JADX INFO: renamed from: GA */
    private Context f65419GA;

    /* JADX INFO: renamed from: Ne */
    private int f65422Ne;

    /* JADX INFO: renamed from: Sg */
    TTAdDislikeToast f65423Sg;

    /* JADX INFO: renamed from: UI */
    private qsH f65424UI;
    private String VOe;
    private String Wwa;
    UZM YFl;

    /* JADX INFO: renamed from: YI */
    private Wwa f65425YI;
    private pDU YoT;

    /* JADX INFO: renamed from: ZU */
    private ILoader f65426ZU;
    private C6706hQ aIu;

    /* JADX INFO: renamed from: bZ */
    private String f65427bZ;
    private com.bytedance.sdk.openadsdk.p185qO.YFl.YFl dGX;
    private boolean dXO;

    /* JADX INFO: renamed from: eT */
    private C6827EH f65428eT;

    /* JADX INFO: renamed from: hQ */
    private InterfaceC6291vc f65429hQ;

    /* JADX INFO: renamed from: ko */
    private C6244eT f65431ko;

    /* JADX INFO: renamed from: lG */
    private C6840nc f65432lG;

    /* JADX INFO: renamed from: lu */
    private int f65433lu;

    /* JADX INFO: renamed from: mB */
    private int f65434mB;

    /* JADX INFO: renamed from: mn */
    private String f65435mn;

    /* JADX INFO: renamed from: nc */
    private RelativeLayout f65436nc;
    private int pDU;

    /* JADX INFO: renamed from: qO */
    private String f65438qO;
    private C6838eT rkt;

    /* JADX INFO: renamed from: wN */
    private com.bytedance.sdk.component.NjR.AlY f65441wN;
    private C6706hQ wXo;

    /* JADX INFO: renamed from: zG */
    private InterfaceC6225wN f65443zG;

    /* JADX INFO: renamed from: vc */
    private boolean f65440vc = true;
    private boolean qsH = false;
    private boolean NjR = true;

    /* JADX INFO: renamed from: tN */
    final AtomicBoolean f65439tN = new AtomicBoolean(false);
    private final String UZM = "embeded_ad";

    /* JADX INFO: renamed from: Ga */
    private final HandlerC6128bZ f65421Ga = new HandlerC6128bZ(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: pq */
    private final AtomicBoolean f65437pq = new AtomicBoolean(false);

    /* JADX INFO: renamed from: zB */
    private final AtomicInteger f65442zB = new AtomicInteger(0);
    private final AtomicInteger Sco = new AtomicInteger(0);

    /* JADX INFO: renamed from: GS */
    private final AtomicInteger f65420GS = new AtomicInteger(0);
    private boolean BPI = false;
    protected com.bytedance.sdk.openadsdk.YoT.AlY AlY = new com.bytedance.sdk.openadsdk.YoT.AlY() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.8
        @Override // com.bytedance.sdk.openadsdk.YoT.AlY
        /* JADX INFO: renamed from: Sg */
        public void mo58041Sg() {
            if (C6711Ne.pDU(TTPlayableLandingPageActivity.this.f65425YI) && C6711Ne.m59209EH(TTPlayableLandingPageActivity.this.f65425YI)) {
                TTPlayableLandingPageActivity.this.f65421Ga.sendMessageDelayed(TTPlayableLandingPageActivity.this.YFl(0, 0), 1000L);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.YoT.AlY
        public void YFl() {
            if (!TTPlayableLandingPageActivity.this.isFinishing() && C6711Ne.pDU(TTPlayableLandingPageActivity.this.f65425YI) && C6711Ne.rkt(TTPlayableLandingPageActivity.this.f65425YI)) {
                TTPlayableLandingPageActivity.this.f65421Ga.removeMessages(2);
                TTPlayableLandingPageActivity.this.f65421Ga.sendMessage(TTPlayableLandingPageActivity.this.YFl(1, 0));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.YoT.AlY
        public void YFl(int i3) {
            if (!C6711Ne.pDU(TTPlayableLandingPageActivity.this.f65425YI) || TTPlayableLandingPageActivity.this.rkt == null) {
                return;
            }
            TTPlayableLandingPageActivity.this.rkt.setProgress(i3);
        }
    };

    /* JADX INFO: renamed from: iY */
    private int f65430iY = 1;

    private View AlY() {
        C6824tN c6824tN = new C6824tN(this);
        c6824tN.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (this.f65417Bh) {
            this.dGX = new com.bytedance.sdk.openadsdk.p185qO.YFl.YFl(this.f65419GA, this.f65425YI, this.f65430iY, this.BPI, c6824tN);
        } else {
            this.f65441wN = new com.bytedance.sdk.component.NjR.AlY(this);
            this.f65441wN.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.f65441wN.setVisibility(4);
            this.f65418EH = new C6825vc(this, null, R.style.Widget.ProgressBar.Horizontal);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C6957GS.m60090tN(this, 3.0f));
            layoutParams.gravity = 49;
            this.f65418EH.setLayoutParams(layoutParams);
            this.f65418EH.setProgress(1);
            this.f65418EH.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.qsH.YFl(this, "tt_browser_progress_style"));
            this.rkt = new C6838eT(this);
            this.rkt.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.rkt.setClickable(true);
            this.rkt.setFocusable(true);
            this.f65432lG = new C6840nc(this);
            this.f65432lG.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        this.YoT = new pDU(this);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C6957GS.m60090tN(this, 28.0f), C6957GS.m60090tN(this, 28.0f));
        layoutParams2.leftMargin = C6957GS.m60090tN(this, 12.0f);
        layoutParams2.topMargin = C6957GS.m60090tN(this, 20.0f);
        this.YoT.setLayoutParams(layoutParams2);
        this.YoT.setScaleType(ImageView.ScaleType.CENTER);
        this.YoT.setImageDrawable(com.bytedance.sdk.openadsdk.utils.qsH.YFl(this, "tt_unmute_wrapper"));
        this.f65428eT = new C6827EH(this);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, C6957GS.m60090tN(this, 28.0f));
        layoutParams3.gravity = 8388661;
        layoutParams3.leftMargin = C6957GS.m60090tN(this, 16.0f);
        layoutParams3.rightMargin = C6957GS.m60090tN(this, 80.0f);
        layoutParams3.topMargin = C6957GS.m60090tN(this, 20.0f);
        this.f65428eT.setLayoutParams(layoutParams3);
        this.f65428eT.setGravity(17);
        this.f65428eT.setText(C6133qO.YFl(this, "tt_reward_feedback"));
        this.f65428eT.setTextColor(-1);
        this.f65428eT.setTextSize(14.0f);
        this.f65436nc = new com.bytedance.sdk.openadsdk.core.p176wN.DSW(this);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(C6957GS.m60090tN(this, 28.0f), C6957GS.m60090tN(this, 28.0f));
        layoutParams4.gravity = 8388661;
        layoutParams4.topMargin = C6957GS.m60090tN(this, 20.0f);
        layoutParams4.rightMargin = C6957GS.m60090tN(this, 24.0f);
        this.f65436nc.setLayoutParams(layoutParams4);
        this.f65436nc.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(this, "tt_mute_btn_bg"));
        this.f65436nc.setGravity(17);
        this.f65436nc.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(this);
        alY.setLayoutParams(new RelativeLayout.LayoutParams(C6957GS.m60090tN(this, 12.0f), C6957GS.m60090tN(this, 12.0f)));
        alY.setImageDrawable(C6133qO.m57505tN(this, "tt_video_close_drawable"));
        alY.setVisibility(0);
        this.f65436nc.addView(alY);
        if (!this.f65417Bh) {
            c6824tN.addView(this.f65441wN);
            c6824tN.addView(this.f65418EH);
            c6824tN.addView(this.f65432lG);
            c6824tN.addView(this.rkt);
        }
        c6824tN.addView(this.YoT);
        c6824tN.addView(this.f65428eT);
        c6824tN.addView(this.f65436nc);
        return c6824tN;
    }

    private void DSW() {
        int i3 = C6707lG.AlY().mo59630Ga(String.valueOf(this.f65425YI.mo59319kU())).f66982lG;
        if (i3 >= 0) {
            this.f65421Ga.sendEmptyMessageDelayed(1, ((long) i3) * 1000);
        } else {
            C6957GS.YFl((View) this.f65436nc, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: GA */
    public void m58143GA() {
        TTAdDislikeToast tTAdDislikeToast = this.f65423Sg;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    private void NjR() {
        RelativeLayout relativeLayout = this.f65436nc;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTPlayableLandingPageActivity.this.f65443zG != null) {
                        TTPlayableLandingPageActivity.this.f65443zG.qsH();
                    }
                    TTPlayableLandingPageActivity.this.f65421Ga.sendMessage(TTPlayableLandingPageActivity.this.YFl(4, 0));
                    TTPlayableLandingPageActivity.this.YFl("playable_close");
                    TTPlayableLandingPageActivity.this.finish();
                }
            });
        }
        C6827EH c6827eh = this.f65428eT;
        if (c6827eh != null) {
            c6827eh.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity.this.m58159Sg();
                }
            });
        }
        pDU pdu = this.YoT;
        if (pdu != null) {
            pdu.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity.BPI = !tTPlayableLandingPageActivity.BPI;
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity2 = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity2.m58161tN(tTPlayableLandingPageActivity2.BPI);
                    if (TTPlayableLandingPageActivity.this.f65424UI != null) {
                        TTPlayableLandingPageActivity.this.f65424UI.YFl(TTPlayableLandingPageActivity.this.BPI);
                    }
                }
            });
        }
        if (this.f65417Bh) {
            return;
        }
        this.f65441wN.setBackgroundColor(-16777216);
        C6957GS.YFl((View) this.f65441wN, 4);
        this.rkt.m59779Sg(this.f65425YI, this.f65430iY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message YFl(int i3, int i4) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.arg1 = i3;
        if (i3 == 3) {
            messageObtain.arg2 = i4;
        }
        return messageObtain;
    }

    private void YFl(Bundle bundle) {
        Intent intent = getIntent();
        if (intent != null) {
            this.pDU = intent.getIntExtra("sdk_version", 1);
            this.Wwa = intent.getStringExtra("adid");
            this.f65438qO = intent.getStringExtra("log_extra");
            this.f65422Ne = intent.getIntExtra("source", -1);
            this.dXO = intent.getBooleanExtra("ad_pending_download", false);
            this.VOe = intent.getStringExtra("url");
            this.f65435mn = intent.getStringExtra("gecko_id");
            this.f65427bZ = intent.getStringExtra("web_title");
            if (C6863Sg.m59812tN()) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.f65425YI = C6638Sg.YFl(new JSONObject(stringExtra));
                    } catch (Exception e3) {
                        YoT.YFl("TTPWPActivity", "TTPlayableLandingPageActivity - onCreate MultiGlobalInfo : ", e3);
                    }
                }
            } else {
                this.f65425YI = C6679bZ.YFl().m59084Sg();
                C6679bZ.YFl().m59086vc();
            }
        }
        if (bundle != null) {
            try {
                this.pDU = bundle.getInt("sdk_version", 1);
                this.Wwa = bundle.getString("adid");
                this.f65438qO = bundle.getString("log_extra");
                this.f65422Ne = bundle.getInt("source", -1);
                this.dXO = bundle.getBoolean("ad_pending_download", false);
                this.VOe = bundle.getString("url");
                this.f65427bZ = bundle.getString("web_title");
                String string = bundle.getString("material_meta", null);
                if (!TextUtils.isEmpty(string)) {
                    this.f65425YI = C6638Sg.YFl(new JSONObject(string));
                }
            } catch (Throwable unused) {
            }
        }
        if (this.f65425YI == null) {
            YoT.YFl("TTPWPActivity", "material is null, no data to display");
            finish();
        } else {
            try {
                this.BPI = C6707lG.AlY().mo59663lG(this.f65425YI.mo59342pq().getCodeId());
            } catch (Throwable th) {
                YoT.YFl("TTPWPActivity", th.getMessage());
            }
        }
    }

    private void YFl(com.bytedance.sdk.component.NjR.AlY alY) {
        if (alY == null) {
            return;
        }
        C6833tN.YFl(this.f65419GA).YFl(false).m59761Sg(false).YFl(alY.getWebView());
        alY.setUserAgentString(rkt.YFl(alY.getWebView(), this.pDU));
        alY.setMixedContentMode(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(String str) {
        C6247tN.YFl(System.currentTimeMillis(), this.f65425YI, "embeded_ad", str);
    }

    private void YoT() {
        TTAdDislikeToast tTAdDislikeToast = this.f65423Sg;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
        }
    }

    /* JADX INFO: renamed from: eT */
    private void m58147eT() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f65425YI);
        this.f65443zG = new C6245lG(3, "embeded_ad", this.f65425YI);
        this.aIu = new C6706hQ(this);
        this.aIu.m59171Sg(this.f65441wN).YFl(this.f65425YI).YFl(arrayList).m59178tN(this.Wwa).AlY(this.f65438qO).m59172Sg("embeded_ad").m59170Sg(this.f65422Ne).YFl(this).YFl(this.f65443zG).YFl(this.AlY).YFl(this.f65441wN).m59186wN(this.f65425YI.mo59299cC());
        m58157wN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: nc */
    public void m58150nc() {
        if (this.f65437pq.getAndSet(true)) {
            return;
        }
        if (!C6711Ne.VOe(this.f65425YI) || (this.qsH && this.f65440vc)) {
            com.bytedance.sdk.component.NjR.AlY alY = this.f65441wN;
            if (alY == null || this.rkt == null) {
                return;
            }
            C6957GS.YFl((View) alY, 0);
            C6957GS.YFl((View) this.rkt, 8);
            return;
        }
        if (this.f65432lG == null || this.rkt == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl = new com.bytedance.sdk.openadsdk.core.p165Sg.YFl(this, this.f65425YI, "embeded_ad", this.f65422Ne);
        yFl.YFl(this.f65429hQ);
        this.f65432lG.YFl(this.f65425YI, "embeded_ad", yFl);
        C6957GS.YFl((View) this.f65432lG, 0);
        C6957GS.YFl((View) this.rkt, 8);
        C6957GS.YFl((View) this.YoT, 8);
    }

    private void pDU() {
        com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl = new com.bytedance.sdk.openadsdk.core.p165Sg.YFl(this, this.f65425YI, "embeded_ad", this.f65422Ne) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.7
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.YFl, com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg, com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
            public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
                Wwa wwa = ((C6639Sg) this).f66292vc;
                if (wwa == null || wwa.mo59344qO() != 1 || z2) {
                    super.YFl(view, f3, f4, f5, f6, sparseArray, z2);
                    TTPlayableLandingPageActivity.this.dXO = true;
                    TTPlayableLandingPageActivity.this.Cfr = true;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("playable_url", TTPlayableLandingPageActivity.this.VOe);
                    } catch (JSONException e3) {
                        YoT.YFl("TTPWPActivity", "onClick JSON ERROR", e3);
                    }
                    C6247tN.m57909Sg(TTPlayableLandingPageActivity.this.f65425YI, ((C6639Sg) this).DSW, "click_playable_download_button_loading", jSONObject);
                }
            }
        };
        yFl.YFl(this.f65429hQ);
        com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl2 = this.dGX;
        if (yFl2 != null) {
            yFl2.YFl(yFl);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void qsH() {
        com.bytedance.sdk.component.NjR.AlY alY = this.f65441wN;
        if (alY == null) {
            return;
        }
        alY.setLandingPage(true);
        this.f65441wN.setTag("landingpage");
        this.f65441wN.setMaterialMeta(this.f65425YI.mo59256JT());
        C6244eT c6244eTYFl = new C6244eT(this.f65425YI, this.f65441wN.getWebView(), new InterfaceC6246nc() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.12
            @Override // com.bytedance.sdk.openadsdk.AlY.InterfaceC6246nc
            public void YFl(int i3) {
                C6247tN.YFl.YFl(TTPlayableLandingPageActivity.this.f65433lu, TTPlayableLandingPageActivity.this.f65420GS.get(), TTPlayableLandingPageActivity.this.Sco.get(), TTPlayableLandingPageActivity.this.f65442zB.get() - TTPlayableLandingPageActivity.this.Sco.get(), TTPlayableLandingPageActivity.this.f65425YI, "embeded_ad", i3);
            }
        }, this.f65434mB).YFl(true);
        this.f65431ko = c6244eTYFl;
        c6244eTYFl.YFl("embeded_ad");
        this.f65431ko.YFl(this.f65443zG);
        this.f65431ko.YFl(this.f65424UI);
        this.f65441wN.setWebViewClient(new C6835wN(this.f65419GA, this.aIu, this.Wwa, this.f65431ko, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.13
            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                TTPlayableLandingPageActivity.this.qsH = true;
                if (TTPlayableLandingPageActivity.this.isFinishing()) {
                    return;
                }
                if (TTPlayableLandingPageActivity.this.f65424UI != null) {
                    TTPlayableLandingPageActivity.this.f65424UI.NjR(str);
                }
                try {
                    TTPlayableLandingPageActivity.this.AlY.mo58041Sg();
                } catch (Throwable unused) {
                }
                try {
                    if (TTPlayableLandingPageActivity.this.f65418EH != null) {
                        TTPlayableLandingPageActivity.this.f65418EH.setVisibility(8);
                    }
                    if (TTPlayableLandingPageActivity.this.f65440vc) {
                        TTPlayableLandingPageActivity.this.m58150nc();
                        TTPlayableLandingPageActivity.this.YFl("py_loading_success");
                        C6706hQ c6706hQ = this.f67120tN;
                        if (c6706hQ != null) {
                            c6706hQ.m59173Sg(true);
                        }
                    }
                } catch (Throwable unused2) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i3, String str, String str2) {
                super.onReceivedError(webView, i3, str, str2);
                if (Build.VERSION.SDK_INT >= 23) {
                    return;
                }
                TTPlayableLandingPageActivity.this.f65440vc = false;
                if (TTPlayableLandingPageActivity.this.f65424UI != null) {
                    TTPlayableLandingPageActivity.this.f65424UI.YFl(i3, str, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (Build.VERSION.SDK_INT < 23) {
                    return;
                }
                TTPlayableLandingPageActivity.this.f65440vc = false;
                if (TTPlayableLandingPageActivity.this.f65424UI == null || webResourceError == null || webResourceRequest == null) {
                    return;
                }
                TTPlayableLandingPageActivity.this.f65424UI.YFl(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), String.valueOf(webResourceRequest.getUrl()));
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            @RequiresApi
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (TTPlayableLandingPageActivity.this.VOe != null && webResourceRequest != null && webResourceRequest.getUrl() != null && TTPlayableLandingPageActivity.this.VOe.equals(webResourceRequest.getUrl().toString())) {
                    TTPlayableLandingPageActivity.this.f65440vc = false;
                }
                if (TTPlayableLandingPageActivity.this.f65424UI != null && webResourceRequest != null) {
                    try {
                        TTPlayableLandingPageActivity.this.f65424UI.YFl(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    } catch (Throwable unused) {
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.C6835wN, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                try {
                    if (TTPlayableLandingPageActivity.this.f65424UI != null) {
                        TTPlayableLandingPageActivity.this.f65424UI.m59962nc(str);
                    }
                    if (!TextUtils.isEmpty(TTPlayableLandingPageActivity.this.f65435mn)) {
                        TTPlayableLandingPageActivity.this.f65442zB.incrementAndGet();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    WebResourceResponseModel webResourceResponseModelYFl = C6263Sg.YFl().YFl(TTPlayableLandingPageActivity.this.f65426ZU, TTPlayableLandingPageActivity.this.f65435mn, str);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (TTPlayableLandingPageActivity.this.f65443zG != null) {
                        C5976nc.YFl YFl = C5976nc.YFl(str);
                        int i3 = (webResourceResponseModelYFl == null || webResourceResponseModelYFl.getWebResourceResponse() == null) ? 2 : 1;
                        if (YFl == C5976nc.YFl.HTML) {
                            TTPlayableLandingPageActivity.this.f65443zG.YFl(str, jCurrentTimeMillis, jCurrentTimeMillis2, i3);
                        } else if (YFl == C5976nc.YFl.JS) {
                            TTPlayableLandingPageActivity.this.f65443zG.mo57832Sg(str, jCurrentTimeMillis, jCurrentTimeMillis2, i3);
                        }
                    }
                    if (webResourceResponseModelYFl == null || webResourceResponseModelYFl.getWebResourceResponse() == null) {
                        if (webResourceResponseModelYFl != null && webResourceResponseModelYFl.getMsg() == 2) {
                            TTPlayableLandingPageActivity.this.f65420GS.incrementAndGet();
                        }
                        return super.shouldInterceptRequest(webView, str);
                    }
                    TTPlayableLandingPageActivity.this.Sco.incrementAndGet();
                    if (TTPlayableLandingPageActivity.this.f65424UI != null) {
                        TTPlayableLandingPageActivity.this.f65424UI.m59955eT(str);
                    }
                    return webResourceResponseModelYFl.getWebResourceResponse();
                } catch (Exception unused) {
                    return super.shouldInterceptRequest(webView, str);
                }
            }
        });
        YFl(this.f65441wN);
        com.bytedance.sdk.openadsdk.utils.Wwa.YFl(this.f65441wN, this.VOe);
        qsH qsh = this.f65424UI;
        if (qsh != null) {
            qsh.qsH(this.VOe);
        }
        this.f65441wN.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.YFl.AlY(this.aIu, this.f65431ko) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.14
            @Override // com.bytedance.sdk.openadsdk.core.widget.YFl.AlY, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i3) {
                super.onProgressChanged(webView, i3);
                if (TTPlayableLandingPageActivity.this.isFinishing()) {
                    return;
                }
                try {
                    TTPlayableLandingPageActivity.this.AlY.YFl(i3);
                } catch (Throwable unused) {
                }
                if (TTPlayableLandingPageActivity.this.f65418EH != null) {
                    if (i3 != 100) {
                        TTPlayableLandingPageActivity.this.f65418EH.setProgress(i3);
                        return;
                    }
                    TTPlayableLandingPageActivity.this.qsH = true;
                    TTPlayableLandingPageActivity.this.f65418EH.setVisibility(8);
                    TTPlayableLandingPageActivity.this.m58150nc();
                }
            }
        });
        this.f65441wN.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.15
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (TTPlayableLandingPageActivity.this.f65431ko == null) {
                    return false;
                }
                TTPlayableLandingPageActivity.this.f65431ko.YFl(motionEvent);
                return false;
            }
        });
    }

    /* JADX INFO: renamed from: vc */
    private void m58155vc() {
        if (this.f65425YI.mo59320ko() == 4) {
            this.f65429hQ = com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW.YFl(this.f65419GA, this.f65425YI, "interaction");
        }
    }

    /* JADX INFO: renamed from: wN */
    private void m58157wN() {
        if (this.f65424UI != null) {
            return;
        }
        if (NjR.m58904Sg().m58916lG()) {
            com.bytedance.sdk.openadsdk.p185qO.DSW.YFl(fIu);
        }
        com.bytedance.sdk.openadsdk.p185qO.YFl yFl = new com.bytedance.sdk.openadsdk.p185qO.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.9
            @Override // com.bytedance.sdk.openadsdk.p185qO.YFl
            public com.bytedance.sdk.openadsdk.p185qO.AlY YFl() {
                String strM58253vc = com.bytedance.sdk.openadsdk.common.YFl.m58253vc();
                strM58253vc.hashCode();
                switch (strM58253vc) {
                    case "2g":
                        return com.bytedance.sdk.openadsdk.p185qO.AlY.TYPE_2G;
                    case "3g":
                        return com.bytedance.sdk.openadsdk.p185qO.AlY.TYPE_3G;
                    case "4g":
                        return com.bytedance.sdk.openadsdk.p185qO.AlY.TYPE_4G;
                    case "5g":
                        return com.bytedance.sdk.openadsdk.p185qO.AlY.TYPE_5G;
                    case "wifi":
                        return com.bytedance.sdk.openadsdk.p185qO.AlY.TYPE_WIFI;
                    default:
                        return com.bytedance.sdk.openadsdk.p185qO.AlY.TYPE_UNKNOWN;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.p185qO.YFl
            public void YFl(int i3, String str) {
                super.YFl(i3, str);
                if (C6711Ne.VOe(TTPlayableLandingPageActivity.this.f65425YI)) {
                    TTPlayableLandingPageActivity.this.f65421Ga.sendMessage(TTPlayableLandingPageActivity.this.YFl(3, C6711Ne.YFl(i3)));
                    TTPlayableLandingPageActivity.this.m58150nc();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.p185qO.YFl
            public void YFl(JSONObject jSONObject) {
                C6247tN.m57909Sg(TTPlayableLandingPageActivity.this.f65425YI, "embeded_ad", "playable_track", jSONObject);
            }
        };
        InterfaceC6920tN interfaceC6920tN = new InterfaceC6920tN() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.10
            @Override // com.bytedance.sdk.openadsdk.p185qO.InterfaceC6920tN
            public void YFl(String str, JSONObject jSONObject) {
                TTPlayableLandingPageActivity.this.aIu.YFl(str, jSONObject);
            }
        };
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BidResponsedEx.KEY_CID, this.Wwa);
            jSONObject.put("log_extra", this.f65438qO);
            this.f65424UI = qsH.YFl(getApplicationContext(), this.f65441wN.getWebView(), interfaceC6920tN, yFl).DSW(this.VOe).m59974wN(com.bytedance.sdk.openadsdk.common.YFl.YFl(C6707lG.YFl())).YFl(com.bytedance.sdk.openadsdk.common.YFl.YFl()).m59966tN(jSONObject).m59945Sg(com.bytedance.sdk.openadsdk.common.YFl.m58254wN()).YFl("sdkEdition", com.bytedance.sdk.openadsdk.common.YFl.m58252tN()).AlY(com.bytedance.sdk.openadsdk.common.YFl.AlY()).AlY(false).YFl(this.BPI).YFl(C6711Ne.aIu(this.f65425YI)).m59944Sg(C6711Ne.aIu(this.f65425YI)).m59975wN(true);
        } catch (Throwable unused) {
        }
        if (this.f65424UI == null) {
            YoT.YFl("Pangle", "new PlayablePlugin Object failed, mPlayablePlugin is null");
            return;
        }
        if (!TextUtils.isEmpty(C6711Ne.m59215eT(this.f65425YI))) {
            this.f65424UI.m59965tN(C6711Ne.m59215eT(this.f65425YI));
        }
        Set<String> setM59954eT = this.f65424UI.m59954eT();
        final WeakReference weakReference = new WeakReference(this.f65424UI);
        for (String str : setM59954eT) {
            if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str)) {
                this.aIu.YFl().YFl(str, new AbstractC5974wN<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.11
                    @Override // com.bytedance.sdk.component.YFl.AbstractC5974wN
                    public JSONObject YFl(@NonNull JSONObject jSONObject2, @NonNull C5973vc c5973vc) {
                        try {
                            qsH qsh = (qsH) weakReference.get();
                            if (qsh == null) {
                                return null;
                            }
                            return qsh.AlY(YFl(), jSONObject2);
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    protected void m58159Sg() {
        if (this.f65425YI == null || isFinishing()) {
            return;
        }
        if (this.f65439tN.get()) {
            YoT();
            return;
        }
        if (this.YFl == null) {
            m58160tN();
        }
        this.YFl.YFl(new UZM.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.UZM.YFl
            public void YFl() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.UZM.YFl
            public void YFl(int i3, String str) {
                if (TTPlayableLandingPageActivity.this.f65439tN.get() || TextUtils.isEmpty(str)) {
                    return;
                }
                TTPlayableLandingPageActivity.this.f65439tN.set(true);
                TTPlayableLandingPageActivity.this.m58143GA();
            }
        });
        UZM uzm = this.YFl;
        if (uzm != null) {
            uzm.YFl();
        }
    }

    protected void YFl() {
        if (this.rkt == null) {
            return;
        }
        Wwa wwa = this.f65425YI;
        if (wwa != null && !C6711Ne.pDU(wwa)) {
            this.rkt.m59780tN();
            return;
        }
        this.rkt.m59779Sg(this.f65425YI, this.f65430iY);
        if (this.rkt.getDownloadButton() != null) {
            com.bytedance.sdk.openadsdk.core.p165Sg.YFl yFl = new com.bytedance.sdk.openadsdk.core.p165Sg.YFl(this, this.f65425YI, "embeded_ad", this.f65422Ne) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.p165Sg.YFl, com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg, com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
                public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
                    Wwa wwa2 = ((C6639Sg) this).f66292vc;
                    if (wwa2 == null || wwa2.mo59344qO() != 1 || z2) {
                        super.YFl(view, f3, f4, f5, f6, sparseArray, z2);
                        TTPlayableLandingPageActivity.this.dXO = true;
                        TTPlayableLandingPageActivity.this.Cfr = true;
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("playable_url", TTPlayableLandingPageActivity.this.VOe);
                        } catch (JSONException e3) {
                            YoT.YFl("TTPWPActivity", "onClick JSON ERROR", e3);
                        }
                        C6247tN.m57909Sg(TTPlayableLandingPageActivity.this.f65425YI, ((C6639Sg) this).DSW, "click_playable_download_button_loading", jSONObject);
                    }
                }
            };
            yFl.YFl(this.f65429hQ);
            this.rkt.getDownloadButton().setOnClickListener(yFl);
        }
        if (C6711Ne.rkt(this.f65425YI)) {
            this.f65421Ga.sendMessageDelayed(YFl(2, C6711Ne.YFl(2)), C6711Ne.wXo(this.f65425YI));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.YoT.DSW
    public void YFl(int i3) {
        m58161tN(i3 <= 0);
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
        int i3 = message.what;
        if (i3 == 1) {
            C6957GS.YFl((View) this.f65436nc, 0);
            return;
        }
        if (i3 != 2) {
            return;
        }
        C6838eT c6838eT = this.rkt;
        if (c6838eT == null || !c6838eT.AlY()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                int i4 = message.arg2;
                if (i4 != 0) {
                    jSONObject.put("remove_loading_page_reason", i4);
                }
                jSONObject.put("playable_url", this.VOe);
                C6838eT c6838eT2 = this.rkt;
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, c6838eT2 != null ? c6838eT2.getDisplayDuration() : 0L);
            } catch (JSONException e3) {
                YoT.YFl("TTPWPActivity", "handleMsg json error", e3);
            }
            C6247tN.m57909Sg(this.f65425YI, "embeded_ad", "remove_loading_page", jSONObject);
            this.f65421Ga.removeMessages(2);
            C6838eT c6838eT3 = this.rkt;
            if (c6838eT3 != null) {
                c6838eT3.m59780tN();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p165Sg.AlY
    public void YFl(boolean z2) {
        InterfaceC6291vc interfaceC6291vc;
        this.dXO = true;
        this.Cfr = z2;
        if (!z2) {
            try {
                Toast.makeText(this.f65419GA, "Download later", 0).show();
            } catch (Throwable unused) {
            }
        }
        if (!this.Cfr || (interfaceC6291vc = this.f65429hQ) == null) {
            return;
        }
        interfaceC6291vc.AlY();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        InterfaceC6225wN interfaceC6225wN = this.f65443zG;
        if (interfaceC6225wN != null) {
            interfaceC6225wN.qsH();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    @SuppressLint({"SourceLockedOrientationActivity"})
    protected void onCreate(@Nullable Bundle bundle) {
        com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl;
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.pDU.m59525wN()) {
            finish();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            requestWindowFeature(1);
            getWindow().addFlags(1024);
            getWindow().addFlags(16777216);
            C6707lG.m59191Sg(this);
        } catch (Throwable unused) {
        }
        YFl(bundle);
        Wwa wwa = this.f65425YI;
        if (wwa == null) {
            return;
        }
        this.f65417Bh = wwa.jqV();
        int iM59216lG = C6711Ne.m59216lG(this.f65425YI);
        if (iM59216lG == 0) {
            setRequestedOrientation(14);
        } else if (iM59216lG == 1) {
            setRequestedOrientation(1);
        } else if (iM59216lG == 2) {
            setRequestedOrientation(0);
            this.f65430iY = 2;
        }
        this.f65419GA = this;
        try {
            setContentView(AlY());
            NjR();
            m58155vc();
            if (this.f65417Bh) {
                pDU();
                this.dGX.YFl(false, (InterfaceC6321wN) null);
            } else {
                YFl();
                m58147eT();
                if (!TextUtils.isEmpty(this.f65435mn)) {
                    this.f65426ZU = C6263Sg.YFl().m57970Sg();
                    int iYFl = C6263Sg.YFl().YFl(this.f65426ZU, this.f65435mn);
                    this.f65433lu = iYFl;
                    this.f65434mB = iYFl > 0 ? 2 : 0;
                }
                qsH();
                InterfaceC6225wN interfaceC6225wN = this.f65443zG;
                if (interfaceC6225wN != null) {
                    interfaceC6225wN.DSW();
                }
            }
            DSW();
            C6247tN.YFl.YFl(SystemClock.elapsedRealtime() - jElapsedRealtime, this.f65425YI, "embeded_ad", this.f65426ZU, this.f65435mn);
            if (!this.f65417Bh || (yFl = this.dGX) == null) {
                return;
            }
            yFl.YFl();
        } catch (Throwable unused2) {
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl = this.dGX;
        if (yFl != null) {
            yFl.AlY();
        }
        InterfaceC6225wN interfaceC6225wN = this.f65443zG;
        if (interfaceC6225wN != null) {
            interfaceC6225wN.YFl(true);
            this.f65443zG.YoT();
        }
        this.f65421Ga.removeCallbacksAndMessages(null);
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(this.f65435mn)) {
            C6247tN.YFl.YFl(this.Sco.get(), this.f65442zB.get(), this.f65425YI);
        }
        C6263Sg.YFl().YFl(this.f65426ZU);
        com.bytedance.sdk.component.NjR.AlY alY = this.f65441wN;
        if (alY != null) {
            C6846zB.YFl(alY.getWebView());
            this.f65441wN.YoT();
        }
        this.f65441wN = null;
        C6706hQ c6706hQ = this.aIu;
        if (c6706hQ != null) {
            c6706hQ.m59176eT();
        }
        C6706hQ c6706hQ2 = this.wXo;
        if (c6706hQ2 != null) {
            c6706hQ2.m59176eT();
        }
        qsH qsh = this.f65424UI;
        if (qsh != null) {
            qsh.Sco();
        }
        C6244eT c6244eT = this.f65431ko;
        if (c6244eT != null) {
            c6244eT.m57889tN(true);
        }
        UZM uzm = this.YFl;
        if (uzm != null) {
            uzm.mo58966Sg();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        C6706hQ c6706hQ = this.aIu;
        if (c6706hQ != null) {
            c6706hQ.m59173Sg(false);
        }
        qsH qsh = this.f65424UI;
        if (qsh != null) {
            qsh.YFl(true);
            this.f65424UI.m59967tN(false);
        }
        DeviceUtils.AudioInfoReceiver.m60073Sg((DSW) this);
        com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl = this.dGX;
        if (yFl != null) {
            yFl.m59918tN();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        C6706hQ c6706hQ = this.aIu;
        if (c6706hQ != null) {
            c6706hQ.m59177nc();
            com.bytedance.sdk.component.NjR.AlY alY = this.f65441wN;
            if (alY != null) {
                this.aIu.m59173Sg(alY.getVisibility() == 0);
            }
        }
        C6706hQ c6706hQ2 = this.wXo;
        if (c6706hQ2 != null) {
            c6706hQ2.m59177nc();
        }
        qsH qsh = this.f65424UI;
        if (qsh != null) {
            qsh.m59967tN(true);
        }
        C6244eT c6244eT = this.f65431ko;
        if (c6244eT != null) {
            c6244eT.DSW();
        }
        DeviceUtils.AudioInfoReceiver.YFl((DSW) this);
        if (DeviceUtils.DSW() == 0) {
            this.BPI = true;
        }
        m58161tN(this.BPI);
        com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl = this.dGX;
        if (yFl != null) {
            yFl.m59917Sg();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            Wwa wwa = this.f65425YI;
            bundle.putString("material_meta", wwa != null ? wwa.mo59336ni().toString() : null);
            bundle.putInt("sdk_version", this.pDU);
            bundle.putString("adid", this.Wwa);
            bundle.putString("log_extra", this.f65438qO);
            bundle.putInt("source", this.f65422Ne);
            bundle.putBoolean("ad_pending_download", this.dXO);
            bundle.putString("url", this.VOe);
            bundle.putString("web_title", this.f65427bZ);
            bundle.putString("event_tag", "embeded_ad");
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        InterfaceC6225wN interfaceC6225wN = this.f65443zG;
        if (interfaceC6225wN != null) {
            interfaceC6225wN.mo57830nc();
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        InterfaceC6225wN interfaceC6225wN = this.f65443zG;
        if (interfaceC6225wN != null) {
            interfaceC6225wN.NjR();
        }
        C6244eT c6244eT = this.f65431ko;
        if (c6244eT != null) {
            c6244eT.qsH();
        }
    }

    /* JADX INFO: renamed from: tN */
    void m58160tN() {
        Wwa wwa = this.f65425YI;
        if (wwa != null) {
            this.YFl = new C6947tN(this, wwa.uGS(), this.f65425YI.mo59282UT(), this.f65425YI.mo59336ni().toString(), "playable");
        }
        if (this.f65423Sg == null) {
            this.f65423Sg = new TTAdDislikeToast(this);
            ((FrameLayout) findViewById(R.id.content)).addView(this.f65423Sg);
        }
    }

    /* JADX INFO: renamed from: tN */
    protected void m58161tN(boolean z2) {
        try {
            this.BPI = z2;
            this.YoT.setImageDrawable(z2 ? com.bytedance.sdk.openadsdk.utils.qsH.YFl(this.f65419GA, "tt_mute_wrapper") : com.bytedance.sdk.openadsdk.utils.qsH.YFl(this.f65419GA, "tt_unmute_wrapper"));
            qsH qsh = this.f65424UI;
            if (qsh != null) {
                qsh.YFl(z2);
            }
            com.bytedance.sdk.openadsdk.p185qO.YFl.YFl yFl = this.dGX;
            if (yFl != null) {
                yFl.YFl(z2);
            }
        } catch (Exception e3) {
            YoT.YFl("TTPWPActivity", e3.getMessage());
        }
    }
}
