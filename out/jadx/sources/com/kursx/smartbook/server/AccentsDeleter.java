package com.kursx.smartbook.server;

import com.json.C12918ad;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/server/AccentsDeleter;", "", "<init>", "()V", "", "text", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/String;", C12918ad.f95477p, "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "Ljava/util/Map;", "ru", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class AccentsDeleter {

    /* JADX INFO: renamed from: a */
    public static final AccentsDeleter f114413a = new AccentsDeleter();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Map ru = MapsKt.m151210o(TuplesKt.m150704a("а́", "а"), TuplesKt.m150704a("е́", "е"), TuplesKt.m150704a("и́", "и"), TuplesKt.m150704a("о́", "о"), TuplesKt.m150704a("у́", "у"), TuplesKt.m150704a("ы́", "ы"), TuplesKt.m150704a("э́", "э"), TuplesKt.m150704a("ю́", "ю"), TuplesKt.m150704a("я́", "я"));

    private AccentsDeleter() {
    }

    /* JADX INFO: renamed from: b */
    private final String m106012b(String text) {
        String strJ = text;
        for (String str : ru.keySet()) {
            String str2 = (String) MapsKt.m151207l(ru, str);
            String strJ2 = StringsKt.m157963J(strJ, str, str2, false, 4, null);
            Locale locale = Locale.getDefault();
            Intrinsics.m151743i(locale, "getDefault(...)");
            String upperCase = str.toUpperCase(locale);
            Intrinsics.m151743i(upperCase, "toUpperCase(...)");
            Locale locale2 = Locale.getDefault();
            Intrinsics.m151743i(locale2, "getDefault(...)");
            String upperCase2 = str2.toUpperCase(locale2);
            Intrinsics.m151743i(upperCase2, "toUpperCase(...)");
            strJ = StringsKt.m157963J(strJ2, upperCase, upperCase2, false, 4, null);
        }
        return strJ;
    }

    /* JADX INFO: renamed from: a */
    public final String m106013a(String text, String lang) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(lang, "lang");
        return Intrinsics.m151739e(lang, "ru") ? m106012b(text) : text;
    }
}
