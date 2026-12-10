package androidx.compose.p005ui.platform;

import androidx.compose.p005ui.geometry.Rect;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: androidx.compose.ui.platform.o0 */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class AbstractC1728o0 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m21563a(TextToolbar textToolbar, Rect rect, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showMenu");
        }
        textToolbar.mo6912b(rect, (i3 & 2) != 0 ? null : function0, (i3 & 4) != 0 ? null : function1, (i3 & 8) != 0 ? null : function2, (i3 & 16) != 0 ? null : function3);
    }
}
