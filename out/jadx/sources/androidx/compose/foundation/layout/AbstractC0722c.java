package androidx.compose.foundation.layout;

import androidx.compose.p005ui.Modifier;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.c */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class AbstractC0722c {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Modifier m5681a(ColumnScope columnScope, Modifier modifier, float f3, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: weight");
        }
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return columnScope.mo5108a(modifier, f3, z2);
    }
}
