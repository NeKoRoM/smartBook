package com.yandex.metrica.impl.p356ob;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l7 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20800l7 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f148136a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f148137b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final Integer f148138c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final Integer f148139d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final String f148140e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final Boolean f148141f;

    public C20800l7(@NotNull StackTraceElement stackTraceElement) {
        this(stackTraceElement.getClassName(), stackTraceElement.getFileName(), Integer.valueOf(stackTraceElement.getLineNumber()), null, stackTraceElement.getMethodName(), Boolean.valueOf(stackTraceElement.isNativeMethod()));
    }

    public C20800l7(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable String str3, @Nullable Boolean bool) {
        this.f148136a = str;
        this.f148137b = str2;
        this.f148138c = num;
        this.f148139d = num2;
        this.f148140e = str3;
        this.f148141f = bool;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m132568a() {
        return this.f148136a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Integer m132569b() {
        return this.f148139d;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m132570c() {
        return this.f148137b;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final Integer m132571d() {
        return this.f148138c;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final String m132572e() {
        return this.f148140e;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final Boolean m132573f() {
        return this.f148141f;
    }
}
