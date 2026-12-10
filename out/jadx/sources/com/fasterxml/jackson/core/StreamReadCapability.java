package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.util.JacksonFeature;

/* JADX INFO: loaded from: classes3.dex */
public enum StreamReadCapability implements JacksonFeature {
    DUPLICATE_PROPERTIES(false),
    SCALARS_AS_OBJECTS(false),
    UNTYPED_SCALARS(false);


    /* JADX INFO: renamed from: b */
    private final boolean f69497b;

    /* JADX INFO: renamed from: c */
    private final int f69498c = 1 << ordinal();

    StreamReadCapability(boolean z2) {
        this.f69497b = z2;
    }

    @Override // com.fasterxml.jackson.core.util.JacksonFeature
    /* JADX INFO: renamed from: a */
    public int mo61898a() {
        return this.f69498c;
    }

    @Override // com.fasterxml.jackson.core.util.JacksonFeature
    /* JADX INFO: renamed from: b */
    public boolean mo61899b() {
        return this.f69497b;
    }
}
