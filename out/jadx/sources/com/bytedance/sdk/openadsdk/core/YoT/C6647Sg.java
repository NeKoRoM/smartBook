package com.bytedance.sdk.openadsdk.core.YoT;

import com.bytedance.sdk.openadsdk.core.YoT.p166Sg.C6649tN;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.Sg */
/* JADX INFO: loaded from: classes4.dex */
public class C6647Sg extends C6655tN {

    /* JADX INFO: renamed from: eT */
    private long f66351eT;

    /* JADX INFO: renamed from: nc */
    private long f66352nc;

    public C6647Sg(int i3, int i4, long j3, long j4, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl enumC28302YFl, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg enumC6659Sg, String str, List<C6649tN> list, List<C6649tN> list2, String str2) {
        super(i3, i4, enumC28302YFl, enumC6659Sg, str, list, list2, str2);
        this.f66352nc = j3;
        this.f66351eT = j4;
        this.NjR = "icon_click";
    }

    public static C6647Sg YFl(JSONObject jSONObject) {
        C6655tN c6655tNM59031Sg = C6655tN.m59031Sg(jSONObject);
        if (c6655tNM59031Sg == null) {
            return null;
        }
        return new C6647Sg(c6655tNM59031Sg.YFl, c6655tNM59031Sg.f66397Sg, jSONObject.optLong("offset", -1L), jSONObject.optLong(IronSourceConstants.EVENTS_DURATION, -1L), c6655tNM59031Sg.f66400tN, c6655tNM59031Sg.AlY, c6655tNM59031Sg.f66402wN, c6655tNM59031Sg.f66401vc, c6655tNM59031Sg.DSW, c6655tNM59031Sg.qsH);
    }

    @Override // com.bytedance.sdk.openadsdk.core.YoT.C6655tN
    public JSONObject YFl() throws JSONException {
        JSONObject jSONObjectYFl = super.YFl();
        if (jSONObjectYFl != null) {
            jSONObjectYFl.put("offset", this.f66352nc);
            jSONObjectYFl.put(IronSourceConstants.EVENTS_DURATION, this.f66351eT);
        }
        return jSONObjectYFl;
    }
}
