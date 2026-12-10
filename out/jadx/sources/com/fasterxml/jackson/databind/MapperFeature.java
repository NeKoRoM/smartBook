package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.databind.cfg.ConfigFeature;

/* JADX INFO: loaded from: classes2.dex */
public enum MapperFeature implements ConfigFeature {
    USE_ANNOTATIONS(true),
    USE_GETTERS_AS_SETTERS(true),
    PROPAGATE_TRANSIENT_MARKER(false),
    AUTO_DETECT_CREATORS(true),
    AUTO_DETECT_FIELDS(true),
    AUTO_DETECT_GETTERS(true),
    AUTO_DETECT_IS_GETTERS(true),
    AUTO_DETECT_SETTERS(true),
    REQUIRE_SETTERS_FOR_GETTERS(false),
    ALLOW_FINAL_FIELDS_AS_MUTATORS(true),
    INFER_PROPERTY_MUTATORS(true),
    INFER_CREATOR_FROM_CONSTRUCTOR_PROPERTIES(true),
    ALLOW_VOID_VALUED_PROPERTIES(false),
    CAN_OVERRIDE_ACCESS_MODIFIERS(true),
    OVERRIDE_PUBLIC_ACCESS_MODIFIERS(true),
    USE_STATIC_TYPING(false),
    USE_BASE_TYPE_AS_DEFAULT_IMPL(false),
    INFER_BUILDER_TYPE_BINDINGS(true),
    DEFAULT_VIEW_INCLUSION(true),
    SORT_PROPERTIES_ALPHABETICALLY(false),
    SORT_CREATOR_PROPERTIES_FIRST(true),
    ACCEPT_CASE_INSENSITIVE_PROPERTIES(false),
    ACCEPT_CASE_INSENSITIVE_ENUMS(false),
    ACCEPT_CASE_INSENSITIVE_VALUES(false),
    USE_WRAPPER_NAME_AS_PROPERTY_NAME(false),
    USE_STD_BEAN_NAMING(false),
    ALLOW_EXPLICIT_PROPERTY_RENAMING(false),
    ALLOW_COERCION_OF_SCALARS(true),
    IGNORE_DUPLICATE_MODULE_REGISTRATIONS(true),
    IGNORE_MERGE_FOR_UNMERGEABLE(true),
    BLOCK_UNSAFE_POLYMORPHIC_BASE_TYPES(false),
    APPLY_DEFAULT_VALUES(true);


    /* JADX INFO: renamed from: b */
    private final boolean f70091b;

    /* JADX INFO: renamed from: c */
    private final long f70092c = 1 << ordinal();

    MapperFeature(boolean z2) {
        this.f70091b = z2;
    }

    /* JADX INFO: renamed from: c */
    public static long m63184c() {
        long jM63186e = 0;
        for (MapperFeature mapperFeature : values()) {
            if (mapperFeature.mo63093b()) {
                jM63186e |= mapperFeature.m63186e();
            }
        }
        return jM63186e;
    }

    @Override // com.fasterxml.jackson.databind.cfg.ConfigFeature
    /* JADX INFO: renamed from: a */
    public int mo63092a() {
        return (int) this.f70092c;
    }

    @Override // com.fasterxml.jackson.databind.cfg.ConfigFeature
    /* JADX INFO: renamed from: b */
    public boolean mo63093b() {
        return this.f70091b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m63185d(long j3) {
        return (j3 & this.f70092c) != 0;
    }

    /* JADX INFO: renamed from: e */
    public long m63186e() {
        return this.f70092c;
    }
}
