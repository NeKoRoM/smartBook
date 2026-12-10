package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Rl */
/* JADX INFO: loaded from: classes12.dex */
public class C20289Rl implements InterfaceC20760jl {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final List<C20414Wl> f146240a;

    public C20289Rl(@NonNull List<C20414Wl> list) {
        this.f146240a = list;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20760jl
    @NonNull
    /* JADX INFO: renamed from: a */
    public Object mo131261a(@NonNull C20015Gl c20015Gl, @NonNull C20115Kl c20115Kl, @NonNull C20542bl c20542bl, int i3) {
        JSONArray jSONArray = new JSONArray();
        if (this.f146240a.isEmpty()) {
            return jSONArray;
        }
        for (C20414Wl c20414Wl : this.f146240a) {
            C20414Wl.b bVarMo130222a = c20414Wl.mo130222a(c20542bl);
            int i4 = 0;
            if ((c20115Kl.f145555f || c20414Wl.mo130224a()) && (bVarMo130222a == null || !c20115Kl.f145558i)) {
                JSONObject jSONObjectM131573a = c20414Wl.m131573a(c20115Kl, bVarMo130222a);
                int length = jSONObjectM131573a.toString().getBytes().length + 1;
                int length2 = jSONArray.length();
                if (i3 + length <= c20115Kl.f145563n && length2 < c20115Kl.f145562m) {
                    jSONArray.put(jSONObjectM131573a);
                    i4 = length;
                }
            }
            i3 += i4;
        }
        return jSONArray;
    }
}
