package com.kursx.smartbook.translation.databinding;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kursx.smartbook.shared.view.DropDown;
import com.kursx.smartbook.shared.view.LastTranslationLanguagesView;
import com.kursx.smartbook.translation.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentTranslatorBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f120208a;

    /* JADX INFO: renamed from: b */
    public final FragmentContainerView f120209b;

    /* JADX INFO: renamed from: c */
    public final FloatingActionButton f120210c;

    /* JADX INFO: renamed from: d */
    public final AppBarLayout f120211d;

    /* JADX INFO: renamed from: e */
    public final TextView f120212e;

    /* JADX INFO: renamed from: f */
    public final ImageView f120213f;

    /* JADX INFO: renamed from: g */
    public final TextView f120214g;

    /* JADX INFO: renamed from: h */
    public final LastTranslationLanguagesView f120215h;

    /* JADX INFO: renamed from: i */
    public final ProgressBar f120216i;

    /* JADX INFO: renamed from: j */
    public final DropDown f120217j;

    /* JADX INFO: renamed from: k */
    public final ImageView f120218k;

    /* JADX INFO: renamed from: l */
    public final ImageView f120219l;

    /* JADX INFO: renamed from: m */
    public final EditText f120220m;

    /* JADX INFO: renamed from: n */
    public final Toolbar f120221n;

    /* JADX INFO: renamed from: o */
    public final TextView f120222o;

    /* JADX INFO: renamed from: p */
    public final DropDown f120223p;

    /* JADX INFO: renamed from: q */
    public final RecyclerView f120224q;

    private FragmentTranslatorBinding(ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView, FloatingActionButton floatingActionButton, AppBarLayout appBarLayout, TextView textView, ImageView imageView, TextView textView2, LastTranslationLanguagesView lastTranslationLanguagesView, ProgressBar progressBar, DropDown dropDown, ImageView imageView2, ImageView imageView3, EditText editText, Toolbar toolbar, TextView textView3, DropDown dropDown2, RecyclerView recyclerView) {
        this.f120208a = constraintLayout;
        this.f120209b = fragmentContainerView;
        this.f120210c = floatingActionButton;
        this.f120211d = appBarLayout;
        this.f120212e = textView;
        this.f120213f = imageView;
        this.f120214g = textView2;
        this.f120215h = lastTranslationLanguagesView;
        this.f120216i = progressBar;
        this.f120217j = dropDown;
        this.f120218k = imageView2;
        this.f120219l = imageView3;
        this.f120220m = editText;
        this.f120221n = toolbar;
        this.f120222o = textView3;
        this.f120223p = dropDown2;
        this.f120224q = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentTranslatorBinding m110230a(View view) {
        int i3 = R.id.f119790a;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.m41259a(view, i3);
        if (fragmentContainerView != null) {
            i3 = R.id.f119796d;
            FloatingActionButton floatingActionButton = (FloatingActionButton) ViewBindings.m41259a(view, i3);
            if (floatingActionButton != null) {
                i3 = R.id.f119798e;
                AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.m41259a(view, i3);
                if (appBarLayout != null) {
                    i3 = R.id.f119800f;
                    TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                    if (textView != null) {
                        i3 = R.id.f119806i;
                        ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
                        if (imageView != null) {
                            i3 = R.id.f119749E;
                            TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                            if (textView2 != null) {
                                i3 = R.id.f119753G;
                                LastTranslationLanguagesView lastTranslationLanguagesView = (LastTranslationLanguagesView) ViewBindings.m41259a(view, i3);
                                if (lastTranslationLanguagesView != null) {
                                    i3 = R.id.f119755H;
                                    ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                                    if (progressBar != null) {
                                        i3 = R.id.f119788Y;
                                        DropDown dropDown = (DropDown) ViewBindings.m41259a(view, i3);
                                        if (dropDown != null) {
                                            i3 = R.id.f119789Z;
                                            ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
                                            if (imageView2 != null) {
                                                i3 = R.id.f119793b0;
                                                ImageView imageView3 = (ImageView) ViewBindings.m41259a(view, i3);
                                                if (imageView3 != null) {
                                                    i3 = R.id.f119807i0;
                                                    EditText editText = (EditText) ViewBindings.m41259a(view, i3);
                                                    if (editText != null) {
                                                        i3 = R.id.f119809j0;
                                                        Toolbar toolbar = (Toolbar) ViewBindings.m41259a(view, i3);
                                                        if (toolbar != null) {
                                                            i3 = R.id.f119839y0;
                                                            TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                                                            if (textView3 != null) {
                                                                i3 = R.id.f119750E0;
                                                                DropDown dropDown2 = (DropDown) ViewBindings.m41259a(view, i3);
                                                                if (dropDown2 != null) {
                                                                    i3 = R.id.f119776R0;
                                                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                                                                    if (recyclerView != null) {
                                                                        return new FragmentTranslatorBinding((ConstraintLayout) view, fragmentContainerView, floatingActionButton, appBarLayout, textView, imageView, textView2, lastTranslationLanguagesView, progressBar, dropDown, imageView2, imageView3, editText, toolbar, textView3, dropDown2, recyclerView);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f120208a;
    }
}
