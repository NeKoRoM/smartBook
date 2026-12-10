package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.util.JacksonFeature;

/* JADX INFO: loaded from: classes11.dex */
public enum StreamReadFeature implements JacksonFeature {
    AUTO_CLOSE_SOURCE(JsonParser.Feature.AUTO_CLOSE_SOURCE),
    STRICT_DUPLICATE_DETECTION(JsonParser.Feature.STRICT_DUPLICATE_DETECTION),
    IGNORE_UNDEFINED(JsonParser.Feature.IGNORE_UNDEFINED),
    INCLUDE_SOURCE_IN_LOCATION(JsonParser.Feature.INCLUDE_SOURCE_IN_LOCATION);


    /* JADX INFO: renamed from: b */
    private final boolean f69504b;

    /* JADX INFO: renamed from: c */
    private final int f69505c;

    /* JADX INFO: renamed from: d */
    private final JsonParser.Feature f69506d;

    StreamReadFeature(JsonParser.Feature feature) {
        this.f69506d = feature;
        this.f69505c = feature.m62051d();
        this.f69504b = feature.m62049b();
    }

    @Override // com.fasterxml.jackson.core.util.JacksonFeature
    /* JADX INFO: renamed from: a */
    public int mo61898a() {
        return this.f69505c;
    }

    @Override // com.fasterxml.jackson.core.util.JacksonFeature
    /* JADX INFO: renamed from: b */
    public boolean mo61899b() {
        return this.f69504b;
    }
}
