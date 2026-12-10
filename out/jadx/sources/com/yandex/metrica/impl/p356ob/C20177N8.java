package com.yandex.metrica.impl.p356ob;

import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.N8 */
/* JADX INFO: loaded from: classes13.dex */
public class C20177N8 implements InterfaceC20127L8 {

    /* JADX INFO: renamed from: a */
    private final C21098w8 f145728a;

    public C20177N8(C21098w8 c21098w8) {
        this.f145728a = c21098w8;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20127L8
    @Nullable
    /* JADX INFO: renamed from: a */
    public SQLiteDatabase mo130687a() {
        try {
            return this.f145728a.getWritableDatabase();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20127L8
    /* JADX INFO: renamed from: a */
    public void mo130688a(@Nullable SQLiteDatabase sQLiteDatabase) {
    }
}
