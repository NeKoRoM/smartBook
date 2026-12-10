package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.json.C12918ad;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nl */
/* JADX INFO: loaded from: classes14.dex */
public class C20190Nl implements InterfaceC20814ll {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20814ll
    @NonNull
    /* JADX INFO: renamed from: a */
    public JSONObject mo130848a(@NonNull Activity activity, long j3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C12918ad.f95408L0, activity.getClass().getName()).put(BidResponsedEx.KEY_CID, j3);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
