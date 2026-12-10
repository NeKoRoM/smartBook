package io.appmetrica.analytics.impl;

import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rk */
/* JADX INFO: loaded from: classes2.dex */
public final class C24427rk implements InterfaceC24595y6 {

    /* JADX INFO: renamed from: a */
    public final C23915Y6 f165654a;

    public C24427rk(C23915Y6 c23915y6) {
        this.f165654a = c23915y6;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24595y6
    @Nullable
    /* JADX INFO: renamed from: a */
    public final SQLiteDatabase mo144509a() {
        try {
            return this.f165654a.getWritableDatabase();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24595y6
    /* JADX INFO: renamed from: a */
    public final void mo144510a(@Nullable SQLiteDatabase sQLiteDatabase) {
    }
}
