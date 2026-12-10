package androidx.compose.p005ui.text.font;

import androidx.compose.runtime.State;

/* JADX INFO: renamed from: androidx.compose.ui.text.font.a */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC1816a {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ State m22928a(FontFamily.Resolver resolver, FontFamily fontFamily, FontWeight fontWeight, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolve-DPcqOEQ");
        }
        if ((i5 & 1) != 0) {
            fontFamily = null;
        }
        if ((i5 & 2) != 0) {
            fontWeight = FontWeight.INSTANCE.m22885d();
        }
        if ((i5 & 4) != 0) {
            i3 = FontStyle.INSTANCE.m22850b();
        }
        if ((i5 & 8) != 0) {
            i4 = FontSynthesis.INSTANCE.m22864a();
        }
        return resolver.mo22797a(fontFamily, fontWeight, i3, i4);
    }
}
