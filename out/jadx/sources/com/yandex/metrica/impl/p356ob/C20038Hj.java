package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Hj */
/* JADX INFO: loaded from: classes3.dex */
public class C20038Hj implements InterfaceC19938Dj {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f145329a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20119L0 f145330b;

    @VisibleForTesting
    C20038Hj(@NonNull Context context, @NonNull C20119L0 c20119l0) {
        this.f145329a = context;
        this.f145330b = c20119l0;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX INFO: renamed from: b */
    private boolean m130441b() {
        boolean z2;
        if (C20345U2.m131417a(21)) {
            C20119L0 c20119l0 = this.f145330b;
            Context context = this.f145329a;
            c20119l0.getClass();
            File noBackupFilesDir = context.getNoBackupFilesDir();
            File file = noBackupFilesDir == null ? null : new File(noBackupFilesDir, "metrica_data.db");
            if (file == null || !file.exists()) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (z2) {
            return z2;
        }
        C20119L0 c20119l1 = this.f145330b;
        Context context2 = this.f145329a;
        c20119l1.getClass();
        File databasePath = context2.getDatabasePath("metrica_data.db");
        return databasePath != null && databasePath.exists();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19938Dj
    /* JADX INFO: renamed from: a */
    public boolean mo130111a() {
        return !m130441b();
    }
}
