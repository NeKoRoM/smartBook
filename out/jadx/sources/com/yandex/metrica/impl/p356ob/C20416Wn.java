package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Wn */
/* JADX INFO: loaded from: classes13.dex */
public class C20416Wn {
    @Nullable
    /* JADX INFO: renamed from: a */
    public ApplicationInfo m131577a(@NonNull Context context, String str, int i3) {
        try {
            return context.getPackageManager().getApplicationInfo(str, i3);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m131578a(@NonNull Context context, @NonNull String str) {
        try {
            return context.getPackageManager().hasSystemFeature(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public PackageInfo m131579b(Context context, String str, int i3) {
        try {
            return context.getPackageManager().getPackageInfo(str, i3);
        } catch (Throwable unused) {
            return null;
        }
    }
}
