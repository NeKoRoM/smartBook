package kotlin.text;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"", "", C13832nb.f102296q, "(Ljava/lang/String;)Ljava/lang/Integer;", "radix", "o", "(Ljava/lang/String;I)Ljava/lang/Integer;", "", TtmlNode.TAG_P, "(Ljava/lang/String;)Ljava/lang/Long;", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;I)Ljava/lang/Long;", "input", "", "m", "(Ljava/lang/String;)Ljava/lang/Void;", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/text/StringsKt")
public class StringsKt__StringNumberConversionsKt extends StringsKt__StringNumberConversionsJVMKt {
    /* JADX INFO: renamed from: m */
    public static final Void m157949m(String input) {
        Intrinsics.m151744j(input, "input");
        throw new NumberFormatException("Invalid number format: '" + input + '\'');
    }

    /* JADX INFO: renamed from: n */
    public static Integer m157950n(String str) {
        Intrinsics.m151744j(str, "<this>");
        return m157951o(str, 10);
    }

    /* JADX INFO: renamed from: o */
    public static final Integer m157951o(String str, int i3) {
        boolean z2;
        int i4;
        int i5;
        Intrinsics.m151744j(str, "<this>");
        CharsKt.m157860a(i3);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i6 = 0;
        char cCharAt = str.charAt(0);
        int i7 = -2147483647;
        if (Intrinsics.m151746l(cCharAt, 48) < 0) {
            i4 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z2 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i7 = Integer.MIN_VALUE;
                z2 = true;
            }
        } else {
            z2 = false;
            i4 = 0;
        }
        int i8 = -59652323;
        while (i4 < length) {
            int iM157861b = CharsKt__CharJVMKt.m157861b(str.charAt(i4), i3);
            if (iM157861b < 0) {
                return null;
            }
            if ((i6 < i8 && (i8 != -59652323 || i6 < (i8 = i7 / i3))) || (i5 = i6 * i3) < i7 + iM157861b) {
                return null;
            }
            i6 = i5 - iM157861b;
            i4++;
        }
        return z2 ? Integer.valueOf(i6) : Integer.valueOf(-i6);
    }

    /* JADX INFO: renamed from: p */
    public static Long m157952p(String str) {
        Intrinsics.m151744j(str, "<this>");
        return m157953q(str, 10);
    }

    /* JADX INFO: renamed from: q */
    public static final Long m157953q(String str, int i3) {
        boolean z2;
        Intrinsics.m151744j(str, "<this>");
        CharsKt.m157860a(i3);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i4 = 0;
        char cCharAt = str.charAt(0);
        int iM151746l = Intrinsics.m151746l(cCharAt, 48);
        long j3 = C16907C.TIME_UNSET;
        if (iM151746l < 0) {
            z2 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                i4 = 1;
                z2 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j3 = Long.MIN_VALUE;
                i4 = 1;
            }
        } else {
            z2 = false;
        }
        long j4 = -256204778801521550L;
        long j5 = 0;
        long j6 = -256204778801521550L;
        while (i4 < length) {
            int iM157861b = CharsKt__CharJVMKt.m157861b(str.charAt(i4), i3);
            if (iM157861b < 0) {
                return null;
            }
            if (j5 < j6) {
                if (j6 == j4) {
                    j6 = j3 / ((long) i3);
                    if (j5 < j6) {
                    }
                }
                return null;
            }
            long j7 = j5 * ((long) i3);
            long j8 = iM157861b;
            if (j7 < j3 + j8) {
                return null;
            }
            j5 = j7 - j8;
            i4++;
            j4 = -256204778801521550L;
        }
        return z2 ? Long.valueOf(j5) : Long.valueOf(-j5);
    }
}
