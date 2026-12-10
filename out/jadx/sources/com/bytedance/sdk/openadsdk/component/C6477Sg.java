package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5987tN;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.component.NjR.C6472Sg;
import com.bytedance.sdk.openadsdk.component.YFl.C6479Sg;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.core.qsH.NjR;
import com.bytedance.sdk.openadsdk.core.qsH.qsH;
import com.json.C14170v8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.Sg */
/* JADX INFO: loaded from: classes4.dex */
public class C6477Sg extends C6577tN {

    /* JADX INFO: renamed from: eT */
    private boolean f65685eT;

    /* JADX INFO: renamed from: nc */
    private C6472Sg f65686nc;

    public C6477Sg(Activity activity, Wwa wwa, FrameLayout frameLayout, YFl yFl, int i3, boolean z2, com.bytedance.sdk.openadsdk.component.qsH.YFl yFl2) {
        super(activity, wwa, frameLayout, yFl, i3, z2, yFl2);
    }

    @Override // com.bytedance.sdk.openadsdk.component.C6577tN
    public int AlY() {
        return this.f65686nc.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.component.C6577tN
    /* JADX INFO: renamed from: Sg */
    public void mo58311Sg() {
        this.f65686nc.NjR();
    }

    @Override // com.bytedance.sdk.openadsdk.component.C6577tN
    public JSONObject YFl(JSONObject jSONObject) {
        return this.f65686nc.YFl(jSONObject, this.f66019Sg);
    }

    @Override // com.bytedance.sdk.openadsdk.component.C6577tN
    public void YFl() {
        NjR njRYFl = C6479Sg.YFl(this.f66019Sg, this.YFl, this.NjR, this.f65686nc);
        njRYFl.YFl(new C6639Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.component.Sg.2
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg.YFl
            public void YFl(View view, int i3) {
                C6477Sg.this.f66028wN.mo58109wN();
            }
        });
        this.f65686nc.setClickListener(njRYFl);
        qsH qshM58313Sg = C6479Sg.m58313Sg(this.f66019Sg, this.YFl, this.NjR, this.f65686nc);
        this.f65686nc.setClickCreativeListener(qshM58313Sg);
        qshM58313Sg.YFl(new C6639Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.component.Sg.3
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg.YFl
            public void YFl(View view, int i3) {
                C6477Sg.this.f66028wN.mo58109wN();
            }
        });
        this.f65686nc.setBackupListener(new InterfaceC5987tN() { // from class: com.bytedance.sdk.openadsdk.component.Sg.4
            @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5987tN
            public boolean YFl(ViewGroup viewGroup, int i3) {
                StringBuilder sb = new StringBuilder("isUseBackup() called with: view = [");
                sb.append(viewGroup);
                sb.append("], errCode = [");
                sb.append(i3);
                sb.append(C14170v8.i.f104248e);
                try {
                    ((C6766qO) viewGroup).YoT();
                    new com.bytedance.sdk.openadsdk.component.NjR.YFl(C6477Sg.this.YFl).YFl((C6766qO) C6477Sg.this.f65686nc);
                    return true;
                } catch (Exception e3) {
                    Log.e("AppOpenAdExpressManager", "", e3);
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.component.C6577tN
    public void YFl(int i3, int i4, boolean z2) {
        if (this.f65685eT) {
            super.YFl(i3, i4, z2);
        } else {
            this.f65686nc.setTime(String.valueOf(i3), i4, 0, z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.C6577tN
    public void YFl(ViewGroup viewGroup) {
        Pair<Float, Float> pairYFl = com.bytedance.sdk.openadsdk.core.qsH.YFl.YFl.YFl(this.YFl.getWindow(), this.DSW);
        C6472Sg c6472Sg = new C6472Sg(this.YFl, this.f66019Sg, new AdSlot.Builder().setCodeId(String.valueOf(this.f66019Sg.mo59319kU())).setExpressViewAcceptedSize(((Float) pairYFl.first).floatValue(), ((Float) pairYFl.second).floatValue()).build(), "open_ad");
        this.f65686nc = c6472Sg;
        c6472Sg.setTopListener(this.f66028wN);
        this.f65686nc.setExpressVideoListenerProxy(this.f66028wN);
        this.f65686nc.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.Sg.1
            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i3) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i3) {
                C6477Sg.this.f66028wN.AlY();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f3, float f4) {
                if (C6477Sg.this.f65686nc.m59579GA()) {
                    C6477Sg.this.f65685eT = true;
                    C6477Sg c6477Sg = C6477Sg.this;
                    C6477Sg.super.YFl((ViewGroup) c6477Sg.AlY);
                    C6477Sg.super.YFl();
                    C6477Sg.super.mo58311Sg();
                    return;
                }
                if (C6477Sg.this.f66019Sg.mo59293Zu()) {
                    C6477Sg.this.f66028wN.mo58108tN();
                    return;
                }
                C6477Sg c6477Sg2 = C6477Sg.this;
                if (!c6477Sg2.f66026tN) {
                    c6477Sg2.f66028wN.mo58108tN();
                } else if (c6477Sg2.YFl(c6477Sg2.f65686nc.getVideoFrameLayout())) {
                    C6477Sg.this.f66028wN.mo58108tN();
                } else {
                    C6477Sg.this.f66028wN.AlY();
                }
            }
        });
        this.f66019Sg.qsH(1);
        this.AlY.addView(this.f65686nc, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.bytedance.sdk.openadsdk.component.C6577tN
    /* JADX INFO: renamed from: tN */
    public void mo58312tN() {
        super.mo58312tN();
        C6472Sg c6472Sg = this.f65686nc;
        if (c6472Sg != null) {
            c6472Sg.m59582eT();
        }
    }
}
