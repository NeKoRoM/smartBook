package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.UUID;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vo */
/* JADX INFO: loaded from: classes9.dex */
public class C21087vo implements InterfaceC21060uo<String> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21060uo
    /* JADX INFO: renamed from: a */
    public C21006so mo130566a(@Nullable String str) {
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return C21006so.m132996a(this, "ApiKey is empty. Please, read official documentation how to obtain one: https://yandex.com/dev/appmetrica/doc/mobile-sdk-dg/concepts/android-initialize.html");
        }
        try {
            UUID.fromString(str2);
            return C21006so.m132995a(this);
        } catch (Throwable unused) {
            return C21006so.m132996a(this, "Invalid ApiKey=" + str2 + ". Please, read official documentation how to obtain one: https://yandex.com/dev/appmetrica/doc/mobile-sdk-dg/concepts/android-initialize.html");
        }
    }
}
