package androidx.compose.p005ui.text.font;

import android.graphics.Typeface;
import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a6\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/ui/text/font/FontSynthesis;", "", "typeface", "Landroidx/compose/ui/text/font/Font;", "font", "Landroidx/compose/ui/text/font/FontWeight;", "requestedWeight", "Landroidx/compose/ui/text/font/FontStyle;", "requestedStyle", "a", "(ILjava/lang/Object;Landroidx/compose/ui/text/font/Font;Landroidx/compose/ui/text/font/FontWeight;I)Ljava/lang/Object;", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FontSynthesis_androidKt {
    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    /* JADX INFO: renamed from: a */
    public static final Object m22868a(int i3, Object obj, Font font, FontWeight fontWeight, int i4) {
        boolean z2;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        boolean z3 = false;
        if (!FontSynthesis.m22861k(i3) || Intrinsics.m151739e(font.getWeight(), fontWeight)) {
            z2 = false;
        } else {
            FontWeight.Companion companion = FontWeight.INSTANCE;
            if (fontWeight.compareTo(AndroidFontUtils_androidKt.m22757a(companion)) < 0 || font.getWeight().compareTo(AndroidFontUtils_androidKt.m22757a(companion)) >= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        boolean z4 = FontSynthesis.m22860j(i3) && !FontStyle.m22845f(i4, font.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String());
        if (!z4 && !z2) {
            return obj;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return TypefaceHelperMethodsApi28.f30267a.m22915a((Typeface) obj, z2 ? fontWeight.m22881j() : font.getWeight().m22881j(), z4 ? FontStyle.m22845f(i4, FontStyle.INSTANCE.m22849a()) : FontStyle.m22845f(font.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String(), FontStyle.INSTANCE.m22849a()));
        }
        if (z4 && FontStyle.m22845f(i4, FontStyle.INSTANCE.m22849a())) {
            z3 = true;
        }
        return Typeface.create((Typeface) obj, AndroidFontUtils_androidKt.m22758b(z2, z3));
    }
}
