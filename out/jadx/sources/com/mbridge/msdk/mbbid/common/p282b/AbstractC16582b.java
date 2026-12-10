package com.mbridge.msdk.mbbid.common.p282b;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.same.net.C16423c;
import com.mbridge.msdk.foundation.same.net.C16425d;
import com.mbridge.msdk.foundation.same.net.p261a.C16420a;
import com.mbridge.msdk.foundation.same.net.p264d.C16426a;
import com.mbridge.msdk.foundation.same.net.p265e.C16428a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.tracker.network.C17152h;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbid.common.b.b */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC16582b extends C16423c<JSONObject> {

    /* JADX INFO: renamed from: a */
    private static final String f124001a = "b";

    public AbstractC16582b(String str, String str2) {
        this.unitId = str2;
        this.placementId = str;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo113426a(int i3, String str);

    /* JADX INFO: renamed from: a */
    public abstract void mo113427a(BidResponsedEx bidResponsedEx);

    @Override // com.mbridge.msdk.foundation.same.net.C16423c, com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onError(C16420a c16420a) {
        C16489af.m112967b(f124001a, "errorCode = " + c16420a.f123200a);
        mo113426a(c16420a.f123200a, C16428a.m112577a(c16420a));
    }

    @Override // com.mbridge.msdk.foundation.same.net.C16423c, com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onSuccess(C16425d<JSONObject> c16425d) {
        C16426a c16426a;
        super.onSuccess(c16425d);
        if (c16425d == null || (c16426a = c16425d.f123206b) == null) {
            return;
        }
        List<C17152h> list = c16426a.f123209b;
        JSONObject jSONObject = c16425d.f123207c;
        int iOptInt = jSONObject.optInt("status");
        if (200 != iOptInt) {
            mo113426a(iOptInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
            return;
        }
        BidResponsedEx bidResponsedEx = BidResponsedEx.parseBidResponsedEx(jSONObject.optJSONObject("data"), this.unitId);
        if (bidResponsedEx != null) {
            mo113427a(bidResponsedEx);
        } else {
            mo113426a(iOptInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
        }
    }
}
