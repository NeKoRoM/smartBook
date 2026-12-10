package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableObjectLongMap;
import androidx.collection.ObjectLongMapKt;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR$\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/foundation/lazy/layout/PrefetchMetrics;", "", "<init>", "()V", "", "new", "current", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JJ)J", "Landroidx/collection/MutableObjectLongMap;", "a", "Landroidx/collection/MutableObjectLongMap;", "f", "()Landroidx/collection/MutableObjectLongMap;", "averageCompositionTimeNanosByContentType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "h", "averageMeasureTimeNanosByContentType", "<set-?>", "c", "J", "e", "()J", "averageCompositionTimeNanos", "g", "averageMeasureTimeNanos", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@ExperimentalFoundationApi
@SourceDebugExtension
public final class PrefetchMetrics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableObjectLongMap averageCompositionTimeNanosByContentType = ObjectLongMapKt.m2591a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableObjectLongMap averageMeasureTimeNanosByContentType = ObjectLongMapKt.m2591a();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private long averageCompositionTimeNanos;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long averageMeasureTimeNanos;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final long m6384d(long j3, long current) {
        if (current == 0) {
            return j3;
        }
        long j4 = 4;
        return (j3 / j4) + ((current / j4) * ((long) 3));
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getAverageCompositionTimeNanos() {
        return this.averageCompositionTimeNanos;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final MutableObjectLongMap getAverageCompositionTimeNanosByContentType() {
        return this.averageCompositionTimeNanosByContentType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getAverageMeasureTimeNanos() {
        return this.averageMeasureTimeNanos;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final MutableObjectLongMap getAverageMeasureTimeNanosByContentType() {
        return this.averageMeasureTimeNanosByContentType;
    }
}
