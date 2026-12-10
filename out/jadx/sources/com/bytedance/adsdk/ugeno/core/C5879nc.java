package com.bytedance.adsdk.ugeno.core;

import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.nc */
/* JADX INFO: loaded from: classes3.dex */
public class C5879nc {
    private C5879nc AlY;

    /* JADX INFO: renamed from: Sg */
    private int f63664Sg;
    private AbstractViewOnTouchListenerC5858Sg YFl;

    /* JADX INFO: renamed from: tN */
    private JSONObject f63665tN;

    /* JADX INFO: renamed from: wN */
    private C5879nc f63666wN;

    public C5879nc AlY() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public int m56595Sg() {
        return this.f63664Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56596Sg(C5879nc c5879nc) {
        this.f63666wN = c5879nc;
    }

    public AbstractViewOnTouchListenerC5858Sg YFl() {
        return this.YFl;
    }

    public void YFl(int i3) {
        this.f63664Sg = i3;
    }

    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
        this.YFl = abstractViewOnTouchListenerC5858Sg;
    }

    public void YFl(C5879nc c5879nc) {
        this.AlY = c5879nc;
    }

    public void YFl(JSONObject jSONObject) {
        this.f63665tN = jSONObject;
    }

    /* JADX INFO: renamed from: tN */
    public JSONObject m56597tN() {
        return this.f63665tN;
    }

    public String toString() {
        return "UGenEvent{mWidget=" + this.YFl + ", mEventType=" + this.f63664Sg + ", mEvent=" + this.f63665tN + '}';
    }
}
