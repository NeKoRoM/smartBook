package androidx.compose.p005ui.geometry;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
@Immutable
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001(BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u001d\u0010\b\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\t\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b$\u0010#R\u001d\u0010\n\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010!\u001a\u0004\b\u001e\u0010#R\u001d\u0010\u000b\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b\u001c\u0010#R\u0011\u0010&\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b%\u0010\u001bR\u0011\u0010'\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b \u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006)"}, m150671d2 = {"Landroidx/compose/ui/geometry/RoundRect;", "", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "Landroidx/compose/ui/geometry/CornerRadius;", "topLeftCornerRadius", "topRightCornerRadius", "bottomRightCornerRadius", "bottomLeftCornerRadius", "<init>", "(FFFFJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "e", "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "g", "c", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "h", "()J", "i", "j", "width", "height", "Companion", "ui-geometry_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class RoundRect {

    /* JADX INFO: renamed from: j */
    private static final RoundRect f26379j = RoundRectKt.m17525d(0.0f, 0.0f, 0.0f, 0.0f, CornerRadius.INSTANCE.m17433a());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final float left;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float top;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float right;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float bottom;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long topLeftCornerRadius;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long topRightCornerRadius;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final long bottomRightCornerRadius;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long bottomLeftCornerRadius;

    private RoundRect(float f3, float f4, float f5, float f6, long j3, long j4, long j5, long j6) {
        this.left = f3;
        this.top = f4;
        this.right = f5;
        this.bottom = f6;
        this.topLeftCornerRadius = j3;
        this.topRightCornerRadius = j4;
        this.bottomRightCornerRadius = j5;
        this.bottomLeftCornerRadius = j6;
    }

    public /* synthetic */ RoundRect(float f3, float f4, float f5, float f6, long j3, long j4, long j5, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(f3, f4, f5, f6, j3, j4, j5, j6);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getBottomLeftCornerRadius() {
        return this.bottomLeftCornerRadius;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getBottomRightCornerRadius() {
        return this.bottomRightCornerRadius;
    }

    /* JADX INFO: renamed from: d */
    public final float m17515d() {
        return this.bottom - this.top;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getLeft() {
        return this.left;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoundRect)) {
            return false;
        }
        RoundRect roundRect = (RoundRect) other;
        return Float.compare(this.left, roundRect.left) == 0 && Float.compare(this.top, roundRect.top) == 0 && Float.compare(this.right, roundRect.right) == 0 && Float.compare(this.bottom, roundRect.bottom) == 0 && CornerRadius.m17427d(this.topLeftCornerRadius, roundRect.topLeftCornerRadius) && CornerRadius.m17427d(this.topRightCornerRadius, roundRect.topRightCornerRadius) && CornerRadius.m17427d(this.bottomRightCornerRadius, roundRect.bottomRightCornerRadius) && CornerRadius.m17427d(this.bottomLeftCornerRadius, roundRect.bottomLeftCornerRadius);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final float getRight() {
        return this.right;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final float getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getTopLeftCornerRadius() {
        return this.topLeftCornerRadius;
    }

    public int hashCode() {
        return (((((((((((((Float.floatToIntBits(this.left) * 31) + Float.floatToIntBits(this.top)) * 31) + Float.floatToIntBits(this.right)) * 31) + Float.floatToIntBits(this.bottom)) * 31) + CornerRadius.m17430g(this.topLeftCornerRadius)) * 31) + CornerRadius.m17430g(this.topRightCornerRadius)) * 31) + CornerRadius.m17430g(this.bottomRightCornerRadius)) * 31) + CornerRadius.m17430g(this.bottomLeftCornerRadius);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getTopRightCornerRadius() {
        return this.topRightCornerRadius;
    }

    /* JADX INFO: renamed from: j */
    public final float m17521j() {
        return this.right - this.left;
    }

    public String toString() {
        long j3 = this.topLeftCornerRadius;
        long j4 = this.topRightCornerRadius;
        long j5 = this.bottomRightCornerRadius;
        long j6 = this.bottomLeftCornerRadius;
        String str = GeometryUtilsKt.m17436a(this.left, 1) + ", " + GeometryUtilsKt.m17436a(this.top, 1) + ", " + GeometryUtilsKt.m17436a(this.right, 1) + ", " + GeometryUtilsKt.m17436a(this.bottom, 1);
        if (!CornerRadius.m17427d(j3, j4) || !CornerRadius.m17427d(j4, j5) || !CornerRadius.m17427d(j5, j6)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) CornerRadius.m17431h(j3)) + ", topRight=" + ((Object) CornerRadius.m17431h(j4)) + ", bottomRight=" + ((Object) CornerRadius.m17431h(j5)) + ", bottomLeft=" + ((Object) CornerRadius.m17431h(j6)) + ')';
        }
        if (CornerRadius.m17428e(j3) == CornerRadius.m17429f(j3)) {
            return "RoundRect(rect=" + str + ", radius=" + GeometryUtilsKt.m17436a(CornerRadius.m17428e(j3), 1) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + GeometryUtilsKt.m17436a(CornerRadius.m17428e(j3), 1) + ", y=" + GeometryUtilsKt.m17436a(CornerRadius.m17429f(j3), 1) + ')';
    }
}
