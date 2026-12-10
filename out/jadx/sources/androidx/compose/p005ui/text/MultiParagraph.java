package androidx.compose.p005ui.text;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.AbstractC1568q2;
import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.Shadow;
import androidx.compose.p005ui.graphics.drawscope.DrawStyle;
import androidx.compose.p005ui.text.platform.AndroidMultiParagraphDraw_androidKt;
import androidx.compose.p005ui.text.style.ResolvedTextDirection;
import androidx.compose.p005ui.text.style.TextDecoration;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJP\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001dø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 JX\u0010%\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001dø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u001d\u0010*\u001a\u00020)2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020#¢\u0006\u0004\b-\u0010.J\u0018\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020/ø\u0001\u0000¢\u0006\u0004\b1\u00102J(\u0010:\u001a\u0002092\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u0002032\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b<\u0010=J*\u0010B\u001a\u00020?2\u0006\u0010>\u001a\u0002092\u0006\u0010@\u001a\u00020?2\b\b\u0001\u0010A\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\bB\u0010CJ\u001d\u0010E\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010D\u001a\u00020\b¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020G2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\u00020G2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bJ\u0010IJ\u001b\u0010K\u001a\u0002092\u0006\u0010\f\u001a\u00020\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u0002032\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bM\u0010=J\u0015\u0010N\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\bN\u0010OJ\u0015\u0010P\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bP\u0010QJ\u0015\u0010R\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bR\u0010QJ\u0015\u0010S\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bS\u0010QJ\u0015\u0010T\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bT\u0010QJ\u0015\u0010U\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\bU\u0010OJ\u001f\u0010W\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010V\u001a\u00020\b¢\u0006\u0004\bW\u0010XR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010Y\u001a\u0004\bZ\u0010[R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\\\u0010\u0012\u001a\u0004\b]\u0010^R\u0017\u0010b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bJ\u0010_\u001a\u0004\b`\u0010aR\u0017\u0010f\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b<\u0010c\u001a\u0004\bd\u0010eR\u0017\u0010h\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bM\u0010c\u001a\u0004\bg\u0010eR\u0017\u0010j\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b`\u0010\u0012\u001a\u0004\bi\u0010^R\u001f\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030k8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR \u0010s\u001a\b\u0012\u0004\u0012\u00020q0k8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bg\u0010m\u001a\u0004\br\u0010oR\u0014\u0010v\u001a\u00020t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010uR\u0011\u0010w\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\bl\u0010eR\u0011\u0010y\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\bx\u0010e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006z"}, m150671d2 = {"Landroidx/compose/ui/text/MultiParagraph;", "", "Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "intrinsics", "Landroidx/compose/ui/unit/Constraints;", "constraints", "", "maxLines", "", "ellipsis", "<init>", "(Landroidx/compose/ui/text/MultiParagraphIntrinsics;JIZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "offset", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(I)V", "H", "lineIndex", "I", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/Shadow;", "shadow", "Landroidx/compose/ui/text/style/TextDecoration;", "decoration", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "drawStyle", "Landroidx/compose/ui/graphics/BlendMode;", "blendMode", "C", "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "Landroidx/compose/ui/graphics/Brush;", "brush", "", "alpha", "E", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "start", TtmlNode.END, "Landroidx/compose/ui/graphics/Path;", "x", "(II)Landroidx/compose/ui/graphics/Path;", "vertical", TtmlNode.TAG_P, "(F)I", "Landroidx/compose/ui/geometry/Offset;", C14170v8.h.f104147L, "u", "(J)I", "Landroidx/compose/ui/geometry/Rect;", "rect", "Landroidx/compose/ui/text/TextGranularity;", "granularity", "Landroidx/compose/ui/text/TextInclusionStrategy;", "inclusionStrategy", "Landroidx/compose/ui/text/TextRange;", "z", "(Landroidx/compose/ui/geometry/Rect;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Landroidx/compose/ui/geometry/Rect;", "range", "", "array", "arrayStart", "a", "(J[FI)[F", "usePrimaryDirection", "i", "(IZ)F", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "v", "(I)Landroidx/compose/ui/text/style/ResolvedTextDirection;", "c", "B", "(I)J", "e", "o", "(I)I", CampaignEx.JSON_KEY_AD_Q, "(I)F", "r", "t", "l", "s", "visibleEnd", C13832nb.f102296q, "(IZ)I", "Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "j", "()Landroidx/compose/ui/text/MultiParagraphIntrinsics;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getMaxLines", "()I", "Z", "f", "()Z", "didExceedMaxLines", "F", "A", "()F", "width", "h", "height", "m", "lineCount", "", "g", "Ljava/util/List;", "y", "()Ljava/util/List;", "placeholderRects", "Landroidx/compose/ui/text/ParagraphInfo;", "w", "paragraphInfoList", "Landroidx/compose/ui/text/AnnotatedString;", "()Landroidx/compose/ui/text/AnnotatedString;", "annotatedString", "firstBaseline", CampaignEx.JSON_KEY_AD_K, "lastBaseline", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MultiParagraph {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MultiParagraphIntrinsics intrinsics;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int maxLines;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean didExceedMaxLines;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float width;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float height;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int lineCount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List placeholderRects;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final List paragraphInfoList;

    private MultiParagraph(MultiParagraphIntrinsics multiParagraphIntrinsics, long j3, int i3, boolean z2) {
        boolean z3;
        this.intrinsics = multiParagraphIntrinsics;
        this.maxLines = i3;
        if (Constraints.m23520n(j3) != 0 || Constraints.m23519m(j3) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        List listM22109f = multiParagraphIntrinsics.getInfoList();
        int size = listM22109f.size();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i5 >= size) {
                z3 = false;
                break;
            }
            ParagraphIntrinsicInfo paragraphIntrinsicInfo = (ParagraphIntrinsicInfo) listM22109f.get(i5);
            Paragraph paragraphM22146c = ParagraphKt.m22146c(paragraphIntrinsicInfo.getIntrinsics(), ConstraintsKt.m23531b(0, Constraints.m23518l(j3), 0, Constraints.m23513g(j3) ? RangesKt.m151903d(Constraints.m23517k(j3) - ParagraphKt.m22147d(f3), i4) : Constraints.m23517k(j3), 5, null), this.maxLines - i6, z2);
            float height = f3 + paragraphM22146c.getHeight();
            int iMo21958r = i6 + paragraphM22146c.mo21958r();
            List list = listM22109f;
            arrayList.add(new ParagraphInfo(paragraphM22146c, paragraphIntrinsicInfo.getStartIndex(), paragraphIntrinsicInfo.getEndIndex(), i6, iMo21958r, f3, height));
            if (paragraphM22146c.mo21959s() || (iMo21958r == this.maxLines && i5 != CollectionsKt.m151044p(this.intrinsics.getInfoList()))) {
                z3 = true;
                i6 = iMo21958r;
                f3 = height;
                break;
            } else {
                i5++;
                i6 = iMo21958r;
                f3 = height;
                i4 = 0;
                listM22109f = list;
            }
        }
        this.height = f3;
        this.lineCount = i6;
        this.didExceedMaxLines = z3;
        this.paragraphInfoList = arrayList;
        this.width = Constraints.m23518l(j3);
        List arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i7);
            List listMo21938A = paragraphInfo.getParagraph().getPlaceholderRects();
            ArrayList arrayList3 = new ArrayList(listMo21938A.size());
            int size3 = listMo21938A.size();
            for (int i8 = 0; i8 < size3; i8++) {
                Rect rect = (Rect) listMo21938A.get(i8);
                arrayList3.add(rect != null ? paragraphInfo.m22128i(rect) : null);
            }
            CollectionsKt.m151060E(arrayList2, arrayList3);
        }
        if (arrayList2.size() < this.intrinsics.getPlaceholders().size()) {
            int size4 = this.intrinsics.getPlaceholders().size() - arrayList2.size();
            ArrayList arrayList4 = new ArrayList(size4);
            for (int i9 = 0; i9 < size4; i9++) {
                arrayList4.add(null);
            }
            arrayList2 = CollectionsKt.m151106T0(arrayList2, arrayList4);
        }
        this.placeholderRects = arrayList2;
    }

    public /* synthetic */ MultiParagraph(MultiParagraphIntrinsics multiParagraphIntrinsics, long j3, int i3, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(multiParagraphIntrinsics, j3, i3, z2);
    }

    /* JADX INFO: renamed from: G */
    private final void m22068G(int offset) {
        if (offset < 0 || offset >= m22071b().getText().length()) {
            throw new IllegalArgumentException(("offset(" + offset + ") is out of bounds [0, " + m22071b().length() + ')').toString());
        }
    }

    /* JADX INFO: renamed from: H */
    private final void m22069H(int offset) {
        if (offset < 0 || offset > m22071b().getText().length()) {
            throw new IllegalArgumentException(("offset(" + offset + ") is out of bounds [0, " + m22071b().length() + ']').toString());
        }
    }

    /* JADX INFO: renamed from: I */
    private final void m22070I(int lineIndex) {
        if (lineIndex < 0 || lineIndex >= this.lineCount) {
            throw new IllegalArgumentException(("lineIndex(" + lineIndex + ") is out of bounds [0, " + this.lineCount + ')').toString());
        }
    }

    /* JADX INFO: renamed from: b */
    private final AnnotatedString m22071b() {
        return this.intrinsics.getAnnotatedString();
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: B */
    public final long m22073B(int offset) {
        m22069H(offset);
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(offset == m22071b().length() ? CollectionsKt.m151044p(this.paragraphInfoList) : MultiParagraphKt.m22115a(this.paragraphInfoList, offset));
        return paragraphInfo.m22130k(paragraphInfo.getParagraph().mo21948h(paragraphInfo.m22136r(offset)), false);
    }

    /* JADX INFO: renamed from: C */
    public final void m22074C(Canvas canvas, long color, Shadow shadow, TextDecoration decoration, DrawStyle drawStyle, int blendMode) {
        canvas.mo17556e();
        List list = this.paragraphInfoList;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) list.get(i3);
            paragraphInfo.getParagraph().mo21957q(canvas, color, shadow, decoration, drawStyle, blendMode);
            canvas.mo17554b(0.0f, paragraphInfo.getParagraph().getHeight());
        }
        canvas.mo17567p();
    }

    /* JADX INFO: renamed from: E */
    public final void m22075E(Canvas canvas, Brush brush, float alpha, Shadow shadow, TextDecoration decoration, DrawStyle drawStyle, int blendMode) {
        AndroidMultiParagraphDraw_androidKt.m23201a(this, canvas, brush, alpha, shadow, decoration, drawStyle, blendMode);
    }

    /* JADX INFO: renamed from: a */
    public final float[] m22076a(final long range, final float[] array, int arrayStart) {
        m22068G(TextRange.m22393l(range));
        m22069H(TextRange.m22392k(range));
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f175967b = arrayStart;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        MultiParagraphKt.m22118d(this.paragraphInfoList, range, new Function1<ParagraphInfo, Unit>() { // from class: androidx.compose.ui.text.MultiParagraph$fillBoundingBoxes$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m22101b(ParagraphInfo paragraphInfo) {
                long j3 = range;
                float[] fArr = array;
                Ref.IntRef intRef2 = intRef;
                Ref.FloatRef floatRef2 = floatRef;
                long jM22402b = TextRangeKt.m22402b(paragraphInfo.m22136r(paragraphInfo.getStartIndex() > TextRange.m22393l(j3) ? paragraphInfo.getStartIndex() : TextRange.m22393l(j3)), paragraphInfo.m22136r(paragraphInfo.getEndIndex() < TextRange.m22392k(j3) ? paragraphInfo.getEndIndex() : TextRange.m22392k(j3)));
                paragraphInfo.getParagraph().mo21954n(jM22402b, fArr, intRef2.f175967b);
                int iM22391j = intRef2.f175967b + (TextRange.m22391j(jM22402b) * 4);
                for (int i3 = intRef2.f175967b; i3 < iM22391j; i3 += 4) {
                    int i4 = i3 + 1;
                    float f3 = fArr[i4];
                    float f4 = floatRef2.f175966b;
                    fArr[i4] = f3 + f4;
                    int i5 = i3 + 3;
                    fArr[i5] = fArr[i5] + f4;
                }
                intRef2.f175967b = iM22391j;
                floatRef2.f175966b += paragraphInfo.getParagraph().getHeight();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m22101b((ParagraphInfo) obj);
                return Unit.f175455a;
            }
        });
        return array;
    }

    /* JADX INFO: renamed from: c */
    public final ResolvedTextDirection m22077c(int offset) {
        m22069H(offset);
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(offset == m22071b().length() ? CollectionsKt.m151044p(this.paragraphInfoList) : MultiParagraphKt.m22115a(this.paragraphInfoList, offset));
        return paragraphInfo.getParagraph().mo21966z(paragraphInfo.m22136r(offset));
    }

    /* JADX INFO: renamed from: d */
    public final Rect m22078d(int offset) {
        m22068G(offset);
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(MultiParagraphKt.m22115a(this.paragraphInfoList, offset));
        return paragraphInfo.m22128i(paragraphInfo.getParagraph().mo21945e(paragraphInfo.m22136r(offset)));
    }

    /* JADX INFO: renamed from: e */
    public final Rect m22079e(int offset) {
        m22069H(offset);
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(offset == m22071b().length() ? CollectionsKt.m151044p(this.paragraphInfoList) : MultiParagraphKt.m22115a(this.paragraphInfoList, offset));
        return paragraphInfo.m22128i(paragraphInfo.getParagraph().mo21956p(paragraphInfo.m22136r(offset)));
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getDidExceedMaxLines() {
        return this.didExceedMaxLines;
    }

    /* JADX INFO: renamed from: g */
    public final float m22081g() {
        if (this.paragraphInfoList.isEmpty()) {
            return 0.0f;
        }
        return ((ParagraphInfo) this.paragraphInfoList.get(0)).getParagraph().mo21949i();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: i */
    public final float m22083i(int offset, boolean usePrimaryDirection) {
        m22069H(offset);
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(offset == m22071b().length() ? CollectionsKt.m151044p(this.paragraphInfoList) : MultiParagraphKt.m22115a(this.paragraphInfoList, offset));
        return paragraphInfo.getParagraph().mo21961u(paragraphInfo.m22136r(offset), usePrimaryDirection);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final MultiParagraphIntrinsics getIntrinsics() {
        return this.intrinsics;
    }

    /* JADX INFO: renamed from: k */
    public final float m22085k() {
        if (this.paragraphInfoList.isEmpty()) {
            return 0.0f;
        }
        ParagraphInfo paragraphInfo = (ParagraphInfo) CollectionsKt.m151093G0(this.paragraphInfoList);
        return paragraphInfo.m22133o(paragraphInfo.getParagraph().mo21963w());
    }

    /* JADX INFO: renamed from: l */
    public final float m22086l(int lineIndex) {
        m22070I(lineIndex);
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(MultiParagraphKt.m22116b(this.paragraphInfoList, lineIndex));
        return paragraphInfo.m22133o(paragraphInfo.getParagraph().mo21955o(paragraphInfo.m22137s(lineIndex)));
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getLineCount() {
        return this.lineCount;
    }

    /* JADX INFO: renamed from: n */
    public final int m22088n(int lineIndex, boolean visibleEnd) {
        m22070I(lineIndex);
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(MultiParagraphKt.m22116b(this.paragraphInfoList, lineIndex));
        return paragraphInfo.m22131m(paragraphInfo.getParagraph().mo21952l(paragraphInfo.m22137s(lineIndex), visibleEnd));
    }

    /* JADX INFO: renamed from: o */
    public final int m22089o(int offset) {
        int iM22115a;
        if (offset >= m22071b().length()) {
            iM22115a = CollectionsKt.m151044p(this.paragraphInfoList);
        } else {
            iM22115a = offset < 0 ? 0 : MultiParagraphKt.m22115a(this.paragraphInfoList, offset);
        }
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(iM22115a);
        return paragraphInfo.m22132n(paragraphInfo.getParagraph().mo21964x(paragraphInfo.m22136r(offset)));
    }

    /* JADX INFO: renamed from: p */
    public final int m22090p(float vertical) {
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(MultiParagraphKt.m22117c(this.paragraphInfoList, vertical));
        return paragraphInfo.m22123d() == 0 ? paragraphInfo.getStartLineIndex() : paragraphInfo.m22132n(paragraphInfo.getParagraph().mo21953m(paragraphInfo.m22138t(vertical)));
    }

    /* JADX INFO: renamed from: q */
    public final float m22091q(int lineIndex) {
        m22070I(lineIndex);
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(MultiParagraphKt.m22116b(this.paragraphInfoList, lineIndex));
        return paragraphInfo.getParagraph().mo21942b(paragraphInfo.m22137s(lineIndex));
    }

    /* JADX INFO: renamed from: r */
    public final float m22092r(int lineIndex) {
        m22070I(lineIndex);
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(MultiParagraphKt.m22116b(this.paragraphInfoList, lineIndex));
        return paragraphInfo.getParagraph().mo21943c(paragraphInfo.m22137s(lineIndex));
    }

    /* JADX INFO: renamed from: s */
    public final int m22093s(int lineIndex) {
        m22070I(lineIndex);
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(MultiParagraphKt.m22116b(this.paragraphInfoList, lineIndex));
        return paragraphInfo.m22131m(paragraphInfo.getParagraph().mo21951k(paragraphInfo.m22137s(lineIndex)));
    }

    /* JADX INFO: renamed from: t */
    public final float m22094t(int lineIndex) {
        m22070I(lineIndex);
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(MultiParagraphKt.m22116b(this.paragraphInfoList, lineIndex));
        return paragraphInfo.m22133o(paragraphInfo.getParagraph().mo21947g(paragraphInfo.m22137s(lineIndex)));
    }

    /* JADX INFO: renamed from: u */
    public final int m22095u(long position) {
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(MultiParagraphKt.m22117c(this.paragraphInfoList, Offset.m17463n(position)));
        return paragraphInfo.m22123d() == 0 ? paragraphInfo.getStartIndex() : paragraphInfo.m22131m(paragraphInfo.getParagraph().mo21950j(paragraphInfo.m22135q(position)));
    }

    /* JADX INFO: renamed from: v */
    public final ResolvedTextDirection m22096v(int offset) {
        m22069H(offset);
        ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(offset == m22071b().length() ? CollectionsKt.m151044p(this.paragraphInfoList) : MultiParagraphKt.m22115a(this.paragraphInfoList, offset));
        return paragraphInfo.getParagraph().mo21946f(paragraphInfo.m22136r(offset));
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final List getParagraphInfoList() {
        return this.paragraphInfoList;
    }

    /* JADX INFO: renamed from: x */
    public final Path m22098x(final int start, final int end) {
        if (start >= 0 && start <= end && end <= m22071b().getText().length()) {
            if (start == end) {
                return AndroidPath_androidKt.m17686a();
            }
            final Path pathM17686a = AndroidPath_androidKt.m17686a();
            MultiParagraphKt.m22118d(this.paragraphInfoList, TextRangeKt.m22402b(start, end), new Function1<ParagraphInfo, Unit>() { // from class: androidx.compose.ui.text.MultiParagraph$getPathForRange$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m22102b(ParagraphInfo paragraphInfo) {
                    AbstractC1568q2.m18760b(pathM17686a, paragraphInfo.m22129j(paragraphInfo.getParagraph().mo21960t(paragraphInfo.m22136r(start), paragraphInfo.m22136r(end))), 0L, 2, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m22102b((ParagraphInfo) obj);
                    return Unit.f175455a;
                }
            });
            return pathM17686a;
        }
        throw new IllegalArgumentException(("Start(" + start + ") or End(" + end + ") is out of range [0.." + m22071b().getText().length() + "), or start > end!").toString());
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final List getPlaceholderRects() {
        return this.placeholderRects;
    }

    /* JADX INFO: renamed from: z */
    public final long m22100z(Rect rect, int granularity, TextInclusionStrategy inclusionStrategy) {
        TextRange.Companion companion;
        TextRange.Companion companion2;
        int iM22117c = MultiParagraphKt.m22117c(this.paragraphInfoList, rect.m17499r());
        if (((ParagraphInfo) this.paragraphInfoList.get(iM22117c)).getBottom() >= rect.m17490i() || iM22117c == CollectionsKt.m151044p(this.paragraphInfoList)) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) this.paragraphInfoList.get(iM22117c);
            return ParagraphInfo.m22119l(paragraphInfo, paragraphInfo.getParagraph().mo21965y(paragraphInfo.m22134p(rect), granularity, inclusionStrategy), false, 1, null);
        }
        int iM22117c2 = MultiParagraphKt.m22117c(this.paragraphInfoList, rect.m17490i());
        long jM22400a = TextRange.INSTANCE.m22400a();
        while (true) {
            companion = TextRange.INSTANCE;
            if (!TextRange.m22388g(jM22400a, companion.m22400a()) || iM22117c > iM22117c2) {
                break;
            }
            ParagraphInfo paragraphInfo2 = (ParagraphInfo) this.paragraphInfoList.get(iM22117c);
            jM22400a = ParagraphInfo.m22119l(paragraphInfo2, paragraphInfo2.getParagraph().mo21965y(paragraphInfo2.m22134p(rect), granularity, inclusionStrategy), false, 1, null);
            iM22117c++;
        }
        if (TextRange.m22388g(jM22400a, companion.m22400a())) {
            return companion.m22400a();
        }
        long jM22400a2 = companion.m22400a();
        while (true) {
            companion2 = TextRange.INSTANCE;
            if (!TextRange.m22388g(jM22400a2, companion2.m22400a()) || iM22117c > iM22117c2) {
                break;
            }
            ParagraphInfo paragraphInfo3 = (ParagraphInfo) this.paragraphInfoList.get(iM22117c2);
            jM22400a2 = ParagraphInfo.m22119l(paragraphInfo3, paragraphInfo3.getParagraph().mo21965y(paragraphInfo3.m22134p(rect), granularity, inclusionStrategy), false, 1, null);
            iM22117c2--;
        }
        return TextRange.m22388g(jM22400a2, companion2.m22400a()) ? jM22400a : TextRangeKt.m22402b(TextRange.m22395n(jM22400a), TextRange.m22390i(jM22400a2));
    }
}
