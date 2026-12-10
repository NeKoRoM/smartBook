package com.kursx.smartbook.search.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.kursx.smartbook.search.R;

/* JADX INFO: loaded from: classes8.dex */
public final class FragmentSearchBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f114360a;

    /* JADX INFO: renamed from: b */
    public final ImageView f114361b;

    /* JADX INFO: renamed from: c */
    public final ImageView f114362c;

    /* JADX INFO: renamed from: d */
    public final EditText f114363d;

    /* JADX INFO: renamed from: e */
    public final CheckBox f114364e;

    /* JADX INFO: renamed from: f */
    public final ProgressBar f114365f;

    /* JADX INFO: renamed from: g */
    public final RecyclerView f114366g;

    private FragmentSearchBinding(MaterialCardView materialCardView, ImageView imageView, ImageView imageView2, EditText editText, CheckBox checkBox, ProgressBar progressBar, RecyclerView recyclerView) {
        this.f114360a = materialCardView;
        this.f114361b = imageView;
        this.f114362c = imageView2;
        this.f114363d = editText;
        this.f114364e = checkBox;
        this.f114365f = progressBar;
        this.f114366g = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentSearchBinding m105980a(View view) {
        int i3 = R.id.f114284a;
        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
        if (imageView != null) {
            i3 = R.id.f114286c;
            ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
            if (imageView2 != null) {
                i3 = R.id.f114287d;
                EditText editText = (EditText) ViewBindings.m41259a(view, i3);
                if (editText != null) {
                    i3 = R.id.f114288e;
                    CheckBox checkBox = (CheckBox) ViewBindings.m41259a(view, i3);
                    if (checkBox != null) {
                        i3 = R.id.f114289f;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                        if (progressBar != null) {
                            i3 = R.id.f114290g;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                            if (recyclerView != null) {
                                return new FragmentSearchBinding((MaterialCardView) view, imageView, imageView2, editText, checkBox, progressBar, recyclerView);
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
        return this.f114360a;
    }
}
