package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.TextureView;
import androidx.annotation.LayoutRes;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class m61 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21513e0 f155394a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final d72 f155395b;

    public /* synthetic */ m61() {
        this(new C21513e0(), new d72());
    }

    public m61(@NotNull C21513e0 actionViewsContainerCreator, @NotNull d72 placeholderViewCreator) {
        Intrinsics.m151744j(actionViewsContainerCreator, "actionViewsContainerCreator");
        Intrinsics.m151744j(placeholderViewCreator, "placeholderViewCreator");
        this.f155394a = actionViewsContainerCreator;
        this.f155395b = placeholderViewCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final j61 m138809a(@NotNull Context context, @NotNull z62 videoOptions, @NotNull jr0 customControls, @LayoutRes int i3) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(videoOptions, "videoOptions");
        Intrinsics.m151744j(customControls, "customControls");
        TextureView textureView = new TextureView(context);
        textureView.setVisibility(8);
        d51 d51VarM135621a = this.f155394a.m135621a(context, videoOptions, customControls, i3);
        d51VarM135621a.setVisibility(8);
        c72 c72VarM135249a = this.f155395b.m135249a(context);
        c72VarM135249a.setVisibility(8);
        j61 j61Var = new j61(context, c72VarM135249a, textureView, d51VarM135621a);
        j61Var.addView(c72VarM135249a);
        j61Var.addView(textureView);
        j61Var.addView(d51VarM135621a);
        j61Var.setTag(u92.m141378a("native_video_view"));
        return j61Var;
    }
}
