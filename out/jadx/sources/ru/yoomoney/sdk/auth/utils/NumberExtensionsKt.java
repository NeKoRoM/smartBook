package ru.yoomoney.sdk.auth.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m150671d2 = {"toTimeString", "", "", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class NumberExtensionsKt {
    @NotNull
    public static final String toTimeString(long j3) {
        if (j3 >= 10) {
            return String.valueOf(j3);
        }
        return "0" + j3;
    }
}
