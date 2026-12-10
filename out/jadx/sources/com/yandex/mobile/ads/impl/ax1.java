package com.yandex.mobile.ads.impl;

import android.os.Build;
import com.bytedance.sdk.component.embedapplog.BuildConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class ax1 implements q12 {
    @Override // com.yandex.mobile.ads.impl.q12
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo134120a() {
        String property;
        String property2 = null;
        try {
            property = System.getProperty("http.agent");
        } catch (Exception unused) {
            dl0.m135497b(new Object[0]);
            property = null;
        }
        if (property != null && property.length() != 0) {
            return property;
        }
        StringBuilder sb = new StringBuilder(64);
        sb.append("Dalvik/");
        try {
            property2 = System.getProperty("java.vm.version");
        } catch (Exception unused2) {
            dl0.m135497b(new Object[0]);
        }
        if (property2 == null || property2.length() == 0) {
            property2 = "1.0.0";
        }
        sb.append(property2);
        sb.append(" (Linux; U; Android ");
        String str = Build.VERSION.RELEASE;
        if (str.length() == 0) {
            str = BuildConfig.VERSION_NAME;
        }
        sb.append(str);
        if (Intrinsics.m151739e("REL", Build.VERSION.CODENAME)) {
            String str2 = Build.MODEL;
            Intrinsics.m151741g(str2);
            if (str2.length() > 0) {
                sb.append("; ");
                sb.append(str2);
            }
        }
        String str3 = Build.ID;
        Intrinsics.m151741g(str3);
        if (str3.length() > 0) {
            sb.append(" Build/");
            sb.append(str3);
        }
        sb.append(")");
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }
}
