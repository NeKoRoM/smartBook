package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.util.JacksonFeature;

/* JADX INFO: loaded from: classes14.dex */
public enum StreamWriteFeature implements JacksonFeature {
    AUTO_CLOSE_TARGET(JsonGenerator.Feature.AUTO_CLOSE_TARGET),
    AUTO_CLOSE_CONTENT(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT),
    FLUSH_PASSED_TO_STREAM(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM),
    WRITE_BIGDECIMAL_AS_PLAIN(JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN),
    STRICT_DUPLICATE_DETECTION(JsonGenerator.Feature.STRICT_DUPLICATE_DETECTION),
    IGNORE_UNKNOWN(JsonGenerator.Feature.IGNORE_UNKNOWN);


    /* JADX INFO: renamed from: b */
    private final boolean f69519b;

    /* JADX INFO: renamed from: c */
    private final int f69520c;

    /* JADX INFO: renamed from: d */
    private final JsonGenerator.Feature f69521d;

    StreamWriteFeature(JsonGenerator.Feature feature) {
        this.f69521d = feature;
        this.f69520c = feature.m61978d();
        this.f69519b = feature.m61976b();
    }

    @Override // com.fasterxml.jackson.core.util.JacksonFeature
    /* JADX INFO: renamed from: a */
    public int mo61898a() {
        return this.f69520c;
    }

    @Override // com.fasterxml.jackson.core.util.JacksonFeature
    /* JADX INFO: renamed from: b */
    public boolean mo61899b() {
        return this.f69519b;
    }
}
