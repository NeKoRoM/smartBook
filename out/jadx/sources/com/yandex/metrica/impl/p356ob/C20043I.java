package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.I */
/* JADX INFO: loaded from: classes6.dex */
public class C20043I {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f145340a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19918D f145341b;

    public C20043I(@NonNull Context context) {
        this(context, new C19918D());
    }

    @VisibleForTesting
    C20043I(@NonNull Context context, @NonNull C19918D c19918d) {
        this.f145340a = context;
        this.f145341b = c19918d;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public C20018H m130447a() {
        if (C20345U2.m131417a(28)) {
            return C19993G.m130322a(this.f145340a, this.f145341b);
        }
        return null;
    }
}
