package io.appmetrica.analytics.impl;

import com.json.C14170v8;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.V4 */
/* JADX INFO: loaded from: classes13.dex */
public final class C23841V4 implements InterfaceC23891X6 {

    /* JADX INFO: renamed from: a */
    public final String f163939a;

    /* JADX INFO: renamed from: b */
    public final String f163940b;

    public C23841V4(@NotNull C23937Z4 c23937z4) {
        this.f163939a = String.format("component_%s.db", Arrays.copyOf(new Object[]{c23937z4.mo144808d() ? C14170v8.h.f104162Z : c23937z4.m144806b()}, 1));
        this.f163940b = "db_metrica_" + c23937z4;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23891X6
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo144653a() {
        return this.f163940b;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23891X6
    @NotNull
    /* JADX INFO: renamed from: b */
    public final String mo144654b() {
        return this.f163939a;
    }
}
