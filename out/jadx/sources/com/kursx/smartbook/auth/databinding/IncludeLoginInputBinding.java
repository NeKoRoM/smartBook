package com.kursx.smartbook.auth.databinding;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.auth.R;

/* JADX INFO: loaded from: classes8.dex */
public final class IncludeLoginInputBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final LinearLayout f105864a;

    /* JADX INFO: renamed from: b */
    public final EditText f105865b;

    /* JADX INFO: renamed from: c */
    public final TextView f105866c;

    /* JADX INFO: renamed from: d */
    public final EditText f105867d;

    /* JADX INFO: renamed from: e */
    public final TextView f105868e;

    /* JADX INFO: renamed from: f */
    public final ImageView f105869f;

    private IncludeLoginInputBinding(LinearLayout linearLayout, EditText editText, TextView textView, EditText editText2, TextView textView2, ImageView imageView) {
        this.f105864a = linearLayout;
        this.f105865b = editText;
        this.f105866c = textView;
        this.f105867d = editText2;
        this.f105868e = textView2;
        this.f105869f = imageView;
    }

    /* JADX INFO: renamed from: a */
    public static IncludeLoginInputBinding m100163a(View view) {
        int i3 = R.id.f105786d;
        EditText editText = (EditText) ViewBindings.m41259a(view, i3);
        if (editText != null) {
            i3 = R.id.f105797o;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f105798p;
                EditText editText2 = (EditText) ViewBindings.m41259a(view, i3);
                if (editText2 != null) {
                    i3 = R.id.f105799q;
                    TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView2 != null) {
                        i3 = R.id.f105807y;
                        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
                        if (imageView != null) {
                            return new IncludeLoginInputBinding((LinearLayout) view, editText, textView, editText2, textView2, imageView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f105864a;
    }
}
