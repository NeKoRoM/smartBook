package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.um */
/* JADX INFO: loaded from: classes10.dex */
public interface InterfaceC22567um {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final a f159292a = a.f159293a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.um$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f159293a = new a();

        /* JADX INFO: renamed from: b */
        @NotNull
        private static final InterfaceC22567um f159294b = new InterfaceC22567um() { // from class: com.yandex.mobile.ads.impl.pu2
            @Override // com.yandex.mobile.ads.impl.InterfaceC22567um
            /* JADX INFO: renamed from: a */
            public final View.OnClickListener mo139903a(C22061me c22061me, fn0 fn0Var, InterfaceC21308b3 interfaceC21308b3, a21 a21Var, li1 li1Var, i80 i80Var) {
                return InterfaceC22567um.a.m141477a(c22061me, fn0Var, interfaceC21308b3, a21Var, li1Var, i80Var);
            }
        };

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final View.OnClickListener m141477a(C22061me asset, fn0 fn0Var, InterfaceC21308b3 adClickable, a21 viewAdapter, li1 renderedTimer, i80 forceImpressionTrackingListener) {
            Intrinsics.m151744j(asset, "asset");
            Intrinsics.m151744j(adClickable, "adClickable");
            Intrinsics.m151744j(viewAdapter, "viewAdapter");
            Intrinsics.m151744j(renderedTimer, "renderedTimer");
            Intrinsics.m151744j(forceImpressionTrackingListener, "forceImpressionTrackingListener");
            return new j01(asset, fn0Var, adClickable, viewAdapter, renderedTimer, forceImpressionTrackingListener);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static InterfaceC22567um m141478a() {
            return f159294b;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    View.OnClickListener mo139903a(@NotNull C22061me<?> c22061me, @Nullable fn0 fn0Var, @NotNull InterfaceC21308b3 interfaceC21308b3, @NotNull a21 a21Var, @NotNull li1 li1Var, @NotNull i80 i80Var);
}
