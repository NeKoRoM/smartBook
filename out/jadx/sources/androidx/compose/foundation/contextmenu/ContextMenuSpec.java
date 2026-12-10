package androidx.compose.foundation.contextmenu;

import androidx.annotation.VisibleForTesting;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.style.TextAlign;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\r\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001d\u0010\u0010\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\fR\u001d\u0010\u0013\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\fR\u001d\u0010\u0016\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\fR\u001d\u0010\u0018\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u001c\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\u0017\u0010\u001bR\u001d\u0010!\u001a\u00020\u001d8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010#\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\"\u0010\u000b\u001a\u0004\b\u0011\u0010\fR\u001d\u0010$\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\"\u0010\fR\u001d\u0010&\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010\u000b\u001a\u0004\b\u0014\u0010\fR\u001d\u0010,\u001a\u00020'8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001d\u00105\u001a\u00020'8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u0010+R\u001d\u00108\u001a\u00020'8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b6\u0010)\u001a\u0004\b7\u0010+\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00069"}, m150671d2 = {"Landroidx/compose/foundation/contextmenu/ContextMenuSpec;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/text/TextStyle;", "j", "(J)Landroidx/compose/ui/text/TextStyle;", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "()F", "ContainerWidthMin", "c", "a", "ContainerWidthMax", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", "ListItemHeight", "e", "h", "MenuContainerElevation", "f", "CornerRadius", "Landroidx/compose/ui/Alignment$Vertical;", "Landroidx/compose/ui/Alignment$Vertical;", "()Landroidx/compose/ui/Alignment$Vertical;", "LabelVerticalTextAlignment", "Landroidx/compose/ui/text/style/TextAlign;", "I", "getLabelHorizontalTextAlignment-e0LSkKk", "()I", "LabelHorizontalTextAlignment", "i", "HorizontalPadding", "VerticalPadding", CampaignEx.JSON_KEY_AD_K, "IconSize", "Landroidx/compose/ui/unit/TextUnit;", "l", "J", "getFontSize-XSAIIZE", "()J", "FontSize", "Landroidx/compose/ui/text/font/FontWeight;", "m", "Landroidx/compose/ui/text/font/FontWeight;", "getFontWeight", "()Landroidx/compose/ui/text/font/FontWeight;", "FontWeight", C13832nb.f102296q, "getLineHeight-XSAIIZE", "LineHeight", "o", "getLetterSpacing-XSAIIZE", "LetterSpacing", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@VisibleForTesting
@SourceDebugExtension
public final class ContextMenuSpec {

    /* JADX INFO: renamed from: a */
    public static final ContextMenuSpec f6120a = new ContextMenuSpec();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float ContainerWidthMin = C1840Dp.m23553h(InterfaceC13347c3.d.b.INSTANCE_DESTROYED);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float ContainerWidthMax = C1840Dp.m23553h(280);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float ListItemHeight = C1840Dp.m23553h(48);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float MenuContainerElevation = C1840Dp.m23553h(3);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final float CornerRadius = C1840Dp.m23553h(4);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final Alignment.Vertical LabelVerticalTextAlignment = Alignment.INSTANCE.m16917i();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final int LabelHorizontalTextAlignment = TextAlign.INSTANCE.m23426f();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final float HorizontalPadding = C1840Dp.m23553h(12);

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final float VerticalPadding = C1840Dp.m23553h(8);

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final float IconSize = C1840Dp.m23553h(24);

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final long FontSize = TextUnitKt.m23667f(14);

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final FontWeight FontWeight = FontWeight.INSTANCE.m22884c();

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final long LineHeight = TextUnitKt.m23667f(20);

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final long LetterSpacing = TextUnitKt.m23666e(0.1f);

    private ContextMenuSpec() {
    }

    /* JADX INFO: renamed from: a */
    public final float m4341a() {
        return ContainerWidthMax;
    }

    /* JADX INFO: renamed from: b */
    public final float m4342b() {
        return ContainerWidthMin;
    }

    /* JADX INFO: renamed from: c */
    public final float m4343c() {
        return CornerRadius;
    }

    /* JADX INFO: renamed from: d */
    public final float m4344d() {
        return HorizontalPadding;
    }

    /* JADX INFO: renamed from: e */
    public final float m4345e() {
        return IconSize;
    }

    /* JADX INFO: renamed from: f */
    public final Alignment.Vertical m4346f() {
        return LabelVerticalTextAlignment;
    }

    /* JADX INFO: renamed from: g */
    public final float m4347g() {
        return ListItemHeight;
    }

    /* JADX INFO: renamed from: h */
    public final float m4348h() {
        return MenuContainerElevation;
    }

    /* JADX INFO: renamed from: i */
    public final float m4349i() {
        return VerticalPadding;
    }

    /* JADX INFO: renamed from: j */
    public final TextStyle m4350j(long color) {
        int i3 = LabelHorizontalTextAlignment;
        return new TextStyle(color, FontSize, FontWeight, null, null, null, null, LetterSpacing, null, null, null, 0L, null, null, null, i3, 0, LineHeight, null, null, null, 0, 0, null, 16613240, null);
    }
}
