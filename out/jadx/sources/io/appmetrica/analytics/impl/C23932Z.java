package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.UUID;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Z */
/* JADX INFO: loaded from: classes.dex */
public final class C23932Z implements InterfaceC24352on {
    @Override // io.appmetrica.analytics.impl.InterfaceC24352on
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24300mn mo143960a(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return new C24300mn(this, false, "ApiKey is empty. Please, read official documentation how to obtain one: https://appmetrica.io/docs/mobile-sdk-dg/android/about/android-initialize.html");
        }
        try {
            UUID.fromString(str);
            return new C24300mn(this, true, "");
        } catch (Throwable unused) {
            return new C24300mn(this, false, "Invalid ApiKey=" + str + ". Please, read official documentation how to obtain one: https://appmetrica.io/docs/mobile-sdk-dg/android/about/android-initialize.html");
        }
    }
}
