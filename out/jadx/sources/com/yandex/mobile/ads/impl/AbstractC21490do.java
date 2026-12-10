package com.yandex.mobile.ads.impl;

import androidx.compose.animation.AbstractC0536a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.do */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC21490do {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.do$a */
    public static final class a extends AbstractC21490do {

        /* JADX INFO: renamed from: a */
        @Nullable
        private final String f151618a;

        public a(@Nullable String str) {
            super(0);
            this.f151618a = str;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final String m135517a() {
            return this.f151618a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f151618a, ((a) obj).f151618a);
        }

        public final int hashCode() {
            String str = this.f151618a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public final String toString() {
            return "AdditionalConsent(value=" + this.f151618a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.do$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class b extends AbstractC21490do {

        /* JADX INFO: renamed from: a */
        private final boolean f151619a;

        public b(boolean z2) {
            super(0);
            this.f151619a = z2;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m135518a() {
            return this.f151619a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f151619a == ((b) obj).f151619a;
        }

        public final int hashCode() {
            return AbstractC0536a.m3176a(this.f151619a);
        }

        @NotNull
        public final String toString() {
            return "CmpPresent(value=" + this.f151619a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.do$c */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class c extends AbstractC21490do {

        /* JADX INFO: renamed from: a */
        @Nullable
        private final String f151620a;

        public c(@Nullable String str) {
            super(0);
            this.f151620a = str;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final String m135519a() {
            return this.f151620a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.m151739e(this.f151620a, ((c) obj).f151620a);
        }

        public final int hashCode() {
            String str = this.f151620a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public final String toString() {
            return "ConsentString(value=" + this.f151620a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.do$d */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class d extends AbstractC21490do {

        /* JADX INFO: renamed from: a */
        @Nullable
        private final String f151621a;

        public d(@Nullable String str) {
            super(0);
            this.f151621a = str;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final String m135520a() {
            return this.f151621a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.m151739e(this.f151621a, ((d) obj).f151621a);
        }

        public final int hashCode() {
            String str = this.f151621a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Gdpr(value=" + this.f151621a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.do$e */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class e extends AbstractC21490do {

        /* JADX INFO: renamed from: a */
        @Nullable
        private final String f151622a;

        public e(@Nullable String str) {
            super(0);
            this.f151622a = str;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final String m135521a() {
            return this.f151622a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.m151739e(this.f151622a, ((e) obj).f151622a);
        }

        public final int hashCode() {
            String str = this.f151622a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public final String toString() {
            return "PurposeConsents(value=" + this.f151622a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.do$f */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class f extends AbstractC21490do {

        /* JADX INFO: renamed from: a */
        @Nullable
        private final String f151623a;

        public f(@Nullable String str) {
            super(0);
            this.f151623a = str;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final String m135522a() {
            return this.f151623a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && Intrinsics.m151739e(this.f151623a, ((f) obj).f151623a);
        }

        public final int hashCode() {
            String str = this.f151623a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public final String toString() {
            return "VendorConsents(value=" + this.f151623a + ")";
        }
    }

    private AbstractC21490do() {
    }

    public /* synthetic */ AbstractC21490do(int i3) {
        this();
    }
}
