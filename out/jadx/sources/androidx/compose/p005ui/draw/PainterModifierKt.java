package androidx.compose.p005ui.draw;

import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.layout.ContentScale;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aM\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/painter/Painter;", "painter", "", "sizeToIntrinsics", "Landroidx/compose/ui/Alignment;", "alignment", "Landroidx/compose/ui/layout/ContentScale;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/painter/Painter;ZLandroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;)Landroidx/compose/ui/Modifier;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PainterModifierKt {
    /* JADX INFO: renamed from: a */
    public static final Modifier m17149a(Modifier modifier, Painter painter, boolean z2, Alignment alignment, ContentScale contentScale, float f3, ColorFilter colorFilter) {
        return modifier.mo2732j0(new PainterElement(painter, z2, alignment, contentScale, f3, colorFilter));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Modifier m17150b(Modifier modifier, Painter painter, boolean z2, Alignment alignment, ContentScale contentScale, float f3, ColorFilter colorFilter, int i3, Object obj) {
        boolean z3 = (i3 & 2) != 0 ? true : z2;
        if ((i3 & 4) != 0) {
            alignment = Alignment.INSTANCE.m16913e();
        }
        Alignment alignment2 = alignment;
        if ((i3 & 8) != 0) {
            contentScale = ContentScale.INSTANCE.m19623e();
        }
        ContentScale contentScale2 = contentScale;
        float f4 = (i3 & 16) != 0 ? 1.0f : f3;
        if ((i3 & 32) != 0) {
            colorFilter = null;
        }
        return m17149a(modifier, painter, z3, alignment2, contentScale2, f4, colorFilter);
    }
}
