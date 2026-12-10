package ru.yoomoney.sdk.auth.utils;

import android.text.Spanned;
import androidx.core.text.HtmlCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m150671d2 = {"parseHtml", "Landroid/text/Spanned;", "", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class StringExtensionsKt {
    @NotNull
    public static final Spanned parseHtml(@NotNull String str) {
        Intrinsics.m151744j(str, "<this>");
        Spanned parseHtml = HtmlCompat.m27576a(str, 63);
        Intrinsics.m151743i(parseHtml, "parseHtml");
        return parseHtml;
    }
}
