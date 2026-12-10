package org.koin.core.context;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.KoinApplication;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0006\u001a\u00020\u00012\u001b\u0010\u0005\u001a\u0017\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u0002`\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lkotlin/Function1;", "Lorg/koin/core/KoinApplication;", "", "Lorg/koin/dsl/KoinAppDeclaration;", "Lkotlin/ExtensionFunctionType;", "appDeclaration", "a", "(Lkotlin/jvm/functions/Function1;)Lorg/koin/core/KoinApplication;", "koin-core"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class DefaultContextExtKt {
    /* JADX INFO: renamed from: a */
    public static final KoinApplication m165005a(Function1 appDeclaration) {
        Intrinsics.m151744j(appDeclaration, "appDeclaration");
        return KoinPlatformTools.f187486a.m165215a().mo165007a(appDeclaration);
    }
}
