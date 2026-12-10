package kotlin.time;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lkotlin/time/DurationUnit;", "Ljava/util/concurrent/TimeUnit;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/time/DurationUnit;)Ljava/util/concurrent/TimeUnit;", "", "value", "sourceUnit", "targetUnit", "a", "(DLkotlin/time/DurationUnit;Lkotlin/time/DurationUnit;)D", "", "c", "(JLkotlin/time/DurationUnit;Lkotlin/time/DurationUnit;)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/time/DurationUnitKt")
public class DurationUnitKt__DurationUnitJvmKt {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f180618a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f180618a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final double m158183a(double d3, DurationUnit sourceUnit, DurationUnit targetUnit) {
        Intrinsics.m151744j(sourceUnit, "sourceUnit");
        Intrinsics.m151744j(targetUnit, "targetUnit");
        long jConvert = targetUnit.getTimeUnit().convert(1L, sourceUnit.getTimeUnit());
        return jConvert > 0 ? d3 * jConvert : d3 / sourceUnit.getTimeUnit().convert(1L, targetUnit.getTimeUnit());
    }

    /* JADX INFO: renamed from: b */
    public static final long m158184b(long j3, DurationUnit sourceUnit, DurationUnit targetUnit) {
        Intrinsics.m151744j(sourceUnit, "sourceUnit");
        Intrinsics.m151744j(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit().convert(j3, sourceUnit.getTimeUnit());
    }

    /* JADX INFO: renamed from: c */
    public static final long m158185c(long j3, DurationUnit sourceUnit, DurationUnit targetUnit) {
        Intrinsics.m151744j(sourceUnit, "sourceUnit");
        Intrinsics.m151744j(targetUnit, "targetUnit");
        return targetUnit.getTimeUnit().convert(j3, sourceUnit.getTimeUnit());
    }

    /* JADX INFO: renamed from: d */
    public static TimeUnit m158186d(DurationUnit durationUnit) {
        Intrinsics.m151744j(durationUnit, "<this>");
        return durationUnit.getTimeUnit();
    }
}
