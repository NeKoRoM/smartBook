package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
@Immutable
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class ImmutableClassToInstanceMap<B> extends ForwardingMap<Class<? extends B>, B> implements ClassToInstanceMap<B>, Serializable {

    /* JADX INFO: renamed from: c */
    private static final ImmutableClassToInstanceMap f86671c = new ImmutableClassToInstanceMap(ImmutableMap.m80234p());

    /* JADX INFO: renamed from: b */
    private final ImmutableMap f86672b;

    public static final class Builder<B> {
    }

    private ImmutableClassToInstanceMap(ImmutableMap immutableMap) {
        this.f86672b = immutableMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    /* JADX INFO: renamed from: B */
    public Map mo80088M() {
        return this.f86672b;
    }
}
