package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.JsonPointer;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes4.dex */
public class JsonPointerBasedFilter extends TokenFilter {

    /* JADX INFO: renamed from: b */
    protected final JsonPointer f69597b;

    public JsonPointerBasedFilter(JsonPointer jsonPointer) {
        this.f69597b = jsonPointer;
    }

    @Override // com.fasterxml.jackson.core.filter.TokenFilter
    /* JADX INFO: renamed from: a */
    protected boolean mo62178a() {
        return this.f69597b.m62054c();
    }

    @Override // com.fasterxml.jackson.core.filter.TokenFilter
    /* JADX INFO: renamed from: d */
    public TokenFilter mo62179d() {
        return this;
    }

    @Override // com.fasterxml.jackson.core.filter.TokenFilter
    /* JADX INFO: renamed from: e */
    public TokenFilter mo62180e() {
        return this;
    }

    @Override // com.fasterxml.jackson.core.filter.TokenFilter
    /* JADX INFO: renamed from: h */
    public TokenFilter mo62181h(int i3) {
        JsonPointer jsonPointerM62052a = this.f69597b.m62052a(i3);
        if (jsonPointerM62052a == null) {
            return null;
        }
        return jsonPointerM62052a.m62054c() ? TokenFilter.f69598a : new JsonPointerBasedFilter(jsonPointerM62052a);
    }

    @Override // com.fasterxml.jackson.core.filter.TokenFilter
    /* JADX INFO: renamed from: p */
    public TokenFilter mo62182p(String str) {
        JsonPointer jsonPointerM62053b = this.f69597b.m62053b(str);
        if (jsonPointerM62053b == null) {
            return null;
        }
        return jsonPointerM62053b.m62054c() ? TokenFilter.f69598a : new JsonPointerBasedFilter(jsonPointerM62053b);
    }

    @Override // com.fasterxml.jackson.core.filter.TokenFilter
    public String toString() {
        return "[JsonPointerFilter at: " + this.f69597b + C14170v8.i.f104248e;
    }
}
