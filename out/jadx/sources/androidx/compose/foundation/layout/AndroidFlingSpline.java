package androidx.compose.foundation.layout;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/foundation/layout/AndroidFlingSpline;", "", "<init>", "()V", "", "time", "Landroidx/compose/foundation/layout/AndroidFlingSpline$FlingResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)J", "velocity", "friction", "", "a", "(FF)D", "", "[F", "SplinePositions", "c", "SplineTimes", "FlingResult", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class AndroidFlingSpline {

    /* JADX INFO: renamed from: a */
    public static final AndroidFlingSpline f7223a = new AndroidFlingSpline();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float[] SplinePositions = new float[101];

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float[] SplineTimes = new float[101];

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/foundation/layout/AndroidFlingSpline$FlingResult;", "", "", "packedValue", "a", "(J)J", "", "f", "(J)Ljava/lang/String;", "", "e", "(J)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JLjava/lang/Object;)Z", "J", "", "c", "(J)F", "distanceCoefficient", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "velocityCoefficient", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @JvmInline
    @SourceDebugExtension
    public static final class FlingResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final long packedValue;

        /* JADX INFO: renamed from: a */
        public static long m5007a(long j3) {
            return j3;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m5008b(long j3, Object obj) {
            return (obj instanceof FlingResult) && j3 == ((FlingResult) obj).getPackedValue();
        }

        /* JADX INFO: renamed from: c */
        public static final float m5009c(long j3) {
            return Float.intBitsToFloat((int) (j3 >> 32));
        }

        /* JADX INFO: renamed from: d */
        public static final float m5010d(long j3) {
            return Float.intBitsToFloat((int) (j3 & 4294967295L));
        }

        /* JADX INFO: renamed from: e */
        public static int m5011e(long j3) {
            return AbstractC3742q.m42684a(j3);
        }

        /* JADX INFO: renamed from: f */
        public static String m5012f(long j3) {
            return "FlingResult(packedValue=" + j3 + ')';
        }

        public boolean equals(Object obj) {
            return m5008b(this.packedValue, obj);
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final /* synthetic */ long getPackedValue() {
            return this.packedValue;
        }

        public int hashCode() {
            return m5011e(this.packedValue);
        }

        public String toString() {
            return m5012f(this.packedValue);
        }
    }

    static {
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11 = 0.0f;
        float f12 = 0.0f;
        for (int i3 = 0; i3 < 100; i3++) {
            float f13 = i3 / 100;
            float f14 = 1.0f;
            while (true) {
                f3 = ((f14 - f11) / 2.0f) + f11;
                f4 = 1.0f - f3;
                f5 = f3 * 3.0f * f4;
                f6 = f3 * f3 * f3;
                float f15 = (((f4 * 0.175f) + (f3 * 0.35000002f)) * f5) + f6;
                if (Math.abs(f15 - f13) < 1.0E-5d) {
                    break;
                } else if (f15 > f13) {
                    f14 = f3;
                } else {
                    f11 = f3;
                }
            }
            float f16 = 0.5f;
            SplinePositions[i3] = (f5 * ((f4 * 0.5f) + f3)) + f6;
            float f17 = 1.0f;
            while (true) {
                f7 = ((f17 - f12) / 2.0f) + f12;
                f8 = 1.0f - f7;
                f9 = f7 * 3.0f * f8;
                f10 = f7 * f7 * f7;
                float f18 = (((f8 * f16) + f7) * f9) + f10;
                if (Math.abs(f18 - f13) >= 1.0E-5d) {
                    if (f18 > f13) {
                        f17 = f7;
                    } else {
                        f12 = f7;
                    }
                    f16 = 0.5f;
                }
            }
            SplineTimes[i3] = (f9 * ((f8 * 0.175f) + (f7 * 0.35000002f))) + f10;
        }
        SplineTimes[100] = 1.0f;
        SplinePositions[100] = 1.0f;
    }

    private AndroidFlingSpline() {
    }

    /* JADX INFO: renamed from: a */
    public final double m5005a(float velocity, float friction) {
        return Math.log(((double) (Math.abs(velocity) * 0.35f)) / ((double) friction));
    }

    /* JADX INFO: renamed from: b */
    public final long m5006b(float time) {
        float f3;
        float f4;
        float f5 = 100;
        int i3 = (int) (f5 * time);
        if (i3 < 100) {
            float f6 = i3 / f5;
            int i4 = i3 + 1;
            float f7 = i4 / f5;
            float[] fArr = SplinePositions;
            float f8 = fArr[i3];
            f4 = (fArr[i4] - f8) / (f7 - f6);
            f3 = f8 + ((time - f6) * f4);
        } else {
            f3 = 1.0f;
            f4 = 0.0f;
        }
        return FlingResult.m5007a((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
    }
}
