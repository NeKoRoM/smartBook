package com.kursx.smartbook.offline.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.kursx.smartbook.offline.R;

/* JADX INFO: loaded from: classes13.dex */
public final class DialogOfflineLoaderBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f111913a;

    /* JADX INFO: renamed from: b */
    public final Button f111914b;

    /* JADX INFO: renamed from: c */
    public final Button f111915c;

    /* JADX INFO: renamed from: d */
    public final Button f111916d;

    /* JADX INFO: renamed from: e */
    public final LinearLayout f111917e;

    /* JADX INFO: renamed from: f */
    public final Button f111918f;

    /* JADX INFO: renamed from: g */
    public final Button f111919g;

    /* JADX INFO: renamed from: h */
    public final TextView f111920h;

    /* JADX INFO: renamed from: i */
    public final TextView f111921i;

    /* JADX INFO: renamed from: j */
    public final Button f111922j;

    /* JADX INFO: renamed from: k */
    public final ProgressBar f111923k;

    /* JADX INFO: renamed from: l */
    public final Button f111924l;

    /* JADX INFO: renamed from: m */
    public final ProgressBar f111925m;

    /* JADX INFO: renamed from: n */
    public final TextView f111926n;

    /* JADX INFO: renamed from: o */
    public final Button f111927o;

    private DialogOfflineLoaderBinding(MaterialCardView materialCardView, Button button, Button button2, Button button3, LinearLayout linearLayout, Button button4, Button button5, TextView textView, TextView textView2, Button button6, ProgressBar progressBar, Button button7, ProgressBar progressBar2, TextView textView3, Button button8) {
        this.f111913a = materialCardView;
        this.f111914b = button;
        this.f111915c = button2;
        this.f111916d = button3;
        this.f111917e = linearLayout;
        this.f111918f = button4;
        this.f111919g = button5;
        this.f111920h = textView;
        this.f111921i = textView2;
        this.f111922j = button6;
        this.f111923k = progressBar;
        this.f111924l = button7;
        this.f111925m = progressBar2;
        this.f111926n = textView3;
        this.f111927o = button8;
    }

    /* JADX INFO: renamed from: a */
    public static DialogOfflineLoaderBinding m104489a(View view) {
        int i3 = R.id.f111736a;
        Button button = (Button) ViewBindings.m41259a(view, i3);
        if (button != null) {
            i3 = R.id.f111737b;
            Button button2 = (Button) ViewBindings.m41259a(view, i3);
            if (button2 != null) {
                i3 = R.id.f111743h;
                Button button3 = (Button) ViewBindings.m41259a(view, i3);
                if (button3 != null) {
                    i3 = R.id.f111744i;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
                    if (linearLayout != null) {
                        i3 = R.id.f111745j;
                        Button button4 = (Button) ViewBindings.m41259a(view, i3);
                        if (button4 != null) {
                            i3 = R.id.f111746k;
                            Button button5 = (Button) ViewBindings.m41259a(view, i3);
                            if (button5 != null) {
                                i3 = R.id.f111747l;
                                TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                                if (textView != null) {
                                    i3 = R.id.f111748m;
                                    TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                                    if (textView2 != null) {
                                        i3 = R.id.f111749n;
                                        Button button6 = (Button) ViewBindings.m41259a(view, i3);
                                        if (button6 != null) {
                                            i3 = R.id.f111750o;
                                            ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                                            if (progressBar != null) {
                                                i3 = R.id.f111751p;
                                                Button button7 = (Button) ViewBindings.m41259a(view, i3);
                                                if (button7 != null) {
                                                    i3 = R.id.f111752q;
                                                    ProgressBar progressBar2 = (ProgressBar) ViewBindings.m41259a(view, i3);
                                                    if (progressBar2 != null) {
                                                        i3 = R.id.f111753r;
                                                        TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                                                        if (textView3 != null) {
                                                            i3 = R.id.f111754s;
                                                            Button button8 = (Button) ViewBindings.m41259a(view, i3);
                                                            if (button8 != null) {
                                                                return new DialogOfflineLoaderBinding((MaterialCardView) view, button, button2, button3, linearLayout, button4, button5, textView, textView2, button6, progressBar, button7, progressBar2, textView3, button8);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MaterialCardView getRoot() {
        return this.f111913a;
    }
}
