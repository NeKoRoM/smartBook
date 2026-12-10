package p000a;

import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: renamed from: a.b4 */
/* JADX INFO: loaded from: classes12.dex */
public final class C0017b4 implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final FrameLayout f96a;

    /* JADX INFO: renamed from: b */
    public final CardView f97b;

    /* JADX INFO: renamed from: c */
    public final CardView f98c;

    public C0017b4(FrameLayout frameLayout, CardView cardView, CardView cardView2) {
        this.f96a = frameLayout;
        this.f97b = cardView;
        this.f98c = cardView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f96a;
    }
}
