package androidx.compose.p005ui.platform;

import android.graphics.Matrix;
import androidx.compose.p005ui.graphics.AndroidMatrixConversions_androidKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B?\u00126\u0010\n\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00028\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0006\u001a\u00028\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0011RD\u0010\n\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010#\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001e\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006$"}, m150671d2 = {"Landroidx/compose/ui/platform/LayerMatrixCache;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "target", "Landroid/graphics/Matrix;", "matrix", "", "getMatrix", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "c", "()V", "Landroidx/compose/ui/graphics/Matrix;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)[F", "a", "Lkotlin/jvm/functions/Function2;", "Landroid/graphics/Matrix;", "androidMatrixCache", "previousAndroidMatrix", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "[F", "matrixCache", "e", "inverseMatrixCache", "", "f", "Z", "isDirty", "g", "isInverseDirty", "h", "isInverseValid", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LayerMatrixCache<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function2 getMatrix;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Matrix androidMatrixCache;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Matrix previousAndroidMatrix;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private float[] matrixCache;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private float[] inverseMatrixCache;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean isDirty = true;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean isInverseDirty = true;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isInverseValid = true;

    public LayerMatrixCache(Function2 function2) {
        this.getMatrix = function2;
    }

    /* JADX INFO: renamed from: a */
    public final float[] m21309a(Object target) {
        float[] fArrM17995c = this.inverseMatrixCache;
        if (fArrM17995c == null) {
            fArrM17995c = androidx.compose.p005ui.graphics.Matrix.m17995c(null, 1, null);
            this.inverseMatrixCache = fArrM17995c;
        }
        if (this.isInverseDirty) {
            this.isInverseValid = InvertMatrixKt.m21307a(m21310b(target), fArrM17995c);
            this.isInverseDirty = false;
        }
        if (this.isInverseValid) {
            return fArrM17995c;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final float[] m21310b(Object target) {
        float[] fArrM17995c = this.matrixCache;
        if (fArrM17995c == null) {
            fArrM17995c = androidx.compose.p005ui.graphics.Matrix.m17995c(null, 1, null);
            this.matrixCache = fArrM17995c;
        }
        if (!this.isDirty) {
            return fArrM17995c;
        }
        Matrix matrix = this.androidMatrixCache;
        if (matrix == null) {
            matrix = new Matrix();
            this.androidMatrixCache = matrix;
        }
        this.getMatrix.invoke(target, matrix);
        Matrix matrix2 = this.previousAndroidMatrix;
        if (matrix2 == null || !Intrinsics.m151739e(matrix, matrix2)) {
            AndroidMatrixConversions_androidKt.m17608b(fArrM17995c, matrix);
            this.androidMatrixCache = matrix2;
            this.previousAndroidMatrix = matrix;
        }
        this.isDirty = false;
        return fArrM17995c;
    }

    /* JADX INFO: renamed from: c */
    public final void m21311c() {
        this.isDirty = true;
        this.isInverseDirty = true;
    }
}
