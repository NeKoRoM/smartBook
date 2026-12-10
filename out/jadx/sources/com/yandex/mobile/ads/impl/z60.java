package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.yandex.mobile.ads.C21220R;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class z60 implements vi0 {

    /* JADX INFO: renamed from: f */
    private static final int f161816f = C21220R.drawable.monetization_ads_internal_instream_adtune_control_v2;

    /* JADX INFO: renamed from: a */
    @Nullable
    private final C22061me<?> f161817a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22313qe f161818b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final n82 f161819c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22048ma f161820d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22794xz f161821e;

    public z60(@Nullable C22061me<?> c22061me, @NotNull C22313qe assetClickConfigurator, @NotNull n82 videoTracker, @NotNull C22048ma adtuneRenderer, @NotNull C22794xz divKitAdtuneRenderer) {
        Intrinsics.m151744j(assetClickConfigurator, "assetClickConfigurator");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(adtuneRenderer, "adtuneRenderer");
        Intrinsics.m151744j(divKitAdtuneRenderer, "divKitAdtuneRenderer");
        this.f161817a = c22061me;
        this.f161818b = assetClickConfigurator;
        this.f161819c = videoTracker;
        this.f161820d = adtuneRenderer;
        this.f161821e = divKitAdtuneRenderer;
    }

    /* JADX INFO: renamed from: a */
    private final InterfaceC21547ei m143507a() {
        InterfaceC22723x interfaceC22723x;
        fn0 fn0VarM138844a;
        List<InterfaceC22723x> listM136246a;
        Object next;
        InterfaceC22723x interfaceC22723x2;
        C22061me<?> c22061me = this.f161817a;
        if (c22061me == null || (fn0VarM138844a = c22061me.m138844a()) == null || (listM136246a = fn0VarM138844a.m136246a()) == null) {
            interfaceC22723x = null;
        } else {
            Iterator<T> it = listM136246a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                interfaceC22723x2 = (InterfaceC22723x) next;
                if (Intrinsics.m151739e(interfaceC22723x2.mo134098a(), "adtune")) {
                    break;
                }
            } while (!Intrinsics.m151739e(interfaceC22723x2.mo134098a(), "divkit_adtune"));
            interfaceC22723x = (InterfaceC22723x) next;
        }
        if (interfaceC22723x instanceof InterfaceC21547ei) {
            return (InterfaceC21547ei) interfaceC22723x;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.vi0
    /* JADX INFO: renamed from: a */
    public final void mo137234a(@NotNull x32 uiElements) {
        Intrinsics.m151744j(uiElements, "uiElements");
        ImageView imageViewM142616h = uiElements.m142616h();
        if (imageViewM142616h != null) {
            imageViewM142616h.setImageDrawable(ContextCompat.getDrawable(imageViewM142616h.getContext(), f161816f));
            imageViewM142616h.setVisibility(m143507a() != null ? 0 : 8);
            InterfaceC21547ei interfaceC21547eiM143507a = m143507a();
            if (interfaceC21547eiM143507a == null) {
                this.f161818b.m140040a(imageViewM142616h, this.f161817a);
                return;
            }
            Context context = imageViewM142616h.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            imageViewM142616h.setOnClickListener(new y60(interfaceC21547eiM143507a, this.f161820d, this.f161821e, this.f161819c, new t62(context)));
        }
    }
}
