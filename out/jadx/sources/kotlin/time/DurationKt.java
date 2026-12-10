package kotlin.time;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0016\u001a\u0017\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0016\u001a\u001f\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010!\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0016\u001a\u0017\u0010\"\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0016¨\u0006#"}, m150671d2 = {"", "Lkotlin/time/DurationUnit;", "unit", "Lkotlin/time/Duration;", "s", "(ILkotlin/time/DurationUnit;)J", "", "t", "(JLkotlin/time/DurationUnit;)J", "", "r", "(DLkotlin/time/DurationUnit;)J", "", "value", "", "strictIso", TtmlNode.TAG_P, "(Ljava/lang/String;Z)J", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;)J", "nanos", "o", "(J)J", "millis", C13832nb.f102296q, "normalNanos", "l", "normalMillis", "j", "normalValue", "unitDiscriminator", "i", "(JI)J", "m", CampaignEx.JSON_KEY_AD_K, "kotlin-stdlib"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DurationKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final long m158169i(long j3, int i3) {
        return Duration.m158139j((j3 << 1) + ((long) i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final long m158170j(long j3) {
        return Duration.m158139j((j3 << 1) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final long m158171k(long j3) {
        return (-4611686018426L > j3 || j3 >= 4611686018427L) ? m158170j(RangesKt.m151914o(j3, -4611686018427387903L, 4611686018427387903L)) : m158172l(m158174n(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final long m158172l(long j3) {
        return Duration.m158139j(j3 << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final long m158173m(long j3) {
        return (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) ? m158170j(m158175o(j3)) : m158172l(j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final long m158174n(long j3) {
        return j3 * ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final long m158175o(long j3) {
        return j3 / ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final long m158176p(String str, boolean z2) {
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        Duration.Companion companion = Duration.INSTANCE;
        long jM158158c = companion.m158158c();
        char cCharAt4 = str.charAt(0);
        int length2 = (cCharAt4 == '+' || cCharAt4 == '-') ? 1 : 0;
        boolean z3 = length2 > 0;
        boolean z4 = z3 && StringsKt.m158002T0(str, '-', false, 2, null);
        if (length <= length2) {
            throw new IllegalArgumentException("No components");
        }
        char c3 = ':';
        char c4 = '0';
        if (str.charAt(length2) == 'P') {
            int i3 = length2 + 1;
            if (i3 == length) {
                throw new IllegalArgumentException();
            }
            DurationUnit durationUnit = null;
            boolean z5 = false;
            while (i3 < length) {
                if (str.charAt(i3) != 'T') {
                    int i4 = i3;
                    while (i4 < str.length() && ((c4 <= (cCharAt3 = str.charAt(i4)) && cCharAt3 < c3) || StringsKt.m158005V("+-.", cCharAt3, false, 2, null))) {
                        i4++;
                        c3 = ':';
                        c4 = '0';
                    }
                    Intrinsics.m151742h(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring = str.substring(i3, i4);
                    Intrinsics.m151743i(strSubstring, "substring(...)");
                    if (strSubstring.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length3 = i3 + strSubstring.length();
                    if (length3 < 0 || length3 >= str.length()) {
                        throw new IllegalArgumentException("Missing unit for value " + strSubstring);
                    }
                    char cCharAt5 = str.charAt(length3);
                    int i5 = length3 + 1;
                    DurationUnit durationUnitM158187e = DurationUnitKt__DurationUnitKt.m158187e(cCharAt5, z5);
                    if (durationUnit != null && durationUnit.compareTo(durationUnitM158187e) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iJ0 = StringsKt.m158033j0(strSubstring, '.', 0, false, 6, null);
                    if (durationUnitM158187e != DurationUnit.SECONDS || iJ0 <= 0) {
                        jM158158c = Duration.m158125L(jM158158c, m158180t(m158177q(strSubstring), durationUnitM158187e));
                    } else {
                        Intrinsics.m151742h(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring2 = strSubstring.substring(0, iJ0);
                        Intrinsics.m151743i(strSubstring2, "substring(...)");
                        long jM158125L = Duration.m158125L(jM158158c, m158180t(m158177q(strSubstring2), durationUnitM158187e));
                        Intrinsics.m151742h(strSubstring, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring3 = strSubstring.substring(iJ0);
                        Intrinsics.m151743i(strSubstring3, "substring(...)");
                        jM158158c = Duration.m158125L(jM158125L, m158178r(Double.parseDouble(strSubstring3), durationUnitM158187e));
                    }
                    i3 = i5;
                    durationUnit = durationUnitM158187e;
                    c3 = ':';
                    c4 = '0';
                } else {
                    if (z5 || (i3 = i3 + 1) == length) {
                        throw new IllegalArgumentException();
                    }
                    z5 = true;
                }
            }
        } else {
            if (z2) {
                throw new IllegalArgumentException();
            }
            String str2 = "Unexpected order of duration components";
            long jM158125L2 = jM158158c;
            if (StringsKt.m157957D(str, length2, "Infinity", 0, Math.max(length - length2, 8), true)) {
                jM158158c = companion.m158156a();
            } else {
                boolean z6 = !z3;
                if (z3 && str.charAt(length2) == '(' && StringsKt.m158065A1(str) == ')') {
                    length2++;
                    length--;
                    if (length2 == length) {
                        throw new IllegalArgumentException("No components");
                    }
                    z6 = true;
                }
                DurationUnit durationUnit2 = null;
                boolean z7 = false;
                while (length2 < length) {
                    if (z7 && z6) {
                        while (length2 < str.length() && str.charAt(length2) == ' ') {
                            length2++;
                        }
                    }
                    int i6 = length2;
                    while (i6 < str.length() && (('0' <= (cCharAt2 = str.charAt(i6)) && cCharAt2 < ':') || cCharAt2 == '.')) {
                        i6++;
                    }
                    Intrinsics.m151742h(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring4 = str.substring(length2, i6);
                    Intrinsics.m151743i(strSubstring4, "substring(...)");
                    if (strSubstring4.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length4 = length2 + strSubstring4.length();
                    int i7 = length4;
                    while (i7 < str.length() && 'a' <= (cCharAt = str.charAt(i7)) && cCharAt < '{') {
                        i7++;
                    }
                    Intrinsics.m151742h(str, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring5 = str.substring(length4, i7);
                    Intrinsics.m151743i(strSubstring5, "substring(...)");
                    length2 = length4 + strSubstring5.length();
                    DurationUnit durationUnitM158188f = DurationUnitKt__DurationUnitKt.m158188f(strSubstring5);
                    if (durationUnit2 != null && durationUnit2.compareTo(durationUnitM158188f) <= 0) {
                        throw new IllegalArgumentException(str2);
                    }
                    String str3 = str2;
                    int iJ1 = StringsKt.m158033j0(strSubstring4, '.', 0, false, 6, null);
                    if (iJ1 > 0) {
                        Intrinsics.m151742h(strSubstring4, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring6 = strSubstring4.substring(0, iJ1);
                        Intrinsics.m151743i(strSubstring6, "substring(...)");
                        long jM158125L3 = Duration.m158125L(jM158125L2, m158180t(Long.parseLong(strSubstring6), durationUnitM158188f));
                        Intrinsics.m151742h(strSubstring4, "null cannot be cast to non-null type java.lang.String");
                        String strSubstring7 = strSubstring4.substring(iJ1);
                        Intrinsics.m151743i(strSubstring7, "substring(...)");
                        jM158125L2 = Duration.m158125L(jM158125L3, m158178r(Double.parseDouble(strSubstring7), durationUnitM158188f));
                        length2 = length2;
                        if (length2 < length) {
                            throw new IllegalArgumentException("Fractional component must be last");
                        }
                    } else {
                        jM158125L2 = Duration.m158125L(jM158125L2, m158180t(Long.parseLong(strSubstring4), durationUnitM158188f));
                    }
                    str2 = str3;
                    durationUnit2 = durationUnitM158188f;
                    z7 = true;
                }
                jM158158c = jM158125L2;
            }
        }
        return z4 ? Duration.m158131S(jM158158c) : jM158158c;
    }

    /* JADX INFO: renamed from: q */
    private static final long m158177q(String str) {
        int length = str.length();
        int i3 = (length <= 0 || !StringsKt.m158005V("+-", str.charAt(0), false, 2, null)) ? 0 : 1;
        if (length - i3 > 16) {
            Iterable intRange = new IntRange(i3, StringsKt.m158023e0(str));
            if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
                Iterator it = intRange.iterator();
                while (true) {
                    if (it.hasNext()) {
                        char cCharAt = str.charAt(((IntIterator) it).mo2657a());
                        if ('0' > cCharAt || cCharAt >= ':') {
                        }
                    }
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        if (StringsKt.m157971R(str, "+", false, 2, null)) {
            str = StringsKt.m158077v1(str, 1);
        }
        return Long.parseLong(str);
    }

    /* JADX INFO: renamed from: r */
    public static final long m158178r(double d3, DurationUnit unit) {
        Intrinsics.m151744j(unit, "unit");
        double dM158183a = DurationUnitKt__DurationUnitJvmKt.m158183a(d3, unit, DurationUnit.NANOSECONDS);
        if (Double.isNaN(dM158183a)) {
            throw new IllegalArgumentException("Duration value cannot be NaN.");
        }
        long jE = MathKt.m151832e(dM158183a);
        return (-4611686018426999999L > jE || jE >= 4611686018427000000L) ? m158171k(MathKt.m151832e(DurationUnitKt__DurationUnitJvmKt.m158183a(d3, unit, DurationUnit.MILLISECONDS))) : m158172l(jE);
    }

    /* JADX INFO: renamed from: s */
    public static final long m158179s(int i3, DurationUnit unit) {
        Intrinsics.m151744j(unit, "unit");
        return unit.compareTo(DurationUnit.SECONDS) <= 0 ? m158172l(DurationUnitKt__DurationUnitJvmKt.m158185c(i3, unit, DurationUnit.NANOSECONDS)) : m158180t(i3, unit);
    }

    /* JADX INFO: renamed from: t */
    public static final long m158180t(long j3, DurationUnit unit) {
        Intrinsics.m151744j(unit, "unit");
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        long jM158185c = DurationUnitKt__DurationUnitJvmKt.m158185c(4611686018426999999L, durationUnit, unit);
        return ((-jM158185c) > j3 || j3 > jM158185c) ? m158170j(RangesKt.m151914o(DurationUnitKt__DurationUnitJvmKt.m158184b(j3, unit, DurationUnit.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : m158172l(DurationUnitKt__DurationUnitJvmKt.m158185c(j3, unit, durationUnit));
    }
}
