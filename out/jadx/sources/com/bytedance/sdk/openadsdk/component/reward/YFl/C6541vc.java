package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.AbstractC6421vc;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.C6495wN;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.core.p168eT.C6700tN;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YFl.vc */
/* JADX INFO: loaded from: classes11.dex */
public class C6541vc {
    private final YFl YFl;

    public C6541vc(YFl yFl) {
        this.YFl = yFl;
    }

    public void YFl(float[] fArr, final InterfaceC6596Sg interfaceC6596Sg, final AbstractC6491Sg abstractC6491Sg) {
        AbstractC6421vc abstractC6421vc;
        com.bytedance.sdk.openadsdk.component.reward.view.qsH qsh;
        Arrays.toString(fArr);
        this.YFl.f65813YI.YFl(new AdSlot.Builder().setCodeId(String.valueOf(this.YFl.f65809Sg.mo59319kU())).setExpressViewAcceptedSize(fArr[0], fArr[1]).build());
        YFl yFl = this.YFl;
        pDU pdu = yFl.Sco;
        if (pdu != null && (qsh = yFl.f65813YI) != null) {
            pdu.YFl(qsh.YFl());
        }
        this.YFl.f65813YI.YFl(new com.bytedance.sdk.openadsdk.core.qsH.pDU() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.vc.1
            @Override // com.bytedance.sdk.openadsdk.core.qsH.pDU
            public int AlY() {
                if (C6541vc.this.YFl.f65813YI.m58596tN()) {
                    return 4;
                }
                if (C6541vc.this.YFl.f65813YI.AlY()) {
                    return 5;
                }
                if (C6541vc.this.YFl.VOe.m58492wN()) {
                    return 1;
                }
                if (C6541vc.this.YFl.VOe.m58479Sg()) {
                    return 2;
                }
                C6541vc.this.YFl.VOe.AlY();
                return 3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.qsH.pDU
            /* JADX INFO: renamed from: Sg */
            public void mo58301Sg() {
                if (C6541vc.this.YFl.f65826lu == null || C6541vc.this.YFl.f65826lu.mo58585nc() == null) {
                    return;
                }
                C6541vc.this.YFl.f65826lu.mo58585nc().performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.core.qsH.pDU
            /* JADX INFO: renamed from: Sg */
            public void mo58533Sg(int i3) {
                C6541vc.this.YFl.dGX = i3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.qsH.pDU
            public void YFl() {
                C6541vc.this.YFl.Sco.AlY();
            }

            @Override // com.bytedance.sdk.openadsdk.core.qsH.pDU
            public void YFl(int i3) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        C6541vc.this.YFl.VOe.m58480YI();
                        return;
                    }
                    if (i3 == 3) {
                        C6541vc.this.YFl.VOe.YFl(interfaceC6596Sg);
                        return;
                    } else if (i3 == 4) {
                        C6541vc.this.YFl.VOe.YoT();
                        return;
                    } else if (i3 != 5) {
                        return;
                    }
                }
                if (C6541vc.this.YFl.VOe.m58479Sg() || C6541vc.this.YFl.VOe.AlY()) {
                    return;
                }
                interfaceC6596Sg.YFl(0L, false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.qsH.pDU
            public void YFl(int i3, String str) {
                C6541vc.this.YFl.VOe.YFl(i3, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.qsH.pDU
            public void YFl(boolean z2) {
                if (C6541vc.this.YFl.f65820iY != z2) {
                    C6541vc.this.YFl.Sco.m58501wN();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qsH.pDU
            /* JADX INFO: renamed from: tN */
            public long mo58534tN() {
                return C6541vc.this.YFl.VOe.qsH();
            }

            @Override // com.bytedance.sdk.openadsdk.core.qsH.pDU
            /* JADX INFO: renamed from: wN */
            public void mo58304wN() {
                C6541vc.this.YFl.f65819hQ.YFl(abstractC6491Sg);
            }
        });
        this.YFl.f65813YI.YFl(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.vc.2
            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
                if (C6541vc.this.YFl == null || C6541vc.this.YFl.f65809Sg == null || !C6541vc.this.YFl.f65809Sg.mo59290ZS()) {
                    return;
                }
                interfaceC6596Sg.mo58056c_();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i3) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i3) {
                if (!C6541vc.this.YFl.f65809Sg.mo59270Pj()) {
                    C6541vc.this.YFl.f65828mn.YFl(true);
                    C6541vc.this.YFl.f65828mn.m58452wN();
                }
                C6541vc.this.YFl.f65813YI.m58598wN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.vc.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        abstractC6491Sg.YFl(false, false, false, 90);
                    }
                });
                C6541vc.this.YFl.f65826lu.mo58580GA();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f3, float f4) {
                if (C6711Ne.Wwa(C6541vc.this.YFl.f65809Sg)) {
                    return;
                }
                if (!C6541vc.this.YFl.f65809Sg.mo59270Pj()) {
                    if (C6541vc.this.YFl.f65813YI.qsH()) {
                        abstractC6491Sg.YFl(true);
                        C6541vc.this.YFl.VOe.AlY(false);
                    } else {
                        C6541vc.this.YFl.VOe.AlY(true);
                    }
                    C6541vc.this.YFl.f65826lu.YFl(8);
                    C6541vc.this.YFl.f65828mn.YFl(true);
                    C6541vc.this.YFl.f65828mn.m58452wN();
                    if (C6541vc.this.YFl.f65813YI.qsH()) {
                        C6541vc.this.YFl.f65813YI.m58592Sg().setBackgroundColor(-16777216);
                        abstractC6491Sg.YFl(C6541vc.this.YFl.f65826lu.mo58588vc());
                    } else if (C6541vc.this.YFl.f65809Sg.BPI() != null && abstractC6491Sg.YFl()) {
                        C6541vc.this.YFl.f65806Ld = true;
                    }
                }
                abstractC6491Sg.mo58338YI();
                if (abstractC6491Sg instanceof C6495wN) {
                    C6495wN.YFl(C6541vc.this.YFl.f65809Sg, C6541vc.this.YFl.f65813YI.qsH(), C6541vc.this.YFl.f65835wN);
                    if (!C6541vc.this.YFl.f65813YI.qsH()) {
                        C6541vc.this.YFl.f65815ZU.mo58120vc();
                    }
                }
                C6541vc.this.YFl.f65826lu.mo58580GA();
            }
        });
        YFl yFl2 = this.YFl;
        Activity activity = yFl2.f65810UI;
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = yFl2.f65809Sg;
        String str = yFl2.f65835wN;
        com.bytedance.sdk.openadsdk.core.qsH.NjR njR = new com.bytedance.sdk.openadsdk.core.qsH.NjR(activity, wwa, str, Sco.YFl(str)) { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.vc.3
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg, com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
            public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
                super.YFl(view, f3, f4, f5, f6, sparseArray, z2);
            }
        };
        njR.YFl(new C6639Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.vc.4
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg.YFl
            public void YFl(View view, int i3) {
                interfaceC6596Sg.mo58056c_();
            }
        });
        HashMap map = new HashMap();
        if (C6711Ne.Wwa(this.YFl.f65809Sg)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 1);
        }
        YFl yFl3 = this.YFl;
        if (yFl3.uGS && (abstractC6421vc = yFl3.f65811UT) != null) {
            map.put("ad_show_order", Integer.valueOf(abstractC6421vc.NjR + 1));
        }
        njR.YFl(map);
        YFl yFl4 = this.YFl;
        Activity activity2 = yFl4.f65810UI;
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa2 = yFl4.f65809Sg;
        String str2 = yFl4.f65835wN;
        com.bytedance.sdk.openadsdk.core.qsH.qsH qsh2 = new com.bytedance.sdk.openadsdk.core.qsH.qsH(activity2, wwa2, str2, Sco.YFl(str2)) { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.vc.5
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.YFl, com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg, com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
            public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
                HashMap map2 = new HashMap();
                map2.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(C6541vc.this.YFl.VOe.DSW()));
                YFl(map2);
                super.YFl(view, f3, f4, f5, f6, sparseArray, z2);
            }
        };
        qsh2.YFl(new C6639Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.vc.6
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg.YFl
            public void YFl(View view, int i3) {
                interfaceC6596Sg.mo58056c_();
            }
        });
        HashMap map2 = new HashMap();
        if (C6711Ne.Wwa(this.YFl.f65809Sg)) {
            map2.put("click_scence", 3);
        } else {
            map2.put("click_scence", 1);
        }
        qsh2.YFl(map2);
        this.YFl.f65813YI.YFl(njR, qsh2);
        FrameLayout.LayoutParams layoutParams = (this.YFl.f65809Sg.mo59270Pj() || C6700tN.YFl(this.YFl.f65809Sg.UZM())) ? new FrameLayout.LayoutParams(-1, -1) : new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.YFl.f65826lu.mo58588vc().addView(this.YFl.f65813YI.YFl(), layoutParams);
        if (!this.YFl.f65813YI.qsH()) {
            abstractC6491Sg.YFl(false);
        }
        this.YFl.f65813YI.m58594eT();
    }
}
