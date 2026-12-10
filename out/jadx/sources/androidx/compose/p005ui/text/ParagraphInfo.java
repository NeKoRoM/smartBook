package androidx.compose.p005ui.text;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ\u0011\u0010\u0011\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u000fJ\u0011\u0010\u0012\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u000fJ\u0011\u0010\u0013\u001a\u00020\t*\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u00020\t*\u00020\t¢\u0006\u0004\b\u0015\u0010\u0014J\u0014\u0010\u0017\u001a\u00020\u0016*\u00020\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u00020\u0019*\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u00020\u0019*\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001bJ\u0011\u0010\u001e\u001a\u00020\u001d*\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010#\u001a\u00020 *\u00020 2\b\b\u0002\u0010\"\u001a\u00020!ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020!2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010)R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b1\u0010)R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00102\u001a\u0004\b6\u0010)\"\u0004\b7\u00108R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00102\u001a\u0004\b4\u0010)\"\u0004\b9\u00108R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010:\u001a\u0004\b-\u0010<\"\u0004\b?\u0010>R\u0011\u0010@\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b5\u0010)\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A"}, m150671d2 = {"Landroidx/compose/ui/text/ParagraphInfo;", "", "Landroidx/compose/ui/text/Paragraph;", "paragraph", "", "startIndex", "endIndex", "startLineIndex", "endLineIndex", "", "top", "bottom", "<init>", "(Landroidx/compose/ui/text/Paragraph;IIIIFF)V", "r", "(I)I", "m", "s", C13832nb.f102296q, "o", "(F)F", "t", "Landroidx/compose/ui/geometry/Offset;", CampaignEx.JSON_KEY_AD_Q, "(J)J", "Landroidx/compose/ui/geometry/Rect;", "i", "(Landroidx/compose/ui/geometry/Rect;)Landroidx/compose/ui/geometry/Rect;", TtmlNode.TAG_P, "Landroidx/compose/ui/graphics/Path;", "j", "(Landroidx/compose/ui/graphics/Path;)Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/text/TextRange;", "", "treatZeroAsNull", CampaignEx.JSON_KEY_AD_K, "(JZ)J", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/ui/text/Paragraph;", "e", "()Landroidx/compose/ui/text/Paragraph;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "f", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", "setStartLineIndex", "(I)V", "setEndLineIndex", "F", "h", "()F", "setTop", "(F)V", "setBottom", "length", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class ParagraphInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Paragraph paragraph;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int startIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int endIndex;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private int startLineIndex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private int endLineIndex;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private float top;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private float bottom;

    public ParagraphInfo(Paragraph paragraph, int i3, int i4, int i5, int i6, float f3, float f4) {
        this.paragraph = paragraph;
        this.startIndex = i3;
        this.endIndex = i4;
        this.startLineIndex = i5;
        this.endLineIndex = i6;
        this.top = f3;
        this.bottom = f4;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ long m22119l(ParagraphInfo paragraphInfo, long j3, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        return paragraphInfo.m22130k(j3, z2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getEndIndex() {
        return this.endIndex;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getEndLineIndex() {
        return this.endLineIndex;
    }

    /* JADX INFO: renamed from: d */
    public final int m22123d() {
        return this.endIndex - this.startIndex;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Paragraph getParagraph() {
        return this.paragraph;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParagraphInfo)) {
            return false;
        }
        ParagraphInfo paragraphInfo = (ParagraphInfo) other;
        return Intrinsics.m151739e(this.paragraph, paragraphInfo.paragraph) && this.startIndex == paragraphInfo.startIndex && this.endIndex == paragraphInfo.endIndex && this.startLineIndex == paragraphInfo.startLineIndex && this.endLineIndex == paragraphInfo.endLineIndex && Float.compare(this.top, paragraphInfo.top) == 0 && Float.compare(this.bottom, paragraphInfo.bottom) == 0;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getStartLineIndex() {
        return this.startLineIndex;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final float getTop() {
        return this.top;
    }

    public int hashCode() {
        return (((((((((((this.paragraph.hashCode() * 31) + this.startIndex) * 31) + this.endIndex) * 31) + this.startLineIndex) * 31) + this.endLineIndex) * 31) + Float.floatToIntBits(this.top)) * 31) + Float.floatToIntBits(this.bottom);
    }

    /* JADX INFO: renamed from: i */
    public final Rect m22128i(Rect rect) {
        return rect.m17483B(OffsetKt.m17475a(0.0f, this.top));
    }

    /* JADX INFO: renamed from: j */
    public final Path m22129j(Path path) {
        path.mo17662g(OffsetKt.m17475a(0.0f, this.top));
        return path;
    }

    /* JADX INFO: renamed from: k */
    public final long m22130k(long j3, boolean z2) {
        if (z2) {
            TextRange.Companion companion = TextRange.INSTANCE;
            if (TextRange.m22388g(j3, companion.m22400a())) {
                return companion.m22400a();
            }
        }
        return TextRangeKt.m22402b(m22131m(TextRange.m22395n(j3)), m22131m(TextRange.m22390i(j3)));
    }

    /* JADX INFO: renamed from: m */
    public final int m22131m(int i3) {
        return i3 + this.startIndex;
    }

    /* JADX INFO: renamed from: n */
    public final int m22132n(int i3) {
        return i3 + this.startLineIndex;
    }

    /* JADX INFO: renamed from: o */
    public final float m22133o(float f3) {
        return f3 + this.top;
    }

    /* JADX INFO: renamed from: p */
    public final Rect m22134p(Rect rect) {
        return rect.m17483B(OffsetKt.m17475a(0.0f, -this.top));
    }

    /* JADX INFO: renamed from: q */
    public final long m22135q(long j3) {
        return OffsetKt.m17475a(Offset.m17462m(j3), Offset.m17463n(j3) - this.top);
    }

    /* JADX INFO: renamed from: r */
    public final int m22136r(int i3) {
        return RangesKt.m151912m(i3, this.startIndex, this.endIndex) - this.startIndex;
    }

    /* JADX INFO: renamed from: s */
    public final int m22137s(int i3) {
        return i3 - this.startLineIndex;
    }

    /* JADX INFO: renamed from: t */
    public final float m22138t(float f3) {
        return f3 - this.top;
    }

    public String toString() {
        return "ParagraphInfo(paragraph=" + this.paragraph + ", startIndex=" + this.startIndex + ", endIndex=" + this.endIndex + ", startLineIndex=" + this.startLineIndex + ", endLineIndex=" + this.endLineIndex + ", top=" + this.top + ", bottom=" + this.bottom + ')';
    }
}
