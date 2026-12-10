package com.yandex.div.evaluable.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.evaluable.EvaluableException;
import com.yandex.div.evaluable.TokenizingException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ-\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\nH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/evaluable/internal/LiteralsEscaper;", "", "<init>", "()V", "", "string", "", "index", "a", "(Ljava/lang/String;I)I", "", "possibleLiterals", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;I[Ljava/lang/String;)Ljava/lang/String;", "literal", "from", "", "c", "(Ljava/lang/String;Ljava/lang/String;I)Z", "escapingLiterals", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "[Ljava/lang/String;", "ESCAPE_LITERALS", "div-evaluable"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class LiteralsEscaper {

    /* JADX INFO: renamed from: a */
    public static final LiteralsEscaper f135334a = new LiteralsEscaper();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final String[] ESCAPE_LITERALS = {"'", "@{"};

    private LiteralsEscaper() {
    }

    /* JADX INFO: renamed from: a */
    private final int m123015a(String string, int index) {
        int i3 = index;
        while (i3 < string.length() && string.charAt(i3) == '\\') {
            i3++;
        }
        return i3 - index;
    }

    /* JADX INFO: renamed from: b */
    private final String m123016b(String string, int index, String[] possibleLiterals) {
        if (index == string.length() || string.charAt(index) == ' ') {
            StringBuilder sb = new StringBuilder();
            sb.append("Alone backslash at ");
            sb.append(index - 1);
            throw new TokenizingException(sb.toString(), null, 2, null);
        }
        for (String str : possibleLiterals) {
            if (m123017c(str, string, index)) {
                return str;
            }
        }
        throw new EvaluableException("Incorrect string escape", null, 2, null);
    }

    /* JADX INFO: renamed from: c */
    private final boolean m123017c(String literal, String string, int from) {
        int length = literal.length();
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = from + i3;
            if (i4 >= string.length() || string.charAt(i4) != literal.charAt(i3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ String m123018e(LiteralsEscaper literalsEscaper, String str, String[] strArr, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            strArr = ESCAPE_LITERALS;
        }
        return literalsEscaper.m123019d(str, strArr);
    }

    /* JADX INFO: renamed from: d */
    public final String m123019d(String string, String[] escapingLiterals) {
        Intrinsics.m151744j(string, "string");
        Intrinsics.m151744j(escapingLiterals, "escapingLiterals");
        if (!StringsKt.m158005V(string, '\\', false, 2, null)) {
            return string;
        }
        StringBuilder sb = new StringBuilder(string.length());
        int length = 0;
        while (length < string.length()) {
            if (string.charAt(length) != '\\') {
                sb.append(string.charAt(length));
                length++;
            } else {
                int iM123015a = m123015a(string, length);
                length += iM123015a;
                int i3 = iM123015a / 2;
                for (int i4 = 0; i4 < i3; i4++) {
                    sb.append('\\');
                }
                if (iM123015a % 2 == 1) {
                    String strM123016b = m123016b(string, length, escapingLiterals);
                    sb.append(strM123016b);
                    length += strM123016b.length();
                }
            }
        }
        String string2 = sb.toString();
        Intrinsics.m151743i(string2, "literalBuilder.toString()");
        return string2;
    }
}
