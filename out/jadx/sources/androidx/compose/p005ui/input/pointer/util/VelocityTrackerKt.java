package androidx.compose.p005ui.input.pointer.util;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.HistoricalChange;
import androidx.compose.p005ui.input.pointer.PointerEventKt;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0017\u001a3\u0010\t\u001a\u00020\b*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000e\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u001b\u0010\u0011\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000f\u001a9\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a/\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010 \u001a\u00020\u0006*\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010!\"0\u0010*\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8G@GX\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010#\u0012\u0004\b(\u0010)\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'\"0\u0010/\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8G@GX\u0087\u000e¢\u0006\u0018\n\u0004\b+\u0010#\u0012\u0004\b.\u0010)\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'*\u0018\b\u0002\u00100\"\b\u0012\u0004\u0012\u00020\u00120\u00002\b\u0012\u0004\u0012\u00020\u00120\u0000*\f\b\u0002\u00101\"\u00020\u00122\u00020\u0012¨\u00062"}, m150671d2 = {"", "Landroidx/compose/ui/input/pointer/util/DataPointAtTime;", "", "index", "", "time", "", "dataPoint", "", "j", "([Landroidx/compose/ui/input/pointer/util/DataPointAtTime;IJF)V", "Landroidx/compose/ui/input/pointer/util/VelocityTracker;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", NotificationCompat.CATEGORY_EVENT, "c", "(Landroidx/compose/ui/input/pointer/util/VelocityTracker;Landroidx/compose/ui/input/pointer/PointerInputChange;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "", "x", "y", "sampleCount", "degree", "coefficients", "i", "([F[FII[F)[F", "dataPoints", "", "isDataDifferential", "f", "([F[FIZ)F", "a", "g", "([F[F)F", "<set-?>", "Z", "getVelocityTrackerAddPointsFix", "()Z", "setVelocityTrackerAddPointsFix", "(Z)V", "getVelocityTrackerAddPointsFix$annotations", "()V", "VelocityTrackerAddPointsFix", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "h", "setVelocityTrackerStrategyUseImpulse", "getVelocityTrackerStrategyUseImpulse$annotations", "VelocityTrackerStrategyUseImpulse", "Matrix", "Vector", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class VelocityTrackerKt {

    /* JADX INFO: renamed from: a */
    private static boolean f27974a = true;

    /* JADX INFO: renamed from: b */
    private static boolean f27975b;

    /* JADX INFO: renamed from: c */
    public static final void m19553c(VelocityTracker velocityTracker, PointerInputChange pointerInputChange) {
        if (f27974a) {
            m19555e(velocityTracker, pointerInputChange);
        } else {
            m19554d(velocityTracker, pointerInputChange);
        }
    }

    /* JADX INFO: renamed from: d */
    private static final void m19554d(VelocityTracker velocityTracker, PointerInputChange pointerInputChange) {
        if (PointerEventKt.m19323b(pointerInputChange)) {
            velocityTracker.m19543g(pointerInputChange.getPosition());
            velocityTracker.m19542f();
        }
        long previousPosition = pointerInputChange.getPreviousPosition();
        List listM19399e = pointerInputChange.m19399e();
        int size = listM19399e.size();
        int i3 = 0;
        while (i3 < size) {
            HistoricalChange historicalChange = (HistoricalChange) listM19399e.get(i3);
            long jM17466q = Offset.m17466q(historicalChange.getPosition(), previousPosition);
            long position = historicalChange.getPosition();
            velocityTracker.m19543g(Offset.m17467r(velocityTracker.getCurrentPointerPositionAccumulator(), jM17466q));
            velocityTracker.m19537a(historicalChange.getUptimeMillis(), velocityTracker.getCurrentPointerPositionAccumulator());
            i3++;
            previousPosition = position;
        }
        velocityTracker.m19543g(Offset.m17467r(velocityTracker.getCurrentPointerPositionAccumulator(), Offset.m17466q(pointerInputChange.getPosition(), previousPosition)));
        velocityTracker.m19537a(pointerInputChange.getUptimeMillis(), velocityTracker.getCurrentPointerPositionAccumulator());
    }

    /* JADX INFO: renamed from: e */
    private static final void m19555e(VelocityTracker velocityTracker, PointerInputChange pointerInputChange) {
        if (PointerEventKt.m19323b(pointerInputChange)) {
            velocityTracker.m19542f();
        }
        if (!PointerEventKt.m19325d(pointerInputChange)) {
            List listM19399e = pointerInputChange.m19399e();
            int size = listM19399e.size();
            for (int i3 = 0; i3 < size; i3++) {
                HistoricalChange historicalChange = (HistoricalChange) listM19399e.get(i3);
                velocityTracker.m19537a(historicalChange.getUptimeMillis(), historicalChange.getOriginalEventPosition());
            }
            velocityTracker.m19537a(pointerInputChange.getUptimeMillis(), pointerInputChange.getOriginalEventPosition());
        }
        if (PointerEventKt.m19325d(pointerInputChange) && pointerInputChange.getUptimeMillis() - velocityTracker.getLastMoveEventTimeStamp() > 40) {
            velocityTracker.m19542f();
        }
        velocityTracker.m19544h(pointerInputChange.getUptimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final float m19556f(float[] fArr, float[] fArr2, int i3, boolean z2) {
        int i4 = i3 - 1;
        float f3 = fArr2[i4];
        float fSignum = 0.0f;
        int i5 = i4;
        while (i5 > 0) {
            int i6 = i5 - 1;
            float f4 = fArr2[i6];
            if (f3 != f4) {
                float f5 = (z2 ? -fArr[i6] : fArr[i5] - fArr[i6]) / (f3 - f4);
                fSignum += (f5 - (Math.signum(fSignum) * ((float) Math.sqrt(2 * Math.abs(fSignum))))) * Math.abs(f5);
                if (i5 == i4) {
                    fSignum *= 0.5f;
                }
            }
            i5--;
            f3 = f4;
        }
        return Math.signum(fSignum) * ((float) Math.sqrt(2 * Math.abs(fSignum)));
    }

    /* JADX INFO: renamed from: g */
    private static final float m19557g(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f3 = 0.0f;
        for (int i3 = 0; i3 < length; i3++) {
            f3 += fArr[i3] * fArr2[i3];
        }
        return f3;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m19558h() {
        return f27975b;
    }

    /* JADX INFO: renamed from: i */
    public static final float[] m19559i(float[] fArr, float[] fArr2, int i3, int i4, float[] fArr3) {
        int i5 = i4;
        if (i5 < 1) {
            InlineClassHelperKt.m19568a("The degree must be at positive integer");
        }
        if (i3 == 0) {
            InlineClassHelperKt.m19568a("At least one point must be provided");
        }
        if (i5 >= i3) {
            i5 = i3 - 1;
        }
        int i6 = i5 + 1;
        float[][] fArr4 = new float[i6][];
        for (int i7 = 0; i7 < i6; i7++) {
            fArr4[i7] = new float[i3];
        }
        for (int i8 = 0; i8 < i3; i8++) {
            fArr4[0][i8] = 1.0f;
            for (int i9 = 1; i9 < i6; i9++) {
                fArr4[i9][i8] = fArr4[i9 - 1][i8] * fArr[i8];
            }
        }
        float[][] fArr5 = new float[i6][];
        for (int i10 = 0; i10 < i6; i10++) {
            fArr5[i10] = new float[i3];
        }
        float[][] fArr6 = new float[i6][];
        for (int i11 = 0; i11 < i6; i11++) {
            fArr6[i11] = new float[i6];
        }
        int i12 = 0;
        while (i12 < i6) {
            float[] fArr7 = fArr5[i12];
            ArraysKt.m150875l(fArr4[i12], fArr7, 0, 0, i3);
            for (int i13 = 0; i13 < i12; i13++) {
                float[] fArr8 = fArr5[i13];
                float fM19557g = m19557g(fArr7, fArr8);
                for (int i14 = 0; i14 < i3; i14++) {
                    fArr7[i14] = fArr7[i14] - (fArr8[i14] * fM19557g);
                }
            }
            float fSqrt = (float) Math.sqrt(m19557g(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f3 = 1.0f / fSqrt;
            for (int i15 = 0; i15 < i3; i15++) {
                fArr7[i15] = fArr7[i15] * f3;
            }
            float[] fArr9 = fArr6[i12];
            int i16 = 0;
            while (i16 < i6) {
                fArr9[i16] = i16 < i12 ? 0.0f : m19557g(fArr7, fArr4[i16]);
                i16++;
            }
            i12++;
        }
        for (int i17 = i5; -1 < i17; i17--) {
            float fM19557g2 = m19557g(fArr5[i17], fArr2);
            float[] fArr10 = fArr6[i17];
            int i18 = i17 + 1;
            if (i18 <= i5) {
                int i19 = i5;
                while (true) {
                    fM19557g2 -= fArr10[i19] * fArr3[i19];
                    if (i19 != i18) {
                        i19--;
                    }
                }
            }
            fArr3[i17] = fM19557g2 / fArr10[i17];
        }
        return fArr3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m19560j(DataPointAtTime[] dataPointAtTimeArr, int i3, long j3, float f3) {
        DataPointAtTime dataPointAtTime = dataPointAtTimeArr[i3];
        if (dataPointAtTime == null) {
            dataPointAtTimeArr[i3] = new DataPointAtTime(j3, f3);
        } else {
            dataPointAtTime.m19525d(j3);
            dataPointAtTime.m19524c(f3);
        }
    }
}
