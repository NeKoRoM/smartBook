package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.R;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YFl.tN */
/* JADX INFO: loaded from: classes10.dex */
public class C6540tN {

    /* JADX INFO: renamed from: Sg */
    private com.bytedance.sdk.openadsdk.common.pDU f65886Sg;
    private final YFl YFl;

    /* JADX INFO: renamed from: tN */
    private TTAdDislikeToast f65887tN;

    public C6540tN(YFl yFl) {
        this.YFl = yFl;
    }

    /* JADX INFO: renamed from: Sg */
    private void m58529Sg(final AbstractC6491Sg abstractC6491Sg) {
        if (this.f65886Sg == null) {
            YFl yFl = this.YFl;
            com.bytedance.sdk.openadsdk.common.pDU pdu = new com.bytedance.sdk.openadsdk.common.pDU(yFl.f65810UI, yFl.f65809Sg);
            this.f65886Sg = pdu;
            pdu.setCallback(new com.bytedance.sdk.openadsdk.common.pDU.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.tN.1
                @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                /* JADX INFO: renamed from: Sg */
                public void mo58110Sg(View view) {
                    C6540tN.this.YFl.f65818eT.set(false);
                    if (C6540tN.this.YFl.VOe.f65859wN) {
                        if (C6540tN.this.YFl.f65813YI != null) {
                            C6540tN.this.YFl.f65813YI.YFl(0, true);
                        }
                    } else {
                        C6540tN.this.YFl.VOe.YFl(abstractC6491Sg);
                        if (C6540tN.this.YFl.VOe.AlY()) {
                            C6540tN.this.YFl.VOe.pDU();
                        }
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                public void YFl(View view) {
                    C6540tN.this.YFl.f65818eT.set(true);
                    String str = "landing_page";
                    if (!com.bytedance.sdk.openadsdk.core.model.rkt.m59483Sg(C6540tN.this.YFl.f65809Sg) && !com.bytedance.sdk.openadsdk.core.model.rkt.m59493tN(C6540tN.this.YFl.f65809Sg) && !com.bytedance.sdk.openadsdk.core.model.rkt.AlY(C6540tN.this.YFl.f65809Sg)) {
                        if (!C6540tN.this.YFl.f65829nc.get()) {
                            str = "video_player";
                        } else if (C6711Ne.m59213Sg(C6540tN.this.YFl.f65809Sg)) {
                            str = "playable";
                        } else if (!C6540tN.this.YFl.f65809Sg.Sco()) {
                            str = CampaignEx.JSON_NATIVE_VIDEO_ENDCARD;
                        }
                    }
                    C6540tN.this.f65886Sg.setDislikeSource(str);
                    if (C6540tN.this.YFl.VOe.f65859wN) {
                        if (C6540tN.this.YFl.f65813YI != null) {
                            C6540tN.this.YFl.f65813YI.YFl(8, false);
                        }
                    } else {
                        abstractC6491Sg.rkt();
                        if (C6540tN.this.YFl.VOe.m58479Sg()) {
                            C6540tN.this.YFl.VOe.m58473EH();
                        }
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                public void YFl(FilterWord filterWord) {
                    if (C6540tN.this.YFl.YoT.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    C6540tN.this.YFl.YoT.set(true);
                    C6540tN.this.m58530tN();
                }
            });
            ((FrameLayout) this.YFl.f65810UI.findViewById(R.id.content)).addView(this.f65886Sg);
        }
        if (this.f65887tN == null) {
            this.f65887tN = new TTAdDislikeToast(this.YFl.f65810UI);
            ((FrameLayout) this.YFl.f65810UI.findViewById(R.id.content)).addView(this.f65887tN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public void m58530tN() {
        this.f65887tN.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* JADX INFO: renamed from: Sg */
    public void m58532Sg() {
        TTAdDislikeToast tTAdDislikeToast = this.f65887tN;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.onDestroy();
        }
    }

    public void YFl() {
        TTAdDislikeToast tTAdDislikeToast = this.f65887tN;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.hide();
        }
    }

    public void YFl(AbstractC6491Sg abstractC6491Sg) {
        if (this.YFl.f65810UI.isFinishing()) {
            return;
        }
        if (this.YFl.YoT.get()) {
            this.f65887tN.show(TTAdDislikeToast.getDislikeTip());
            return;
        }
        if (this.f65886Sg == null) {
            try {
                m58529Sg(abstractC6491Sg);
            } catch (Throwable th) {
                ApmHelper.reportCustomError("initDislike error", "RewardFullDislikeManager", th);
            }
        }
        com.bytedance.sdk.openadsdk.common.pDU pdu = this.f65886Sg;
        if (pdu != null) {
            pdu.YFl();
        }
    }
}
