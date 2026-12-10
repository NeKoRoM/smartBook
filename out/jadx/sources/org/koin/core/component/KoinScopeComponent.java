package org.koin.core.component;

import kotlin.Metadata;
import org.koin.core.Koin;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Lorg/koin/core/component/KoinScopeComponent;", "Lorg/koin/core/component/KoinComponent;", "Lorg/koin/core/scope/Scope;", "getScope", "()Lorg/koin/core/scope/Scope;", "scope", "koin-core"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface KoinScopeComponent extends KoinComponent {

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static Koin m164997a(KoinScopeComponent koinScopeComponent) {
            return KoinComponent.DefaultImpls.m164996a(koinScopeComponent);
        }
    }

    Scope getScope();
}
