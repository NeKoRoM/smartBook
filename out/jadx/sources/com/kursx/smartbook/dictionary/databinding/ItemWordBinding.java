package com.kursx.smartbook.dictionary.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.dictionary.R;
import com.kursx.smartbook.shared.view.SwipeLayout;

/* JADX INFO: loaded from: classes13.dex */
public final class ItemWordBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final SwipeLayout f108845a;

    /* JADX INFO: renamed from: b */
    public final TextView f108846b;

    /* JADX INFO: renamed from: c */
    public final LinearLayout f108847c;

    /* JADX INFO: renamed from: d */
    public final TextView f108848d;

    /* JADX INFO: renamed from: e */
    public final FrameLayout f108849e;

    /* JADX INFO: renamed from: f */
    public final SwipeLayout f108850f;

    /* JADX INFO: renamed from: g */
    public final TextView f108851g;

    /* JADX INFO: renamed from: h */
    public final TextView f108852h;

    private ItemWordBinding(SwipeLayout swipeLayout, TextView textView, LinearLayout linearLayout, TextView textView2, FrameLayout frameLayout, SwipeLayout swipeLayout2, TextView textView3, TextView textView4) {
        this.f108845a = swipeLayout;
        this.f108846b = textView;
        this.f108847c = linearLayout;
        this.f108848d = textView2;
        this.f108849e = frameLayout;
        this.f108850f = swipeLayout2;
        this.f108851g = textView3;
        this.f108852h = textView4;
    }

    /* JADX INFO: renamed from: a */
    public static ItemWordBinding m102320a(View view) {
        int i3 = R.id.f108630C;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            i3 = R.id.f108631D;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
            if (linearLayout != null) {
                i3 = R.id.f108635H;
                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView2 != null) {
                    i3 = R.id.f108639L;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.m41259a(view, i3);
                    if (frameLayout != null) {
                        SwipeLayout swipeLayout = (SwipeLayout) view;
                        i3 = R.id.f108648U;
                        TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                        if (textView3 != null) {
                            i3 = R.id.f108650W;
                            TextView textView4 = (TextView) ViewBindings.m41259a(view, i3);
                            if (textView4 != null) {
                                return new ItemWordBinding(swipeLayout, textView, linearLayout, textView2, frameLayout, swipeLayout, textView3, textView4);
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
    public SwipeLayout getRoot() {
        return this.f108845a;
    }
}
