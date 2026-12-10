package com.yandex.mobile.ads.impl;

import android.util.Base64;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uh */
/* JADX INFO: loaded from: classes.dex */
public final class C22559uh {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m141414a(@NotNull String value) {
        Intrinsics.m151744j(value, "value");
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.m151743i(bytes, "getBytes(...)");
        return m141415a(bytes);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m141415a(@NotNull byte[] data) {
        Intrinsics.m151744j(data, "data");
        try {
            byte[] bArrDecode = Base64.decode(data, 0);
            Intrinsics.m151743i(bArrDecode, "decode(...)");
            return new String(bArrDecode, Charsets.UTF_8);
        } catch (Exception unused) {
            String str = new String(data, Charsets.UTF_8);
            Object[] args = new Object[0];
            int i3 = dl0.f151601b;
            Intrinsics.m151744j(args, "args");
            return str;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static String m141416b(@NotNull String value) {
        Intrinsics.m151744j(value, "value");
        Charset charset = Charsets.UTF_8;
        byte[] bytes = value.getBytes(charset);
        Intrinsics.m151743i(bytes, "getBytes(...)");
        try {
            byte[] bArrDecode = Base64.decode(bytes, 0);
            Intrinsics.m151743i(bArrDecode, "decode(...)");
            return new String(bArrDecode, charset);
        } catch (Exception unused) {
            Object[] args = new Object[0];
            int i3 = dl0.f151601b;
            Intrinsics.m151744j(args, "args");
            return null;
        }
    }
}
