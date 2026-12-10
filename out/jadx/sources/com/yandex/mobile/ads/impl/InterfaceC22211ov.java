package com.yandex.mobile.ads.impl;

import androidx.compose.animation.AbstractC0536a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ov */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC22211ov {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ov$a */
    public static final class a implements InterfaceC22211ov {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f156475a = new a();

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ov$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class b implements InterfaceC22211ov {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f156476a;

        public b(@NotNull String id) {
            Intrinsics.m151744j(id, "id");
            this.f156476a = id;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m139544a() {
            return this.f156476a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m151739e(this.f156476a, ((b) obj).f156476a);
        }

        public final int hashCode() {
            return this.f156476a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "OnAdUnitClick(id=" + this.f156476a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ov$c */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class c implements InterfaceC22211ov {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final c f156477a = new c();

        private c() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ov$d */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class d implements InterfaceC22211ov {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final d f156478a = new d();

        private d() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ov$e */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class e implements InterfaceC22211ov {

        /* JADX INFO: renamed from: a */
        private final boolean f156479a;

        public e(boolean z2) {
            this.f156479a = z2;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && this.f156479a == ((e) obj).f156479a;
        }

        public final int hashCode() {
            return AbstractC0536a.m3176a(this.f156479a);
        }

        @NotNull
        public final String toString() {
            return "OnDebugErrorIndicatorSwitch(isChecked=" + this.f156479a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ov$f */
    public static final class f implements InterfaceC22211ov {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final AbstractC22526tv.g f156480a;

        public f(@NotNull AbstractC22526tv.g uiUnit) {
            Intrinsics.m151744j(uiUnit, "uiUnit");
            this.f156480a = uiUnit;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final AbstractC22526tv.g m139545a() {
            return this.f156480a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && Intrinsics.m151739e(this.f156480a, ((f) obj).f156480a);
        }

        public final int hashCode() {
            return this.f156480a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "OnMediationNetworkClick(uiUnit=" + this.f156480a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ov$g */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class g implements InterfaceC22211ov {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final g f156481a = new g();

        private g() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ov$h */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class h implements InterfaceC22211ov {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f156482a;

        public h(@NotNull String waring) {
            Intrinsics.m151744j(waring, "waring");
            this.f156482a = waring;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m139546a() {
            return this.f156482a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && Intrinsics.m151739e(this.f156482a, ((h) obj).f156482a);
        }

        public final int hashCode() {
            return this.f156482a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "OnWarningButtonClick(waring=" + this.f156482a + ")";
        }
    }
}
