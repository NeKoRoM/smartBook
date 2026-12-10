package com.yandex.mobile.ads.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.charset.Charset;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ps */
/* JADX INFO: loaded from: classes2.dex */
public final class C22267ps {
    @JvmStatic
    @JvmOverloads
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m139860a(@NotNull String username, @NotNull String password, @NotNull Charset charset) {
        Intrinsics.m151744j(username, "username");
        Intrinsics.m151744j(password, "password");
        Intrinsics.m151744j(charset, "charset");
        return "Basic " + ByteString.INSTANCE.encodeString(username + StringUtils.PROCESS_POSTFIX_DELIMITER + password, charset).base64();
    }
}
