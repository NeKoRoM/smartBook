package p000a;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: renamed from: a.q3 */
/* JADX INFO: loaded from: classes7.dex */
public final class C0169q3 implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final FrameLayout f923a;

    /* JADX INFO: renamed from: b */
    public final CardView f924b;

    /* JADX INFO: renamed from: c */
    public final AppCompatTextView f925c;

    public C0169q3(FrameLayout frameLayout, AppCompatTextView appCompatTextView, CardView cardView) {
        this.f923a = frameLayout;
        this.f924b = cardView;
        this.f925c = appCompatTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f923a;
    }
}
