package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.io.Closeable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.M8 */
/* JADX INFO: loaded from: classes5.dex */
public class C20152M8 implements InterfaceC20127L8 {

    /* JADX INFO: renamed from: a */
    private final Context f145665a;

    /* JADX INFO: renamed from: b */
    private final String f145666b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C19952E8 f145667c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20544bn f145668d;

    /* JADX INFO: renamed from: e */
    private C21098w8 f145669e;

    @VisibleForTesting
    public C20152M8(@NonNull Context context, @NonNull String str, @NonNull C20544bn c20544bn, @NonNull C19952E8 c19952e8) {
        this.f145665a = context;
        this.f145666b = str;
        this.f145668d = c20544bn;
        this.f145667c = c19952e8;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20127L8
    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public synchronized SQLiteDatabase mo130687a() {
        C21098w8 c21098w8;
        try {
            this.f145668d.m131871a();
            c21098w8 = new C21098w8(this.f145665a, this.f145666b, this.f145667c);
            this.f145669e = c21098w8;
        } catch (Throwable unused) {
            return null;
        }
        return c21098w8.getWritableDatabase();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20127L8
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public synchronized void mo130688a(@Nullable SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Throwable unused) {
            }
        }
        C20345U2.m131415a((Closeable) this.f145669e);
        this.f145668d.m131872b();
        this.f145669e = null;
    }
}
