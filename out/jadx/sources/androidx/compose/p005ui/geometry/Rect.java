package androidx.compose.p005ui.geometry;

import androidx.compose.runtime.Immutable;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
@Immutable
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001UB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\tH\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010#J8\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b'\u0010\u0019J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010+\u001a\u00020\u001a2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b0\u00101\u001a\u0004\b/\u0010#R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010.\u0012\u0004\b3\u00101\u001a\u0004\b2\u0010#R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010.\u0012\u0004\b5\u00101\u001a\u0004\b4\u0010#R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010.\u0012\u0004\b7\u00101\u001a\u0004\b6\u0010#R\u001a\u0010:\u001a\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b9\u00101\u001a\u0004\b8\u0010#R\u001a\u0010=\u001a\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b<\u00101\u001a\u0004\b;\u0010#R \u0010B\u001a\u00020>8FX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\bA\u00101\u001a\u0004\b?\u0010@R\u001a\u0010F\u001a\u00020\u001a8FX\u0087\u0004¢\u0006\f\u0012\u0004\bE\u00101\u001a\u0004\bC\u0010DR\u0017\u0010H\u001a\u00020\t8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bG\u0010@R\u0017\u0010J\u001a\u00020\t8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bI\u0010@R\u0017\u0010L\u001a\u00020\t8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bK\u0010@R\u0017\u0010N\u001a\u00020\t8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bM\u0010@R\u0017\u0010P\u001a\u00020\t8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bO\u0010@R\u0017\u0010R\u001a\u00020\t8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bQ\u0010@R\u0017\u0010T\u001a\u00020\t8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bS\u0010@\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006V"}, m150671d2 = {"Landroidx/compose/ui/geometry/Rect;", "", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "<init>", "(FFFF)V", "Landroidx/compose/ui/geometry/Offset;", "offset", "B", "(J)Landroidx/compose/ui/geometry/Rect;", "translateX", "translateY", "A", "(FF)Landroidx/compose/ui/geometry/Rect;", "other", "x", "(Landroidx/compose/ui/geometry/Rect;)Landroidx/compose/ui/geometry/Rect;", "otherLeft", "otherTop", "otherRight", "otherBottom", "w", "(FFFF)Landroidx/compose/ui/geometry/Rect;", "", "z", "(Landroidx/compose/ui/geometry/Rect;)Z", "f", "(J)Z", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "g", "", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "a", "F", "o", "getLeft$annotations", "()V", "r", "getTop$annotations", TtmlNode.TAG_P, "getRight$annotations", "i", "getBottom$annotations", "v", "getWidth$annotations", "width", C13832nb.f102296q, "getHeight$annotations", "height", "Landroidx/compose/ui/geometry/Size;", CampaignEx.JSON_KEY_AD_Q, "()J", "getSize-NH-jbRc$annotations", "size", "y", "()Z", "isEmpty$annotations", "isEmpty", "t", "topLeft", "s", "topCenter", "u", "topRight", "m", TtmlNode.CENTER, CampaignEx.JSON_KEY_AD_K, "bottomLeft", "j", "bottomCenter", "l", "bottomRight", "Companion", "ui-geometry_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class Rect {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static final Rect f26373f = new Rect(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final float left;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float top;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float right;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float bottom;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Landroidx/compose/ui/geometry/Rect$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/geometry/Rect;", "Zero", "Landroidx/compose/ui/geometry/Rect;", "a", "()Landroidx/compose/ui/geometry/Rect;", "getZero$annotations", "ui-geometry_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Rect m17508a() {
            return Rect.f26373f;
        }
    }

    public Rect(float f3, float f4, float f5, float f6) {
        this.left = f3;
        this.top = f4;
        this.right = f5;
        this.bottom = f6;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Rect m17481h(Rect rect, float f3, float f4, float f5, float f6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = rect.left;
        }
        if ((i3 & 2) != 0) {
            f4 = rect.top;
        }
        if ((i3 & 4) != 0) {
            f5 = rect.right;
        }
        if ((i3 & 8) != 0) {
            f6 = rect.bottom;
        }
        return rect.m17489g(f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: A */
    public final Rect m17482A(float translateX, float translateY) {
        return new Rect(this.left + translateX, this.top + translateY, this.right + translateX, this.bottom + translateY);
    }

    /* JADX INFO: renamed from: B */
    public final Rect m17483B(long offset) {
        return new Rect(this.left + Offset.m17462m(offset), this.top + Offset.m17463n(offset), this.right + Offset.m17462m(offset), this.bottom + Offset.m17463n(offset));
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getRight() {
        return this.right;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getBottom() {
        return this.bottom;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Rect)) {
            return false;
        }
        Rect rect = (Rect) other;
        return Float.compare(this.left, rect.left) == 0 && Float.compare(this.top, rect.top) == 0 && Float.compare(this.right, rect.right) == 0 && Float.compare(this.bottom, rect.bottom) == 0;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m17488f(long offset) {
        return Offset.m17462m(offset) >= this.left && Offset.m17462m(offset) < this.right && Offset.m17463n(offset) >= this.top && Offset.m17463n(offset) < this.bottom;
    }

    /* JADX INFO: renamed from: g */
    public final Rect m17489g(float left, float top, float right, float bottom) {
        return new Rect(left, top, right, bottom);
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.left) * 31) + Float.floatToIntBits(this.top)) * 31) + Float.floatToIntBits(this.right)) * 31) + Float.floatToIntBits(this.bottom);
    }

    /* JADX INFO: renamed from: i */
    public final float m17490i() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: j */
    public final long m17491j() {
        return OffsetKt.m17475a(this.left + (m17503v() / 2.0f), this.bottom);
    }

    /* JADX INFO: renamed from: k */
    public final long m17492k() {
        return OffsetKt.m17475a(this.left, this.bottom);
    }

    /* JADX INFO: renamed from: l */
    public final long m17493l() {
        return OffsetKt.m17475a(this.right, this.bottom);
    }

    /* JADX INFO: renamed from: m */
    public final long m17494m() {
        return OffsetKt.m17475a(this.left + (m17503v() / 2.0f), this.top + (m17495n() / 2.0f));
    }

    /* JADX INFO: renamed from: n */
    public final float m17495n() {
        return this.bottom - this.top;
    }

    /* JADX INFO: renamed from: o */
    public final float m17496o() {
        return this.left;
    }

    /* JADX INFO: renamed from: p */
    public final float m17497p() {
        return this.right;
    }

    /* JADX INFO: renamed from: q */
    public final long m17498q() {
        return SizeKt.m17544a(m17503v(), m17495n());
    }

    /* JADX INFO: renamed from: r */
    public final float m17499r() {
        return this.top;
    }

    /* JADX INFO: renamed from: s */
    public final long m17500s() {
        return OffsetKt.m17475a(this.left + (m17503v() / 2.0f), this.top);
    }

    /* JADX INFO: renamed from: t */
    public final long m17501t() {
        return OffsetKt.m17475a(this.left, this.top);
    }

    public String toString() {
        return "Rect.fromLTRB(" + GeometryUtilsKt.m17436a(this.left, 1) + ", " + GeometryUtilsKt.m17436a(this.top, 1) + ", " + GeometryUtilsKt.m17436a(this.right, 1) + ", " + GeometryUtilsKt.m17436a(this.bottom, 1) + ')';
    }

    /* JADX INFO: renamed from: u */
    public final long m17502u() {
        return OffsetKt.m17475a(this.right, this.top);
    }

    /* JADX INFO: renamed from: v */
    public final float m17503v() {
        return this.right - this.left;
    }

    /* JADX INFO: renamed from: w */
    public final Rect m17504w(float otherLeft, float otherTop, float otherRight, float otherBottom) {
        return new Rect(Math.max(this.left, otherLeft), Math.max(this.top, otherTop), Math.min(this.right, otherRight), Math.min(this.bottom, otherBottom));
    }

    /* JADX INFO: renamed from: x */
    public final Rect m17505x(Rect other) {
        return new Rect(Math.max(this.left, other.left), Math.max(this.top, other.top), Math.min(this.right, other.right), Math.min(this.bottom, other.bottom));
    }

    /* JADX INFO: renamed from: y */
    public final boolean m17506y() {
        return this.left >= this.right || this.top >= this.bottom;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m17507z(Rect other) {
        return this.right > other.left && other.right > this.left && this.bottom > other.top && other.bottom > this.top;
    }
}
