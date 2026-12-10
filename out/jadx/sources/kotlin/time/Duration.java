package kotlin.time;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2Connection;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes2.dex */
@SinceKotlin
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b'\b\u0087@\u0018\u0000 W2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001XB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0013\u0010\n\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0005J\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\rJ\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bJ\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bJ\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\bJ\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J?\u0010-\u001a\u00020,*\u00060&j\u0002`'2\u0006\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020#2\u0006\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020#¢\u0006\u0004\b/\u0010%J\u0010\u00100\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b0\u00101J\u001a\u00103\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u000102HÖ\u0003¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0005R\u0014\u0010;\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\u00008Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b<\u0010\u0005R\u001a\u0010A\u001a\u00020\u00178@X\u0081\u0004¢\u0006\f\u0012\u0004\b?\u0010@\u001a\u0004\b>\u00101R\u001a\u0010D\u001a\u00020\u00178@X\u0081\u0004¢\u0006\f\u0012\u0004\bC\u0010@\u001a\u0004\bB\u00101R\u001a\u0010G\u001a\u00020\u00178@X\u0081\u0004¢\u0006\f\u0012\u0004\bF\u0010@\u001a\u0004\bE\u00101R\u001a\u0010J\u001a\u00020\u00178@X\u0081\u0004¢\u0006\f\u0012\u0004\bI\u0010@\u001a\u0004\bH\u00101R\u0011\u0010L\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bK\u0010\u0005R\u0011\u0010N\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bM\u0010\u0005R\u0011\u0010P\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bO\u0010\u0005R\u0011\u0010R\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bQ\u0010\u0005R\u0011\u0010T\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bS\u0010\u0005R\u0011\u0010V\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bU\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!¨\u0006Y"}, m150671d2 = {"Lkotlin/time/Duration;", "", "", "rawValue", "j", "(J)J", "", "E", "(J)Z", "D", "S", "other", "L", "(JJ)J", "thisMillis", "otherNanos", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JJJ)J", "I", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "H", "F", "C", "", "i", "(JJ)I", "Lkotlin/time/DurationUnit;", "unit", "", "M", "(JLkotlin/time/DurationUnit;)D", "P", "(JLkotlin/time/DurationUnit;)J", "N", "(JLkotlin/time/DurationUnit;)I", "", "R", "(J)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "whole", "fractional", "fractionalSize", "isoZeroes", "", "e", "(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V", "O", "B", "(J)I", "", CampaignEx.JSON_KEY_AD_K, "(JLjava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "A", "value", "y", "(J)Lkotlin/time/DurationUnit;", "storageUnit", "m", "absoluteValue", C13832nb.f102296q, "getHoursComponent$annotations", "()V", "hoursComponent", "v", "getMinutesComponent$annotations", "minutesComponent", "x", "getSecondsComponent$annotations", "secondsComponent", "w", "getNanosecondsComponent$annotations", "nanosecondsComponent", TtmlNode.TAG_P, "inWholeDays", CampaignEx.JSON_KEY_AD_Q, "inWholeHours", "s", "inWholeMinutes", "u", "inWholeSeconds", "r", "inWholeMilliseconds", "t", "inWholeNanoseconds", "c", "Companion", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmInline
@WasExperimental
@SourceDebugExtension
public final class Duration implements Comparable<Duration> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final long f180602d = m158139j(0);

    /* JADX INFO: renamed from: f */
    private static final long f180603f = DurationKt.m158170j(4611686018427387903L);

    /* JADX INFO: renamed from: g */
    private static final long f180604g = DurationKt.m158170j(-4611686018427387903L);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long rawValue;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00068\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u00068\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001d\u0010\u000f\u001a\u00020\u00068\u0000X\u0080\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\u0082\u0002\u0004\n\u0002\b!¨\u0006\u0011"}, m150671d2 = {"Lkotlin/time/Duration$Companion;", "", "<init>", "()V", "", "value", "Lkotlin/time/Duration;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)J", "ZERO", "J", "c", "()J", "INFINITE", "a", "NEG_INFINITE", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m158156a() {
            return Duration.f180603f;
        }

        /* JADX INFO: renamed from: b */
        public final long m158157b() {
            return Duration.f180604g;
        }

        /* JADX INFO: renamed from: c */
        public final long m158158c() {
            return Duration.f180602d;
        }

        /* JADX INFO: renamed from: d */
        public final long m158159d(String value) {
            Intrinsics.m151744j(value, "value");
            try {
                return DurationKt.m158176p(value, true);
            } catch (IllegalArgumentException e3) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + value + "'.", e3);
            }
        }
    }

    private /* synthetic */ Duration(long j3) {
        this.rawValue = j3;
    }

    /* JADX INFO: renamed from: A */
    private static final long m158116A(long j3) {
        return j3 >> 1;
    }

    /* JADX INFO: renamed from: B */
    public static int m158117B(long j3) {
        return AbstractC3742q.m42684a(j3);
    }

    /* JADX INFO: renamed from: C */
    public static final boolean m158118C(long j3) {
        return !m158121F(j3);
    }

    /* JADX INFO: renamed from: D */
    private static final boolean m158119D(long j3) {
        return (((int) j3) & 1) == 1;
    }

    /* JADX INFO: renamed from: E */
    private static final boolean m158120E(long j3) {
        return (((int) j3) & 1) == 0;
    }

    /* JADX INFO: renamed from: F */
    public static final boolean m158121F(long j3) {
        return j3 == f180603f || j3 == f180604g;
    }

    /* JADX INFO: renamed from: G */
    public static final boolean m158122G(long j3) {
        return j3 < 0;
    }

    /* JADX INFO: renamed from: H */
    public static final boolean m158123H(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: renamed from: I */
    public static final long m158124I(long j3, long j4) {
        return m158125L(j3, m158131S(j4));
    }

    /* JADX INFO: renamed from: L */
    public static final long m158125L(long j3, long j4) {
        if (m158121F(j3)) {
            if (m158118C(j4) || (j4 ^ j3) >= 0) {
                return j3;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m158121F(j4)) {
            return j4;
        }
        if ((((int) j3) & 1) != (((int) j4) & 1)) {
            return m158119D(j3) ? m158135d(j3, m158116A(j3), m158116A(j4)) : m158135d(j3, m158116A(j4), m158116A(j3));
        }
        long jM158116A = m158116A(j3) + m158116A(j4);
        return m158120E(j3) ? DurationKt.m158173m(jM158116A) : DurationKt.m158171k(jM158116A);
    }

    /* JADX INFO: renamed from: M */
    public static final double m158126M(long j3, DurationUnit unit) {
        Intrinsics.m151744j(unit, "unit");
        if (j3 == f180603f) {
            return Double.POSITIVE_INFINITY;
        }
        if (j3 == f180604g) {
            return Double.NEGATIVE_INFINITY;
        }
        return DurationUnitKt__DurationUnitJvmKt.m158183a(m158116A(j3), m158153y(j3), unit);
    }

    /* JADX INFO: renamed from: N */
    public static final int m158127N(long j3, DurationUnit unit) {
        Intrinsics.m151744j(unit, "unit");
        return (int) RangesKt.m151914o(m158129P(j3, unit), -2147483648L, 2147483647L);
    }

    /* JADX INFO: renamed from: O */
    public static final String m158128O(long j3) {
        StringBuilder sb = new StringBuilder();
        if (m158122G(j3)) {
            sb.append('-');
        }
        sb.append("PT");
        long jM158142m = m158142m(j3);
        long jM158145q = m158145q(jM158142m);
        int iM158150v = m158150v(jM158142m);
        int iM158152x = m158152x(jM158142m);
        int iM158151w = m158151w(jM158142m);
        if (m158121F(j3)) {
            jM158145q = 9999999999999L;
        }
        boolean z2 = false;
        boolean z3 = jM158145q != 0;
        boolean z4 = (iM158152x == 0 && iM158151w == 0) ? false : true;
        if (iM158150v != 0 || (z4 && z3)) {
            z2 = true;
        }
        if (z3) {
            sb.append(jM158145q);
            sb.append('H');
        }
        if (z2) {
            sb.append(iM158150v);
            sb.append('M');
        }
        if (z4 || (!z3 && !z2)) {
            m158136e(j3, sb, iM158152x, iM158151w, 9, "S", true);
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: P */
    public static final long m158129P(long j3, DurationUnit unit) {
        Intrinsics.m151744j(unit, "unit");
        if (j3 == f180603f) {
            return Long.MAX_VALUE;
        }
        if (j3 == f180604g) {
            return Long.MIN_VALUE;
        }
        return DurationUnitKt__DurationUnitJvmKt.m158184b(m158116A(j3), m158153y(j3), unit);
    }

    /* JADX INFO: renamed from: R */
    public static String m158130R(long j3) {
        if (j3 == 0) {
            return "0s";
        }
        if (j3 == f180603f) {
            return "Infinity";
        }
        if (j3 == f180604g) {
            return "-Infinity";
        }
        boolean zM158122G = m158122G(j3);
        StringBuilder sb = new StringBuilder();
        if (zM158122G) {
            sb.append('-');
        }
        long jM158142m = m158142m(j3);
        long jM158144p = m158144p(jM158142m);
        int iM158143n = m158143n(jM158142m);
        int iM158150v = m158150v(jM158142m);
        int iM158152x = m158152x(jM158142m);
        int iM158151w = m158151w(jM158142m);
        int i3 = 0;
        boolean z2 = jM158144p != 0;
        boolean z3 = iM158143n != 0;
        boolean z4 = iM158150v != 0;
        boolean z5 = (iM158152x == 0 && iM158151w == 0) ? false : true;
        if (z2) {
            sb.append(jM158144p);
            sb.append('d');
            i3 = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i4 = i3 + 1;
            if (i3 > 0) {
                sb.append(' ');
            }
            sb.append(iM158143n);
            sb.append('h');
            i3 = i4;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i5 = i3 + 1;
            if (i3 > 0) {
                sb.append(' ');
            }
            sb.append(iM158150v);
            sb.append('m');
            i3 = i5;
        }
        if (z5) {
            int i6 = i3 + 1;
            if (i3 > 0) {
                sb.append(' ');
            }
            if (iM158152x != 0 || z2 || z3 || z4) {
                m158136e(j3, sb, iM158152x, iM158151w, 9, "s", false);
            } else if (iM158151w >= 1000000) {
                m158136e(j3, sb, iM158151w / 1000000, iM158151w % 1000000, 6, "ms", false);
            } else if (iM158151w >= 1000) {
                m158136e(j3, sb, iM158151w / 1000, iM158151w % 1000, 3, "us", false);
            } else {
                sb.append(iM158151w);
                sb.append("ns");
            }
            i3 = i6;
        }
        if (zM158122G && i3 > 1) {
            sb.insert(1, '(').append(')');
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: S */
    public static final long m158131S(long j3) {
        return DurationKt.m158169i(-m158116A(j3), ((int) j3) & 1);
    }

    /* JADX INFO: renamed from: d */
    private static final long m158135d(long j3, long j4, long j5) {
        long jM158175o = DurationKt.m158175o(j5);
        long j6 = j4 + jM158175o;
        if (-4611686018426L > j6 || j6 >= 4611686018427L) {
            return DurationKt.m158170j(RangesKt.m151914o(j6, -4611686018427387903L, 4611686018427387903L));
        }
        return DurationKt.m158172l(DurationKt.m158174n(j6) + (j5 - DurationKt.m158174n(jM158175o)));
    }

    /* JADX INFO: renamed from: e */
    private static final void m158136e(long j3, StringBuilder sb, int i3, int i4, int i5, String str, boolean z2) {
        sb.append(i3);
        if (i4 != 0) {
            sb.append('.');
            String strX0 = StringsKt.m158058x0(String.valueOf(i4), i5, '0');
            int i6 = -1;
            int length = strX0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i7 = length - 1;
                    if (strX0.charAt(length) != '0') {
                        i6 = length;
                        break;
                    } else if (i7 < 0) {
                        break;
                    } else {
                        length = i7;
                    }
                }
            }
            int i8 = i6 + 1;
            if (z2 || i8 >= 3) {
                sb.append((CharSequence) strX0, 0, ((i6 + 3) / 3) * 3);
                Intrinsics.m151743i(sb, "append(...)");
            } else {
                sb.append((CharSequence) strX0, 0, i8);
                Intrinsics.m151743i(sb, "append(...)");
            }
        }
        sb.append(str);
    }

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ Duration m158137g(long j3) {
        return new Duration(j3);
    }

    /* JADX INFO: renamed from: i */
    public static int m158138i(long j3, long j4) {
        long j5 = j3 ^ j4;
        if (j5 < 0 || (((int) j5) & 1) == 0) {
            return Intrinsics.m151747m(j3, j4);
        }
        int i3 = (((int) j3) & 1) - (((int) j4) & 1);
        return m158122G(j3) ? -i3 : i3;
    }

    /* JADX INFO: renamed from: j */
    public static long m158139j(long j3) {
        if (DurationJvmKt.m158160a()) {
            if (m158120E(j3)) {
                long jM158116A = m158116A(j3);
                if (-4611686018426999999L > jM158116A || jM158116A >= 4611686018427000000L) {
                    throw new AssertionError(m158116A(j3) + " ns is out of nanoseconds range");
                }
            } else {
                long jM158116A2 = m158116A(j3);
                if (-4611686018427387903L > jM158116A2 || jM158116A2 >= 4611686018427387904L) {
                    throw new AssertionError(m158116A(j3) + " ms is out of milliseconds range");
                }
                long jM158116A3 = m158116A(j3);
                if (-4611686018426L <= jM158116A3 && jM158116A3 < 4611686018427L) {
                    throw new AssertionError(m158116A(j3) + " ms is denormalized");
                }
            }
        }
        return j3;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m158140k(long j3, Object obj) {
        return (obj instanceof Duration) && j3 == ((Duration) obj).getRawValue();
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m158141l(long j3, long j4) {
        return j3 == j4;
    }

    /* JADX INFO: renamed from: m */
    public static final long m158142m(long j3) {
        return m158122G(j3) ? m158131S(j3) : j3;
    }

    /* JADX INFO: renamed from: n */
    public static final int m158143n(long j3) {
        if (m158121F(j3)) {
            return 0;
        }
        return (int) (m158145q(j3) % ((long) 24));
    }

    /* JADX INFO: renamed from: p */
    public static final long m158144p(long j3) {
        return m158129P(j3, DurationUnit.DAYS);
    }

    /* JADX INFO: renamed from: q */
    public static final long m158145q(long j3) {
        return m158129P(j3, DurationUnit.HOURS);
    }

    /* JADX INFO: renamed from: r */
    public static final long m158146r(long j3) {
        return (m158119D(j3) && m158118C(j3)) ? m158116A(j3) : m158129P(j3, DurationUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: s */
    public static final long m158147s(long j3) {
        return m158129P(j3, DurationUnit.MINUTES);
    }

    /* JADX INFO: renamed from: t */
    public static final long m158148t(long j3) {
        long jM158116A = m158116A(j3);
        if (m158120E(j3)) {
            return jM158116A;
        }
        if (jM158116A > 9223372036854L) {
            return Long.MAX_VALUE;
        }
        if (jM158116A < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return DurationKt.m158174n(jM158116A);
    }

    /* JADX INFO: renamed from: u */
    public static final long m158149u(long j3) {
        return m158129P(j3, DurationUnit.SECONDS);
    }

    /* JADX INFO: renamed from: v */
    public static final int m158150v(long j3) {
        if (m158121F(j3)) {
            return 0;
        }
        return (int) (m158147s(j3) % ((long) 60));
    }

    /* JADX INFO: renamed from: w */
    public static final int m158151w(long j3) {
        if (m158121F(j3)) {
            return 0;
        }
        return (int) (m158119D(j3) ? DurationKt.m158174n(m158116A(j3) % ((long) 1000)) : m158116A(j3) % ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS));
    }

    /* JADX INFO: renamed from: x */
    public static final int m158152x(long j3) {
        if (m158121F(j3)) {
            return 0;
        }
        return (int) (m158149u(j3) % ((long) 60));
    }

    /* JADX INFO: renamed from: y */
    private static final DurationUnit m158153y(long j3) {
        return m158120E(j3) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final /* synthetic */ long getRawValue() {
        return this.rawValue;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Duration duration) {
        return m158155h(duration.getRawValue());
    }

    public boolean equals(Object obj) {
        return m158140k(this.rawValue, obj);
    }

    /* JADX INFO: renamed from: h */
    public int m158155h(long j3) {
        return m158138i(this.rawValue, j3);
    }

    public int hashCode() {
        return m158117B(this.rawValue);
    }

    public String toString() {
        return m158130R(this.rawValue);
    }
}
