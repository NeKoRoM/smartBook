package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class bl0 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bl0$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C21351a implements al0 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C21409ch f150472a;

        public C21351a(@NotNull C21409ch viewController) {
            Intrinsics.m151744j(viewController, "viewController");
            this.f150472a = viewController;
        }

        @Override // com.yandex.mobile.ads.impl.al0
        /* JADX INFO: renamed from: a */
        public final void mo134009a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            int i3 = C21850j9.f154107b;
            if (C21850j9.m137715a((InterfaceC21875jm) this.f150472a)) {
                return;
            }
            this.f150472a.m134485u();
        }

        @Override // com.yandex.mobile.ads.impl.al0
        /* JADX INFO: renamed from: a */
        public final void mo134010a(@NotNull Context context, @NotNull View view) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(view, "view");
        }

        @Override // com.yandex.mobile.ads.impl.al0
        /* JADX INFO: renamed from: b */
        public final void mo134011b(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            int i3 = C21850j9.f154107b;
            if (C21850j9.m137715a((InterfaceC21875jm) this.f150472a)) {
                return;
            }
            this.f150472a.m134484t();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bl0$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C21352b implements al0 {
        @Override // com.yandex.mobile.ads.impl.al0
        /* JADX INFO: renamed from: a */
        public final void mo134009a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
        }

        @Override // com.yandex.mobile.ads.impl.al0
        /* JADX INFO: renamed from: a */
        public final void mo134010a(@NotNull Context context, @NotNull View view) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(view, "view");
            view.setVisibility(0);
            view.setMinimumHeight(w92.m142364a(context, 50.0f));
        }

        @Override // com.yandex.mobile.ads.impl.al0
        /* JADX INFO: renamed from: b */
        public final void mo134011b(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static al0 m134531a(@NotNull View view, @NotNull C21409ch controller) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(controller, "controller");
        return view.isInEditMode() ? new C21352b() : new C21351a(controller);
    }
}
