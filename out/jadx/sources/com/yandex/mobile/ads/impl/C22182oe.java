package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.json.C14170v8;
import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.oe */
/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class C22182oe {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hf0 f156261a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final qs0 f156262b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final c41 f156263c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final n31 f156264d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final hj1 f156265e;

    public C22182oe(@NotNull hf0 imageProvider, @NotNull qs0 mediaViewAdapterCreator, @NotNull c41 nativeMediaContent, @NotNull n31 nativeForcePauseObserver, @NotNull hj1 reporter) {
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(mediaViewAdapterCreator, "mediaViewAdapterCreator");
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        Intrinsics.m151744j(nativeForcePauseObserver, "nativeForcePauseObserver");
        Intrinsics.m151744j(reporter, "reporter");
        this.f156261a = imageProvider;
        this.f156262b = mediaViewAdapterCreator;
        this.f156263c = nativeMediaContent;
        this.f156264d = nativeForcePauseObserver;
        this.f156265e = reporter;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final iq0 m139409a(@Nullable ImageView imageView, @Nullable CustomizableMediaView customizableMediaView) {
        uf0 uf0Var = imageView != null ? new uf0(imageView, this.f156261a) : null;
        ps0 ps0VarM140140a = customizableMediaView != null ? this.f156262b.m140140a(customizableMediaView, this.f156261a, this.f156263c, this.f156264d) : null;
        if (uf0Var == null && ps0VarM140140a == null) {
            return null;
        }
        return new iq0(uf0Var, ps0VarM140140a);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final InterfaceC22126ne<?> m139410a(@Nullable View view, @NotNull String type) {
        Intrinsics.m151744j(type, "type");
        int iHashCode = type.hashCode();
        if (iHashCode != -1034364087) {
            if (iHashCode != -891985903) {
                if (iHashCode == 100313435) {
                    if (!type.equals("image")) {
                        return null;
                    }
                    if ((view instanceof ImageView ? (ImageView) view : null) != null) {
                        return new we0(new uf0((ImageView) view, this.f156261a));
                    }
                    return null;
                }
                if (iHashCode != 103772132 || !type.equals(C14170v8.h.f104142I0)) {
                    return null;
                }
                if ((view instanceof CustomizableMediaView ? (CustomizableMediaView) view : null) != null) {
                    return m139409a((ImageView) null, (CustomizableMediaView) view);
                }
                return null;
            }
            if (!type.equals("string")) {
                return null;
            }
        } else if (!type.equals("number")) {
            return null;
        }
        if ((view instanceof TextView ? (TextView) view : null) != null) {
            return new C22276pw(new sx1((TextView) view));
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22276pw m139411a(@Nullable View view) {
        ah1 ah1Var = view instanceof bh1 ? new ah1(view, this.f156265e) : null;
        if (ah1Var != null) {
            return new C22276pw(ah1Var);
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final we0 m139412a(@Nullable ImageView imageView) {
        g70 g70Var = imageView != null ? new g70(imageView, this.f156261a) : null;
        if (g70Var != null) {
            return new we0(g70Var);
        }
        return null;
    }
}
