package kotlin.ranges;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0002*\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\b\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0011\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0014\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\r\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015\u001a)\u0010\u0019\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0017*\b\u0012\u0004\u0012\u00028\u00000\u0016*\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u000f\u001a\u0019\u0010\u001c\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u0012\u001a\u0019\u0010\u001d\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u0015\u001a\u0019\u0010\u001f\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 \u001a5\u0010!\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0017*\b\u0012\u0004\u0012\u00028\u00000\u0016*\u00028\u00002\b\u0010\r\u001a\u0004\u0018\u00018\u00002\b\u0010\u0018\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b!\u0010\"\u001a!\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b#\u0010$\u001a!\u0010%\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b%\u0010&\u001a!\u0010'\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\r\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b'\u0010(\u001a!\u0010)\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010\r\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u001e¢\u0006\u0004\b)\u0010*\u001a1\u0010-\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0017*\b\u0012\u0004\u0012\u00028\u00000\u0016*\u00028\u00002\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000+H\u0007¢\u0006\u0004\b-\u0010.\u001a\u001f\u00100\u001a\u00020\u0000*\u00020\u00002\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00000/¢\u0006\u0004\b0\u00101¨\u00062"}, m150671d2 = {"", "to", "Lkotlin/ranges/IntProgression;", "r", "(II)Lkotlin/ranges/IntProgression;", "s", "(Lkotlin/ranges/IntProgression;)Lkotlin/ranges/IntProgression;", "step", "t", "(Lkotlin/ranges/IntProgression;I)Lkotlin/ranges/IntProgression;", "Lkotlin/ranges/IntRange;", "u", "(II)Lkotlin/ranges/IntRange;", "minimumValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(II)I", "", "e", "(JJ)J", "", "c", "(FF)F", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "maximumValue", "j", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "h", "i", "g", "", "f", "(DD)D", TtmlNode.TAG_P, "(Ljava/lang/Comparable;Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "m", "(III)I", "o", "(JJJ)J", "l", "(FFF)F", CampaignEx.JSON_KEY_AD_K, "(DDD)D", "Lkotlin/ranges/ClosedFloatingPointRange;", "range", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;", "Lkotlin/ranges/ClosedRange;", C13832nb.f102296q, "(ILkotlin/ranges/ClosedRange;)I", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/ranges/RangesKt")
@SourceDebugExtension
public class RangesKt___RangesKt extends RangesKt__RangesKt {
    /* JADX INFO: renamed from: c */
    public static float m151902c(float f3, float f4) {
        return f3 < f4 ? f4 : f3;
    }

    /* JADX INFO: renamed from: d */
    public static int m151903d(int i3, int i4) {
        return i3 < i4 ? i4 : i3;
    }

    /* JADX INFO: renamed from: e */
    public static long m151904e(long j3, long j4) {
        return j3 < j4 ? j4 : j3;
    }

    /* JADX INFO: renamed from: f */
    public static double m151905f(double d3, double d4) {
        return d3 > d4 ? d4 : d3;
    }

    /* JADX INFO: renamed from: g */
    public static float m151906g(float f3, float f4) {
        return f3 > f4 ? f4 : f3;
    }

    /* JADX INFO: renamed from: h */
    public static int m151907h(int i3, int i4) {
        return i3 > i4 ? i4 : i3;
    }

    /* JADX INFO: renamed from: i */
    public static long m151908i(long j3, long j4) {
        return j3 > j4 ? j4 : j3;
    }

    /* JADX INFO: renamed from: j */
    public static Comparable m151909j(Comparable comparable, Comparable maximumValue) {
        Intrinsics.m151744j(comparable, "<this>");
        Intrinsics.m151744j(maximumValue, "maximumValue");
        return comparable.compareTo(maximumValue) > 0 ? maximumValue : comparable;
    }

    /* JADX INFO: renamed from: k */
    public static double m151910k(double d3, double d4, double d5) {
        if (d4 <= d5) {
            if (d3 < d4) {
                return d4;
            }
            return d3 > d5 ? d5 : d3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d5 + " is less than minimum " + d4 + '.');
    }

    /* JADX INFO: renamed from: l */
    public static float m151911l(float f3, float f4, float f5) {
        if (f4 <= f5) {
            if (f3 < f4) {
                return f4;
            }
            return f3 > f5 ? f5 : f3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f5 + " is less than minimum " + f4 + '.');
    }

    /* JADX INFO: renamed from: m */
    public static int m151912m(int i3, int i4, int i5) {
        if (i4 <= i5) {
            if (i3 < i4) {
                return i4;
            }
            return i3 > i5 ? i5 : i3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i5 + " is less than minimum " + i4 + '.');
    }

    /* JADX INFO: renamed from: n */
    public static int m151913n(int i3, ClosedRange range) {
        Intrinsics.m151744j(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return ((Number) RangesKt.m151916q(Integer.valueOf(i3), (ClosedFloatingPointRange) range)).intValue();
        }
        if (!range.isEmpty()) {
            if (i3 < ((Number) range.getStart()).intValue()) {
                return ((Number) range.getStart()).intValue();
            }
            return i3 > ((Number) range.getEndInclusive()).intValue() ? ((Number) range.getEndInclusive()).intValue() : i3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    /* JADX INFO: renamed from: o */
    public static long m151914o(long j3, long j4, long j5) {
        if (j4 <= j5) {
            if (j3 < j4) {
                return j4;
            }
            return j3 > j5 ? j5 : j3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j5 + " is less than minimum " + j4 + '.');
    }

    /* JADX INFO: renamed from: p */
    public static Comparable m151915p(Comparable comparable, Comparable comparable2, Comparable comparable3) {
        Intrinsics.m151744j(comparable, "<this>");
        if (comparable2 == null || comparable3 == null) {
            if (comparable2 != null && comparable.compareTo(comparable2) < 0) {
                return comparable2;
            }
            if (comparable3 != null && comparable.compareTo(comparable3) > 0) {
                return comparable3;
            }
        } else {
            if (comparable2.compareTo(comparable3) > 0) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + comparable3 + " is less than minimum " + comparable2 + '.');
            }
            if (comparable.compareTo(comparable2) < 0) {
                return comparable2;
            }
            if (comparable.compareTo(comparable3) > 0) {
                return comparable3;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: q */
    public static Comparable m151916q(Comparable comparable, ClosedFloatingPointRange range) {
        Intrinsics.m151744j(comparable, "<this>");
        Intrinsics.m151744j(range, "range");
        if (!range.isEmpty()) {
            if (!range.mo151864a(comparable, range.getStart()) || range.mo151864a(range.getStart(), comparable)) {
                return (!range.mo151864a(range.getEndInclusive(), comparable) || range.mo151864a(comparable, range.getEndInclusive())) ? comparable : range.getEndInclusive();
            }
            return range.getStart();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    /* JADX INFO: renamed from: r */
    public static IntProgression m151917r(int i3, int i4) {
        return IntProgression.INSTANCE.m151880a(i3, i4, -1);
    }

    /* JADX INFO: renamed from: s */
    public static IntProgression m151918s(IntProgression intProgression) {
        Intrinsics.m151744j(intProgression, "<this>");
        return IntProgression.INSTANCE.m151880a(intProgression.getLast(), intProgression.getFirst(), -intProgression.getStep());
    }

    /* JADX INFO: renamed from: t */
    public static IntProgression m151919t(IntProgression intProgression, int i3) {
        Intrinsics.m151744j(intProgression, "<this>");
        RangesKt__RangesKt.m151900a(i3 > 0, Integer.valueOf(i3));
        IntProgression.Companion companion = IntProgression.INSTANCE;
        int iM151876g = intProgression.getFirst();
        int iM151877h = intProgression.getLast();
        if (intProgression.getStep() <= 0) {
            i3 = -i3;
        }
        return companion.m151880a(iM151876g, iM151877h, i3);
    }

    /* JADX INFO: renamed from: u */
    public static IntRange m151920u(int i3, int i4) {
        return i4 <= Integer.MIN_VALUE ? IntRange.INSTANCE.m151886a() : new IntRange(i3, i4 - 1);
    }
}
