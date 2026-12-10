package com.yandex.metrica.impl.p356ob;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.r0 */
/* JADX INFO: loaded from: classes10.dex */
public class C20955r0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20343U0 f148527a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final Map<Boolean, String> f148528b = new HashMap();

    public C20955r0(@NonNull InterfaceC20343U0 interfaceC20343U0) {
        this.f148527a = interfaceC20343U0;
    }

    /* JADX INFO: renamed from: a */
    private void m132835a(@Nullable String str, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!C20345U2.m131419a(str, this.f148528b.get(Boolean.valueOf(!z2)))) {
            this.f148527a.mo130663a(str, z2);
        }
        this.f148528b.put(Boolean.valueOf(z2), str);
    }

    /* JADX INFO: renamed from: a */
    public void m132836a(@Nullable Intent intent) {
        if (intent != null) {
            m132835a(intent.getDataString(), false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m132837a(@Nullable String str) {
        m132835a(str, false);
    }

    /* JADX INFO: renamed from: b */
    public void m132838b(@Nullable String str) {
        m132835a(str, true);
    }
}
