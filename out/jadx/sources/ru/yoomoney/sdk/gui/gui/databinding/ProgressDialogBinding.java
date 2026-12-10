package ru.yoomoney.sdk.gui.gui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextSwitcher;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.view.ResultAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public final class ProgressDialogBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final LinearLayout f190221a;

    /* JADX INFO: renamed from: b */
    public final TextSwitcher f190222b;

    /* JADX INFO: renamed from: c */
    public final ProgressBar f190223c;

    /* JADX INFO: renamed from: d */
    public final ResultAnimationView f190224d;

    private ProgressDialogBinding(LinearLayout linearLayout, TextSwitcher textSwitcher, ProgressBar progressBar, ResultAnimationView resultAnimationView) {
        this.f190221a = linearLayout;
        this.f190222b = textSwitcher;
        this.f190223c = progressBar;
        this.f190224d = resultAnimationView;
    }

    /* JADX INFO: renamed from: a */
    public static ProgressDialogBinding m166212a(View view) {
        int i3 = R.id.f189924w;
        TextSwitcher textSwitcher = (TextSwitcher) ViewBindings.m41259a(view, i3);
        if (textSwitcher != null) {
            i3 = R.id.f189879U;
            ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
            if (progressBar != null) {
                i3 = R.id.f189881W;
                ResultAnimationView resultAnimationView = (ResultAnimationView) ViewBindings.m41259a(view, i3);
                if (resultAnimationView != null) {
                    return new ProgressDialogBinding((LinearLayout) view, textSwitcher, progressBar, resultAnimationView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    /* JADX INFO: renamed from: c */
    public static ProgressDialogBinding m166213c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.f189932e, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return m166212a(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f190221a;
    }
}
