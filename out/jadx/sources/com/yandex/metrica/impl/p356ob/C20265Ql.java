package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ql */
/* JADX INFO: loaded from: classes8.dex */
public class C20265Ql implements InterfaceC20814ll {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20814ll
    @NonNull
    /* JADX INFO: renamed from: a */
    public JSONObject mo130848a(@NonNull Activity activity, long j3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ssh", new JSONArray().put(new JSONObject().put("si", new JSONObject().put("cn", activity.getClass().getName())).put(BidResponsedEx.KEY_CID, j3)));
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
