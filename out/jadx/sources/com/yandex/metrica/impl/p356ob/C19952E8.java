package com.yandex.metrica.impl.p356ob;

import android.database.sqlite.SQLiteDatabase;
import android.util.SparseArray;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.E8 */
/* JADX INFO: loaded from: classes7.dex */
public class C19952E8 {

    /* JADX INFO: renamed from: a */
    private final AbstractC20227P8 f145035a;

    /* JADX INFO: renamed from: b */
    private final AbstractC20227P8 f145036b;

    /* JADX INFO: renamed from: c */
    private final SparseArray<AbstractC20227P8> f145037c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC19977F8 f145038d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.E8$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static class b {
        /* JADX INFO: renamed from: a */
        public C19952E8 m130211a(@NonNull String str, @NonNull AbstractC20227P8 abstractC20227P8, @NonNull AbstractC20227P8 abstractC20227P9, @NonNull SparseArray<AbstractC20227P8> sparseArray, @NonNull InterfaceC19977F8 interfaceC19977F8) {
            return new C19952E8(str, abstractC20227P8, abstractC20227P9, sparseArray, interfaceC19977F8);
        }
    }

    private C19952E8(String str, AbstractC20227P8 abstractC20227P8, AbstractC20227P8 abstractC20227P9, SparseArray<AbstractC20227P8> sparseArray, InterfaceC19977F8 interfaceC19977F8) {
        this.f145035a = abstractC20227P8;
        this.f145036b = abstractC20227P9;
        this.f145037c = sparseArray;
        this.f145038d = interfaceC19977F8;
    }

    /* JADX INFO: renamed from: a */
    public void m130207a(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f145035a.mo130028a(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m130208a(@NonNull SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        if (i3 > i4) {
            try {
                this.f145036b.mo130028a(sQLiteDatabase);
            } catch (Throwable unused) {
            }
            try {
                this.f145035a.mo130028a(sQLiteDatabase);
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m130209b(SQLiteDatabase sQLiteDatabase) {
        try {
            InterfaceC19977F8 interfaceC19977F8 = this.f145038d;
            if (interfaceC19977F8 == null || ((C20002G8) interfaceC19977F8).m130337a(sQLiteDatabase)) {
                return;
            }
            try {
                this.f145036b.mo130028a(sQLiteDatabase);
            } catch (Throwable unused) {
            }
            this.f145035a.mo130028a(sQLiteDatabase);
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m130210b(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        boolean z2;
        if (i4 > i3) {
            for (int i5 = i3 + 1; i5 <= i4; i5++) {
                try {
                    AbstractC20227P8 abstractC20227P8 = this.f145037c.get(i5);
                    if (abstractC20227P8 != null) {
                        abstractC20227P8.mo130028a(sQLiteDatabase);
                    }
                } catch (Throwable unused) {
                }
            }
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 || (!((C20002G8) this.f145038d).m130337a(sQLiteDatabase))) {
            try {
                this.f145036b.mo130028a(sQLiteDatabase);
            } catch (Throwable unused2) {
            }
            try {
                this.f145035a.mo130028a(sQLiteDatabase);
            } catch (Throwable unused3) {
            }
        }
    }
}
