package com.yandex.mobile.ads.impl;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class uk0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f159249a = "Yandex Mobile Adsintegrated incorrectly";

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uk0$a */
    /* JADX INFO: loaded from: classes13.dex */
    static final class C22565a extends Lambda implements Function1<nk0, CharSequence> {

        /* JADX INFO: renamed from: b */
        public static final C22565a f159250b = new C22565a();

        C22565a() {
            super(1);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static String m141451a(@NotNull nk0 cause) {
            Intrinsics.m151744j(cause, "cause");
            return "\t·\t" + cause.getMessage();
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m141451a((nk0) obj);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m141450a(@NotNull iw0.InterfaceC21817a.b result) {
        Intrinsics.m151744j(result, "result");
        return CollectionsKt.m151091E0(result.m137603a(), "\n", this.f159249a + "\n", null, 0, null, C22565a.f159250b, 28, null);
    }
}
