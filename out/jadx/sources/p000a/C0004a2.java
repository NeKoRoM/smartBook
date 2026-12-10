package p000a;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: a.a2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0004a2 {
    /* JADX INFO: renamed from: a */
    public static final String m14a(long j3) {
        String strValueOf = String.valueOf(j3);
        if (strValueOf.length() == 2) {
            return "0,".concat(strValueOf);
        }
        if (strValueOf.length() <= 2) {
            return strValueOf.concat(",0");
        }
        String string = StringsKt.m157989I0(strValueOf, strValueOf.length() - 2, strValueOf.length() - 2, StringUtils.COMMA).toString();
        int i3 = 0;
        for (int length = string.length() - 4; -1 < length; length--) {
            i3++;
            if (i3 != 0 && i3 % 3 == 0 && length != 0) {
                string = StringsKt.m157989I0(string, length, length, " ").toString();
            }
        }
        return (string.charAt(string.length() + (-1)) == '0' && string.charAt(string.length() - 2) == '0') ? StringsKt.m157985E0(string, string.length() - 3, string.length()).toString() : string;
    }
}
