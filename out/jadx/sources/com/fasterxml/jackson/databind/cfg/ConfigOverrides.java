package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class ConfigOverrides implements Serializable {

    /* JADX INFO: renamed from: b */
    protected Map f70306b;

    /* JADX INFO: renamed from: c */
    protected JsonInclude.Value f70307c;

    /* JADX INFO: renamed from: d */
    protected JsonSetter.Value f70308d;

    /* JADX INFO: renamed from: f */
    protected VisibilityChecker f70309f;

    /* JADX INFO: renamed from: g */
    protected Boolean f70310g;

    /* JADX INFO: renamed from: h */
    protected Boolean f70311h;

    public ConfigOverrides() {
        this(null, JsonInclude.Value.m61796c(), JsonSetter.Value.m61816c(), VisibilityChecker.Std.m64738s(), null, null);
    }

    protected ConfigOverrides(Map map, JsonInclude.Value value, JsonSetter.Value value2, VisibilityChecker visibilityChecker, Boolean bool, Boolean bool2) {
        this.f70306b = map;
        this.f70307c = value;
        this.f70308d = value2;
        this.f70309f = visibilityChecker;
        this.f70310g = bool;
        this.f70311h = bool2;
    }

    /* JADX INFO: renamed from: a */
    public JsonFormat.Value m63447a(Class cls) {
        ConfigOverride configOverride;
        JsonFormat.Value valueM63439b;
        Map map = this.f70306b;
        if (map != null && (configOverride = (ConfigOverride) map.get(cls)) != null && (valueM63439b = configOverride.m63439b()) != null) {
            return !valueM63439b.m61775m() ? valueM63439b.m61780s(this.f70311h) : valueM63439b;
        }
        Boolean bool = this.f70311h;
        return bool == null ? JsonFormat.Value.m61765b() : JsonFormat.Value.m61766c(bool.booleanValue());
    }

    /* JADX INFO: renamed from: b */
    public ConfigOverride m63448b(Class cls) {
        Map map = this.f70306b;
        if (map == null) {
            return null;
        }
        return (ConfigOverride) map.get(cls);
    }

    /* JADX INFO: renamed from: c */
    public JsonInclude.Value m63449c() {
        return this.f70307c;
    }

    /* JADX INFO: renamed from: d */
    public Boolean m63450d() {
        return this.f70310g;
    }

    /* JADX INFO: renamed from: e */
    public JsonSetter.Value m63451e() {
        return this.f70308d;
    }

    /* JADX INFO: renamed from: f */
    public VisibilityChecker m63452f() {
        return this.f70309f;
    }

    /* JADX INFO: renamed from: g */
    public void m63453g(JsonInclude.Value value) {
        this.f70307c = value;
    }

    /* JADX INFO: renamed from: i */
    public void m63454i(VisibilityChecker visibilityChecker) {
        this.f70309f = visibilityChecker;
    }
}
