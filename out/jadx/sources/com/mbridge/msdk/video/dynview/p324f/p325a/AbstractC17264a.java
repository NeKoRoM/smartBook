package com.mbridge.msdk.video.dynview.p324f.p325a;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.C16423c;
import com.mbridge.msdk.foundation.same.net.C16425d;
import com.mbridge.msdk.foundation.same.net.p261a.C16420a;
import com.mbridge.msdk.foundation.same.net.p264d.C16426a;
import com.mbridge.msdk.foundation.same.net.p265e.C16428a;
import com.mbridge.msdk.tracker.network.C17152h;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.f.a.a */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC17264a extends C16423c<JSONObject> {

    /* JADX INFO: renamed from: a */
    private int f126088a;

    /* JADX INFO: renamed from: b */
    private String f126089b;

    /* JADX INFO: renamed from: a */
    public abstract void mo115183a(int i3, String str);

    /* JADX INFO: renamed from: a */
    public abstract void mo115184a(List<C17152h> list, CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.foundation.same.net.C16423c, com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onError(C16420a c16420a) {
        mo115183a(c16420a.f123200a, C16428a.m112577a(c16420a));
    }

    @Override // com.mbridge.msdk.foundation.same.net.C16423c
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override // com.mbridge.msdk.foundation.same.net.C16423c, com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onSuccess(C16425d<JSONObject> c16425d) {
        C16426a c16426a;
        super.onSuccess(c16425d);
        if (c16425d == null || (c16426a = c16425d.f123206b) == null || this.f126088a != 0) {
            return;
        }
        List<C17152h> list = c16426a.f123209b;
        JSONObject jSONObject = c16425d.f123207c;
        int iOptInt = jSONObject.optInt("status");
        if (1 != iOptInt) {
            mo115183a(iOptInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
            return;
        }
        calcRequestTime(System.currentTimeMillis());
        CampaignUnit v5CampaignUnit = "v5".equals(jSONObject.optString("version")) ? AbstractC16378b.parseV5CampaignUnit(jSONObject.optJSONObject("data"), this.f126089b) : AbstractC16378b.parseCampaignUnit(jSONObject.optJSONObject("data"), this.f126089b);
        if (v5CampaignUnit != null && v5CampaignUnit.getAds() != null && v5CampaignUnit.getAds().size() > 0) {
            mo115184a(list, v5CampaignUnit);
            saveRequestTime(v5CampaignUnit.getAds().size());
        } else {
            String msg = v5CampaignUnit != null ? v5CampaignUnit.getMsg() : null;
            if (TextUtils.isEmpty(msg)) {
                msg = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
            }
            mo115183a(iOptInt, msg);
        }
    }
}
