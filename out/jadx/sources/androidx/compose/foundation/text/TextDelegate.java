package androidx.compose.foundation.text;

import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.MultiParagraph;
import androidx.compose.p005ui.text.MultiParagraphIntrinsics;
import androidx.compose.p005ui.text.TextLayoutInput;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.TextStyleKt;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.style.TextOverflow;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Stable;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes8.dex */
@Stable
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000 #2\u00020\u0001:\u0001LBe\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010 J,\u0010#\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!ø\u0001\u0000¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b1\u00100R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001d\u0010\f\u001a\u00020\u000b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b6\u00100R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b%\u00108R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b)\u0010;R#\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0006¢\u0006\f\n\u0004\b3\u0010<\u001a\u0004\b9\u0010=R$\u0010D\u001a\u0004\u0018\u00010>8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010I\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010 R\u0014\u0010J\u001a\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u0010AR\u0011\u0010K\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b-\u00100\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006M"}, m150671d2 = {"Landroidx/compose/foundation/text/TextDelegate;", "", "Landroidx/compose/ui/text/AnnotatedString;", "text", "Landroidx/compose/ui/text/TextStyle;", TtmlNode.TAG_STYLE, "", "maxLines", "minLines", "", "softWrap", "Landroidx/compose/ui/text/style/TextOverflow;", "overflow", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "placeholders", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;IIZILandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/text/MultiParagraph;", C13832nb.f102296q, "(JLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/MultiParagraph;", "", "m", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "Landroidx/compose/ui/text/TextLayoutResult;", "prevResult", "l", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/TextLayoutResult;)Landroidx/compose/ui/text/TextLayoutResult;", "a", "Landroidx/compose/ui/text/AnnotatedString;", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/ui/text/AnnotatedString;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/text/TextStyle;", "j", "()Landroidx/compose/ui/text/TextStyle;", "c", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "e", "Z", "i", "()Z", "f", "g", "Landroidx/compose/ui/unit/Density;", "()Landroidx/compose/ui/unit/Density;", "h", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "Ljava/util/List;", "()Ljava/util/List;", "Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "getParagraphIntrinsics$foundation_release", "()Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "setParagraphIntrinsics$foundation_release", "(Landroidx/compose/ui/text/MultiParagraphIntrinsics;)V", "paragraphIntrinsics", "Landroidx/compose/ui/unit/LayoutDirection;", "getIntrinsicsLayoutDirection$foundation_release", "()Landroidx/compose/ui/unit/LayoutDirection;", "setIntrinsicsLayoutDirection$foundation_release", "intrinsicsLayoutDirection", "nonNullIntrinsics", "maxIntrinsicWidth", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextDelegate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AnnotatedString text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TextStyle style;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int maxLines;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int minLines;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean softWrap;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int overflow;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Density density;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final FontFamily.Resolver fontFamilyResolver;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final List placeholders;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private MultiParagraphIntrinsics paragraphIntrinsics;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private LayoutDirection intrinsicsLayoutDirection;

    private TextDelegate(AnnotatedString annotatedString, TextStyle textStyle, int i3, int i4, boolean z2, int i5, Density density, FontFamily.Resolver resolver, List list) {
        this.text = annotatedString;
        this.style = textStyle;
        this.maxLines = i3;
        this.minLines = i4;
        this.softWrap = z2;
        this.overflow = i5;
        this.density = density;
        this.fontFamilyResolver = resolver;
        this.placeholders = list;
        if (i3 <= 0) {
            throw new IllegalArgumentException("no maxLines");
        }
        if (i4 <= 0) {
            throw new IllegalArgumentException("no minLines");
        }
        if (i4 > i3) {
            throw new IllegalArgumentException("minLines greater than maxLines");
        }
    }

    public /* synthetic */ TextDelegate(AnnotatedString annotatedString, TextStyle textStyle, int i3, int i4, boolean z2, int i5, Density density, FontFamily.Resolver resolver, List list, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, textStyle, (i6 & 4) != 0 ? Integer.MAX_VALUE : i3, (i6 & 8) != 0 ? 1 : i4, (i6 & 16) != 0 ? true : z2, (i6 & 32) != 0 ? TextOverflow.INSTANCE.m23501a() : i5, density, resolver, (i6 & 256) != 0 ? CollectionsKt.m151042n() : list, null);
    }

    public /* synthetic */ TextDelegate(AnnotatedString annotatedString, TextStyle textStyle, int i3, int i4, boolean z2, int i5, Density density, FontFamily.Resolver resolver, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, textStyle, i3, i4, z2, i5, density, resolver, list);
    }

    /* JADX INFO: renamed from: f */
    private final MultiParagraphIntrinsics m7231f() {
        MultiParagraphIntrinsics multiParagraphIntrinsics = this.paragraphIntrinsics;
        if (multiParagraphIntrinsics != null) {
            return multiParagraphIntrinsics;
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    /* JADX INFO: renamed from: n */
    private final MultiParagraph m7232n(long constraints, LayoutDirection layoutDirection) {
        m7244m(layoutDirection);
        int iM23520n = Constraints.m23520n(constraints);
        int iM23518l = ((this.softWrap || TextOverflow.m23497f(this.overflow, TextOverflow.INSTANCE.m23502b())) && Constraints.m23514h(constraints)) ? Constraints.m23518l(constraints) : Integer.MAX_VALUE;
        int i3 = (this.softWrap || !TextOverflow.m23497f(this.overflow, TextOverflow.INSTANCE.m23502b())) ? this.maxLines : 1;
        if (iM23520n != iM23518l) {
            iM23518l = RangesKt.m151912m(m7235c(), iM23520n, iM23518l);
        }
        return new MultiParagraph(m7231f(), Constraints.INSTANCE.m23526b(0, iM23518l, 0, Constraints.m23517k(constraints)), i3, TextOverflow.m23497f(this.overflow, TextOverflow.INSTANCE.m23502b()), null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Density getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final FontFamily.Resolver getFontFamilyResolver() {
        return this.fontFamilyResolver;
    }

    /* JADX INFO: renamed from: c */
    public final int m7235c() {
        return TextDelegateKt.m7245a(m7231f().mo22107d());
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getMaxLines() {
        return this.maxLines;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMinLines() {
        return this.minLines;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getOverflow() {
        return this.overflow;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final List getPlaceholders() {
        return this.placeholders;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getSoftWrap() {
        return this.softWrap;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final AnnotatedString getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: l */
    public final TextLayoutResult m7243l(long constraints, LayoutDirection layoutDirection, TextLayoutResult prevResult) {
        if (prevResult != null && TextLayoutHelperKt.m7340a(prevResult, this.text, this.style, this.placeholders, this.maxLines, this.softWrap, this.overflow, this.density, layoutDirection, this.fontFamilyResolver, constraints)) {
            return prevResult.m22349a(new TextLayoutInput(prevResult.getLayoutInput().getText(), this.style, prevResult.getLayoutInput().getPlaceholders(), prevResult.getLayoutInput().getMaxLines(), prevResult.getLayoutInput().getSoftWrap(), prevResult.getLayoutInput().getOverflow(), prevResult.getLayoutInput().getDensity(), prevResult.getLayoutInput().getLayoutDirection(), prevResult.getLayoutInput().getFontFamilyResolver(), constraints, (DefaultConstructorMarker) null), ConstraintsKt.m23535f(constraints, IntSizeKt.m23642a(TextDelegateKt.m7245a(prevResult.getMultiParagraph().getWidth()), TextDelegateKt.m7245a(prevResult.getMultiParagraph().getHeight()))));
        }
        MultiParagraph multiParagraphM7232n = m7232n(constraints, layoutDirection);
        return new TextLayoutResult(new TextLayoutInput(this.text, this.style, this.placeholders, this.maxLines, this.softWrap, this.overflow, this.density, layoutDirection, this.fontFamilyResolver, constraints, (DefaultConstructorMarker) null), multiParagraphM7232n, ConstraintsKt.m23535f(constraints, IntSizeKt.m23642a(TextDelegateKt.m7245a(multiParagraphM7232n.getWidth()), TextDelegateKt.m7245a(multiParagraphM7232n.getHeight()))), null);
    }

    /* JADX INFO: renamed from: m */
    public final void m7244m(LayoutDirection layoutDirection) {
        MultiParagraphIntrinsics multiParagraphIntrinsics = this.paragraphIntrinsics;
        if (multiParagraphIntrinsics == null || layoutDirection != this.intrinsicsLayoutDirection || multiParagraphIntrinsics.mo22106b()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            multiParagraphIntrinsics = new MultiParagraphIntrinsics(this.text, TextStyleKt.m22450d(this.style, layoutDirection), this.placeholders, this.density, this.fontFamilyResolver);
        }
        this.paragraphIntrinsics = multiParagraphIntrinsics;
    }
}
