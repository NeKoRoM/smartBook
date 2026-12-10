package com.yandex.mobile.ads.impl;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vg */
/* JADX INFO: loaded from: classes7.dex */
public final class C22628vg<T extends View> implements InterfaceC21596fc<T> {
    @Override // com.yandex.mobile.ads.impl.InterfaceC21596fc
    /* JADX INFO: renamed from: a */
    public final void mo136133a(@NotNull T view) {
        Intrinsics.m151744j(view, "view");
        Drawable background = view.getBackground();
        if (background instanceof TransitionDrawable) {
            ((TransitionDrawable) background).startTransition(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21596fc
    public final void cancel() {
    }
}
