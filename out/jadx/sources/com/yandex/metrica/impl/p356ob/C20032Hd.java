package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Hd */
/* JADX INFO: loaded from: classes2.dex */
public class C20032Hd {
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20358Uf.a m130438a(@NonNull C20330Tc c20330Tc) {
        C20358Uf.a aVar = new C20358Uf.a();
        aVar.f146417b = c20330Tc.m131363f() == null ? aVar.f146417b : c20330Tc.m131363f().longValue();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        aVar.f146418c = timeUnit.toSeconds(c20330Tc.m131361d());
        aVar.f146421f = timeUnit.toSeconds(c20330Tc.m131360c());
        aVar.f146422g = c20330Tc.m131357b() == null ? 0 : C20579d2.m131903a(c20330Tc.m131357b());
        aVar.f146423h = c20330Tc.m131362e() == null ? 3 : C20579d2.m131904a(c20330Tc.m131362e());
        JSONArray jSONArrayM131351a = c20330Tc.m131351a();
        if (jSONArrayM131351a != null) {
            aVar.f146419d = C20579d2.m131913b(jSONArrayM131351a);
        }
        JSONArray jSONArrayM131364g = c20330Tc.m131364g();
        if (jSONArrayM131364g != null) {
            aVar.f146420e = C20579d2.m131910a(jSONArrayM131364g);
        }
        return aVar;
    }
}
