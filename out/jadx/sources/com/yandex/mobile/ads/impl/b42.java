package com.yandex.mobile.ads.impl;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class b42 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f150202a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.b42$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C21310a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static b42 m134208a() {
            return new b42(1, "Internal error. Failed to parse response");
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static b42 m134209a(@NotNull t10 error) {
            Intrinsics.m151744j(error, "error");
            String message = error.getMessage();
            if (message == null) {
                message = "Ad request completed successfully, but there are no ads available.";
            }
            return new b42(3, message);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static b42 m134210a(@Nullable String str) {
            if (str == null) {
                str = "Ad request failed with network error";
            }
            return new b42(2, str);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: b */
        public static b42 m134211b() {
            Intrinsics.m151744j("Server temporarily unavailable. Please, try again later.", PglCryptUtils.KEY_MESSAGE);
            return new b42(4, "Server temporarily unavailable. Please, try again later.");
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: b */
        public static b42 m134212b(@NotNull String description) {
            Intrinsics.m151744j(description, "description");
            return new b42(1, description);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b42(int i3, @NotNull String errorDescription) {
        this(errorDescription);
        Intrinsics.m151744j(errorDescription, "errorDescription");
    }

    private b42(String str) {
        this.f150202a = str;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m134207a() {
        return this.f150202a;
    }
}
