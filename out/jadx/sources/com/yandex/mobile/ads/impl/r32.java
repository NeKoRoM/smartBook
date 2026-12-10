package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class r32 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static q32 m140232a(@NotNull String versionNameStr) {
        Integer numN;
        Intrinsics.m151744j(versionNameStr, "versionNameStr");
        int length = versionNameStr.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (versionNameStr.charAt(i3) == '-') {
                versionNameStr = versionNameStr.substring(0, i3);
                Intrinsics.m151743i(versionNameStr, "substring(...)");
                break;
            }
        }
        List listN0 = StringsKt.m157994N0(versionNameStr, new char[]{'.'}, false, 0, 6, null);
        String str = (String) CollectionsKt.m151154x0(listN0, 0);
        if (str == null || (numN = StringsKt.m157950n(str)) == null) {
            return null;
        }
        int iIntValue = numN.intValue();
        Integer numN2 = StringsKt.m157950n((String) (1 <= CollectionsKt.m151044p(listN0) ? listN0.get(1) : "0"));
        if (numN2 == null) {
            return null;
        }
        int iIntValue2 = numN2.intValue();
        Integer numN3 = StringsKt.m157950n((String) (2 <= CollectionsKt.m151044p(listN0) ? listN0.get(2) : "0"));
        if (numN3 != null) {
            return new q32(iIntValue, iIntValue2, numN3.intValue());
        }
        return null;
    }
}
