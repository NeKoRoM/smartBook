package androidx.compose.p005ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0013R$\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n0\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/ui/node/NestedVectorStack;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "<init>", "()V", "", "a", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Object;", "Landroidx/compose/runtime/collection/MutableVector;", "vector", "", "c", "(Landroidx/compose/runtime/collection/MutableVector;)V", "", "I", "size", "", "[I", "currentIndexes", "", "[Landroidx/compose/runtime/collection/MutableVector;", "vectors", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NestedVectorStack<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int[] currentIndexes = new int[16];

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private MutableVector[] vectors = new MutableVector[16];

    /* JADX INFO: renamed from: a */
    public final boolean m20491a() {
        int i3 = this.size;
        return i3 > 0 && this.currentIndexes[i3 - 1] >= 0;
    }

    /* JADX INFO: renamed from: b */
    public final Object m20492b() {
        int i3 = this.size;
        if (i3 <= 0) {
            throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()");
        }
        int i4 = i3 - 1;
        int i5 = this.currentIndexes[i4];
        MutableVector mutableVector = this.vectors[i4];
        Intrinsics.m151741g(mutableVector);
        if (i5 > 0) {
            int[] iArr = this.currentIndexes;
            iArr[i4] = iArr[i4] - 1;
        } else if (i5 == 0) {
            this.vectors[i4] = null;
            this.size--;
        }
        return mutableVector.getContent()[i5];
    }

    /* JADX INFO: renamed from: c */
    public final void m20493c(MutableVector vector) {
        if (vector.m16073p()) {
            return;
        }
        int i3 = this.size;
        int[] iArr = this.currentIndexes;
        if (i3 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.m151743i(iArrCopyOf, "copyOf(this, newSize)");
            this.currentIndexes = iArrCopyOf;
            MutableVector[] mutableVectorArr = this.vectors;
            Object[] objArrCopyOf = Arrays.copyOf(mutableVectorArr, mutableVectorArr.length * 2);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            this.vectors = (MutableVector[]) objArrCopyOf;
        }
        this.currentIndexes[i3] = vector.getSize() - 1;
        this.vectors[i3] = vector;
        this.size++;
    }
}
