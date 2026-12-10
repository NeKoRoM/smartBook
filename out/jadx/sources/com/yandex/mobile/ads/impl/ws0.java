package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewTreeObserver;
import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class ws0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f160630a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final xs0 f160631b;

    /* JADX INFO: renamed from: c */
    private boolean f160632c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ws0$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class ViewTreeObserverOnPreDrawListenerC22712a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CustomizableMediaView f160634b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ps0.EnumC22268a f160635c;

        ViewTreeObserverOnPreDrawListenerC22712a(CustomizableMediaView customizableMediaView, ps0.EnumC22268a enumC22268a) {
            this.f160634b = customizableMediaView;
            this.f160635c = enumC22268a;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ws0.this.f160631b.m142820a(this.f160634b, this.f160635c.m139861a());
            return false;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ws0(Context context, C21645g3 c21645g3) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, c21645g3, new xs0(applicationContext, c21645g3));
    }

    @JvmOverloads
    public ws0(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull xs0 mediaViewSizeInfoController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(mediaViewSizeInfoController, "mediaViewSizeInfoController");
        this.f160630a = adConfiguration;
        this.f160631b = mediaViewSizeInfoController;
        this.f160632c = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m142554a(@NotNull CustomizableMediaView mediaView, @NotNull ps0.EnumC22268a type) {
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(type, "type");
        if (this.f160632c) {
            if (this.f160630a.m136554b() == EnumC21747hq.f153294g) {
                w92.m142368a(mediaView, new ViewTreeObserverOnPreDrawListenerC22712a(mediaView, type));
            }
            this.f160632c = false;
        }
    }
}
