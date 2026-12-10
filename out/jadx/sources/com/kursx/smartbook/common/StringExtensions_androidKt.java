package com.kursx.smartbook.common;

import com.json.C12918ad;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.BreakIterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a1\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/String;", C12918ad.f95477p, "input", "Lkotlin/Function1;", "", "foundPartCallBack", "c", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "text", "", "a", "(Ljava/lang/String;)Z", "common_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StringExtensions_androidKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m101054a(String text) {
        Intrinsics.m151744j(text, "text");
        if (StringsKt.m158041n0(text) || StringsKt.m158007W(text, " ", false, 2, null)) {
            return false;
        }
        if (text.length() == 1) {
            try {
                return new Regex("[a-zA-Zа-яА-Я]").m157911i(text) || new Regex("\\p{L}").m157911i(text);
            } catch (Throwable th) {
                Expects_androidKt.m101040b(th, text);
            }
        }
        return !StringUtil.f107087a.m101062e().m157911i(text);
    }

    /* JADX INFO: renamed from: b */
    public static final String m101055b(String str) throws NoSuchAlgorithmException {
        Intrinsics.m151744j(str, "<this>");
        MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.m151743i(bytes, "getBytes(...)");
        String string = new BigInteger(1, messageDigest.digest(bytes)).toString(16);
        Intrinsics.m151743i(string, "toString(...)");
        return StringsKt.m158058x0(string, 32, '0');
    }

    /* JADX INFO: renamed from: c */
    public static final void m101056c(String lang, String input, Function1 foundPartCallBack) {
        String str;
        Intrinsics.m151744j(lang, "lang");
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(foundPartCallBack, "foundPartCallBack");
        try {
            BreakIterator wordInstance = BreakIterator.getWordInstance(new Locale(lang));
            wordInstance.setText(input);
            int iFirst = wordInstance.first();
            int next = wordInstance.next();
            if (next == -1 && input.length() > 0) {
                foundPartCallBack.invoke(input);
            }
            while (next != -1) {
                String strSubstring = input.substring(iFirst, next);
                Intrinsics.m151743i(strSubstring, "substring(...)");
                String str2 = strSubstring;
                while (true) {
                    iFirst = next;
                    while (true) {
                        if (iFirst >= input.length() - 1 || input.charAt(iFirst) != '-') {
                            break;
                        }
                        next = wordInstance.next();
                        String strSubstring2 = input.substring(iFirst, next);
                        Intrinsics.m151743i(strSubstring2, "substring(...)");
                        if (!Intrinsics.m151739e(strSubstring2, "-") && !Intrinsics.m151739e(strSubstring2, "-\u00ad")) {
                            str2 = str2 + strSubstring2;
                        }
                        int next2 = wordInstance.next();
                        String strSubstring3 = input.substring(next, next2);
                        Intrinsics.m151743i(strSubstring3, "substring(...)");
                        if (new Regex("\\p{L}*").m157911i(strSubstring3)) {
                            String str3 = next2 >= next ? strSubstring3 : null;
                            if (str3 == null) {
                                str3 = "";
                            }
                            str = str2 + strSubstring2 + str3;
                        } else {
                            foundPartCallBack.invoke(str2);
                            str = strSubstring2 + strSubstring3;
                        }
                        str2 = str;
                        iFirst = next2;
                    }
                }
                next = wordInstance.next();
                int i3 = 0;
                if (StringsKt.m158007W(str2, ".", false, 2, null)) {
                    List listO0 = StringsKt.m157995O0(str2, new String[]{"."}, false, 0, 6, null);
                    for (Object obj : listO0) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.m151052x();
                        }
                        foundPartCallBack.invoke((String) obj);
                        if (i3 < listO0.size() - 1) {
                            foundPartCallBack.invoke(".");
                        }
                        i3 = i4;
                    }
                } else {
                    foundPartCallBack.invoke(str2);
                }
            }
        } catch (StringIndexOutOfBoundsException e3) {
            Expects_androidKt.m101040b(e3, lang + ": " + input);
        }
    }
}
