package com.bytedance.sdk.openadsdk.AlY.YFl;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.YFl.GA */
/* JADX INFO: loaded from: classes.dex */
public class C6234GA implements InterfaceC6891Sg {

    /* JADX INFO: renamed from: Sg */
    private final boolean f64970Sg;
    private final com.bytedance.sdk.component.p129vc.YFl.p136vc.AlY YFl;

    public C6234GA(boolean z2, com.bytedance.sdk.component.p129vc.YFl.p136vc.AlY alY) {
        this.YFl = alY;
        this.f64970Sg = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
    @Nullable
    public InterfaceC6895tN getLogStats() throws Exception {
        int i3;
        if (this.YFl == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", this.f64970Sg);
        jSONObject.put("url", this.YFl.m57675Sg());
        int iAlY = this.YFl.AlY();
        if (iAlY <= 0) {
            iAlY = 0;
        }
        jSONObject.put("retry_times", iAlY);
        jSONObject.put("ad_id", this.YFl.m57682vc());
        jSONObject.put("track_type", this.YFl.m57683wN());
        if (!this.f64970Sg) {
            i3 = 4;
        } else if (this.YFl.m57679nc()) {
            i3 = 3;
        } else {
            i3 = this.YFl.AlY() <= 0 ? 1 : 2;
        }
        jSONObject.put("upload_scene", i3);
        String strDSW = this.YFl.DSW();
        if (!TextUtils.isEmpty(strDSW)) {
            JSONArray jSONArray = new JSONArray();
            for (String str : strDSW.split(StringUtils.COMMA)) {
                jSONArray.put(str);
            }
            jSONObject.put("error_code", jSONArray);
        }
        String strNjR = this.YFl.NjR();
        if (!TextUtils.isEmpty(strNjR)) {
            JSONArray jSONArray2 = new JSONArray();
            for (String str2 : strNjR.split(StringUtils.COMMA)) {
                jSONArray2.put(str2);
            }
            jSONObject.put("error_msg", jSONArray2);
        }
        return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("track_link_result").m59842Sg(jSONObject.toString());
    }
}
