package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6508Sg;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.C6494vc;
import com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg;
import com.bytedance.sdk.openadsdk.component.reward.view.qsH;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.InterfaceC6741qO;
import com.bytedance.sdk.openadsdk.core.aIu;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.rkt;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg;
import com.bytedance.sdk.openadsdk.core.widget.DialogC6829Sg;
import com.bytedance.sdk.openadsdk.utils.C6958Ne;
import com.bytedance.sdk.openadsdk.utils.C6984tN;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.tN */
/* JADX INFO: loaded from: classes3.dex */
public class C6420tN extends AbstractC6421vc implements HandlerC6128bZ.YFl, InterfaceC6596Sg {
    private static String AlY;
    private static String DSW;

    /* JADX INFO: renamed from: GA */
    private static String f65526GA;

    /* JADX INFO: renamed from: vc */
    private static String f65527vc;

    /* JADX INFO: renamed from: wN */
    private static String f65528wN;

    /* JADX INFO: renamed from: EH */
    private int f65529EH;

    /* JADX INFO: renamed from: Sg */
    @Nullable
    protected AbstractC6491Sg f65530Sg;
    private String Wwa;
    protected final HandlerC6128bZ YFl;

    /* JADX INFO: renamed from: lG */
    private boolean f65531lG;
    private Bundle pDU;

    /* JADX INFO: renamed from: qO */
    private String f65532qO;
    private C6328Sg.wN rkt;

    /* JADX INFO: renamed from: tN */
    protected com.bytedance.sdk.openadsdk.component.reward.YFl.YFl f65533tN;

    public C6420tN(C6328Sg c6328Sg, Wwa wwa, int i3) {
        super(c6328Sg, wwa, i3);
        this.YFl = new HandlerC6128bZ(Looper.getMainLooper(), this);
        this.f65529EH = 0;
        YFl(wwa, this.pDU);
        try {
            rkt();
        } catch (Throwable th) {
            YoT.YFl("TTAD.EndCardScene", "onCreate: ", th);
            UZM();
        }
    }

    private JSONObject Cfr() {
        JSONObject jSONObject = new JSONObject();
        int iAIu = (int) this.f65533tN.VOe.aIu();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, this.f65533tN.f65809Sg.aIu());
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, this.f65533tN.f65809Sg.wXo());
            jSONObject.put("network", C6122EH.m57470tN(this.f65533tN.BPI));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int iMo59248GS = this.f65533tN.f65809Sg.mo59248GS();
            String strM60122tN = "unKnow";
            if (iMo59248GS == 2) {
                strM60122tN = Sco.m60106Sg();
            } else if (iMo59248GS == 1) {
                strM60122tN = Sco.m60122tN();
            }
            jSONObject.put("user_agent", strM60122tN);
            jSONObject.put("extra", this.f65533tN.f65809Sg.mo59254JB());
            jSONObject.put("media_extra", this.f65532qO);
            jSONObject.put("video_duration", this.f65533tN.f65809Sg.BPI().m55713H());
            jSONObject.put("play_start_ts", 0);
            jSONObject.put("play_end_ts", 0);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, iAIu);
            jSONObject.put("user_id", this.Wwa);
            jSONObject.put("trans_id", C6958Ne.YFl().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            YoT.YFl("TTAD.EndCardScene", "", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: Ne */
    private boolean m58206Ne() {
        if (this.f65533tN.f65829nc.get() && this.f65533tN.DSW) {
            return false;
        }
        if (this.qsH.YFl()) {
            return this.f65533tN.f65829nc.get();
        }
        return true;
    }

    private void Wwa() {
        if (this.f65531lG) {
            return;
        }
        this.f65531lG = true;
        this.f65530Sg.YFl(this.YoT);
        wXo();
    }

    private void YFl(Wwa wwa, Bundle bundle) {
        Activity activityM58212bZ = m58212bZ();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = new com.bytedance.sdk.openadsdk.component.reward.YFl.YFl(activityM58212bZ, this.YFl, wwa, this, 2);
        this.f65533tN = yFl;
        yFl.uGS = VOe().YFl();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65533tN;
        yFl2.f65811UT = this;
        yFl2.f65830pq = VOe().m58070lG();
        C6508Sg.YFl(this.f65533tN, activityM58212bZ.getIntent(), bundle);
        AbstractC6491Sg abstractC6491SgYFl = C6494vc.YFl(this.f65533tN);
        this.f65530Sg = abstractC6491SgYFl;
        this.f65533tN.Vmj = abstractC6491SgYFl;
        Objects.toString(this.f65530Sg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean YFl(final boolean z2, boolean z3) {
        if (!this.f65533tN.AlY || VOe().NjR().getBoolean("reward_verify", false) || VOe().m58066GA()) {
            return false;
        }
        if (!z3 && VOe().NjR().getBoolean("user_has_give_up_reward", false)) {
            return false;
        }
        if (!C6707lG.AlY().qsH(String.valueOf(this.f65533tN.f65834vc))) {
            if (!z3) {
                return false;
            }
            if (z2) {
                UZM();
                return true;
            }
        }
        this.f65533tN.aIu.set(true);
        if (z2) {
            this.f65533tN.UZM.pDU();
        }
        final DialogC6829Sg dialogC6829Sg = new DialogC6829Sg(this.f65533tN.f65810UI);
        this.f65530Sg.f65710GA = dialogC6829Sg;
        if (z2) {
            dialogC6829Sg.YFl(AlY).m59749Sg(f65528wN).m59750tN(f65527vc);
        } else {
            dialogC6829Sg.YFl(DSW).m59749Sg(f65526GA).m59750tN(f65527vc);
        }
        this.f65530Sg.f65710GA.YFl(new DialogC6829Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.tN.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.DialogC6829Sg.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo58165Sg() {
                dialogC6829Sg.dismiss();
                C6420tN.this.VOe().NjR().putBoolean("user_has_give_up_reward", true);
                C6420tN.this.f65533tN.aIu.set(false);
                C6420tN.this.f65533tN.UZM.m58521vc(Integer.MAX_VALUE);
                if (z2) {
                    if (C6711Ne.qsH(C6420tN.this.f65533tN.f65809Sg)) {
                        if (C6420tN.this.f65533tN.UZM.YFl()) {
                            C6420tN.this.f65533tN.UZM.YFl(5);
                            return;
                        } else {
                            C6420tN.this.f65533tN.f65828mn.qsH();
                            return;
                        }
                    }
                    C6420tN.this.f65533tN.dXO.m58467vc();
                    if (C6420tN.this.f65533tN.UZM.YFl()) {
                        C6420tN.this.f65533tN.UZM.YFl(4);
                    }
                    C6420tN.this.UZM();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.DialogC6829Sg.YFl
            public void YFl() {
                if (z2) {
                    C6420tN.this.f65533tN.UZM.m58524wN(1000);
                }
                dialogC6829Sg.dismiss();
                C6420tN.this.f65533tN.aIu.set(false);
            }
        }).show();
        return true;
    }

    private void rkt() {
        this.f65533tN.f65827mB.YFl(this.f65530Sg);
        this.f65530Sg.YFl(this, this.YFl);
        this.f65530Sg.m58340eT();
    }

    private void wXo() {
        final View viewMo58585nc = this.f65533tN.f65826lu.mo58585nc();
        if (viewMo58585nc != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.tN.1
                /* JADX WARN: Code duplicated, block: B:29:0x00e0  */
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    boolean zM58540wN;
                    if (C6420tN.this.f65533tN.f65828mn.m58436YI()) {
                        boolean zM58364GA = C6420tN.this.f65533tN.f65836zB.m58364GA();
                        C6420tN.this.f65533tN.f65828mn.m58453wN(zM58364GA);
                        C6420tN.this.f65533tN.f65826lu.mo58590wN(8);
                        View view2 = viewMo58585nc;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.p176wN.AlY) {
                            ((com.bytedance.sdk.openadsdk.core.p176wN.AlY) view2).setImageResource(C6133qO.AlY(C6420tN.this.f65533tN.BPI, "tt_close_btn"));
                        }
                        C6420tN.this.f65533tN.f65837zG.sendEmptyMessageDelayed(600, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        if (!Wwa.m59380tN(C6420tN.this.f65533tN.f65809Sg)) {
                            return;
                        }
                        if (Wwa.m59380tN(C6420tN.this.f65533tN.f65809Sg) && zM58364GA) {
                            return;
                        }
                    }
                    if (!C6420tN.this.f65533tN.f65809Sg.mo59340pE()) {
                        zM58540wN = false;
                    } else if (C6420tN.this.f65533tN.f65809Sg.mo59368yn()) {
                        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = C6420tN.this.f65533tN;
                        if (yFl.f65803GS != null) {
                            yFl.f65809Sg.mo59370zB(2);
                            zM58540wN = C6420tN.this.f65533tN.f65803GS.m58540wN();
                        } else {
                            zM58540wN = false;
                        }
                    } else if (C6420tN.this.f65533tN.f65809Sg.mo59257Ja() != 0 || C6420tN.this.f65533tN.f65828mn.m58441lG()) {
                        zM58540wN = false;
                    } else {
                        C6420tN.this.f65533tN.f65809Sg.mo59370zB(11);
                        if (C6420tN.this.f65533tN.f65828mn.AlY()) {
                            C6420tN.this.f65533tN.f65809Sg.mo59370zB(12);
                        }
                        try {
                            C6420tN.this.f65533tN.f65826lu.m58591lG();
                            zM58540wN = true;
                        } catch (Exception unused) {
                            zM58540wN = false;
                        }
                    }
                    if (zM58540wN) {
                        return;
                    }
                    C6420tN.this.f65533tN.f65828mn.m58429Ga();
                    C6420tN.this.f65533tN.f65836zB.m58366eT();
                    C6420tN.this.f65533tN.dXO.m58467vc();
                    if (C6711Ne.AlY(C6420tN.this.f65533tN.f65809Sg) && C6420tN.this.YFl(true, true)) {
                        return;
                    }
                    C6420tN.this.UZM();
                }
            };
            viewMo58585nc.setOnClickListener(onClickListener);
            viewMo58585nc.setTag(viewMo58585nc.getId(), onClickListener);
        }
        this.f65533tN.Sco.YFl(new InterfaceC6558Sg() { // from class: com.bytedance.sdk.openadsdk.activity.tN.2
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
                AbstractC6491Sg abstractC6491Sg = C6420tN.this.f65530Sg;
                if (abstractC6491Sg != null && abstractC6491Sg.AlY() != null) {
                    C6420tN.this.f65530Sg.AlY().YFl(C6420tN.this.f65533tN.f65820iY);
                }
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = C6420tN.this.f65533tN;
                yFl.f65820iY = !yFl.f65820iY;
                StringBuilder sb = new StringBuilder("will set is Mute ");
                sb.append(C6420tN.this.f65533tN.f65820iY);
                sb.append(" mLastVolume=");
                sb.append(C6420tN.this.f65533tN.f65830pq.YFl());
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = C6420tN.this.f65533tN;
                yFl2.VOe.m58478Sg(yFl2.f65820iY);
                if (!C6711Ne.m59218qO(C6420tN.this.f65533tN.f65809Sg) || C6420tN.this.f65533tN.f65829nc.get()) {
                    if (C6711Ne.DSW(C6420tN.this.f65533tN.f65809Sg)) {
                        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = C6420tN.this.f65533tN;
                        yFl3.f65830pq.YFl(yFl3.f65820iY, true);
                    }
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = C6420tN.this.f65533tN;
                    yFl4.f65828mn.AlY(yFl4.f65820iY);
                    Wwa wwa = C6420tN.this.f65533tN.f65809Sg;
                    if (wwa != null && wwa.mo59235Af() != null && C6420tN.this.f65533tN.f65809Sg.mo59235Af().YFl() != null) {
                        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl5 = C6420tN.this.f65533tN;
                        if (yFl5.VOe != null) {
                            if (yFl5.f65820iY) {
                                yFl5.f65809Sg.mo59235Af().YFl().qsH(C6420tN.this.f65533tN.VOe.DSW());
                            } else {
                                yFl5.f65809Sg.mo59235Af().YFl().NjR(C6420tN.this.f65533tN.VOe.DSW());
                            }
                        }
                    }
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl6 = C6420tN.this.f65533tN;
                    yFl6.UZM.m58522vc(yFl6.f65820iY);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg
            public void YFl(View view) {
                C6420tN c6420tN = C6420tN.this;
                if (c6420tN.YFl(C6711Ne.m59219tN(c6420tN.f65533tN.f65809Sg), false)) {
                    return;
                }
                if (C6711Ne.m59221wN(C6420tN.this.f65533tN.f65809Sg)) {
                    if (C6711Ne.m59217nc(C6420tN.this.f65533tN.f65809Sg)) {
                        C6420tN.this.f65533tN.UZM.m58514lG();
                        return;
                    }
                    View view2 = viewMo58585nc;
                    if (view2 != null) {
                        view2.performClick();
                        return;
                    } else {
                        C6420tN.this.UZM();
                        return;
                    }
                }
                if (C6711Ne.qsH(C6420tN.this.f65533tN.f65809Sg)) {
                    if (C6420tN.this.f65533tN.UZM.YFl()) {
                        C6420tN.this.f65533tN.UZM.YFl(5);
                        return;
                    } else {
                        C6420tN.this.f65533tN.f65828mn.qsH();
                        return;
                    }
                }
                if (!C6711Ne.Wwa(C6420tN.this.f65533tN.f65809Sg) && (!rkt.YFl(C6420tN.this.f65533tN.f65809Sg) || C6420tN.this.f65533tN.rkt.get())) {
                    C6420tN.this.UZM();
                    return;
                }
                if (!C6711Ne.qsH(C6420tN.this.f65533tN.f65809Sg) && C6420tN.this.f65533tN.UZM.YFl()) {
                    C6420tN.this.f65533tN.UZM.YFl(4);
                }
                C6420tN.this.UZM();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg
            /* JADX INFO: renamed from: tN */
            public void mo58060tN(View view) {
                C6420tN c6420tN = C6420tN.this;
                c6420tN.f65533tN.f65819hQ.YFl(c6420tN.f65530Sg);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public final void AlY() {
        dXO();
        this.f65533tN.f65809Sg.OPr();
        this.f65533tN.f65809Sg.YFl(true);
        if (Wwa.m59383wN(this.f65533tN.f65809Sg)) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65533tN;
            Wwa wwa = yFl.f65809Sg;
            C6247tN.m57908Sg(wwa, yFl.f65835wN, wwa.iyg());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    public final void AlY(Activity activity) {
        super.AlY(activity);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65533tN;
        if (yFl == null) {
            return;
        }
        yFl.f65828mn.m58444mn();
        C6984tN.YFl(activity, this.f65533tN.f65809Sg);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: EH */
    public void mo58196EH() {
        super.mo58196EH();
        AbstractC6491Sg abstractC6491Sg = this.f65530Sg;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.m58337Ne();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public final void NjR() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: Sg */
    public final void mo58199Sg(Activity activity) {
        AbstractC6491Sg abstractC6491Sg;
        super.mo58199Sg(activity);
        if (this.f65533tN == null || (abstractC6491Sg = this.f65530Sg) == null) {
            return;
        }
        abstractC6491Sg.mo58332lG();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65533tN;
        yFl.f65799Bh = true;
        yFl.f65804Ga.mo58374Sg(this.YFl);
        if (m58206Ne()) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65533tN;
            yFl2.Sco.YFl(yFl2.f65809Sg.Gnp());
        }
        this.f65533tN.f65826lu.mo58579EH();
        this.f65533tN.f65828mn.m58430Ne();
        this.f65533tN.UZM.m58508GA();
        if (this.f65530Sg.mo58342Sg()) {
            this.f65533tN.VOe.YFl(this.f65530Sg);
            this.f65533tN.VOe.YFl(false, this, this.f65529EH != 0);
        }
        this.f65529EH++;
        qsH qsh = this.f65533tN.f65813YI;
        if (qsh != null) {
            qsh.DSW();
        }
        this.f65533tN.f65804Ga.YFl(this.YFl);
        this.f65530Sg.mo58333qO();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    public final View YFl() {
        return this.f65533tN.f65827mB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(int i3) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    public final void YFl(Activity activity, Bundle bundle) {
        this.pDU = bundle;
        super.YFl(activity, bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    public void YFl(Activity activity, C6328Sg.wN wNVar) {
        super.YFl(activity, wNVar);
        this.rkt = wNVar;
        Intent intent = activity.getIntent();
        this.f65532qO = intent.getStringExtra("media_extra");
        this.Wwa = intent.getStringExtra("user_id");
        try {
            if (DSW == null) {
                DSW = C6133qO.YFl(this.f65533tN.BPI, "tt_reward_msg");
                AlY = C6133qO.YFl(this.f65533tN.BPI, "tt_msgPlayable");
                f65527vc = C6133qO.YFl(this.f65533tN.BPI, "tt_negtiveBtnBtnText");
                f65526GA = C6133qO.YFl(this.f65533tN.BPI, "tt_postiveBtnText");
                f65528wN = C6133qO.YFl(this.f65533tN.BPI, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            YoT.YFl("TTAD.EndCardScene", th.getMessage());
        }
        Wwa();
        qsH();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public final void YFl(Message message) {
        AbstractC6491Sg abstractC6491Sg = this.f65530Sg;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.YFl(message);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    public void YFl(AbstractC6421vc abstractC6421vc, AbstractC6421vc abstractC6421vc2, C6328Sg.wN wNVar) {
        super.YFl(abstractC6421vc, abstractC6421vc2, wNVar);
        if (abstractC6421vc != null || abstractC6421vc2 == this) {
            return;
        }
        if (C6711Ne.DSW(this.f65533tN.f65809Sg) || com.bytedance.sdk.openadsdk.aIu.YFl.YFl("ivrv_new_arch_endcard_view_add_at_first", 0) == 1) {
            VOe().YFl(YFl());
        }
        Wwa();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(boolean z2) {
        if (z2) {
            m58207tN();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public boolean YFl(long j3, boolean z2) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YoT() {
        m58207tN();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    protected String aIu() {
        return this.f65533tN.fIu;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: a_ */
    protected boolean mo58054a_() {
        return this.f65533tN.AlY;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: b_ */
    public String mo58055b_() {
        return this.f65533tN.f65835wN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    /* JADX INFO: renamed from: c_ */
    public void mo58056c_() {
        dXO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    /* JADX INFO: renamed from: eT */
    public final void mo58116eT() {
        if (!this.f65533tN.pDU.getAndSet(true) || C6711Ne.Wwa(this.f65533tN.f65809Sg)) {
            this.f65533tN.dXO.YFl();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: lG */
    public void mo58200lG() {
        super.mo58200lG();
        AbstractC6491Sg abstractC6491Sg = this.f65530Sg;
        if (abstractC6491Sg != null) {
            abstractC6491Sg.VOe();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    /* JADX INFO: renamed from: nc */
    public final View mo58118nc() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc, com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void pDU() {
        boolean z2 = false;
        boolean z3 = (1.0f - (this.f65533tN.UZM.m58509Sg() / ((float) this.f65533tN.f65809Sg.VJb()))) * 100.0f >= ((float) C6707lG.AlY().mo59630Ga(String.valueOf(this.f65533tN.f65834vc)).f66990vc);
        int iYFl = C6707lG.AlY().YFl(String.valueOf(this.f65533tN.f65834vc));
        if (iYFl == 0) {
            boolean zM59189wN = this.f65533tN.f65828mn.YoT().m59189wN();
            if (this.f65533tN.UZM.m58519tN()) {
                zM59189wN = true;
            }
            z2 = z3 && zM59189wN;
        } else if (iYFl == 1) {
            z2 = z3;
        }
        if (z2) {
            m58207tN();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: qO */
    public boolean mo58201qO() {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65533tN;
        return yFl != null && yFl.VOe.m58481bZ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public final void qsH() {
        if (VOe() == null) {
            return;
        }
        this.f65533tN.f65803GS.YFl(this.rkt.YFl.getBoolean("isSkip", false), this.rkt.YFl.getBoolean("force", false), this.rkt.YFl.getBoolean("isFromLandingPage", false), this.f65530Sg, this.rkt.f65352Sg);
    }

    /* JADX INFO: renamed from: tN */
    public void m58207tN() {
        if (VOe().NjR().getBoolean("reward_verify", false) || VOe().m58066GA()) {
            return;
        }
        VOe().NjR().putBoolean("reward_verify", true);
        if (C6707lG.AlY().rkt(String.valueOf(this.f65533tN.f65834vc))) {
            YFl(true, this.f65533tN.f65809Sg.wXo(), this.f65533tN.f65809Sg.aIu(), 0, "");
        } else {
            C6707lG.m59192tN().YFl(Cfr(), new InterfaceC6741qO.Sg() { // from class: com.bytedance.sdk.openadsdk.activity.tN.3
                @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.Sg
                public void YFl(int i3, String str) {
                    C6420tN.this.YFl(false, 0, "", i3, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.Sg
                public void YFl(aIu.C6673Sg c6673Sg) {
                    C6420tN.this.YFl(c6673Sg.f66442Sg, c6673Sg.f66443tN.YFl(), c6673Sg.f66443tN.m59412Sg(), 0, "");
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: tN */
    public void mo58058tN(Activity activity) {
        super.mo58058tN(activity);
        AbstractC6491Sg abstractC6491Sg = this.f65530Sg;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.wXo();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    /* JADX INFO: renamed from: vc */
    public final void mo58120vc() {
        m58210Ga();
    }

    /* JADX INFO: renamed from: wN */
    public void m58208wN() {
        AbstractC6491Sg abstractC6491Sg = this.f65530Sg;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.m58336Ga();
        this.f65533tN.f65803GS.m58535Sg();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: wN */
    public final void mo58203wN(Activity activity) {
        super.mo58203wN(activity);
        AbstractC6491Sg abstractC6491Sg = this.f65530Sg;
        if (abstractC6491Sg == null) {
            return;
        }
        abstractC6491Sg.aIu();
    }
}
