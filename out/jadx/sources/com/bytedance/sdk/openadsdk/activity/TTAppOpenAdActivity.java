package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.AlY.DSW;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.YFl.AlY.InterfaceC6293Sg;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.pDU;
import com.bytedance.sdk.openadsdk.component.C6477Sg;
import com.bytedance.sdk.openadsdk.component.C6577tN;
import com.bytedance.sdk.openadsdk.component.C6579vc;
import com.bytedance.sdk.openadsdk.component.NjR.qsH;
import com.bytedance.sdk.openadsdk.component.p159vc.C6580Sg;
import com.bytedance.sdk.openadsdk.core.C6638Sg;
import com.bytedance.sdk.openadsdk.core.C6679bZ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.VOe;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.p189vc.C6988Sg;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6963Sg;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.C6984tN;
import com.bytedance.sdk.openadsdk.utils.C6987zB;
import com.json.C13337bt;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class TTAppOpenAdActivity extends TTBaseActivity implements HandlerC6128bZ.YFl {
    private static InterfaceC6293Sg qsH;
    private C6577tN Cfr;

    /* JADX INFO: renamed from: EH */
    private DSW f65354EH;

    /* JADX INFO: renamed from: Ga */
    private FrameLayout f65356Ga;

    /* JADX INFO: renamed from: Ne */
    private IListenerManager f65357Ne;
    private int UZM;
    private InterfaceC6293Sg VOe;
    private boolean Wwa;

    /* JADX INFO: renamed from: YI */
    private int f65359YI;
    private TTAdDislikeToast YoT;
    private String aIu;
    private boolean dXO;

    /* JADX INFO: renamed from: eT */
    private pDU f65361eT;

    /* JADX INFO: renamed from: hQ */
    private AdSlot f65362hQ;

    /* JADX INFO: renamed from: lG */
    private float f65363lG;

    /* JADX INFO: renamed from: nc */
    private C6580Sg f65365nc;

    /* JADX INFO: renamed from: qO */
    private int f65367qO;
    private float rkt;
    private Wwa wXo;
    protected final AtomicBoolean YFl = new AtomicBoolean(false);

    /* JADX INFO: renamed from: Sg */
    protected final HandlerC6128bZ f65358Sg = new HandlerC6128bZ(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: tN */
    final AtomicBoolean f65368tN = new AtomicBoolean(false);
    final AtomicBoolean AlY = new AtomicBoolean(false);
    private final com.bytedance.sdk.openadsdk.component.qsH.YFl NjR = new com.bytedance.sdk.openadsdk.component.qsH.YFl();

    /* JADX INFO: renamed from: wN */
    protected boolean f65370wN = false;

    /* JADX INFO: renamed from: GA */
    private final AtomicBoolean f65355GA = new AtomicBoolean(false);
    private C6987zB pDU = C6987zB.m60194Sg();

    /* JADX INFO: renamed from: bZ */
    private final AtomicBoolean f65360bZ = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vc */
    long f65369vc = 0;

    /* JADX INFO: renamed from: pq */
    private volatile boolean f65366pq = false;

    /* JADX INFO: renamed from: mn */
    private final com.bytedance.sdk.openadsdk.component.YFl f65364mn = new com.bytedance.sdk.openadsdk.component.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.1
        @Override // com.bytedance.sdk.openadsdk.component.YFl
        public void AlY() {
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.YFl, com.bytedance.sdk.openadsdk.component.p159vc.YFl
        /* JADX INFO: renamed from: Sg */
        public void mo58106Sg() {
            TTAppOpenAdActivity.this.f65366pq = true;
            if (com.bytedance.sdk.openadsdk.aIu.YFl.YFl("splash_auto_close_switch", 0) == 0) {
                if (C6863Sg.m59812tN()) {
                    TTAppOpenAdActivity.this.YFl("onAdTimeOver");
                } else if (TTAppOpenAdActivity.this.VOe != null) {
                    TTAppOpenAdActivity.this.VOe.mo58016tN();
                }
                TTAppOpenAdActivity.this.finish();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
        /* JADX INFO: renamed from: Sg */
        public void mo55674Sg(long j3, int i3) {
            StringBuilder sb = new StringBuilder("onError() called with: totalPlayTime = [");
            sb.append(j3);
            sb.append("], percent = [");
            sb.append(i3);
            sb.append(C14170v8.i.f104248e);
            TTAppOpenAdActivity.this.m58098qO();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.YFl, com.bytedance.sdk.openadsdk.component.p159vc.YFl
        /* JADX INFO: renamed from: Sg */
        public void mo58107Sg(View view) {
            TTAppOpenAdActivity.this.YFl();
        }

        @Override // com.bytedance.sdk.openadsdk.component.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
        public void YFl() {
            TTAppOpenAdActivity.this.m58098qO();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.YFl, com.bytedance.sdk.openadsdk.component.p159vc.YFl
        public void YFl(int i3, int i4, boolean z2) {
            if (TTAppOpenAdActivity.this.Cfr != null) {
                TTAppOpenAdActivity.this.Cfr.YFl(i3, i4, z2 || i3 == 0);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.YFl, com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
        public void YFl(long j3, long j4) {
            TTAppOpenAdActivity.this.NjR.YFl(j3);
            TTAppOpenAdActivity tTAppOpenAdActivity = TTAppOpenAdActivity.this;
            if (!tTAppOpenAdActivity.f65370wN && tTAppOpenAdActivity.Cfr != null && TTAppOpenAdActivity.this.Cfr.m58616wN() != null && TTAppOpenAdActivity.this.Cfr.m58616wN().m58315Sg()) {
                TTAppOpenAdActivity.this.Cfr.m58616wN().AlY();
            }
            TTAppOpenAdActivity.this.YoT();
        }

        @Override // com.bytedance.sdk.openadsdk.component.YFl, com.bytedance.sdk.openadsdk.component.p159vc.YFl
        public void YFl(View view) {
            TTAppOpenAdActivity.this.aIu();
        }

        @Override // com.bytedance.sdk.openadsdk.component.YFl
        /* JADX INFO: renamed from: tN */
        public void mo58108tN() {
            TTAppOpenAdActivity.this.m58101vc();
            TTAppOpenAdActivity.this.pDU.AlY();
            TTAppOpenAdActivity.this.rkt();
            if (TTAppOpenAdActivity.this.Wwa) {
                TTAppOpenAdActivity.this.m58091eT();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.YFl
        /* JADX INFO: renamed from: wN */
        public void mo58109wN() {
            TTAppOpenAdActivity.this.Wwa();
        }
    };

    /* JADX INFO: renamed from: zB */
    private final Runnable f65371zB = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.5
        @Override // java.lang.Runnable
        public void run() {
            if (TTAppOpenAdActivity.this.f65355GA.get()) {
                return;
            }
            if (TTAppOpenAdActivity.this.wXo != null && TTAppOpenAdActivity.this.wXo.mo59368yn() && TTAppOpenAdActivity.this.wXo.mo59235Af() != null && TTAppOpenAdActivity.this.wXo.mo59235Af().YFl() != null) {
                TTAppOpenAdActivity.this.wXo.mo59235Af().YFl().YFl(0L);
            }
            TTAppOpenAdActivity.this.f65354EH = new DSW();
            TTAppOpenAdActivity.this.f65354EH.YFl(System.currentTimeMillis(), 1.0f);
            TTAppOpenAdActivity.this.pDU.AlY();
            if (TTAppOpenAdActivity.this.f65365nc != null) {
                TTAppOpenAdActivity.this.f65365nc.m58628Sg();
            }
            TTAppOpenAdActivity.this.m58094lG();
            View viewFindViewById = TTAppOpenAdActivity.this.findViewById(R.id.content);
            JSONObject jSONObject = new JSONObject();
            if (viewFindViewById != null) {
                try {
                    jSONObject.put("width", viewFindViewById.getWidth());
                    jSONObject.put("height", viewFindViewById.getHeight());
                    jSONObject.put("alpha", viewFindViewById.getAlpha());
                } catch (JSONException e3) {
                    Log.e("TTAppOpenAdActivity", "run: ", e3);
                    TTAppOpenAdActivity.this.finish();
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("root_view", jSONObject.toString());
            jSONObject2.put("ad_root", TTAppOpenAdActivity.this.UZM);
            jSONObject2.put("openad_creative_type", TTAppOpenAdActivity.this.Wwa ? "video_normal_ad" : "image_normal_ad");
            if (qsH.m58305tN() == null) {
                jSONObject2.put("appicon_acquirefail", "1");
            }
            if (TTAppOpenAdActivity.this.dXO || TTAppOpenAdActivity.this.wXo.mo59290ZS()) {
                jSONObject2.put("dynamic_show_type", TTAppOpenAdActivity.this.m58080EH());
                TTAppOpenAdActivity.this.YFl(jSONObject2);
            }
            jSONObject2.put("is_icon_only", TTAppOpenAdActivity.this.wXo.mo59293Zu() ? 1 : 0);
            C6247tN.YFl(TTAppOpenAdActivity.this.wXo, "open_ad", jSONObject2);
            C6287wN.YFl(TTAppOpenAdActivity.this.findViewById(R.id.content), TTAppOpenAdActivity.this.wXo, new C6287wN.YFl(TTAppOpenAdActivity.this.m58080EH()));
            TTAppOpenAdActivity.this.f65355GA.set(true);
        }
    };

    private void DSW() {
        if (26 != Build.VERSION.SDK_INT) {
            this.f65359YI = this.wXo.SVa();
        } else if (getResources().getConfiguration().orientation == 1) {
            this.f65359YI = 1;
        } else {
            this.f65359YI = 2;
        }
        qsH();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: EH */
    public int m58080EH() {
        if (this.wXo.mo59290ZS()) {
            return 5;
        }
        if (this.dXO) {
            return this.Cfr.AlY();
        }
        return -1;
    }

    /* JADX INFO: renamed from: GA */
    private void m58083GA() {
        this.YoT.show(TTAdDislikeToast.getDislikeTip());
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void NjR() {
        if (this.f65359YI != 2) {
            setRequestedOrientation(1);
        } else if (m58105wN()) {
            setRequestedOrientation(8);
        } else {
            setRequestedOrientation(0);
        }
        if (this.f65359YI == 2 || !C6957GS.m60092tN((Activity) this)) {
            getWindow().addFlags(1024);
        }
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m58087Sg(Bundle bundle) {
        if (C6863Sg.m59812tN()) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.wXo = C6638Sg.YFl(new JSONObject(stringExtra));
                    } catch (Exception e3) {
                        YoT.YFl("TTAppOpenAdActivity", "open_ad", "initData MultiGlobalInfo throws ", e3);
                    }
                }
                this.aIu = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_META_MD5);
            }
        } else {
            this.wXo = C6679bZ.YFl().m59084Sg();
            this.VOe = C6679bZ.YFl().m59087wN();
            C6679bZ.YFl().m59086vc();
        }
        YFl(getIntent());
        YFl(bundle);
        Wwa wwa = this.wXo;
        if (wwa == null) {
            finish();
            return false;
        }
        this.f65362hQ = wwa.mo59342pq();
        this.wXo.YFl(this.f65369vc);
        this.f65367qO = this.wXo.mo59319kU();
        C6963Sg.YFl(this.wXo);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wwa() {
        if (C6863Sg.m59812tN()) {
            YFl(C13337bt.f99459f);
        } else {
            InterfaceC6293Sg interfaceC6293Sg = this.VOe;
            if (interfaceC6293Sg != null) {
                interfaceC6293Sg.onAdClicked();
            }
        }
        if (rkt.JwO().mo59650bZ(String.valueOf(this.f65367qO))) {
            this.f65360bZ.set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject YFl(JSONObject jSONObject) {
        if (m58080EH() == 0) {
            return this.Cfr.YFl(jSONObject);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(final String str) {
        C6979mn.m60182tN(new com.bytedance.sdk.component.qsH.qsH("AppOpenAd_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTAppOpenAdActivity.this.AlY().executeAppOpenAdCallback(TTAppOpenAdActivity.this.aIu, str);
                } catch (Throwable th) {
                    YoT.YFl("TTAppOpenAdActivity", "open_ad", "executeAppOpenAdCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YoT() {
        if (!this.Wwa || this.wXo.mo59293Zu()) {
            return;
        }
        this.f65358Sg.removeMessages(100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aIu() {
        C6577tN c6577tN;
        VOe.m58968tN(this.f65367qO);
        m58098qO();
        if (this.Wwa && (c6577tN = this.Cfr) != null && c6577tN.m58616wN() != null) {
            this.Cfr.m58616wN().YFl(4);
        }
        com.bytedance.sdk.openadsdk.component.AlY.YFl.YFl(this.wXo, (int) this.NjR.m58314Sg(), this.f65365nc.YFl(), this.NjR.YFl());
        Wwa wwa = this.wXo;
        if (wwa != null && wwa.mo59368yn() && this.wXo.mo59235Af() != null && this.wXo.mo59235Af().YFl() != null) {
            com.bytedance.sdk.openadsdk.core.YoT.AlY alYYFl = this.wXo.mo59235Af().YFl();
            C6577tN c6577tN2 = this.Cfr;
            long jDSW = (c6577tN2 == null || c6577tN2.m58616wN() == null) ? 0L : this.Cfr.m58616wN().DSW();
            alYYFl.m58991vc(jDSW);
            alYYFl.m58993wN(jDSW);
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: eT */
    public void m58091eT() {
        if (!this.Wwa || this.wXo.mo59293Zu() || this.f65366pq) {
            return;
        }
        this.f65358Sg.sendEmptyMessageDelayed(100, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lG */
    public void m58094lG() {
        if (C6863Sg.m59812tN()) {
            YFl("onAdShow");
            return;
        }
        InterfaceC6293Sg interfaceC6293Sg = this.VOe;
        if (interfaceC6293Sg != null) {
            interfaceC6293Sg.YFl();
        }
    }

    /* JADX INFO: renamed from: nc */
    private void m58095nc() {
        if (this.f65361eT == null) {
            pDU pdu = new pDU(this, this.wXo);
            this.f65361eT = pdu;
            pdu.setDislikeSource("video_player");
            this.f65361eT.setCallback(new pDU.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.4
                @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                /* JADX INFO: renamed from: Sg */
                public void mo58110Sg(View view) {
                    TTAppOpenAdActivity.this.f65368tN.set(false);
                    TTAppOpenAdActivity.this.m58103Sg();
                }

                @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                public void YFl(View view) {
                    TTAppOpenAdActivity.this.f65368tN.set(true);
                    TTAppOpenAdActivity.this.m58104tN();
                }

                @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                public void YFl(FilterWord filterWord) {
                    if (TTAppOpenAdActivity.this.AlY.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    TTAppOpenAdActivity.this.AlY.set(true);
                    TTAppOpenAdActivity.this.pDU();
                }
            });
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
        frameLayout.addView(this.f65361eT);
        if (this.YoT == null) {
            TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this);
            this.YoT = tTAdDislikeToast;
            frameLayout.addView(tTAdDislikeToast);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pDU() {
        this.YoT.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: qO */
    public void m58098qO() {
        if (C6863Sg.m59812tN()) {
            YFl("onAdSkip");
            return;
        }
        InterfaceC6293Sg interfaceC6293Sg = this.VOe;
        if (interfaceC6293Sg != null) {
            interfaceC6293Sg.mo58015Sg();
        }
    }

    private void qsH() {
        int iMin;
        int iMax;
        new StringBuilder("changeScreenOrientation: mOrientation=").append(this.f65359YI);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 != 26) {
            if (i3 == 27) {
                try {
                    NjR();
                } catch (Throwable th) {
                    YoT.YFl("TTAppOpenAdActivity", th.getMessage());
                    return;
                }
            } else {
                NjR();
            }
        }
        Pair<Integer, Integer> pairQsH = C6957GS.qsH(getApplicationContext());
        if (this.f65359YI == 2) {
            iMin = Math.max(((Integer) pairQsH.first).intValue(), ((Integer) pairQsH.second).intValue());
            iMax = Math.min(((Integer) pairQsH.first).intValue(), ((Integer) pairQsH.second).intValue());
        } else {
            iMin = Math.min(((Integer) pairQsH.first).intValue(), ((Integer) pairQsH.second).intValue());
            iMax = Math.max(((Integer) pairQsH.first).intValue(), ((Integer) pairQsH.second).intValue());
        }
        this.rkt = iMax;
        this.f65363lG = iMin;
        float fYFl = C6957GS.YFl();
        if (C6957GS.m60092tN((Activity) this)) {
            int i4 = this.f65359YI;
            if (i4 == 1) {
                this.rkt -= fYFl;
            } else if (i4 == 2) {
                this.f65363lG -= fYFl;
            }
        }
        C6577tN c6577tN = this.Cfr;
        if (c6577tN != null) {
            c6577tN.YFl(this.f65363lG, this.rkt);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rkt() {
        if (this.f65355GA.get()) {
            return;
        }
        try {
            getWindow().getDecorView().post(this.f65371zB);
        } catch (Throwable unused) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vc */
    public void m58101vc() {
        Log.d("TTAppOpenAdActivity", "startCountDownTimer() called");
        this.f65365nc.m58629Sg(C6707lG.AlY().mo59633Ne(String.valueOf(this.f65367qO)));
        this.f65365nc.YFl(this.NjR.YFl());
    }

    protected IListenerManager AlY() {
        if (this.f65357Ne == null) {
            this.f65357Ne = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl().YFl(7));
        }
        return this.f65357Ne;
    }

    /* JADX INFO: renamed from: Sg */
    void m58103Sg() {
        if (this.f65368tN.get()) {
            return;
        }
        if (this.Wwa) {
            C6577tN c6577tN = this.Cfr;
            if (c6577tN != null && c6577tN.m58616wN() != null && this.Cfr.m58616wN().m58316tN()) {
                this.Cfr.m58616wN().m58318wN();
            }
            m58091eT();
        }
        C6580Sg c6580Sg = this.f65365nc;
        if (c6580Sg != null) {
            c6580Sg.m58630tN();
        }
    }

    protected void YFl() {
        if (isFinishing()) {
            return;
        }
        if (this.AlY.get()) {
            m58083GA();
            return;
        }
        if (this.f65361eT == null) {
            try {
                m58095nc();
            } catch (Throwable th) {
                ApmHelper.reportCustomError("initDislike error", "TTAppOpenAdActivity", th);
            }
        }
        pDU pdu = this.f65361eT;
        if (pdu != null) {
            pdu.YFl();
        }
    }

    protected void YFl(Intent intent) {
        if (intent != null) {
            this.UZM = intent.getIntExtra("ad_source", 0);
            this.f65369vc = intent.getLongExtra("start_show_time", 0L);
        }
    }

    protected void YFl(Bundle bundle) {
        if (bundle != null) {
            if (this.VOe == null) {
                this.VOe = qsH;
                qsH = null;
            }
            try {
                String string = bundle.getString("material_meta");
                this.aIu = bundle.getString(TTAdConstant.MULTI_PROCESS_META_MD5);
                this.UZM = bundle.getInt("ad_source", 0);
                this.f65369vc = bundle.getLong("start_show_time", 0L);
                this.wXo = C6638Sg.YFl(new JSONObject(string));
            } catch (Throwable th) {
                YoT.YFl("TTAppOpenAdActivity", th.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
        C6577tN c6577tN;
        if (message.what == 100) {
            if (this.Wwa && (c6577tN = this.Cfr) != null && c6577tN.m58616wN() != null) {
                this.Cfr.m58616wN().YFl(1);
            }
            m58098qO();
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C6957GS.YFl((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i3) {
                if (i3 == 0) {
                    try {
                        if (TTAppOpenAdActivity.this.isFinishing()) {
                            return;
                        }
                        TTAppOpenAdActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                C6957GS.YFl((Activity) TTAppOpenAdActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e3) {
                        YoT.YFl("TTAppOpenAdActivity", e3.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (C6707lG.AlY().wXo(String.valueOf(this.f65367qO)) == 1) {
            if (this.NjR.m58314Sg() >= ((long) C6707lG.AlY().mo59633Ne(String.valueOf(this.f65367qO))) * 1000) {
                aIu();
            }
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C6707lG.m59191Sg(getApplicationContext());
        if (!m58087Sg(bundle)) {
            finish();
            return;
        }
        if (!com.bytedance.sdk.openadsdk.core.pDU.m59525wN()) {
            finish();
            return;
        }
        if (bundle != null) {
            C6247tN.m57918wN(this.wXo, "open_ad", (JSONObject) null);
        }
        this.Wwa = Wwa.m59383wN(this.wXo);
        new StringBuilder("onCreate: isVideo is ").append(this.Wwa);
        if (this.Wwa) {
            this.NjR.YFl((float) this.wXo.BPI().m55713H());
        } else {
            this.NjR.YFl(C6707lG.AlY().VOe(String.valueOf(this.f65367qO)));
        }
        C6580Sg c6580Sg = new C6580Sg(this.NjR);
        this.f65365nc = c6580Sg;
        c6580Sg.YFl(this.f65364mn);
        DSW();
        FrameLayout frameLayout = new FrameLayout(this);
        this.f65356Ga = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        try {
            setContentView(this.f65356Ga);
            this.f65356Ga.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        int iUZM = TTAppOpenAdActivity.this.wXo.UZM();
                        TTAppOpenAdActivity tTAppOpenAdActivity = TTAppOpenAdActivity.this;
                        tTAppOpenAdActivity.dXO = tTAppOpenAdActivity.wXo != null && TTAppOpenAdActivity.this.wXo.mo59266Ne() == 2 && (iUZM == 3 || iUZM == 7 || iUZM == 10);
                        if (TTAppOpenAdActivity.this.dXO) {
                            TTAppOpenAdActivity tTAppOpenAdActivity2 = TTAppOpenAdActivity.this;
                            tTAppOpenAdActivity2.Cfr = new C6477Sg(tTAppOpenAdActivity2, tTAppOpenAdActivity2.wXo, TTAppOpenAdActivity.this.f65356Ga, TTAppOpenAdActivity.this.f65364mn, TTAppOpenAdActivity.this.f65359YI, TTAppOpenAdActivity.this.Wwa, TTAppOpenAdActivity.this.NjR);
                        } else {
                            TTAppOpenAdActivity tTAppOpenAdActivity3 = TTAppOpenAdActivity.this;
                            tTAppOpenAdActivity3.Cfr = new C6577tN(tTAppOpenAdActivity3, tTAppOpenAdActivity3.wXo, TTAppOpenAdActivity.this.f65356Ga, TTAppOpenAdActivity.this.f65364mn, TTAppOpenAdActivity.this.f65359YI, TTAppOpenAdActivity.this.Wwa, TTAppOpenAdActivity.this.NjR);
                            TTAppOpenAdActivity.this.Cfr.YFl(TTAppOpenAdActivity.this.f65363lG, TTAppOpenAdActivity.this.rkt);
                        }
                        TTAppOpenAdActivity.this.Cfr.YFl((ViewGroup) TTAppOpenAdActivity.this.f65356Ga);
                        TTAppOpenAdActivity.this.Cfr.YFl();
                        TTAppOpenAdActivity.this.Cfr.mo58311Sg();
                    } catch (Throwable th) {
                        TTAppOpenAdActivity.this.finish();
                        YoT.YFl("TTAppOpenAdActivity", th.getMessage());
                    }
                }
            });
            try {
                final View decorView = getWindow().getDecorView();
                if (Build.VERSION.SDK_INT >= 35) {
                    decorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.3
                        @Override // android.view.View.OnApplyWindowInsetsListener
                        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                            List boundingRects;
                            try {
                                DisplayCutout displayCutout = windowInsets.getDisplayCutout();
                                if (displayCutout != null && (boundingRects = displayCutout.getBoundingRects()) != null && !boundingRects.isEmpty()) {
                                    decorView.setPadding(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                                }
                            } catch (Throwable unused) {
                            }
                            return windowInsets;
                        }
                    });
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            C6897tN.m59896Sg();
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.wXo != null) {
            C6988Sg.YFl().YFl("videoForceBreak", this.wXo);
        }
        this.f65358Sg.removeCallbacksAndMessages(null);
        C6580Sg c6580Sg = this.f65365nc;
        if (c6580Sg != null) {
            c6580Sg.m58631wN();
        }
        C6287wN.YFl(this.wXo);
        if (this.Wwa) {
            com.bytedance.sdk.openadsdk.component.AlY.YFl.YFl(this.wXo, this.NjR.m58314Sg(), this.NjR.YFl(), true);
        } else {
            com.bytedance.sdk.openadsdk.component.AlY.YFl.YFl(this.wXo, -1L, this.NjR.YFl(), false);
        }
        if (this.pDU.m60196wN() && this.f65355GA.get()) {
            C6247tN.YFl(String.valueOf(this.pDU.m60195tN()), this.wXo, "open_ad", this.f65354EH);
            this.pDU = C6987zB.m60194Sg();
        }
        C6577tN c6577tN = this.Cfr;
        if (c6577tN != null) {
            c6577tN.mo58312tN();
        }
        if (C6863Sg.m59812tN()) {
            YFl("recycleRes");
        }
        qsH = null;
        this.VOe = null;
        pDU pdu = this.f65361eT;
        if (pdu != null) {
            pdu.setCallback(null);
        }
        if (rkt.JwO().UZM(String.valueOf(this.f65367qO)) != 1 || Wwa.m59382vc(this.wXo)) {
            return;
        }
        C6579vc.YFl(C6707lG.YFl()).YFl(this.f65362hQ);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f65370wN = false;
        m58104tN();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        C6577tN c6577tN;
        super.onResume();
        this.f65370wN = true;
        if (this.YFl.getAndSet(true)) {
            if (!this.f65360bZ.get()) {
                m58103Sg();
                return;
            }
            m58098qO();
            if (this.Wwa && (c6577tN = this.Cfr) != null && c6577tN.m58616wN() != null) {
                this.Cfr.m58616wN().YFl(3);
            }
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            Wwa wwa = this.wXo;
            bundle.putString("material_meta", wwa != null ? wwa.mo59336ni().toString() : null);
            bundle.putString(TTAdConstant.MULTI_PROCESS_META_MD5, this.aIu);
            bundle.putInt("ad_source", this.UZM);
            bundle.putLong("start_show_time", this.f65369vc);
        } catch (Throwable th) {
            YoT.YFl("TTAppOpenAdActivity", th.getMessage());
        }
        qsH = this.VOe;
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        C6984tN.YFl(this, this.wXo);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (z2) {
            if (!this.dXO) {
                this.pDU.AlY();
            }
            Wwa wwa = this.wXo;
            if (wwa != null && wwa.xSx() && !this.wXo.VRF()) {
                this.wXo.DSW(true);
                Wwa wwa2 = this.wXo;
                C6247tN.YFl(wwa2, "open_ad", wwa2.mo59243EQ());
            }
        } else if (this.f65355GA.get()) {
            if (this.pDU.m60196wN()) {
                C6247tN.YFl(String.valueOf(this.pDU.m60195tN()), this.wXo, "open_ad", this.f65354EH);
            }
            this.pDU = C6987zB.m60194Sg();
        }
        C6287wN.YFl(this.wXo, z2 ? 4 : 8);
    }

    /* JADX INFO: renamed from: tN */
    void m58104tN() {
        if (this.Wwa) {
            C6577tN c6577tN = this.Cfr;
            if (c6577tN != null && c6577tN.m58616wN() != null && this.Cfr.m58616wN().m58315Sg()) {
                this.Cfr.m58616wN().AlY();
            }
            YoT();
        }
        C6580Sg c6580Sg = this.f65365nc;
        if (c6580Sg != null) {
            c6580Sg.AlY();
        }
    }

    /* JADX INFO: renamed from: wN */
    protected boolean m58105wN() {
        try {
            return getIntent().getIntExtra("orientation_angle", 0) == 3;
        } catch (Exception e3) {
            YoT.YFl("TTAppOpenAdActivity", e3.getMessage());
            return false;
        }
    }
}
