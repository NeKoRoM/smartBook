package com.yandex.mobile.ads.impl;

import android.content.Intent;
import android.net.Uri;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zd1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static Intent m143538a(@NotNull yd1 preferredPackage) {
        Intrinsics.m151744j(preferredPackage, "preferredPackage");
        String strM143182c = preferredPackage.m143182c();
        String strM143181b = preferredPackage.m143181b();
        Map<String, Object> mapM143180a = preferredPackage.m143180a();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strM143182c));
        intent.addFlags(1342177280);
        intent.setPackage(strM143181b);
        if (mapM143180a != null) {
            for (Map.Entry<String, Object> entry : mapM143180a.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Boolean) {
                    intent.putExtra(key, ((Boolean) value).booleanValue());
                } else if (value instanceof Integer) {
                    intent.putExtra(key, ((Number) value).intValue());
                } else if (value instanceof String) {
                    intent.putExtra(key, (String) value);
                }
            }
        }
        return intent;
    }
}
