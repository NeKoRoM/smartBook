package androidx.compose.p005ui.text;

import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.text.style.ResolvedTextDirection;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0014J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\rJ\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b#\u0010\"J\u0018\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020(2\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b)\u0010*J\u001b\u0010,\u001a\u00020+2\u0006\u0010\u0018\u001a\u00020\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020(2\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b.\u0010*J\u001d\u00102\u001a\u0002012\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\n¢\u0006\u0004\b2\u00103J$\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b4\u00105J\u001a\u00107\u001a\u00020\u000e2\b\u00106\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\nH\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001d\u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b#\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010K\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b)\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010M\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b.\u0010H\u001a\u0004\bL\u0010JR\u001f\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0N8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0011\u0010U\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bO\u0010TR\u0011\u0010W\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bV\u0010TR\u0011\u0010Y\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bX\u0010TR\u0011\u0010[\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\bZ\u0010:\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\\"}, m150671d2 = {"Landroidx/compose/ui/text/TextLayoutResult;", "", "Landroidx/compose/ui/text/TextLayoutInput;", "layoutInput", "Landroidx/compose/ui/text/MultiParagraph;", "multiParagraph", "Landroidx/compose/ui/unit/IntSize;", "size", "<init>", "(Landroidx/compose/ui/text/TextLayoutInput;Landroidx/compose/ui/text/MultiParagraph;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "lineIndex", "u", "(I)I", "", "visibleEnd", "o", "(IZ)I", "", "v", "(I)F", "m", "s", "t", "offset", CampaignEx.JSON_KEY_AD_Q, "vertical", "r", "(F)I", "usePrimaryDirection", "j", "(IZ)F", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "y", "(I)Landroidx/compose/ui/text/style/ResolvedTextDirection;", "c", "Landroidx/compose/ui/geometry/Offset;", C14170v8.h.f104147L, "x", "(J)I", "Landroidx/compose/ui/geometry/Rect;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/text/TextRange;", "C", "(I)J", "e", "start", TtmlNode.END, "Landroidx/compose/ui/graphics/Path;", "z", "(II)Landroidx/compose/ui/graphics/Path;", "a", "(Landroidx/compose/ui/text/TextLayoutInput;J)Landroidx/compose/ui/text/TextLayoutResult;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/text/TextLayoutInput;", "l", "()Landroidx/compose/ui/text/TextLayoutInput;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/text/MultiParagraph;", "w", "()Landroidx/compose/ui/text/MultiParagraph;", "J", "B", "()J", "F", "h", "()F", "firstBaseline", CampaignEx.JSON_KEY_AD_K, "lastBaseline", "", "f", "Ljava/util/List;", "A", "()Ljava/util/List;", "placeholderRects", "()Z", "didOverflowHeight", "g", "didOverflowWidth", "i", "hasVisualOverflow", C13832nb.f102296q, "lineCount", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextLayoutResult {

    /* JADX INFO: renamed from: g */
    public static final int f29878g = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final TextLayoutInput layoutInput;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final MultiParagraph multiParagraph;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long size;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final float firstBaseline;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final float lastBaseline;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final List placeholderRects;

    private TextLayoutResult(TextLayoutInput textLayoutInput, MultiParagraph multiParagraph, long j3) {
        this.layoutInput = textLayoutInput;
        this.multiParagraph = multiParagraph;
        this.size = j3;
        this.firstBaseline = multiParagraph.m22081g();
        this.lastBaseline = multiParagraph.m22085k();
        this.placeholderRects = multiParagraph.getPlaceholderRects();
    }

    public /* synthetic */ TextLayoutResult(TextLayoutInput textLayoutInput, MultiParagraph multiParagraph, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(textLayoutInput, multiParagraph, j3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ TextLayoutResult m22344b(TextLayoutResult textLayoutResult, TextLayoutInput textLayoutInput, long j3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            textLayoutInput = textLayoutResult.layoutInput;
        }
        if ((i3 & 2) != 0) {
            j3 = textLayoutResult.size;
        }
        return textLayoutResult.m22349a(textLayoutInput, j3);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ int m22345p(TextLayoutResult textLayoutResult, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z2 = false;
        }
        return textLayoutResult.m22362o(i3, z2);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final List getPlaceholderRects() {
        return this.placeholderRects;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: C */
    public final long m22348C(int offset) {
        return this.multiParagraph.m22073B(offset);
    }

    /* JADX INFO: renamed from: a */
    public final TextLayoutResult m22349a(TextLayoutInput layoutInput, long size) {
        return new TextLayoutResult(layoutInput, this.multiParagraph, size, null);
    }

    /* JADX INFO: renamed from: c */
    public final ResolvedTextDirection m22350c(int offset) {
        return this.multiParagraph.m22077c(offset);
    }

    /* JADX INFO: renamed from: d */
    public final Rect m22351d(int offset) {
        return this.multiParagraph.m22078d(offset);
    }

    /* JADX INFO: renamed from: e */
    public final Rect m22352e(int offset) {
        return this.multiParagraph.m22079e(offset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextLayoutResult)) {
            return false;
        }
        TextLayoutResult textLayoutResult = (TextLayoutResult) other;
        return Intrinsics.m151739e(this.layoutInput, textLayoutResult.layoutInput) && Intrinsics.m151739e(this.multiParagraph, textLayoutResult.multiParagraph) && IntSize.m23635e(this.size, textLayoutResult.size) && this.firstBaseline == textLayoutResult.firstBaseline && this.lastBaseline == textLayoutResult.lastBaseline && Intrinsics.m151739e(this.placeholderRects, textLayoutResult.placeholderRects);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m22353f() {
        return this.multiParagraph.getDidExceedMaxLines() || ((float) IntSize.m23636f(this.size)) < this.multiParagraph.getHeight();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m22354g() {
        return ((float) IntSize.m23637g(this.size)) < this.multiParagraph.getWidth();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final float getFirstBaseline() {
        return this.firstBaseline;
    }

    public int hashCode() {
        return (((((((((this.layoutInput.hashCode() * 31) + this.multiParagraph.hashCode()) * 31) + IntSize.m23638h(this.size)) * 31) + Float.floatToIntBits(this.firstBaseline)) * 31) + Float.floatToIntBits(this.lastBaseline)) * 31) + this.placeholderRects.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m22356i() {
        return m22354g() || m22353f();
    }

    /* JADX INFO: renamed from: j */
    public final float m22357j(int offset, boolean usePrimaryDirection) {
        return this.multiParagraph.m22083i(offset, usePrimaryDirection);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final float getLastBaseline() {
        return this.lastBaseline;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final TextLayoutInput getLayoutInput() {
        return this.layoutInput;
    }

    /* JADX INFO: renamed from: m */
    public final float m22360m(int lineIndex) {
        return this.multiParagraph.m22086l(lineIndex);
    }

    /* JADX INFO: renamed from: n */
    public final int m22361n() {
        return this.multiParagraph.getLineCount();
    }

    /* JADX INFO: renamed from: o */
    public final int m22362o(int lineIndex, boolean visibleEnd) {
        return this.multiParagraph.m22088n(lineIndex, visibleEnd);
    }

    /* JADX INFO: renamed from: q */
    public final int m22363q(int offset) {
        return this.multiParagraph.m22089o(offset);
    }

    /* JADX INFO: renamed from: r */
    public final int m22364r(float vertical) {
        return this.multiParagraph.m22090p(vertical);
    }

    /* JADX INFO: renamed from: s */
    public final float m22365s(int lineIndex) {
        return this.multiParagraph.m22091q(lineIndex);
    }

    /* JADX INFO: renamed from: t */
    public final float m22366t(int lineIndex) {
        return this.multiParagraph.m22092r(lineIndex);
    }

    public String toString() {
        return "TextLayoutResult(layoutInput=" + this.layoutInput + ", multiParagraph=" + this.multiParagraph + ", size=" + ((Object) IntSize.m23639i(this.size)) + ", firstBaseline=" + this.firstBaseline + ", lastBaseline=" + this.lastBaseline + ", placeholderRects=" + this.placeholderRects + ')';
    }

    /* JADX INFO: renamed from: u */
    public final int m22367u(int lineIndex) {
        return this.multiParagraph.m22093s(lineIndex);
    }

    /* JADX INFO: renamed from: v */
    public final float m22368v(int lineIndex) {
        return this.multiParagraph.m22094t(lineIndex);
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final MultiParagraph getMultiParagraph() {
        return this.multiParagraph;
    }

    /* JADX INFO: renamed from: x */
    public final int m22370x(long position) {
        return this.multiParagraph.m22095u(position);
    }

    /* JADX INFO: renamed from: y */
    public final ResolvedTextDirection m22371y(int offset) {
        return this.multiParagraph.m22096v(offset);
    }

    /* JADX INFO: renamed from: z */
    public final Path m22372z(int start, int end) {
        return this.multiParagraph.m22098x(start, end);
    }
}
