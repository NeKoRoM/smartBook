package androidx.compose.p005ui.focus;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0016\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusDirection;", "", "a", "(I)Z", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FocusOwnerImplKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m17270a(int i3) {
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.m17201l(i3, companion.m17209e())) {
            return true;
        }
        return FocusDirection.m17201l(i3, companion.m17210f());
    }
}
