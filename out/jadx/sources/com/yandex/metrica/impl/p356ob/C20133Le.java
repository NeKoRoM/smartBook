package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Le */
/* JADX INFO: loaded from: classes9.dex */
public class C20133Le implements InterfaceC19969F0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final String f145596a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final JSONObject f145597b;

    /* JADX INFO: renamed from: c */
    public final boolean f145598c;

    /* JADX INFO: renamed from: d */
    public final boolean f145599d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final EnumC19944E0 f145600e;

    public C20133Le(@Nullable String str, @NonNull JSONObject jSONObject, boolean z2, boolean z3, @NonNull EnumC19944E0 enumC19944E0) {
        this.f145596a = str;
        this.f145597b = jSONObject;
        this.f145598c = z2;
        this.f145599d = z3;
        this.f145600e = enumC19944E0;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19969F0
    @NonNull
    /* JADX INFO: renamed from: a */
    public EnumC19944E0 mo130228a() {
        return this.f145600e;
    }

    public String toString() {
        return "PreloadInfoState{trackingId='" + this.f145596a + "', additionalParameters=" + this.f145597b + ", wasSet=" + this.f145598c + ", autoTrackingEnabled=" + this.f145599d + ", source=" + this.f145600e + '}';
    }
}
