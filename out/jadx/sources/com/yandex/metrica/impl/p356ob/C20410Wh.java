package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Wh */
/* JADX INFO: loaded from: classes8.dex */
public class C20410Wh {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final String f146659a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final String f146660b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20053I9 f146661c;

    public C20410Wh(@NonNull String str, @NonNull String str2) {
        this(str, str2, C20219P0.m130902i().m130924u());
    }

    @VisibleForTesting
    C20410Wh(@NonNull String str, @NonNull String str2, @NonNull C20053I9 c20053i9) {
        this.f146659a = str;
        this.f146660b = str2;
        this.f146661c = c20053i9;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m131567a() {
        C20053I9 c20053i9 = this.f146661c;
        String str = this.f146659a;
        String str2 = this.f146660b;
        c20053i9.getClass();
        return c20053i9.m130423a(new C21158ye("LAST_SOCKET_REPORT_TIMES_" + str + "_" + str2, null).m133433a(), (String) null);
    }

    /* JADX INFO: renamed from: a */
    public void m131568a(@Nullable String str) {
        this.f146661c.m130484a(this.f146659a, this.f146660b, str);
    }
}
