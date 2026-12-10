package com.bytedance.sdk.openadsdk.multipro.p179Sg;

import com.json.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class YFl {
    public boolean AlY;
    public long DSW;

    /* JADX INFO: renamed from: Sg */
    public boolean f67176Sg;
    public boolean YFl;

    /* JADX INFO: renamed from: tN */
    public boolean f67177tN;

    /* JADX INFO: renamed from: vc */
    public long f67178vc;

    /* JADX INFO: renamed from: wN */
    public long f67179wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.Sg.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes13.dex */
    public interface InterfaceC28313YFl {
        /* JADX INFO: renamed from: vc */
        YFl mo58018vc();
    }

    public static YFl YFl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        YFl yFl = new YFl();
        yFl.m59814Sg(jSONObject.optBoolean("isCompleted"));
        yFl.m59816tN(jSONObject.optBoolean("isFromVideoDetailPage"));
        yFl.AlY(jSONObject.optBoolean("isFromDetailPage"));
        yFl.YFl(jSONObject.optLong(IronSourceConstants.EVENTS_DURATION));
        yFl.m59813Sg(jSONObject.optLong("totalPlayDuration"));
        yFl.m59815tN(jSONObject.optLong("currentPlayPosition"));
        yFl.YFl(jSONObject.optBoolean("isAutoPlay"));
        return yFl;
    }

    public YFl AlY(boolean z2) {
        this.f67177tN = z2;
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m59813Sg(long j3) {
        this.f67178vc = j3;
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m59814Sg(boolean z2) {
        this.YFl = z2;
        return this;
    }

    public YFl YFl(long j3) {
        this.f67179wN = j3;
        return this;
    }

    public YFl YFl(boolean z2) {
        this.AlY = z2;
        return this;
    }

    public JSONObject YFl() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.YFl);
            jSONObject.put("isFromVideoDetailPage", this.f67176Sg);
            jSONObject.put("isFromDetailPage", this.f67177tN);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.f67179wN);
            jSONObject.put("totalPlayDuration", this.f67178vc);
            jSONObject.put("currentPlayPosition", this.DSW);
            jSONObject.put("isAutoPlay", this.AlY);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: tN */
    public YFl m59815tN(long j3) {
        this.DSW = j3;
        return this;
    }

    /* JADX INFO: renamed from: tN */
    public YFl m59816tN(boolean z2) {
        this.f67176Sg = z2;
        return this;
    }
}
