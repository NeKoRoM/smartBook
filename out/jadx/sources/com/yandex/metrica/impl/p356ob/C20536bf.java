package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bf */
/* JADX INFO: loaded from: classes12.dex */
public class C20536bf implements InterfaceC20646ff {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20646ff
    @Nullable
    /* JADX INFO: renamed from: a */
    public C20383Vf.d.a.b mo131293a(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        C20333Tf[] c20333TfArr;
        C20333Tf[] c20333TfArrM131913b;
        C20383Vf.d.a.b bVar = new C20383Vf.d.a.b();
        if (num != null) {
            bVar.f146561d = num.intValue();
        }
        if (str != null) {
            bVar.f146562e = str;
        }
        try {
            try {
                c20333TfArrM131913b = !TextUtils.isEmpty(str3) ? C20579d2.m131913b(new JSONArray(str3)) : null;
            } catch (Throwable unused) {
            }
            c20333TfArr = c20333TfArrM131913b;
        } catch (Throwable unused2) {
            c20333TfArr = new C20333Tf[]{C20579d2.m131911b(new JSONObject(str3))};
        }
        if (c20333TfArr != null) {
            bVar.f146559b = c20333TfArr;
        }
        if (!TextUtils.isEmpty(str2)) {
            C20408Wf[] c20408WfArrM131910a = new C20408Wf[0];
            try {
                c20408WfArrM131910a = C20579d2.m131910a(new JSONArray(str2));
            } catch (Throwable unused3) {
            }
            bVar.f146560c = c20408WfArrM131910a;
        }
        return bVar;
    }
}
