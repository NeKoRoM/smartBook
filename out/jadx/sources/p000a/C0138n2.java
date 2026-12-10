package p000a;

import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: renamed from: a.n2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0138n2 implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final FrameLayout f753a;

    /* JADX INFO: renamed from: b */
    public final CardView f754b;

    public C0138n2(FrameLayout frameLayout, CardView cardView) {
        this.f753a = frameLayout;
        this.f754b = cardView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f753a;
    }
}
