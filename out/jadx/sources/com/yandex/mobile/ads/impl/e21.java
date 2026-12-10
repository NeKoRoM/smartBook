package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.json.C14170v8;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.monetization.ads.nativeads.CustomizableMediaView;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class e21 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final CheckBox f151791a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final ProgressBar f151792b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final View f151793c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Map<String, View> f151794d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final z21 f151795e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final ImageView f151796f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e21$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C21516a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final View f151797a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final z21 f151798b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private CheckBox f151799c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private ProgressBar f151800d;

        /* JADX INFO: renamed from: e */
        @NotNull
        private final Map<String, View> f151801e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private ImageView f151802f;

        @JvmOverloads
        public C21516a(@NotNull View nativeAdView, @NotNull z21 nativeBindType, @NotNull Map<String, ? extends View> initialAssetViews) {
            Intrinsics.m151744j(nativeAdView, "nativeAdView");
            Intrinsics.m151744j(nativeBindType, "nativeBindType");
            Intrinsics.m151744j(initialAssetViews, "initialAssetViews");
            this.f151797a = nativeAdView;
            this.f151798b = nativeBindType;
            this.f151801e = MapsKt.m151205F(initialAssetViews);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21516a m135651a(@Nullable View view) {
            this.f151801e.put(CampaignEx.JSON_KEY_STAR, view);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21516a m135652a(@Nullable CheckBox checkBox) {
            this.f151799c = checkBox;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21516a m135653a(@Nullable ImageView imageView) {
            this.f151801e.put("favicon", imageView);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21516a m135654a(@Nullable ProgressBar progressBar) {
            this.f151800d = progressBar;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21516a m135655a(@Nullable TextView textView) {
            this.f151801e.put(IronSourceSegment.AGE, textView);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21516a m135656a(@Nullable CustomizableMediaView customizableMediaView) {
            this.f151801e.put(C14170v8.h.f104142I0, customizableMediaView);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Map<String, View> m135657a() {
            return this.f151801e;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m135658a(@Nullable View view, @NotNull String assetName) {
            Intrinsics.m151744j(assetName, "assetName");
            this.f151801e.put(assetName, view);
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final ImageView m135659b() {
            return this.f151802f;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C21516a m135660b(@Nullable ImageView imageView) {
            this.f151801e.put("feedback", imageView);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C21516a m135661b(@Nullable TextView textView) {
            this.f151801e.put("body", textView);
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final CheckBox m135662c() {
            return this.f151799c;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C21516a m135663c(@Nullable ImageView imageView) {
            this.f151801e.put("icon", imageView);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C21516a m135664c(@Nullable TextView textView) {
            this.f151801e.put("call_to_action", textView);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final View m135665d() {
            return this.f151797a;
        }

        @Deprecated
        @NotNull
        /* JADX INFO: renamed from: d */
        public final C21516a m135666d(@Nullable ImageView imageView) {
            this.f151802f = imageView;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final C21516a m135667d(@Nullable TextView textView) {
            this.f151801e.put(C14170v8.i.f104218D, textView);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final C21516a m135668e(@Nullable TextView textView) {
            this.f151801e.put("price", textView);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final z21 m135669e() {
            return this.f151798b;
        }

        @Nullable
        /* JADX INFO: renamed from: f */
        public final ProgressBar m135670f() {
            return this.f151800d;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final C21516a m135671f(@Nullable TextView textView) {
            this.f151801e.put("review_count", textView);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final C21516a m135672g(@Nullable TextView textView) {
            this.f151801e.put("sponsored", textView);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final C21516a m135673h(@Nullable TextView textView) {
            this.f151801e.put("title", textView);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public final C21516a m135674i(@Nullable TextView textView) {
            this.f151801e.put("warning", textView);
            return this;
        }
    }

    private e21(C21516a c21516a) {
        this.f151791a = c21516a.m135662c();
        this.f151792b = c21516a.m135670f();
        this.f151793c = c21516a.m135665d();
        this.f151794d = c21516a.m135657a();
        this.f151795e = c21516a.m135669e();
        this.f151796f = c21516a.m135659b();
    }

    public /* synthetic */ e21(C21516a c21516a, int i3) {
        this(c21516a);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, View> m135645a() {
        return this.f151794d;
    }

    @Deprecated
    @Nullable
    /* JADX INFO: renamed from: b */
    public final ImageView m135646b() {
        return this.f151796f;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final CheckBox m135647c() {
        return this.f151791a;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final View m135648d() {
        return this.f151793c;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final z21 m135649e() {
        return this.f151795e;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final ProgressBar m135650f() {
        return this.f151792b;
    }
}
