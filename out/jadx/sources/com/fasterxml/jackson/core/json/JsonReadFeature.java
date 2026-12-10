package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.FormatFeature;
import com.fasterxml.jackson.core.JsonParser;

/* JADX INFO: loaded from: classes2.dex */
public enum JsonReadFeature implements FormatFeature {
    ALLOW_JAVA_COMMENTS(false, JsonParser.Feature.ALLOW_COMMENTS),
    ALLOW_YAML_COMMENTS(false, JsonParser.Feature.ALLOW_YAML_COMMENTS),
    ALLOW_SINGLE_QUOTES(false, JsonParser.Feature.ALLOW_SINGLE_QUOTES),
    ALLOW_UNQUOTED_FIELD_NAMES(false, JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES),
    ALLOW_UNESCAPED_CONTROL_CHARS(false, JsonParser.Feature.ALLOW_UNQUOTED_CONTROL_CHARS),
    ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER(false, JsonParser.Feature.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER),
    ALLOW_LEADING_ZEROS_FOR_NUMBERS(false, JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS),
    ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS(false, JsonParser.Feature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS),
    ALLOW_NON_NUMERIC_NUMBERS(false, JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS),
    ALLOW_MISSING_VALUES(false, JsonParser.Feature.ALLOW_MISSING_VALUES),
    ALLOW_TRAILING_COMMA(false, JsonParser.Feature.ALLOW_TRAILING_COMMA);


    /* JADX INFO: renamed from: b */
    private final boolean f69729b;

    /* JADX INFO: renamed from: c */
    private final int f69730c = 1 << ordinal();

    /* JADX INFO: renamed from: d */
    private final JsonParser.Feature f69731d;

    JsonReadFeature(boolean z2, JsonParser.Feature feature) {
        this.f69729b = z2;
        this.f69731d = feature;
    }

    @Override // com.fasterxml.jackson.core.util.JacksonFeature
    /* JADX INFO: renamed from: a */
    public int mo61898a() {
        return this.f69730c;
    }

    @Override // com.fasterxml.jackson.core.util.JacksonFeature
    /* JADX INFO: renamed from: b */
    public boolean mo61899b() {
        return this.f69729b;
    }

    /* JADX INFO: renamed from: c */
    public JsonParser.Feature m62366c() {
        return this.f69731d;
    }
}
