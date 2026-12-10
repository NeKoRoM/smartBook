package ru.yoomoney.sdk.kassa.payments.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.kassa.payments.R;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.databinding.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C27172j implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final FrameLayout f192329a;

    /* JADX INFO: renamed from: b */
    public final ImageView f192330b;

    /* JADX INFO: renamed from: c */
    public final C27171i f192331c;

    public C27172j(FrameLayout frameLayout, ImageView imageView, C27171i c27171i) {
        this.f192329a = frameLayout;
        this.f192330b = imageView;
        this.f192331c = c27171i;
    }

    /* JADX INFO: renamed from: a */
    public static C27172j m166981a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewM41259a;
        View viewInflate = layoutInflater.inflate(R.layout.f191413H, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i3 = R.id.f191253H;
        ImageView imageView = (ImageView) ViewBindings.m41259a(viewInflate, i3);
        if (imageView == null || (viewM41259a = ViewBindings.m41259a(viewInflate, (i3 = R.id.f191298W))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
        }
        return new C27172j((FrameLayout) viewInflate, imageView, C27171i.m166980a(viewM41259a));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f192329a;
    }
}
