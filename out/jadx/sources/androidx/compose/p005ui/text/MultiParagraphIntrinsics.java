package androidx.compose.p005ui.text;

import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.style.TextDirection;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010 \u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0014\u0010\u001fR\u001b\u0010\"\u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b!\u0010\u001fR \u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b$\u0010\u001bR\u0014\u0010(\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010'¨\u0006)"}, m150671d2 = {"Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "Landroidx/compose/ui/text/AnnotatedString;", "annotatedString", "Landroidx/compose/ui/text/TextStyle;", TtmlNode.TAG_STYLE, "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "placeholders", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;)V", "Landroidx/compose/ui/text/ParagraphStyle;", "defaultStyle", "h", "(Landroidx/compose/ui/text/ParagraphStyle;Landroidx/compose/ui/text/ParagraphStyle;)Landroidx/compose/ui/text/ParagraphStyle;", "a", "Landroidx/compose/ui/text/AnnotatedString;", "e", "()Landroidx/compose/ui/text/AnnotatedString;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "g", "()Ljava/util/List;", "", "c", "Lkotlin/Lazy;", "()F", "minIntrinsicWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "maxIntrinsicWidth", "Landroidx/compose/ui/text/ParagraphIntrinsicInfo;", "f", "infoList", "", "()Z", "hasStaleResolvedFonts", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MultiParagraphIntrinsics implements ParagraphIntrinsics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AnnotatedString annotatedString;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List placeholders;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy minIntrinsicWidth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy maxIntrinsicWidth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List infoList;

    public MultiParagraphIntrinsics(AnnotatedString annotatedString, TextStyle textStyle, List list, Density density, FontFamily.Resolver resolver) {
        this.annotatedString = annotatedString;
        this.placeholders = list;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.minIntrinsicWidth = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<Float>() { // from class: androidx.compose.ui.text.MultiParagraphIntrinsics$minIntrinsicWidth$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                Object obj;
                ParagraphIntrinsics intrinsics;
                List infoList = this.f29723g.getInfoList();
                if (infoList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj2 = infoList.get(0);
                    float fMo22105a = ((ParagraphIntrinsicInfo) obj2).getIntrinsics().mo22105a();
                    int iP = CollectionsKt.m151044p(infoList);
                    int i3 = 1;
                    if (1 <= iP) {
                        while (true) {
                            Object obj3 = infoList.get(i3);
                            float fMo22105a2 = ((ParagraphIntrinsicInfo) obj3).getIntrinsics().mo22105a();
                            if (Float.compare(fMo22105a, fMo22105a2) < 0) {
                                obj2 = obj3;
                                fMo22105a = fMo22105a2;
                            }
                            if (i3 == iP) {
                                break;
                            }
                            i3++;
                        }
                    }
                    obj = obj2;
                }
                ParagraphIntrinsicInfo paragraphIntrinsicInfo = (ParagraphIntrinsicInfo) obj;
                return Float.valueOf((paragraphIntrinsicInfo == null || (intrinsics = paragraphIntrinsicInfo.getIntrinsics()) == null) ? 0.0f : intrinsics.mo22105a());
            }
        });
        this.maxIntrinsicWidth = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<Float>() { // from class: androidx.compose.ui.text.MultiParagraphIntrinsics$maxIntrinsicWidth$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                Object obj;
                ParagraphIntrinsics intrinsics;
                List infoList = this.f29722g.getInfoList();
                if (infoList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj2 = infoList.get(0);
                    float fMo22107d = ((ParagraphIntrinsicInfo) obj2).getIntrinsics().mo22107d();
                    int iP = CollectionsKt.m151044p(infoList);
                    int i3 = 1;
                    if (1 <= iP) {
                        while (true) {
                            Object obj3 = infoList.get(i3);
                            float fMo22107d2 = ((ParagraphIntrinsicInfo) obj3).getIntrinsics().mo22107d();
                            if (Float.compare(fMo22107d, fMo22107d2) < 0) {
                                obj2 = obj3;
                                fMo22107d = fMo22107d2;
                            }
                            if (i3 == iP) {
                                break;
                            }
                            i3++;
                        }
                    }
                    obj = obj2;
                }
                ParagraphIntrinsicInfo paragraphIntrinsicInfo = (ParagraphIntrinsicInfo) obj;
                return Float.valueOf((paragraphIntrinsicInfo == null || (intrinsics = paragraphIntrinsicInfo.getIntrinsics()) == null) ? 0.0f : intrinsics.mo22107d());
            }
        });
        ParagraphStyle paragraphStyle = textStyle.getParagraphStyle();
        List listM22036m = AnnotatedStringKt.m22036m(annotatedString, paragraphStyle);
        ArrayList arrayList = new ArrayList(listM22036m.size());
        int size = listM22036m.size();
        for (int i3 = 0; i3 < size; i3++) {
            AnnotatedString.Range range = (AnnotatedString.Range) listM22036m.get(i3);
            AnnotatedString annotatedStringM22037n = AnnotatedStringKt.m22037n(annotatedString, range.m22022f(), range.m22020d());
            arrayList.add(new ParagraphIntrinsicInfo(ParagraphIntrinsicsKt.m22142a(annotatedStringM22037n.getText(), textStyle.m22417I(m22104h((ParagraphStyle) range.m22021e(), paragraphStyle)), annotatedStringM22037n.m21995g(), MultiParagraphIntrinsicsKt.m22114b(getPlaceholders(), range.m22022f(), range.m22020d()), density, resolver), range.m22022f(), range.m22020d()));
        }
        this.infoList = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final ParagraphStyle m22104h(ParagraphStyle style, ParagraphStyle defaultStyle) {
        return !TextDirection.m23446j(style.getTextDirection(), TextDirection.INSTANCE.m23455f()) ? style : style.m22149a((IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW & 1) != 0 ? style.textAlign : 0, (IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW & 2) != 0 ? style.textDirection : defaultStyle.getTextDirection(), (IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW & 4) != 0 ? style.lineHeight : 0L, (IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW & 8) != 0 ? style.textIndent : null, (IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW & 16) != 0 ? style.platformStyle : null, (IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW & 32) != 0 ? style.lineHeightStyle : null, (IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW & 64) != 0 ? style.lineBreak : 0, (IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW & 128) != 0 ? style.hyphens : 0, (IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW & 256) != 0 ? style.textMotion : null);
    }

    @Override // androidx.compose.p005ui.text.ParagraphIntrinsics
    /* JADX INFO: renamed from: a */
    public float mo22105a() {
        return ((Number) this.minIntrinsicWidth.getValue()).floatValue();
    }

    @Override // androidx.compose.p005ui.text.ParagraphIntrinsics
    /* JADX INFO: renamed from: b */
    public boolean mo22106b() {
        List list = this.infoList;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((ParagraphIntrinsicInfo) list.get(i3)).getIntrinsics().mo22106b()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.p005ui.text.ParagraphIntrinsics
    /* JADX INFO: renamed from: d */
    public float mo22107d() {
        return ((Number) this.maxIntrinsicWidth.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final AnnotatedString getAnnotatedString() {
        return this.annotatedString;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getInfoList() {
        return this.infoList;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final List getPlaceholders() {
        return this.placeholders;
    }
}
