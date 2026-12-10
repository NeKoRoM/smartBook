package androidx.compose.foundation.lazy;

import androidx.compose.p005ui.Modifier;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.a */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class AbstractC0741a {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Modifier m5904a(LazyItemScope lazyItemScope, Modifier modifier, float f3, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxWidth");
        }
        if ((i3 & 1) != 0) {
            f3 = 1.0f;
        }
        return lazyItemScope.mo5727a(modifier, f3);
    }
}
