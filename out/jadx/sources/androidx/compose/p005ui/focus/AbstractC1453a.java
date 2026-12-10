package androidx.compose.p005ui.focus;

/* JADX INFO: renamed from: androidx.compose.ui.focus.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC1453a {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m17423a(FocusManager focusManager, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearFocus");
        }
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        focusManager.mo17236p(z2);
    }
}
