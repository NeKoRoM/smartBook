package androidx.graphics.path;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0082 ¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018\"\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001e¨\u0006 "}, m150671d2 = {"Landroidx/graphics/path/ConicConverter;", "", "<init>", "()V", "", "conicPoints", "", "offset", "quadraticPoints", "", "weight", "tolerance", "internalConicToQuadratics", "([FI[FFF)I", "points", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([FI)Z", "", "a", "([FFFI)V", "<set-?>", "I", "c", "()I", "quadraticCount", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setCurrentQuadratic", "(I)V", "currentQuadratic", "[F", "quadraticData", "graphics-path_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ConicConverter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int quadraticCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int currentQuadratic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private float[] quadraticData = new float[TsExtractor.TS_STREAM_TYPE_HDMV_DTS];

    private final native int internalConicToQuadratics(float[] conicPoints, int offset, float[] quadraticPoints, float weight, float tolerance);

    /* JADX INFO: renamed from: a */
    public final void m31258a(float[] points, float weight, float tolerance, int offset) {
        Intrinsics.m151744j(points, "points");
        int iInternalConicToQuadratics = internalConicToQuadratics(points, offset, this.quadraticData, weight, tolerance);
        this.quadraticCount = iInternalConicToQuadratics;
        int i3 = (iInternalConicToQuadratics * 4) + 2;
        if (i3 > this.quadraticData.length) {
            float[] fArr = new float[i3];
            this.quadraticData = fArr;
            this.quadraticCount = internalConicToQuadratics(points, offset, fArr, weight, tolerance);
        }
        this.currentQuadratic = 0;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getCurrentQuadratic() {
        return this.currentQuadratic;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getQuadraticCount() {
        return this.quadraticCount;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m31261d(float[] points, int offset) {
        Intrinsics.m151744j(points, "points");
        int i3 = this.currentQuadratic;
        if (i3 >= this.quadraticCount) {
            return false;
        }
        int i4 = i3 * 4;
        float[] fArr = this.quadraticData;
        points[offset] = fArr[i4];
        points[offset + 1] = fArr[i4 + 1];
        points[offset + 2] = fArr[i4 + 2];
        points[offset + 3] = fArr[i4 + 3];
        points[offset + 4] = fArr[i4 + 4];
        points[offset + 5] = fArr[i4 + 5];
        this.currentQuadratic = i3 + 1;
        return true;
    }
}
