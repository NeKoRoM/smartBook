package androidx.compose.p005ui.input.pointer;

import androidx.compose.p005ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/input/pointer/PointerIcon;", "icon", "", "overrideDescendants", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/input/pointer/PointerIcon;Z)Landroidx/compose/ui/Modifier;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PointerIconKt {
    /* JADX INFO: renamed from: a */
    public static final Modifier m19380a(Modifier modifier, PointerIcon pointerIcon, boolean z2) {
        return modifier.mo2732j0(new PointerHoverIconModifierElement(pointerIcon, z2));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Modifier m19381b(Modifier modifier, PointerIcon pointerIcon, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return m19380a(modifier, pointerIcon, z2);
    }
}
