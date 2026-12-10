package androidx.compose.p005ui.input.pointer.util;

import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0001.B\u001d\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u0014\u0010!\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010$R\u0016\u0010&\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u0014\u0010)\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010-\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010(¨\u0006/"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/util/VelocityTracker1D;", "", "", "isDataDifferential", "Landroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;", "strategy", "<init>", "(ZLandroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;)V", "", "dataPoints", "time", "", "sampleCount", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([F[FI)F", "", "timeMillis", "dataPoint", "", "a", "(JF)V", "c", "()F", "maximumVelocity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(F)F", "e", "()V", "Z", "()Z", "Landroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;", "I", "minSampleSize", "", "Landroidx/compose/ui/input/pointer/util/DataPointAtTime;", "[Landroidx/compose/ui/input/pointer/util/DataPointAtTime;", "samples", "index", "f", "[F", "reusableDataPointsArray", "g", "reusableTimeArray", "h", "reusableVelocityCoefficients", "Strategy", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class VelocityTracker1D {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean isDataDifferential;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Strategy strategy;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int minSampleSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DataPointAtTime[] samples;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int index;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float[] reusableDataPointsArray;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final float[] reusableTimeArray;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final float[] reusableVelocityCoefficients;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public enum Strategy {
        Lsq2,
        Impulse
    }

    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27973a;

        static {
            int[] iArr = new int[Strategy.values().length];
            try {
                iArr[Strategy.Impulse.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Strategy.Lsq2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f27973a = iArr;
        }
    }

    public VelocityTracker1D(boolean z2, Strategy strategy) {
        this.isDataDifferential = z2;
        this.strategy = strategy;
        if (z2 && strategy.equals(Strategy.Lsq2)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int i3 = WhenMappings.f27973a[strategy.ordinal()];
        int i4 = 2;
        if (i3 != 1) {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i4 = 3;
        }
        this.minSampleSize = i4;
        this.samples = new DataPointAtTime[20];
        this.reusableDataPointsArray = new float[20];
        this.reusableTimeArray = new float[20];
        this.reusableVelocityCoefficients = new float[3];
    }

    public /* synthetic */ VelocityTracker1D(boolean z2, Strategy strategy, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z2, (i3 & 2) != 0 ? Strategy.Lsq2 : strategy);
    }

    /* JADX INFO: renamed from: b */
    private final float m19545b(float[] dataPoints, float[] time, int sampleCount) {
        try {
            return VelocityTrackerKt.m19559i(time, dataPoints, sampleCount, 2, this.reusableVelocityCoefficients)[1];
        } catch (IllegalArgumentException unused) {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m19546a(long timeMillis, float dataPoint) {
        int i3 = (this.index + 1) % 20;
        this.index = i3;
        VelocityTrackerKt.m19560j(this.samples, i3, timeMillis, dataPoint);
    }

    /* JADX INFO: renamed from: c */
    public final float m19547c() {
        float fM19556f;
        float[] fArr = this.reusableDataPointsArray;
        float[] fArr2 = this.reusableTimeArray;
        int i3 = this.index;
        DataPointAtTime dataPointAtTime = this.samples[i3];
        if (dataPointAtTime == null) {
            return 0.0f;
        }
        int i4 = 0;
        DataPointAtTime dataPointAtTime2 = dataPointAtTime;
        while (true) {
            DataPointAtTime dataPointAtTime3 = this.samples[i3];
            if (dataPointAtTime3 == null) {
                break;
            }
            float time = dataPointAtTime.getTime() - dataPointAtTime3.getTime();
            float fAbs = Math.abs(dataPointAtTime3.getTime() - dataPointAtTime2.getTime());
            DataPointAtTime dataPointAtTime4 = (this.strategy == Strategy.Lsq2 || this.isDataDifferential) ? dataPointAtTime3 : dataPointAtTime;
            if (time > 100.0f || fAbs > 40.0f) {
                break;
            }
            fArr[i4] = dataPointAtTime3.getDataPoint();
            fArr2[i4] = -time;
            if (i3 == 0) {
                i3 = 20;
            }
            i3--;
            i4++;
            if (i4 >= 20) {
                break;
            }
            dataPointAtTime2 = dataPointAtTime4;
        }
        if (i4 < this.minSampleSize) {
            return 0.0f;
        }
        int i5 = WhenMappings.f27973a[this.strategy.ordinal()];
        if (i5 == 1) {
            fM19556f = VelocityTrackerKt.m19556f(fArr, fArr2, i4, this.isDataDifferential);
        } else {
            if (i5 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            fM19556f = m19545b(fArr, fArr2, i4);
        }
        return fM19556f * 1000;
    }

    /* JADX INFO: renamed from: d */
    public final float m19548d(float maximumVelocity) {
        if (!(maximumVelocity > 0.0f)) {
            InlineClassHelperKt.m19569b("maximumVelocity should be a positive value. You specified=" + maximumVelocity);
        }
        float fM19547c = m19547c();
        if (fM19547c == 0.0f || Float.isNaN(fM19547c)) {
            return 0.0f;
        }
        return fM19547c > 0.0f ? RangesKt.m151906g(fM19547c, maximumVelocity) : RangesKt.m151902c(fM19547c, -maximumVelocity);
    }

    /* JADX INFO: renamed from: e */
    public final void m19549e() {
        ArraysKt.m150848C(this.samples, null, 0, 0, 6, null);
        this.index = 0;
    }
}
