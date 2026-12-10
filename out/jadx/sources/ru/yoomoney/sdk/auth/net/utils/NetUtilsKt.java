package ru.yoomoney.sdk.auth.net.utils;

import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"acceptLanguage", "", "getAcceptLanguage", "()Ljava/lang/String;", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class NetUtilsKt {

    @NotNull
    private static final String acceptLanguage;

    static {
        String language;
        String str;
        if (Build.VERSION.SDK_INT >= 24) {
            language = LocaleList.getDefault().toLanguageTags();
            str = "{\n    LocaleList.getDefault().toLanguageTags()\n}";
        } else {
            language = Locale.getDefault().getLanguage();
            str = "<clinit>";
        }
        Intrinsics.m151743i(language, str);
        acceptLanguage = language;
    }

    @NotNull
    public static final String getAcceptLanguage() {
        return acceptLanguage;
    }
}
