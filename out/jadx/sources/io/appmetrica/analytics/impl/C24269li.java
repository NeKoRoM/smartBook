package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.li */
/* JADX INFO: loaded from: classes3.dex */
public final class C24269li extends AbstractC24188ig {
    public C24269li(@NonNull C24123g5 c24123g5) {
        super(c24123g5);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NonNull C23794T5 c23794t5) {
        String str = c23794t5.f163865h;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        this.f165063a.f164839c.m145587j(str).m145629b();
        return false;
    }
}
