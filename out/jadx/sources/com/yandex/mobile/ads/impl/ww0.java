package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class ww0 {
    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @NotNull
    /* JADX INFO: renamed from: a */
    public static p32 m142574a() {
        int i3;
        int i4;
        int i5 = 0;
        String[] strArr = (String[]) StringsKt.m157995O0("7.6.0", new String[]{"."}, false, 0, 6, null).toArray(new String[0]);
        if (strArr.length > 0) {
            String str = strArr[0];
            int i6 = C21850j9.f154107b;
            if (str != null) {
                try {
                    i3 = Integer.parseInt(str);
                } catch (NumberFormatException unused) {
                    i3 = 0;
                }
            } else {
                i3 = 0;
            }
        } else {
            i3 = 0;
        }
        if (strArr.length > 1) {
            String str2 = strArr[1];
            int i7 = C21850j9.f154107b;
            if (str2 != null) {
                try {
                    i4 = Integer.parseInt(str2);
                } catch (NumberFormatException unused2) {
                    i4 = 0;
                }
            } else {
                i4 = 0;
            }
        } else {
            i4 = 0;
        }
        if (strArr.length > 2) {
            String str3 = strArr[2];
            int i8 = C21850j9.f154107b;
            if (str3 != null) {
                try {
                    i5 = Integer.parseInt(str3);
                } catch (NumberFormatException unused3) {
                }
            }
        }
        return new p32(i3, i4, i5);
    }
}
