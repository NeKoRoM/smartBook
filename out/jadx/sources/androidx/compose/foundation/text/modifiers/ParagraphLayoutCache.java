package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.MultiParagraph;
import androidx.compose.p005ui.text.MultiParagraphIntrinsics;
import androidx.compose.p005ui.text.Paragraph;
import androidx.compose.p005ui.text.ParagraphIntrinsics;
import androidx.compose.p005ui.text.ParagraphIntrinsicsKt;
import androidx.compose.p005ui.text.ParagraphKt;
import androidx.compose.p005ui.text.TextLayoutInput;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.TextStyleKt;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.style.TextOverflow;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010 \u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011ø\u0001\u0000¢\u0006\u0004\b \u0010\u001cJ\u001d\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010#JH\u0010$\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\u0002H\u0016¢\u0006\u0004\b,\u0010-R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001c\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00105R\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00105R\u001c\u0010:\u001a\u0002088\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u00109R.\u0010A\u001a\u0004\u0018\u00010;2\b\u0010<\u001a\u0004\u0018\u00010;8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010=\u001a\u0004\b.\u0010>\"\u0004\b?\u0010@R$\u0010F\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010B\u001a\u0004\b6\u0010C\"\u0004\bD\u0010ER\"\u0010J\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u00107\u001a\u0004\b0\u0010G\"\u0004\bH\u0010IR(\u0010O\u001a\u00020K8\u0000@\u0000X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001b\u00109\u001a\u0004\b2\u0010L\"\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010QR\u0018\u0010T\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010SR\u0018\u0010V\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010UR\u001c\u0010W\u001a\u00020\u00168\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u00109R\u0016\u0010Y\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u00105R\u0016\u0010[\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u00105R\u0014\u0010]\u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\\\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006^"}, m150671d2 = {"Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "", "", "text", "Landroidx/compose/ui/text/TextStyle;", TtmlNode.TAG_STYLE, "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", "Landroidx/compose/ui/text/style/TextOverflow;", "overflow", "", "softWrap", "", "maxLines", "minLines", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/text/ParagraphIntrinsics;", C13832nb.f102296q, "(Landroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/ParagraphIntrinsics;", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/text/Paragraph;", "g", "(JLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/Paragraph;", "l", "(JLandroidx/compose/ui/unit/LayoutDirection;)Z", "", "i", "()V", "h", "width", "f", "(ILandroidx/compose/ui/unit/LayoutDirection;)I", TtmlNode.TAG_P, "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZII)V", "Landroidx/compose/ui/text/TextLayoutResult;", "o", "(Landroidx/compose/ui/text/TextStyle;)Landroidx/compose/ui/text/TextLayoutResult;", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/unit/LayoutDirection;)I", "j", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/text/TextStyle;", "c", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "e", "Z", "Landroidx/compose/foundation/text/modifiers/InlineDensity;", "J", "lastDensity", "Landroidx/compose/ui/unit/Density;", "value", "Landroidx/compose/ui/unit/Density;", "()Landroidx/compose/ui/unit/Density;", "m", "(Landroidx/compose/ui/unit/Density;)V", "density", "Landroidx/compose/ui/text/Paragraph;", "()Landroidx/compose/ui/text/Paragraph;", "setParagraph$foundation_release", "(Landroidx/compose/ui/text/Paragraph;)V", "paragraph", "()Z", "setDidOverflow$foundation_release", "(Z)V", "didOverflow", "Landroidx/compose/ui/unit/IntSize;", "()J", "setLayoutSize-ozmzZPI$foundation_release", "(J)V", "layoutSize", "Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "mMinLinesConstrainer", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "paragraphIntrinsics", "Landroidx/compose/ui/unit/LayoutDirection;", "intrinsicsLayoutDirection", "prevConstraints", CampaignEx.JSON_KEY_AD_Q, "cachedIntrinsicHeightInputWidth", "r", "cachedIntrinsicHeight", "()Lkotlin/Unit;", "observeFontChanges", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ParagraphLayoutCache {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private TextStyle style;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private FontFamily.Resolver fontFamilyResolver;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int overflow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean softWrap;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int maxLines;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int minLines;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private long lastDensity;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Density density;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Paragraph paragraph;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean didOverflow;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private long layoutSize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private MinLinesConstrainer mMinLinesConstrainer;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private ParagraphIntrinsics paragraphIntrinsics;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private LayoutDirection intrinsicsLayoutDirection;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private long prevConstraints;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int cachedIntrinsicHeightInputWidth;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int cachedIntrinsicHeight;

    private ParagraphLayoutCache(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i3, boolean z2, int i4, int i5) {
        this.text = str;
        this.style = textStyle;
        this.fontFamilyResolver = resolver;
        this.overflow = i3;
        this.softWrap = z2;
        this.maxLines = i4;
        this.minLines = i5;
        this.lastDensity = InlineDensity.INSTANCE.m8388a();
        this.layoutSize = IntSizeKt.m23642a(0, 0);
        this.prevConstraints = Constraints.INSTANCE.m23527c(0, 0);
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
    }

    public /* synthetic */ ParagraphLayoutCache(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i3, boolean z2, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, textStyle, resolver, i3, z2, i4, i5);
    }

    /* JADX INFO: renamed from: g */
    private final Paragraph m8416g(long constraints, LayoutDirection layoutDirection) {
        ParagraphIntrinsics paragraphIntrinsicsM8419n = m8419n(layoutDirection);
        return ParagraphKt.m22146c(paragraphIntrinsicsM8419n, LayoutUtilsKt.m8389a(constraints, this.softWrap, this.overflow, paragraphIntrinsicsM8419n.mo22107d()), LayoutUtilsKt.m8390b(this.softWrap, this.overflow, this.maxLines), TextOverflow.m23497f(this.overflow, TextOverflow.INSTANCE.m23502b()));
    }

    /* JADX INFO: renamed from: i */
    private final void m8417i() {
        this.paragraph = null;
        this.paragraphIntrinsics = null;
        this.intrinsicsLayoutDirection = null;
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
        this.prevConstraints = Constraints.INSTANCE.m23527c(0, 0);
        this.layoutSize = IntSizeKt.m23642a(0, 0);
        this.didOverflow = false;
    }

    /* JADX INFO: renamed from: l */
    private final boolean m8418l(long constraints, LayoutDirection layoutDirection) {
        ParagraphIntrinsics paragraphIntrinsics;
        Paragraph paragraph = this.paragraph;
        if (paragraph == null || (paragraphIntrinsics = this.paragraphIntrinsics) == null || paragraphIntrinsics.mo22106b() || layoutDirection != this.intrinsicsLayoutDirection) {
            return true;
        }
        if (Constraints.m23512f(constraints, this.prevConstraints)) {
            return false;
        }
        return Constraints.m23518l(constraints) != Constraints.m23518l(this.prevConstraints) || ((float) Constraints.m23517k(constraints)) < paragraph.getHeight() || paragraph.mo21959s();
    }

    /* JADX INFO: renamed from: n */
    private final ParagraphIntrinsics m8419n(LayoutDirection layoutDirection) {
        ParagraphIntrinsics paragraphIntrinsicsM22143b = this.paragraphIntrinsics;
        if (paragraphIntrinsicsM22143b == null || layoutDirection != this.intrinsicsLayoutDirection || paragraphIntrinsicsM22143b.mo22106b()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            String str = this.text;
            TextStyle textStyleM22450d = TextStyleKt.m22450d(this.style, layoutDirection);
            Density density = this.density;
            Intrinsics.m151741g(density);
            paragraphIntrinsicsM22143b = ParagraphIntrinsicsKt.m22143b(str, textStyleM22450d, null, null, density, this.fontFamilyResolver, 12, null);
        }
        this.paragraphIntrinsics = paragraphIntrinsicsM22143b;
        return paragraphIntrinsicsM22143b;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Density getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getDidOverflow() {
        return this.didOverflow;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getLayoutSize() {
        return this.layoutSize;
    }

    /* JADX INFO: renamed from: d */
    public final Unit m8423d() {
        ParagraphIntrinsics paragraphIntrinsics = this.paragraphIntrinsics;
        if (paragraphIntrinsics != null) {
            paragraphIntrinsics.mo22106b();
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Paragraph getParagraph() {
        return this.paragraph;
    }

    /* JADX INFO: renamed from: f */
    public final int m8425f(int width, LayoutDirection layoutDirection) {
        int i3 = this.cachedIntrinsicHeightInputWidth;
        int i4 = this.cachedIntrinsicHeight;
        if (width == i3 && i3 != -1) {
            return i4;
        }
        int iM7245a = TextDelegateKt.m7245a(m8416g(ConstraintsKt.m23530a(0, width, 0, Integer.MAX_VALUE), layoutDirection).getHeight());
        this.cachedIntrinsicHeightInputWidth = width;
        this.cachedIntrinsicHeight = iM7245a;
        return iM7245a;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m8426h(long constraints, LayoutDirection layoutDirection) {
        boolean z2 = true;
        if (this.minLines > 1) {
            MinLinesConstrainer.Companion companion = MinLinesConstrainer.INSTANCE;
            MinLinesConstrainer minLinesConstrainer = this.mMinLinesConstrainer;
            TextStyle textStyle = this.style;
            Density density = this.density;
            Intrinsics.m151741g(density);
            MinLinesConstrainer minLinesConstrainerM8399a = companion.m8399a(minLinesConstrainer, layoutDirection, textStyle, density, this.fontFamilyResolver);
            this.mMinLinesConstrainer = minLinesConstrainerM8399a;
            constraints = minLinesConstrainerM8399a.m8394c(constraints, this.minLines);
        }
        boolean z3 = false;
        if (m8418l(constraints, layoutDirection)) {
            Paragraph paragraphM8416g = m8416g(constraints, layoutDirection);
            this.prevConstraints = constraints;
            long jM23535f = ConstraintsKt.m23535f(constraints, IntSizeKt.m23642a(TextDelegateKt.m7245a(paragraphM8416g.getWidth()), TextDelegateKt.m7245a(paragraphM8416g.getHeight())));
            this.layoutSize = jM23535f;
            if (!TextOverflow.m23497f(this.overflow, TextOverflow.INSTANCE.m23503c()) && (IntSize.m23637g(jM23535f) < paragraphM8416g.getWidth() || IntSize.m23636f(jM23535f) < paragraphM8416g.getHeight())) {
                z3 = true;
            }
            this.didOverflow = z3;
            this.paragraph = paragraphM8416g;
            return true;
        }
        if (!Constraints.m23512f(constraints, this.prevConstraints)) {
            Paragraph paragraph = this.paragraph;
            Intrinsics.m151741g(paragraph);
            long jM23535f2 = ConstraintsKt.m23535f(constraints, IntSizeKt.m23642a(TextDelegateKt.m7245a(Math.min(paragraph.mo21944d(), paragraph.getWidth())), TextDelegateKt.m7245a(paragraph.getHeight())));
            this.layoutSize = jM23535f2;
            if (TextOverflow.m23497f(this.overflow, TextOverflow.INSTANCE.m23503c()) || (IntSize.m23637g(jM23535f2) >= paragraph.getWidth() && IntSize.m23636f(jM23535f2) >= paragraph.getHeight())) {
                z2 = false;
            }
            this.didOverflow = z2;
            this.prevConstraints = constraints;
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final int m8427j(LayoutDirection layoutDirection) {
        return TextDelegateKt.m7245a(m8419n(layoutDirection).mo22107d());
    }

    /* JADX INFO: renamed from: k */
    public final int m8428k(LayoutDirection layoutDirection) {
        return TextDelegateKt.m7245a(m8419n(layoutDirection).mo22105a());
    }

    /* JADX INFO: renamed from: m */
    public final void m8429m(Density density) {
        Density density2 = this.density;
        long jM8380d = density != null ? InlineDensity.m8380d(density) : InlineDensity.INSTANCE.m8388a();
        if (density2 == null) {
            this.density = density;
            this.lastDensity = jM8380d;
        } else if (density == null || !InlineDensity.m8382f(this.lastDensity, jM8380d)) {
            this.density = density;
            this.lastDensity = jM8380d;
            m8417i();
        }
    }

    /* JADX INFO: renamed from: o */
    public final TextLayoutResult m8430o(TextStyle style) {
        Density density;
        LayoutDirection layoutDirection = this.intrinsicsLayoutDirection;
        if (layoutDirection == null || (density = this.density) == null) {
            return null;
        }
        AnnotatedString annotatedString = new AnnotatedString(this.text, null, null, 6, null);
        if (this.paragraph == null || this.paragraphIntrinsics == null) {
            return null;
        }
        long jM23510d = Constraints.m23510d(this.prevConstraints, 0, 0, 0, 0, 10, null);
        return new TextLayoutResult(new TextLayoutInput(annotatedString, style, CollectionsKt.m151042n(), this.maxLines, this.softWrap, this.overflow, density, layoutDirection, this.fontFamilyResolver, jM23510d, (DefaultConstructorMarker) null), new MultiParagraph(new MultiParagraphIntrinsics(annotatedString, style, CollectionsKt.m151042n(), density, this.fontFamilyResolver), jM23510d, this.maxLines, TextOverflow.m23497f(this.overflow, TextOverflow.INSTANCE.m23502b()), null), this.layoutSize, null);
    }

    /* JADX INFO: renamed from: p */
    public final void m8431p(String text, TextStyle style, FontFamily.Resolver fontFamilyResolver, int overflow, boolean softWrap, int maxLines, int minLines) {
        this.text = text;
        this.style = style;
        this.fontFamilyResolver = fontFamilyResolver;
        this.overflow = overflow;
        this.softWrap = softWrap;
        this.maxLines = maxLines;
        this.minLines = minLines;
        m8417i();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ParagraphLayoutCache(paragraph=");
        sb.append(this.paragraph != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) InlineDensity.m8386j(this.lastDensity));
        sb.append(')');
        return sb.toString();
    }
}
