package com.yandex.mobile.ads.impl;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class v52 {

    /* JADX INFO: renamed from: c */
    static final /* synthetic */ KProperty<Object>[] f159759c = {Reflection.m151771f(new MutablePropertyReference1Impl(v52.class, "status", "getStatus()Lcom/monetization/ads/instream/status/VideoAdStatus;", 0))};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Set<u52> f159760a = SetsKt.m151244g(u52.f159123b);

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22606a f159761b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v52$a */
    /* JADX INFO: loaded from: classes10.dex */
    @SourceDebugExtension
    public static final class C22606a extends ObservableProperty<u52> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ v52 f159762a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C22606a(v52 v52Var) {
            u52 u52Var = u52.f159123b;
            this.f159762a = v52Var;
            super(u52Var);
        }

        @Override // kotlin.properties.ObservableProperty
        protected final void afterChange(@NotNull KProperty<?> property, u52 u52Var, u52 u52Var2) {
            Intrinsics.m151744j(property, "property");
            this.f159762a.f159760a.add(u52Var2);
        }
    }

    public v52() {
        Delegates delegates = Delegates.f175996a;
        this.f159761b = new C22606a(this);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final u52 m141913a() {
        return this.f159761b.getValue(this, f159759c[0]);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m141914a(@NotNull u52 videoAdStatus) {
        Intrinsics.m151744j(videoAdStatus, "videoAdStatus");
        return this.f159760a.contains(videoAdStatus);
    }

    /* JADX INFO: renamed from: b */
    public final void m141915b() {
        this.f159760a.clear();
        u52 u52Var = u52.f159123b;
        Intrinsics.m151744j(u52Var, "<set-?>");
        this.f159761b.setValue(this, f159759c[0], u52Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m141916b(@NotNull u52 u52Var) {
        Intrinsics.m151744j(u52Var, "<set-?>");
        this.f159761b.setValue(this, f159759c[0], u52Var);
    }
}
