package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ud */
/* JADX INFO: loaded from: classes5.dex */
public final class C24498ud implements InterfaceC24352on {

    /* JADX INFO: renamed from: a */
    public final String f165827a;

    public C24498ud(@NonNull String str) {
        this.f165827a = str;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24352on
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24300mn mo143960a(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            return new C24300mn(this, true, "");
        }
        return new C24300mn(this, false, this.f165827a + " is empty.");
    }
}
