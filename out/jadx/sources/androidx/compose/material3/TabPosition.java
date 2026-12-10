package androidx.compose.material3;

import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001d\u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00028Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/material3/TabPosition;", "", "Landroidx/compose/ui/unit/Dp;", TtmlNode.LEFT, "width", "contentWidth", "<init>", "(FFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", TtmlNode.RIGHT, "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TabPosition {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final float left;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final float width;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final float contentWidth;

    private TabPosition(float f3, float f4, float f5) {
        this.left = f3;
        this.width = f4;
        this.contentWidth = f5;
    }

    public /* synthetic */ TabPosition(float f3, float f4, float f5, DefaultConstructorMarker defaultConstructorMarker) {
        this(f3, f4, f5);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getContentWidth() {
        return this.contentWidth;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: c */
    public final float m13030c() {
        return C1840Dp.m23553h(this.left + this.width);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabPosition)) {
            return false;
        }
        TabPosition tabPosition = (TabPosition) other;
        return C1840Dp.m23555j(this.left, tabPosition.left) && C1840Dp.m23555j(this.width, tabPosition.width) && C1840Dp.m23555j(this.contentWidth, tabPosition.contentWidth);
    }

    public int hashCode() {
        return (((C1840Dp.m23556k(this.left) * 31) + C1840Dp.m23556k(this.width)) * 31) + C1840Dp.m23556k(this.contentWidth);
    }

    public String toString() {
        return "TabPosition(left=" + ((Object) C1840Dp.m23557l(this.left)) + ", right=" + ((Object) C1840Dp.m23557l(m13030c())) + ", width=" + ((Object) C1840Dp.m23557l(this.width)) + ", contentWidth=" + ((Object) C1840Dp.m23557l(this.contentWidth)) + ')';
    }
}
