package androidx.compose.material3.pulltorefresh;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\r\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/material3/pulltorefresh/ArrowValues;", "", "", "rotation", "startAngle", "endAngle", "scale", "<init>", "(FFFF)V", "a", "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class ArrowValues {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final float rotation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float startAngle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float endAngle;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float scale;

    public ArrowValues(float f3, float f4, float f5, float f6) {
        this.rotation = f3;
        this.startAngle = f4;
        this.endAngle = f5;
        this.scale = f6;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getEndAngle() {
        return this.endAngle;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getRotation() {
        return this.rotation;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getStartAngle() {
        return this.startAngle;
    }
}
