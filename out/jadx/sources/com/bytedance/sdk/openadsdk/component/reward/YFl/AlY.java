package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AlY {
    private boolean AlY;

    /* JADX INFO: renamed from: Sg */
    private final com.bytedance.sdk.openadsdk.core.model.Wwa f65722Sg;
    InterfaceC6291vc YFl;

    /* JADX INFO: renamed from: tN */
    private final String f65723tN;

    /* JADX INFO: renamed from: wN */
    private final com.bytedance.sdk.openadsdk.component.reward.YFl.YFl f65724wN;

    public interface YFl {
        void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, int i3, int i4, int i5);

        void YFl(String str, JSONObject jSONObject);
    }

    public AlY(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        this.f65724wN = yFl;
        this.f65722Sg = yFl.f65809Sg;
        this.f65723tN = yFl.f65835wN;
    }

    private void AlY() {
        if (!C6863Sg.m59812tN() && this.f65722Sg.mo59320ko() == 4) {
            this.YFl = com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW.YFl(this.f65724wN.BPI, this.f65722Sg, this.f65723tN);
        }
        if (this.YFl == null) {
            this.YFl = com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW.YFl(this.f65724wN.f65810UI, this.f65722Sg, this.f65723tN);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58350Sg() {
        InterfaceC6291vc interfaceC6291vc = this.YFl;
        if (interfaceC6291vc != null) {
            interfaceC6291vc.AlY();
        }
    }

    public void YFl() {
        if (this.AlY) {
            return;
        }
        this.AlY = true;
        AlY();
    }

    public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, int i3, int i4, int i5, YFl yFl) {
        if (this.YFl == null) {
            yFl.YFl(view, f3, f4, f5, f6, sparseArray, i3, i4, i5);
            return;
        }
        int id = view.getId();
        if (id == C6956GA.f67508wN) {
            yFl.YFl("click_play_star_level", null);
            return;
        }
        if (id == C6956GA.AlY) {
            yFl.YFl("click_play_star_nums", null);
        } else if (id == C6956GA.f67505tN) {
            yFl.YFl("click_play_source", null);
        } else if (id == C6956GA.f67458Sg) {
            yFl.YFl("click_play_logo", null);
        }
    }

    /* JADX INFO: renamed from: tN */
    public InterfaceC6291vc m58351tN() {
        return this.YFl;
    }
}
