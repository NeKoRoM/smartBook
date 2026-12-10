package com.mbridge.msdk.foundation.same.net.p266f;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.same.net.C16423c;
import com.mbridge.msdk.foundation.same.net.C16425d;
import com.mbridge.msdk.foundation.same.net.p261a.C16420a;
import com.mbridge.msdk.foundation.same.net.p264d.C16426a;
import com.mbridge.msdk.foundation.same.net.p265e.C16428a;
import com.mbridge.msdk.foundation.tools.C16489af;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.f.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC16435d extends C16423c<JSONObject> {

    /* JADX INFO: renamed from: a */
    private static final String f123295a = "d";

    /* JADX INFO: renamed from: a */
    private void m112600a(C16425d<JSONObject> c16425d) {
        JSONObject jSONObject = c16425d.f123207c;
        if (jSONObject == null) {
            mo111516a("response result is null");
            return;
        }
        int iOptInt = jSONObject.optInt("status", -9999);
        if (iOptInt == -9999) {
            mo111517a(c16425d.f123207c);
            return;
        }
        if (iOptInt == 1 || iOptInt == 200) {
            mo111517a(c16425d.f123207c.optJSONObject("data"));
            return;
        }
        String strOptString = c16425d.f123207c.optString(NotificationCompat.CATEGORY_MESSAGE);
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = "error message is null";
        }
        mo111516a(strOptString);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo111516a(String str);

    /* JADX INFO: renamed from: a */
    public abstract void mo111517a(JSONObject jSONObject);

    @Override // com.mbridge.msdk.foundation.same.net.C16423c, com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onError(C16420a c16420a) {
        C16489af.m112967b(f123295a, "errorCode = " + c16420a.f123200a);
        mo111516a(C16428a.m112577a(c16420a));
    }

    @Override // com.mbridge.msdk.foundation.same.net.C16423c, com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onSuccess(C16425d<JSONObject> c16425d) {
        if (c16425d == null) {
            mo111516a("response is null");
            return;
        }
        super.onSuccess(c16425d);
        C16426a c16426a = c16425d.f123206b;
        if (c16426a == null) {
            m112600a(c16425d);
        } else if (c16426a.f123211d == 204) {
            mo111517a(new JSONObject());
        } else {
            m112600a(c16425d);
        }
    }
}
