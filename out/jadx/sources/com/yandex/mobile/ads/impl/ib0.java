package com.yandex.mobile.ads.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ib0 {

    /* JADX INFO: renamed from: d */
    @JvmField
    @NotNull
    public static final ByteString f153694d;

    /* JADX INFO: renamed from: e */
    @JvmField
    @NotNull
    public static final ByteString f153695e;

    /* JADX INFO: renamed from: f */
    @JvmField
    @NotNull
    public static final ByteString f153696f;

    /* JADX INFO: renamed from: g */
    @JvmField
    @NotNull
    public static final ByteString f153697g;

    /* JADX INFO: renamed from: h */
    @JvmField
    @NotNull
    public static final ByteString f153698h;

    /* JADX INFO: renamed from: i */
    @JvmField
    @NotNull
    public static final ByteString f153699i;

    /* JADX INFO: renamed from: a */
    @JvmField
    @NotNull
    public final ByteString f153700a;

    /* JADX INFO: renamed from: b */
    @JvmField
    @NotNull
    public final ByteString f153701b;

    /* JADX INFO: renamed from: c */
    @JvmField
    public final int f153702c;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        f153694d = companion.encodeUtf8(StringUtils.PROCESS_POSTFIX_DELIMITER);
        f153695e = companion.encodeUtf8(":status");
        f153696f = companion.encodeUtf8(":method");
        f153697g = companion.encodeUtf8(":path");
        f153698h = companion.encodeUtf8(":scheme");
        f153699i = companion.encodeUtf8(":authority");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ib0(@NotNull String name, @NotNull String value) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(value, "value");
        ByteString.Companion companion = ByteString.INSTANCE;
        this(companion.encodeUtf8(name), companion.encodeUtf8(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ib0(@NotNull ByteString name, @NotNull String value) {
        this(name, ByteString.INSTANCE.encodeUtf8(value));
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(value, "value");
    }

    public ib0(@NotNull ByteString name, @NotNull ByteString value) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(value, "value");
        this.f153700a = name;
        this.f153701b = value;
        this.f153702c = value.size() + name.size() + 32;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ib0)) {
            return false;
        }
        ib0 ib0Var = (ib0) obj;
        return Intrinsics.m151739e(this.f153700a, ib0Var.f153700a) && Intrinsics.m151739e(this.f153701b, ib0Var.f153701b);
    }

    public final int hashCode() {
        return this.f153701b.hashCode() + (this.f153700a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return this.f153700a.utf8() + ": " + this.f153701b.utf8();
    }
}
