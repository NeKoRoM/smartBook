package p000a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.view.CardLogoCompositeView;

/* JADX INFO: renamed from: a.c4 */
/* JADX INFO: loaded from: classes13.dex */
public final class C0028c4 extends AbstractC0251y5<AbstractC0102j6<C0217v1>, C0217v1> {

    /* JADX INFO: renamed from: l */
    public final C0130m4.a f248l;

    public C0028c4(C0130m4.a cardPositionListener) {
        Intrinsics.m151744j(cardPositionListener, "cardPositionListener");
        this.f248l = cardPositionListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i3) {
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f191437s, parent, false);
        int i4 = R.id.f191372p1;
        CardLogoCompositeView cardLogoCompositeView = (CardLogoCompositeView) ViewBindings.m41259a(viewInflate, i4);
        if (cardLogoCompositeView != null) {
            i4 = R.id.f191376q1;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.m41259a(viewInflate, i4);
            if (constraintLayout != null) {
                CardView cardView = (CardView) viewInflate;
                i4 = R.id.f191380r1;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.m41259a(viewInflate, i4);
                if (appCompatImageView != null) {
                    i4 = R.id.f191384s1;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.m41259a(viewInflate, i4);
                    if (appCompatTextView != null) {
                        i4 = R.id.f191387t1;
                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.m41259a(viewInflate, i4);
                        if (appCompatTextView2 != null) {
                            C0040d5 c0040d5 = new C0040d5(cardView, cardLogoCompositeView, constraintLayout, cardView, appCompatImageView, appCompatTextView, appCompatTextView2);
                            Intrinsics.m151743i(c0040d5, "inflate(\n               …      false\n            )");
                            return new C0161p5(c0040d5, this.f248l);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i4)));
    }
}
