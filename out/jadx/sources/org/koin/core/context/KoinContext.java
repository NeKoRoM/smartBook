package org.koin.core.context;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.koin.core.Koin;
import org.koin.core.KoinApplication;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J,\u0010\u000b\u001a\u00020\u00062\u001b\u0010\n\u001a\u0017\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b¢\u0006\u0002\b\tH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lorg/koin/core/context/KoinContext;", "", "Lorg/koin/core/Koin;", "get", "()Lorg/koin/core/Koin;", "Lkotlin/Function1;", "Lorg/koin/core/KoinApplication;", "", "Lorg/koin/dsl/KoinAppDeclaration;", "Lkotlin/ExtensionFunctionType;", "appDeclaration", "a", "(Lkotlin/jvm/functions/Function1;)Lorg/koin/core/KoinApplication;", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface KoinContext {

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: a */
    KoinApplication mo165007a(Function1 appDeclaration);

    Koin get();
}
