package p000a;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import spay.sdk.view.CardLogoCompositeView;

/* JADX INFO: renamed from: a.d5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0040d5 implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final CardView f297a;

    /* JADX INFO: renamed from: b */
    public final CardLogoCompositeView f298b;

    /* JADX INFO: renamed from: c */
    public final ConstraintLayout f299c;

    /* JADX INFO: renamed from: d */
    public final CardView f300d;

    /* JADX INFO: renamed from: e */
    public final AppCompatImageView f301e;

    /* JADX INFO: renamed from: f */
    public final AppCompatTextView f302f;

    /* JADX INFO: renamed from: g */
    public final AppCompatTextView f303g;

    public C0040d5(CardView cardView, CardLogoCompositeView cardLogoCompositeView, ConstraintLayout constraintLayout, CardView cardView2, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.f297a = cardView;
        this.f298b = cardLogoCompositeView;
        this.f299c = constraintLayout;
        this.f300d = cardView2;
        this.f301e = appCompatImageView;
        this.f302f = appCompatTextView;
        this.f303g = appCompatTextView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f297a;
    }
}
