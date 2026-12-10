package androidx.compose.material3.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "localeFormat", "Landroidx/compose/material3/internal/DateInputFormat;", "a", "(Ljava/lang/String;)Landroidx/compose/material3/internal/DateInputFormat;", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CalendarModelKt {
    /* JADX INFO: renamed from: a */
    public static final DateInputFormat m13753a(String str) {
        String strF0 = StringsKt.m157986F0(StringsKt.m157963J(new Regex("y{1,4}").m157912j(new Regex("M{1,2}").m157912j(new Regex("d{1,2}").m157912j(new Regex("[^dMy/\\-.]").m157912j(str, ""), "dd"), "MM"), "yyyy"), "My", "M/y", false, 4, null), ".");
        MatchResult matchResultM157905d = Regex.m157905d(new Regex("[/\\-.]"), strF0, 0, 2, null);
        Intrinsics.m151741g(matchResultM157905d);
        MatchGroup matchGroup = matchResultM157905d.getGroups().get(0);
        Intrinsics.m151741g(matchGroup);
        int first = matchGroup.getRange().getFirst();
        String strSubstring = strF0.substring(first, first + 1);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new DateInputFormat(strF0, strSubstring.charAt(0));
    }
}
