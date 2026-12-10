package com.yandex.metrica.impl.p356ob;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.om */
/* JADX INFO: loaded from: classes.dex */
public class C20896om {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Set<String> f148354a;

    public C20896om(@NonNull Set<String> set) {
        this.f148354a = set;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private String m132737a(String[] strArr) {
        for (String str : strArr) {
            if (this.f148354a.contains(str)) {
                return str;
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m132738a() {
        if (!C20345U2.m131417a(21)) {
            return m132737a(new String[]{Build.CPU_ABI, Build.CPU_ABI2});
        }
        String strM132737a = m132737a(Build.SUPPORTED_64_BIT_ABIS);
        return strM132737a != null ? strM132737a : m132737a(Build.SUPPORTED_32_BIT_ABIS);
    }
}
