package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class k21 {

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ KProperty<Object>[] f154368f = {C22170o9.m139387a(k21.class, "nativeAdView", "getNativeAdView()Landroid/view/View;", 0), C22170o9.m139387a(k21.class, "imageView", "getImageView()Landroid/widget/ImageView;", 0), C22170o9.m139387a(k21.class, "muteButtonView", "getMuteButtonView()Landroid/widget/CheckBox;", 0), C22170o9.m139387a(k21.class, "videoProgressView", "getVideoProgressView()Landroid/widget/ProgressBar;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vh1 f154369a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vh1 f154370b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vh1 f154371c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final vh1 f154372d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final LinkedHashMap f154373e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k21$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C21897a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final View f154374a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private CheckBox f154375b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private ProgressBar f154376c;

        /* JADX INFO: renamed from: d */
        @NotNull
        private final Map<String, View> f154377d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private ImageView f154378e;

        public C21897a(@NotNull View nativeAdView, @NotNull Map<String, ? extends View> initialAssetViews) {
            Intrinsics.m151744j(nativeAdView, "nativeAdView");
            Intrinsics.m151744j(initialAssetViews, "initialAssetViews");
            this.f154374a = nativeAdView;
            this.f154377d = MapsKt.m151205F(initialAssetViews);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21897a m137904a(@Nullable CheckBox checkBox) {
            this.f154375b = checkBox;
            return this;
        }

        @Deprecated
        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21897a m137905a(@Nullable ImageView imageView) {
            this.f154378e = imageView;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21897a m137906a(@Nullable ProgressBar progressBar) {
            this.f154376c = progressBar;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Map<String, View> m137907a() {
            return this.f154377d;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final ImageView m137908b() {
            return this.f154378e;
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final CheckBox m137909c() {
            return this.f154375b;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final View m137910d() {
            return this.f154374a;
        }

        @Nullable
        /* JADX INFO: renamed from: e */
        public final ProgressBar m137911e() {
            return this.f154376c;
        }
    }

    private k21(C21897a c21897a) {
        this.f154369a = wh1.m142438a(c21897a.m137910d());
        this.f154370b = wh1.m142438a(c21897a.m137908b());
        this.f154371c = wh1.m142438a(c21897a.m137909c());
        this.f154372d = wh1.m142438a(c21897a.m137911e());
        this.f154373e = lp0.m138629a(c21897a.m137907a());
    }

    public /* synthetic */ k21(C21897a c21897a, int i3) {
        this(c21897a);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final View m137898a(@NotNull String assetName) {
        Intrinsics.m151744j(assetName, "assetName");
        WeakReference weakReference = (WeakReference) this.f154373e.get(assetName);
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final LinkedHashMap m137899a() {
        return this.f154373e;
    }

    @Deprecated
    @Nullable
    /* JADX INFO: renamed from: b */
    public final ImageView m137900b() {
        return (ImageView) this.f154370b.getValue(this, f154368f[1]);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final CheckBox m137901c() {
        return (CheckBox) this.f154371c.getValue(this, f154368f[2]);
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final View m137902d() {
        return (View) this.f154369a.getValue(this, f154368f[0]);
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final ProgressBar m137903e() {
        return (ProgressBar) this.f154372d.getValue(this, f154368f[3]);
    }
}
