package androidx.compose.p005ui.text;

import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.platform.AndroidParagraphIntrinsics_androidKt;
import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"", "text", "Landroidx/compose/ui/text/TextStyle;", TtmlNode.TAG_STYLE, "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "spanStyles", "Landroidx/compose/ui/text/Placeholder;", "placeholders", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "a", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;)Landroidx/compose/ui/text/ParagraphIntrinsics;", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ParagraphIntrinsicsKt {
    /* JADX INFO: renamed from: a */
    public static final ParagraphIntrinsics m22142a(String str, TextStyle textStyle, List list, List list2, Density density, FontFamily.Resolver resolver) {
        return AndroidParagraphIntrinsics_androidKt.m23214a(str, textStyle, list, list2, density, resolver);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ParagraphIntrinsics m22143b(String str, TextStyle textStyle, List list, List list2, Density density, FontFamily.Resolver resolver, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            list = CollectionsKt.m151042n();
        }
        List list3 = list;
        if ((i3 & 8) != 0) {
            list2 = CollectionsKt.m151042n();
        }
        return m22142a(str, textStyle, list3, list2, density, resolver);
    }
}
