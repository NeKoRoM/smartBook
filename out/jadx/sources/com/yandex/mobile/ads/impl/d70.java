package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupMenu;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d70 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f151311a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ij1 f151312b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final a21 f151313c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final k01 f151314d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final c70 f151315e;

    public d70(@NotNull C21645g3 adConfiguration, @NotNull ij1 reporter, @NotNull a21 nativeAdViewAdapter, @NotNull k01 nativeAdEventController, @NotNull c70 feedbackMenuCreator) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        Intrinsics.m151744j(nativeAdEventController, "nativeAdEventController");
        Intrinsics.m151744j(feedbackMenuCreator, "feedbackMenuCreator");
        this.f151311a = adConfiguration;
        this.f151312b = reporter;
        this.f151313c = nativeAdViewAdapter;
        this.f151314d = nativeAdEventController;
        this.f151315e = feedbackMenuCreator;
    }

    /* JADX INFO: renamed from: a */
    public final void m135246a(@NotNull Context context, @NotNull t60 action) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(action, "action");
        View viewM137898a = this.f151313c.m133699g().m137898a("feedback");
        ImageView imageView = viewM137898a instanceof ImageView ? (ImageView) viewM137898a : null;
        if (imageView == null) {
            return;
        }
        List<t60.C22486a> listM141017c = action.m141017c();
        if (listM141017c.isEmpty()) {
            return;
        }
        try {
            C22428s8 c22428s8 = new C22428s8(context, this.f151311a);
            this.f151315e.getClass();
            PopupMenu popupMenuM134733a = c70.m134733a(context, imageView, listM141017c);
            popupMenuM134733a.setOnMenuItemClickListener(new ld1(c22428s8, listM141017c, this.f151312b, this.f151314d));
            popupMenuM134733a.show();
        } catch (Exception e3) {
            Object[] args = new Object[0];
            int i3 = dl0.f151601b;
            Intrinsics.m151744j(args, "args");
            this.f151311a.m136573q().mo138625b().reportError("Failed to render feedback", e3);
        }
    }
}
