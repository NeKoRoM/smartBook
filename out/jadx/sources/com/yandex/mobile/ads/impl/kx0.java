package com.yandex.mobile.ads.impl;

import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class kx0 {

    /* JADX INFO: renamed from: a */
    private static final Pattern f154818a = Pattern.compile("(<script)(.*)(src=\"mraid\\.js\")(.*)(<\\/script>)");

    /* JADX INFO: renamed from: a */
    public static boolean m138334a(@NotNull String htmlResponse) {
        Intrinsics.m151744j(htmlResponse, "htmlResponse");
        return f154818a.matcher(htmlResponse).find();
    }
}
