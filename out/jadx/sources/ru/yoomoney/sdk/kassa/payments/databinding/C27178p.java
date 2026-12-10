package ru.yoomoney.sdk.kassa.payments.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.gui.widget.button.FlatButtonView;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.gui.widget.text.TextTitle2View;
import ru.yoomoney.sdk.kassa.payments.R;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.databinding.p */
/* JADX INFO: loaded from: classes10.dex */
public final class C27178p implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final ConstraintLayout f192345a;

    /* JADX INFO: renamed from: b */
    public final FlatButtonView f192346b;

    /* JADX INFO: renamed from: c */
    public final ImageView f192347c;

    /* JADX INFO: renamed from: d */
    public final TextBodyView f192348d;

    /* JADX INFO: renamed from: e */
    public final TextTitle2View f192349e;

    public C27178p(ConstraintLayout constraintLayout, FlatButtonView flatButtonView, ImageView imageView, TextBodyView textBodyView, TextTitle2View textTitle2View) {
        this.f192345a = constraintLayout;
        this.f192346b = flatButtonView;
        this.f192347c = imageView;
        this.f192348d = textBodyView;
        this.f192349e = textTitle2View;
    }

    /* JADX INFO: renamed from: a */
    public static C27178p m166983a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.f191417L, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i3 = R.id.f191354l;
        FlatButtonView flatButtonView = (FlatButtonView) ViewBindings.m41259a(viewInflate, i3);
        if (flatButtonView != null) {
            i3 = R.id.f191286S;
            ImageView imageView = (ImageView) ViewBindings.m41259a(viewInflate, i3);
            if (imageView != null) {
                i3 = R.id.f191311a0;
                TextBodyView textBodyView = (TextBodyView) ViewBindings.m41259a(viewInflate, i3);
                if (textBodyView != null) {
                    i3 = R.id.f191321c2;
                    TextTitle2View textTitle2View = (TextTitle2View) ViewBindings.m41259a(viewInflate, i3);
                    if (textTitle2View != null) {
                        return new C27178p((ConstraintLayout) viewInflate, flatButtonView, imageView, textBodyView, textTitle2View);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f192345a;
    }
}
