package com.arkivanov.mvikotlin.core.utils.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"", "a", "(Ljava/lang/String;)Ljava/lang/String;", "mvikotlin_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class LogsKt {
    /* JADX INFO: renamed from: a */
    public static final String m55273a(String str) {
        Intrinsics.m151744j(str, "<this>");
        return "[MVIKotlin]: " + str;
    }
}
