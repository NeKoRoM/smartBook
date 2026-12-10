package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.AlY.DSW;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6250EH;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.YFl.p154tN.InterfaceC6314Sg;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6535lG;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg;
import com.bytedance.sdk.openadsdk.component.reward.view.C6568Sg;
import com.bytedance.sdk.openadsdk.core.C6679bZ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.VOe;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.rkt;
import com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.p189vc.C6988Sg;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT;
import com.bytedance.sdk.openadsdk.utils.aIu;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: loaded from: classes5.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    private static InterfaceC6314Sg YoT;

    /* JADX INFO: renamed from: GA */
    private boolean f65386GA;

    /* JADX INFO: renamed from: eT */
    private InterfaceC6314Sg f65387eT;

    private void AlY(int i3) {
        this.f65375Sg.Sco.YFl(null, String.format(C6133qO.YFl(C6707lG.YFl(), "tt_skip_ad_time_text"), Integer.valueOf(i3)));
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m58124Sg(Wwa wwa) {
        if (wwa == null) {
            return false;
        }
        return C6707lG.AlY().aIu(String.valueOf(this.f65375Sg.f65834vc));
    }

    private void YFl(final String str) {
        C6979mn.m60182tN(new qsH("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTFullScreenVideoActivity.this.m58115Sg(1).executeFullVideoCallback(TTFullScreenVideoActivity.this.f65375Sg.fIu, str);
                } catch (Throwable th) {
                    YoT.YFl("TTAD.FSVA", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    private boolean YFl(Wwa wwa) {
        return wwa == null || wwa.qjy() == 100.0f;
    }

    private void aIu() {
        if (this.qsH) {
            return;
        }
        this.qsH = true;
        aIu.YFl("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
        if (C6863Sg.m59812tN()) {
            YFl("onAdClose");
            return;
        }
        InterfaceC6314Sg interfaceC6314Sg = this.f65387eT;
        if (interfaceC6314Sg != null) {
            interfaceC6314Sg.mo58039Sg();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: qO */
    public void m58125qO() {
        aIu.YFl("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (C6863Sg.m59812tN()) {
            YFl("onAdVideoBarClick");
            return;
        }
        InterfaceC6314Sg interfaceC6314Sg = this.f65387eT;
        if (interfaceC6314Sg != null) {
            interfaceC6314Sg.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void AlY() {
        m58125qO();
        this.f65375Sg.f65809Sg.OPr();
        this.f65375Sg.f65809Sg.YFl(true);
        if (Wwa.m59383wN(this.f65375Sg.f65809Sg)) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
            Wwa wwa = yFl.f65809Sg;
            C6247tN.m57908Sg(wwa, yFl.f65835wN, wwa.iyg());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void YFl() {
        if (Wwa.m59383wN(this.f65375Sg.f65809Sg)) {
            this.f65375Sg.Sco.YFl(null, TTAdDislikeToast.getSkipText());
        } else {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
            if (yFl.f65832tN) {
                this.f65375Sg.Sco.YFl(null, TTAdDislikeToast.getSkipText());
            } else {
                yFl.Sco.YFl(null, "X");
            }
        }
        this.f65375Sg.Sco.m58502wN(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(int i3) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void YFl(@NonNull Intent intent) {
        super.YFl(intent);
        this.f65375Sg.Hjb = intent.getBooleanExtra("is_verity_playable", false);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(Bundle bundle) {
        if (!C6863Sg.m59812tN()) {
            this.f65387eT = C6679bZ.YFl().AlY();
        }
        if (this.f65387eT != null || bundle == null) {
            return;
        }
        this.f65387eT = YoT;
        YoT = null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(boolean z2) {
    }

    public boolean YFl(long j3, boolean z2) {
        DSW dsw = new DSW();
        dsw.YFl(System.currentTimeMillis(), 1.0f);
        AbstractC6491Sg abstractC6491Sg = this.f65378tN;
        if (abstractC6491Sg == null || !(abstractC6491Sg instanceof com.bytedance.sdk.openadsdk.component.reward.p157Sg.qsH)) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
            yFl.VOe.YFl(yFl.f65826lu.mo58588vc(), dsw);
        } else {
            this.f65375Sg.VOe.YFl(((com.bytedance.sdk.openadsdk.component.reward.p157Sg.qsH) abstractC6491Sg).Cfr(), dsw);
        }
        InterfaceC5494tN.YFl yFl2 = new InterfaceC5494tN.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.5
            boolean YFl;

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo55674Sg(long j4, int i3) {
                TTFullScreenVideoActivity.this.AlY.removeMessages(300);
                if (TTFullScreenVideoActivity.this.f65375Sg.VOe.m58479Sg()) {
                    TTFullScreenVideoActivity.this.m58114GA();
                    return;
                }
                TTFullScreenVideoActivity.this.f65375Sg.VOe.m58474GA();
                YoT.YFl("TTAD.FSVA", "fullscreen_interstitial_ad", "onError、、、、、、、、");
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (!tTFullScreenVideoActivity.f65375Sg.f65832tN) {
                    tTFullScreenVideoActivity.finish();
                    return;
                }
                tTFullScreenVideoActivity.YFl(false, true, 3);
                C6535lG c6535lG = TTFullScreenVideoActivity.this.f65375Sg.VOe;
                c6535lG.YFl(1 ^ (c6535lG.m58475Ga() ? 1 : 0), 2);
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl() {
                TTFullScreenVideoActivity.this.AlY.removeMessages(300);
                TTFullScreenVideoActivity.this.m58113EH();
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (tTFullScreenVideoActivity.f65375Sg.f65832tN) {
                    tTFullScreenVideoActivity.YFl(false, true, 6);
                } else {
                    tTFullScreenVideoActivity.finish();
                }
                C6535lG c6535lG = TTFullScreenVideoActivity.this.f65375Sg.VOe;
                c6535lG.YFl(!c6535lG.m58475Ga() ? 1 : 0, 1 ^ (TTFullScreenVideoActivity.this.f65375Sg.VOe.m58475Ga() ? 1 : 0));
                TTFullScreenVideoActivity.this.f65375Sg.VOe.m58474GA();
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl(long j4, int i3) {
                InterfaceC6975eT interfaceC6975eT;
                if (this.YFl) {
                    return;
                }
                this.YFl = true;
                TTFullScreenVideoActivity.this.AlY.removeMessages(300);
                TTFullScreenVideoActivity.this.m58113EH();
                TTFullScreenVideoActivity.this.f65375Sg.VOe.YFl(j4, j4);
                TTFullScreenVideoActivity.this.f65375Sg.f65831qO.set(true);
                if (TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.rkt() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = TTFullScreenVideoActivity.this.f65375Sg;
                    if (yFl3.f65832tN) {
                        yFl3.f65816bZ.m58351tN().AlY();
                        com.bytedance.sdk.openadsdk.utils.YoT.m60144Sg();
                    }
                }
                if (TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.QGo()) {
                    TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.mo59370zB(1);
                    TTFullScreenVideoActivity.this.f65375Sg.f65826lu.m58591lG();
                }
                if (TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.rkt() == 21 && !TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.AlY()) {
                    TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.mo59279Sg(true);
                    TTFullScreenVideoActivity.this.f65375Sg.f65826lu.m58591lG();
                }
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = TTFullScreenVideoActivity.this.f65375Sg;
                if (!yFl4.f65832tN) {
                    if (yFl4.f65809Sg.Xns()) {
                        TTFullScreenVideoActivity.this.f65375Sg.Sco.m58498tN();
                        return;
                    }
                    if (!Wwa.m59383wN(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg)) {
                        TTFullScreenVideoActivity.this.f65375Sg.VOe.YFl("skip", true);
                    }
                    TTFullScreenVideoActivity.this.finish();
                    return;
                }
                if (yFl4.f65809Sg.Xns()) {
                    TTFullScreenVideoActivity.this.f65375Sg.Sco.m58498tN();
                    return;
                }
                TTFullScreenVideoActivity.this.YFl(false, 5);
                if (rkt.m59483Sg(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg) && (interfaceC6975eT = TTFullScreenVideoActivity.this.f65375Sg.f65800Bn) != null) {
                    interfaceC6975eT.YFl(0L);
                }
                if (Wwa.m59383wN(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg)) {
                    return;
                }
                TTFullScreenVideoActivity.this.f65375Sg.VOe.YFl("skip", true);
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl(long j4, long j5) {
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = TTFullScreenVideoActivity.this.f65375Sg;
                if (!yFl3.f65799Bh && yFl3.VOe.m58479Sg()) {
                    TTFullScreenVideoActivity.this.f65375Sg.VOe.m58473EH();
                }
                if (TTFullScreenVideoActivity.this.f65375Sg.f65829nc.get()) {
                    return;
                }
                TTFullScreenVideoActivity.this.AlY.removeMessages(300);
                if (j4 != TTFullScreenVideoActivity.this.f65375Sg.VOe.qsH()) {
                    TTFullScreenVideoActivity.this.m58113EH();
                }
                TTFullScreenVideoActivity.this.f65375Sg.VOe.YFl(j4, j5);
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                long j6 = j4 / 1000;
                tTFullScreenVideoActivity.f65379vc = (int) (tTFullScreenVideoActivity.f65375Sg.VOe.dXO() - j6);
                int i3 = (int) j6;
                if ((TTFullScreenVideoActivity.this.f65375Sg.aIu.get() || TTFullScreenVideoActivity.this.f65375Sg.f65818eT.get()) && TTFullScreenVideoActivity.this.f65375Sg.VOe.m58479Sg()) {
                    TTFullScreenVideoActivity.this.f65375Sg.VOe.m58473EH();
                }
                TTFullScreenVideoActivity.this.m58126tN(i3);
                TTFullScreenVideoActivity tTFullScreenVideoActivity2 = TTFullScreenVideoActivity.this;
                int i4 = tTFullScreenVideoActivity2.f65379vc;
                if (i4 >= 0) {
                    tTFullScreenVideoActivity2.f65375Sg.Sco.YFl(String.valueOf(i4), null);
                }
            }
        };
        this.f65375Sg.VOe.YFl(yFl2);
        rkt rktVar = this.f65375Sg.f65826lu.f65960EH;
        if (rktVar != null) {
            rktVar.YFl(yFl2);
        }
        return this.f65375Sg.VOe.YFl(j3, z2, null, this.f65378tN);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    /* JADX INFO: renamed from: c_ */
    public void mo58056c_() {
        if (this.f65375Sg.f65809Sg.qjy() != 100.0f) {
            this.f65386GA = true;
        }
        m58125qO();
    }

    protected void finalize() throws Throwable {
        super.finalize();
        YoT = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.f65375Sg != null) {
            C6988Sg.YFl().YFl("videoForceBreak", this.f65375Sg.f65809Sg);
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
            yFl.UZM.YFl(yFl.Hjb);
        }
        try {
            aIu();
        } catch (Exception unused) {
        }
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* JADX INFO: renamed from: lG */
    public boolean mo58117lG() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
        if (yFl == null || Wwa.m59383wN(yFl.f65809Sg)) {
            return;
        }
        C5500Sg c5500SgBPI = this.f65375Sg.f65809Sg.BPI();
        if (c5500SgBPI == null) {
            C5500Sg c5500Sg = new C5500Sg();
            c5500Sg.m55735p(10.0d);
            this.f65375Sg.f65809Sg.YFl(c5500Sg);
        } else if (c5500SgBPI.m55713H() <= 0.0d) {
            c5500SgBPI.m55735p(10.0d);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        aIu();
        if (C6863Sg.m59812tN()) {
            YFl("recycleRes");
        }
        this.f65387eT = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        C6568Sg c6568SgYFl;
        super.onResume();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
        if (yFl == null || (c6568SgYFl = yFl.f65813YI.YFl()) == null) {
            return;
        }
        c6568SgYFl.setJsbLandingPageOpenListener(new InterfaceC6844vc() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc
            public void YFl() {
                TTFullScreenVideoActivity.this.m58125qO();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        YoT = this.f65387eT;
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
        if (yFl == null || !m58124Sg(yFl.f65809Sg) || YFl(this.f65375Sg.f65809Sg)) {
            return;
        }
        if (this.f65386GA) {
            this.f65386GA = false;
            finish();
        } else if (this.f65375Sg.f65828mn.m58454zB()) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void pDU() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void rkt() {
        final View viewMo58585nc = this.f65375Sg.f65826lu.mo58585nc();
        if (viewMo58585nc != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.3
                /* JADX WARN: Code duplicated, block: B:31:0x00eb  */
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    boolean zM58540wN;
                    if (TTFullScreenVideoActivity.this.f65375Sg.f65828mn.m58436YI() && TTFullScreenVideoActivity.this.f65375Sg.f65829nc.get()) {
                        boolean zM58364GA = TTFullScreenVideoActivity.this.f65375Sg.f65836zB.m58364GA();
                        TTFullScreenVideoActivity.this.f65375Sg.f65828mn.m58453wN(zM58364GA);
                        TTFullScreenVideoActivity.this.f65375Sg.f65826lu.mo58590wN(8);
                        View view2 = viewMo58585nc;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.p176wN.AlY) {
                            ((com.bytedance.sdk.openadsdk.core.p176wN.AlY) view2).setImageResource(C6133qO.AlY(TTFullScreenVideoActivity.this.f65375Sg.BPI, "tt_close_btn"));
                        }
                        TTFullScreenVideoActivity.this.f65375Sg.f65837zG.sendEmptyMessageDelayed(600, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        if (!Wwa.m59380tN(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg)) {
                            return;
                        }
                        if (Wwa.m59380tN(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg) && zM58364GA) {
                            return;
                        }
                    }
                    if (!TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.mo59340pE()) {
                        zM58540wN = false;
                    } else if (TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.mo59368yn()) {
                        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = TTFullScreenVideoActivity.this.f65375Sg;
                        if (yFl.f65803GS != null) {
                            yFl.f65809Sg.mo59370zB(2);
                            zM58540wN = TTFullScreenVideoActivity.this.f65375Sg.f65803GS.m58540wN();
                        } else {
                            zM58540wN = false;
                        }
                    } else if (TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.mo59257Ja() != 0 || TTFullScreenVideoActivity.this.f65375Sg.f65828mn.m58441lG()) {
                        zM58540wN = false;
                    } else {
                        TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.mo59370zB(11);
                        if (TTFullScreenVideoActivity.this.f65375Sg.f65828mn.AlY()) {
                            TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.mo59370zB(12);
                        }
                        try {
                            TTFullScreenVideoActivity.this.f65375Sg.f65826lu.m58591lG();
                            zM58540wN = true;
                        } catch (Exception unused) {
                            zM58540wN = false;
                        }
                    }
                    if (zM58540wN) {
                        return;
                    }
                    TTFullScreenVideoActivity.this.f65375Sg.f65828mn.m58429Ga();
                    TTFullScreenVideoActivity.this.f65375Sg.f65836zB.m58366eT();
                    TTFullScreenVideoActivity.this.f65375Sg.dXO.m58467vc();
                    TTFullScreenVideoActivity.this.finish();
                }
            };
            viewMo58585nc.setOnClickListener(onClickListener);
            viewMo58585nc.setTag(viewMo58585nc.getId(), onClickListener);
        }
        this.f65375Sg.Sco.YFl(new InterfaceC6558Sg() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg
            public void AlY(View view) {
                View view2 = viewMo58585nc;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg
            /* JADX INFO: renamed from: Sg */
            public void mo58059Sg(View view) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = tTFullScreenVideoActivity.f65375Sg;
                yFl.f65820iY = !yFl.f65820iY;
                AbstractC6491Sg abstractC6491Sg = tTFullScreenVideoActivity.f65378tN;
                if (abstractC6491Sg != null && abstractC6491Sg.AlY() != null) {
                    TTFullScreenVideoActivity.this.f65378tN.AlY().YFl(TTFullScreenVideoActivity.this.f65375Sg.f65820iY);
                }
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = TTFullScreenVideoActivity.this.f65375Sg;
                yFl2.VOe.m58478Sg(yFl2.f65820iY);
                if (!C6711Ne.m59218qO(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg) || TTFullScreenVideoActivity.this.f65375Sg.f65829nc.get()) {
                    if (C6711Ne.DSW(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg)) {
                        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = TTFullScreenVideoActivity.this.f65375Sg;
                        yFl3.f65830pq.YFl(yFl3.f65820iY, true);
                    }
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = TTFullScreenVideoActivity.this.f65375Sg;
                    yFl4.f65828mn.AlY(yFl4.f65820iY);
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl5 = TTFullScreenVideoActivity.this.f65375Sg;
                    yFl5.UZM.m58522vc(yFl5.f65820iY);
                    Wwa wwa = TTFullScreenVideoActivity.this.f65375Sg.f65809Sg;
                    if (wwa == null || wwa.mo59235Af() == null || TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.mo59235Af().YFl() == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl6 = TTFullScreenVideoActivity.this.f65375Sg;
                    if (yFl6.VOe != null) {
                        if (yFl6.f65820iY) {
                            yFl6.f65809Sg.mo59235Af().YFl().qsH(TTFullScreenVideoActivity.this.f65375Sg.VOe.DSW());
                        } else {
                            yFl6.f65809Sg.mo59235Af().YFl().NjR(TTFullScreenVideoActivity.this.f65375Sg.VOe.DSW());
                        }
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg
            public void YFl(View view) {
                if (C6711Ne.m59220vc(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg) || (C6711Ne.m59221wN(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg) && TTFullScreenVideoActivity.this.f65375Sg.UZM.qsH(com.bytedance.sdk.openadsdk.component.reward.YFl.qsH.f65878Sg))) {
                    if (C6711Ne.m59217nc(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg)) {
                        TTFullScreenVideoActivity.this.f65375Sg.UZM.m58514lG();
                        return;
                    }
                    View view2 = viewMo58585nc;
                    if (view2 != null) {
                        view2.performClick();
                        return;
                    } else {
                        TTFullScreenVideoActivity.this.finish();
                        return;
                    }
                }
                if (C6711Ne.qsH(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg) && (C6711Ne.Wwa(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg) || TTFullScreenVideoActivity.this.f65375Sg.f65829nc.get())) {
                    if (TTFullScreenVideoActivity.this.f65375Sg.UZM.YFl()) {
                        TTFullScreenVideoActivity.this.f65375Sg.UZM.YFl(5);
                        return;
                    } else {
                        TTFullScreenVideoActivity.this.f65375Sg.f65828mn.qsH();
                        return;
                    }
                }
                if (C6711Ne.Wwa(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg) || (rkt.YFl(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg) && !TTFullScreenVideoActivity.this.f65375Sg.rkt.get())) {
                    if (!C6711Ne.qsH(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg) && TTFullScreenVideoActivity.this.f65375Sg.UZM.YFl()) {
                        TTFullScreenVideoActivity.this.f65375Sg.UZM.YFl(4);
                    }
                    TTFullScreenVideoActivity.this.finish();
                    return;
                }
                if (TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.fcp()) {
                    if (TTFullScreenVideoActivity.this.f65375Sg.f65826lu.mo58584eT() != null) {
                        TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.mo59370zB(2);
                        TTFullScreenVideoActivity.this.f65375Sg.f65826lu.m58591lG();
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = TTFullScreenVideoActivity.this.f65375Sg;
                if (!yFl.f65832tN && yFl.f65809Sg.mo59340pE() && !TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.mo59368yn()) {
                    TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.mo59370zB(13);
                    try {
                        TTFullScreenVideoActivity.this.f65375Sg.f65826lu.m58591lG();
                        return;
                    } catch (Exception unused) {
                    }
                }
                C6250EH.YFl yFl2 = new C6250EH.YFl();
                yFl2.YFl(TTFullScreenVideoActivity.this.f65375Sg.VOe.DSW());
                yFl2.m57933tN(TTFullScreenVideoActivity.this.f65375Sg.VOe.m58488qO());
                yFl2.m57928Sg(TTFullScreenVideoActivity.this.f65375Sg.VOe.m58482eT());
                yFl2.m57932tN(3);
                yFl2.AlY(TTFullScreenVideoActivity.this.f65375Sg.VOe.Wwa());
                com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl(TTFullScreenVideoActivity.this.f65375Sg.VOe.m58489tN(), yFl2, TTFullScreenVideoActivity.this.f65375Sg.VOe.YFl());
                VOe.m58968tN(TTFullScreenVideoActivity.this.f65375Sg.f65834vc);
                TTFullScreenVideoActivity.this.f65375Sg.VOe.YFl("skip", false);
                TTFullScreenVideoActivity.this.f65375Sg.Sco.AlY(false);
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (tTFullScreenVideoActivity.f65375Sg.f65832tN) {
                    tTFullScreenVideoActivity.YFl(true, 4);
                } else {
                    tTFullScreenVideoActivity.finish();
                }
                Wwa wwa = TTFullScreenVideoActivity.this.f65375Sg.f65809Sg;
                if (wwa != null && wwa.mo59235Af() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = TTFullScreenVideoActivity.this.f65375Sg;
                    if (yFl3.VOe != null) {
                        yFl3.f65809Sg.mo59235Af().YFl().m58991vc(TTFullScreenVideoActivity.this.f65375Sg.VOe.DSW());
                        TTFullScreenVideoActivity.this.f65375Sg.f65809Sg.mo59235Af().YFl().m58993wN(TTFullScreenVideoActivity.this.f65375Sg.VOe.DSW());
                    }
                }
                C6287wN.YFl(TTFullScreenVideoActivity.this.f65375Sg.f65809Sg, 5);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg
            /* JADX INFO: renamed from: tN */
            public void mo58060tN(View view) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                tTFullScreenVideoActivity.f65375Sg.f65819hQ.YFl(tTFullScreenVideoActivity.f65378tN);
            }
        });
    }

    /* JADX INFO: renamed from: tN */
    protected void m58126tN(int i3) {
        int iMo59674qO = C6707lG.AlY().mo59674qO(String.valueOf(this.f65375Sg.f65834vc));
        if (!C6707lG.AlY().mo59681vc(String.valueOf(this.f65375Sg.f65834vc)) || (!Wwa.m59383wN(this.f65375Sg.f65809Sg) && !this.f65375Sg.f65832tN)) {
            if (i3 >= iMo59674qO) {
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
                if (!yFl.f65821ib) {
                    yFl.YFl(true);
                }
                YFl();
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65375Sg;
        if (!yFl2.f65821ib) {
            yFl2.YFl(true);
        }
        if (i3 > iMo59674qO) {
            YFl();
        } else {
            AlY(iMo59674qO - i3);
            this.f65375Sg.Sco.m58502wN(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* JADX INFO: renamed from: wN */
    protected void mo58121wN() {
        if (C6863Sg.m59812tN()) {
            YFl("onAdShow");
        } else {
            InterfaceC6314Sg interfaceC6314Sg = this.f65387eT;
            if (interfaceC6314Sg != null) {
                interfaceC6314Sg.YFl();
            }
        }
        if (Wwa()) {
            this.f65375Sg.f65813YI.m58595nc();
        }
    }
}
