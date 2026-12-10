package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.J5 */
/* JADX INFO: loaded from: classes2.dex */
public class C20074J5 extends AbstractC20987s5 {

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20551c2 f145452b;

    public C20074J5(@NonNull C20635f4 c20635f4) {
        this(c20635f4, C20219P0.m130902i().m130916m());
    }

    @VisibleForTesting
    C20074J5(@NonNull C20635f4 c20635f4, @NonNull C20551c2 c20551c2) {
        super(c20635f4);
        this.f145452b = c20551c2;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20852n5
    /* JADX INFO: renamed from: a */
    public boolean mo130021a(@NonNull C20766k0 c20766k0) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject;
        EnumC19944E0 enumC19944E0 = null;
        try {
            jSONObjectOptJSONObject = new JSONObject(c20766k0.m132433p()).optJSONObject("preloadInfo");
        } catch (Throwable unused) {
            jSONObjectOptJSONObject = null;
        }
        C20551c2 c20551c2 = this.f145452b;
        String strM133499e = C21166ym.m133499e(jSONObjectOptJSONObject, "trackingId");
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("additionalParams")) {
            jSONObject = null;
        } else {
            try {
                jSONObject = jSONObjectOptJSONObject.getJSONObject("additionalParams");
            } catch (Throwable unused2) {
                jSONObject = null;
            }
        }
        if (jSONObject == null) {
            jSONObject = jSONObject2;
        }
        boolean zM133481a = C21166ym.m133481a(jSONObjectOptJSONObject, "wasSet", false);
        boolean zM133481a2 = C21166ym.m133481a(jSONObjectOptJSONObject, "autoTracking", false);
        String strM133499e2 = C21166ym.m133499e(jSONObjectOptJSONObject, "source");
        EnumC19944E0[] enumC19944E0ArrValues = EnumC19944E0.values();
        for (int i3 = 0; i3 < 4; i3++) {
            EnumC19944E0 enumC19944E1 = enumC19944E0ArrValues[i3];
            if (Intrinsics.m151739e(enumC19944E1.m130201a(), strM133499e2)) {
                enumC19944E0 = enumC19944E1;
                break;
            }
        }
        c20551c2.m130053b(new C20133Le(strM133499e, jSONObject, zM133481a, zM133481a2, enumC19944E0 != null ? enumC19944E0 : EnumC19944E0.UNDEFINED));
        return false;
    }
}
