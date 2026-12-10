package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.FormatFeature;
import com.fasterxml.jackson.core.JsonGenerator;

/* JADX INFO: loaded from: classes12.dex */
public enum JsonWriteFeature implements FormatFeature {
    QUOTE_FIELD_NAMES(true, JsonGenerator.Feature.QUOTE_FIELD_NAMES),
    WRITE_NAN_AS_STRINGS(true, JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS),
    WRITE_NUMBERS_AS_STRINGS(false, JsonGenerator.Feature.WRITE_NUMBERS_AS_STRINGS),
    ESCAPE_NON_ASCII(false, JsonGenerator.Feature.ESCAPE_NON_ASCII);


    /* JADX INFO: renamed from: b */
    private final boolean f69743b;

    /* JADX INFO: renamed from: c */
    private final int f69744c = 1 << ordinal();

    /* JADX INFO: renamed from: d */
    private final JsonGenerator.Feature f69745d;

    JsonWriteFeature(boolean z2, JsonGenerator.Feature feature) {
        this.f69743b = z2;
        this.f69745d = feature;
    }

    @Override // com.fasterxml.jackson.core.util.JacksonFeature
    /* JADX INFO: renamed from: a */
    public int mo61898a() {
        return this.f69744c;
    }

    @Override // com.fasterxml.jackson.core.util.JacksonFeature
    /* JADX INFO: renamed from: b */
    public boolean mo61899b() {
        return this.f69743b;
    }
}
