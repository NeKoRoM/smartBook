package p000a;

import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: renamed from: a.v2 */
/* JADX INFO: loaded from: classes12.dex */
public final class C0218v2 implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final FrameLayout f1167a;

    /* JADX INFO: renamed from: b */
    public final CardView f1168b;

    /* JADX INFO: renamed from: c */
    public final CardView f1169c;

    public C0218v2(FrameLayout frameLayout, CardView cardView, CardView cardView2) {
        this.f1167a = frameLayout;
        this.f1168b = cardView;
        this.f1169c = cardView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f1167a;
    }
}
