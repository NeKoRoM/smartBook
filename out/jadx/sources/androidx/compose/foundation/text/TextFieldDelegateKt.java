package androidx.compose.foundation.text;

import androidx.compose.p005ui.text.Paragraph;
import androidx.compose.p005ui.text.ParagraphKt;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSizeKt;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a;\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0010\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/ui/text/TextStyle;", TtmlNode.TAG_STYLE, "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", "", "text", "", "maxLines", "Landroidx/compose/ui/unit/IntSize;", "a", "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Ljava/lang/String;I)J", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "EmptyTextReplacement", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextFieldDelegateKt {

    /* JADX INFO: renamed from: a */
    private static final String f10372a = StringsKt.m157959F("H", 10);

    /* JADX INFO: renamed from: a */
    public static final long m7270a(TextStyle textStyle, Density density, FontFamily.Resolver resolver, String str, int i3) {
        Paragraph paragraphM22144a = ParagraphKt.m22144a(str, textStyle, ConstraintsKt.m23531b(0, 0, 0, 0, 15, null), density, resolver, (64 & 32) != 0 ? CollectionsKt.m151042n() : CollectionsKt.m151042n(), (64 & 64) != 0 ? CollectionsKt.m151042n() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : i3, (64 & 256) != 0 ? false : false);
        return IntSizeKt.m23642a(TextDelegateKt.m7245a(paragraphM22144a.mo21941a()), TextDelegateKt.m7245a(paragraphM22144a.getHeight()));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m7271b(TextStyle textStyle, Density density, FontFamily.Resolver resolver, String str, int i3, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            str = f10372a;
        }
        if ((i4 & 16) != 0) {
            i3 = 1;
        }
        return m7270a(textStyle, density, resolver, str, i3);
    }

    /* JADX INFO: renamed from: c */
    public static final String m7272c() {
        return f10372a;
    }
}
