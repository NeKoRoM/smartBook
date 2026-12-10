package com.yandex.mobile.ads.impl;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pv */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC22273pv {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pv$a */
    public static final class a implements InterfaceC22273pv {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f156966a = new a();

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pv$b */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class b implements InterfaceC22273pv {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final b f156967a = new b();

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pv$c */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class c implements InterfaceC22273pv {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f156968a;

        public c(@NotNull String text) {
            Intrinsics.m151744j(text, "text");
            this.f156968a = text;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m139904a() {
            return this.f156968a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.m151739e(this.f156968a, ((c) obj).f156968a);
        }

        public final int hashCode() {
            return this.f156968a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Message(text=" + this.f156968a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pv$d */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class d implements InterfaceC22273pv {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final Uri f156969a;

        public d(@NotNull Uri reportUri) {
            Intrinsics.m151744j(reportUri, "reportUri");
            this.f156969a = reportUri;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Uri m139905a() {
            return this.f156969a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.m151739e(this.f156969a, ((d) obj).f156969a);
        }

        public final int hashCode() {
            return this.f156969a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "ShareReport(reportUri=" + this.f156969a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pv$e */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class e implements InterfaceC22273pv {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f156970a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f156971b;

        public e(@NotNull String message) {
            Intrinsics.m151744j("Warning", "title");
            Intrinsics.m151744j(message, "message");
            this.f156970a = "Warning";
            this.f156971b = message;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m139906a() {
            return this.f156971b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.m151739e(this.f156970a, eVar.f156970a) && Intrinsics.m151739e(this.f156971b, eVar.f156971b);
        }

        public final int hashCode() {
            return this.f156971b.hashCode() + (this.f156970a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "Warning(title=" + this.f156970a + ", message=" + this.f156971b + ")";
        }
    }
}
