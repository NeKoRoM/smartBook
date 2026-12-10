package ru.yoomoney.sdk.kassa.payments.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.gui.widget.text.TextBodyView;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.YmProgressBar;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.databinding.q */
/* JADX INFO: loaded from: classes12.dex */
public final class C27179q implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final LinearLayout f192350a;

    /* JADX INFO: renamed from: b */
    public final TextBodyView f192351b;

    public C27179q(LinearLayout linearLayout, TextBodyView textBodyView) {
        this.f192350a = linearLayout;
        this.f192351b = textBodyView;
    }

    /* JADX INFO: renamed from: a */
    public static C27179q m166984a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.f191418M, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i3 = R.id.f191347j0;
        if (((YmProgressBar) ViewBindings.m41259a(viewInflate, i3)) != null) {
            i3 = R.id.f191317b2;
            TextBodyView textBodyView = (TextBodyView) ViewBindings.m41259a(viewInflate, i3);
            if (textBodyView != null) {
                return new C27179q((LinearLayout) viewInflate, textBodyView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f192350a;
    }
}
