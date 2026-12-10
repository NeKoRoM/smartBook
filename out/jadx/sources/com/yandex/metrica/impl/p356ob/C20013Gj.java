package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Gj */
/* JADX INFO: loaded from: classes14.dex */
class C20013Gj {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f145278a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20119L0 f145279b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20290Rm f145280c;

    @VisibleForTesting
    C20013Gj(@NonNull Context context, @NonNull C20119L0 c20119l0, @NonNull C20290Rm c20290Rm) {
        this.f145278a = context;
        this.f145279b = c20119l0;
        this.f145280c = c20290Rm;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m130379a() {
        return C20368V0.m131466a(this.f145279b.m130675a(this.f145278a, "uuid.dat"));
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m130380a(@Nullable String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                str = this.f145280c.m131262a();
            }
            File fileM130675a = this.f145279b.m130675a(this.f145278a, "uuid.dat");
            if (fileM130675a != null) {
                C20368V0.m131469a(str, "uuid.dat", new FileOutputStream(fileM130675a));
            }
            return str;
        } catch (Throwable unused) {
            return null;
        }
    }
}
