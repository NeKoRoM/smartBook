package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.json.JsonReadContext;
import com.fasterxml.jackson.core.p195io.ContentReference;

/* JADX INFO: loaded from: classes.dex */
public class TokenBufferReadContext extends JsonStreamContext {

    /* JADX INFO: renamed from: c */
    protected final JsonStreamContext f71622c;

    /* JADX INFO: renamed from: d */
    protected final JsonLocation f71623d;

    /* JADX INFO: renamed from: e */
    protected String f71624e;

    /* JADX INFO: renamed from: f */
    protected Object f71625f;

    protected TokenBufferReadContext() {
        super(0, -1);
        this.f71622c = null;
        this.f71623d = JsonLocation.f69421i;
    }

    protected TokenBufferReadContext(JsonStreamContext jsonStreamContext, JsonLocation jsonLocation) {
        super(jsonStreamContext);
        this.f71622c = jsonStreamContext.mo62060e();
        this.f71624e = jsonStreamContext.mo62057b();
        this.f71625f = jsonStreamContext.mo62058c();
        this.f71623d = jsonLocation;
    }

    protected TokenBufferReadContext(JsonStreamContext jsonStreamContext, ContentReference contentReference) {
        super(jsonStreamContext);
        this.f71622c = jsonStreamContext.mo62060e();
        this.f71624e = jsonStreamContext.mo62057b();
        this.f71625f = jsonStreamContext.mo62058c();
        if (jsonStreamContext instanceof JsonReadContext) {
            this.f71623d = ((JsonReadContext) jsonStreamContext).m62364u(contentReference);
        } else {
            this.f71623d = JsonLocation.f69421i;
        }
    }

    protected TokenBufferReadContext(TokenBufferReadContext tokenBufferReadContext, int i3, int i4) {
        super(i3, i4);
        this.f71622c = tokenBufferReadContext;
        this.f71623d = tokenBufferReadContext.f71623d;
    }

    /* JADX INFO: renamed from: m */
    public static TokenBufferReadContext m65698m(JsonStreamContext jsonStreamContext) {
        return jsonStreamContext == null ? new TokenBufferReadContext() : new TokenBufferReadContext(jsonStreamContext, ContentReference.m62239s());
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: b */
    public String mo62057b() {
        return this.f71624e;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: c */
    public Object mo62058c() {
        return this.f71625f;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: e */
    public JsonStreamContext mo62060e() {
        return this.f71622c;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: i */
    public void mo62064i(Object obj) {
        this.f71625f = obj;
    }

    /* JADX INFO: renamed from: k */
    public TokenBufferReadContext m65699k() {
        this.f69463b++;
        return new TokenBufferReadContext(this, 1, -1);
    }

    /* JADX INFO: renamed from: l */
    public TokenBufferReadContext m65700l() {
        this.f69463b++;
        return new TokenBufferReadContext(this, 2, -1);
    }

    /* JADX INFO: renamed from: n */
    public TokenBufferReadContext m65701n() {
        JsonStreamContext jsonStreamContext = this.f71622c;
        if (jsonStreamContext instanceof TokenBufferReadContext) {
            return (TokenBufferReadContext) jsonStreamContext;
        }
        return jsonStreamContext == null ? new TokenBufferReadContext() : new TokenBufferReadContext(jsonStreamContext, this.f71623d);
    }

    /* JADX INFO: renamed from: o */
    public void m65702o(String str) {
        this.f71624e = str;
    }

    /* JADX INFO: renamed from: p */
    public void m65703p() {
        this.f69463b++;
    }
}
