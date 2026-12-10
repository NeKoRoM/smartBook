package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.p195io.ContentReference;

/* JADX INFO: loaded from: classes5.dex */
public final class JsonReadContext extends JsonStreamContext {

    /* JADX INFO: renamed from: c */
    protected final JsonReadContext f69710c;

    /* JADX INFO: renamed from: d */
    protected DupDetector f69711d;

    /* JADX INFO: renamed from: e */
    protected JsonReadContext f69712e;

    /* JADX INFO: renamed from: f */
    protected String f69713f;

    /* JADX INFO: renamed from: g */
    protected Object f69714g;

    /* JADX INFO: renamed from: h */
    protected int f69715h;

    /* JADX INFO: renamed from: i */
    protected int f69716i;

    public JsonReadContext(JsonReadContext jsonReadContext, DupDetector dupDetector, int i3, int i4, int i5) {
        this.f69710c = jsonReadContext;
        this.f69711d = dupDetector;
        this.f69462a = i3;
        this.f69715h = i4;
        this.f69716i = i5;
        this.f69463b = -1;
    }

    /* JADX INFO: renamed from: k */
    private void m62354k(DupDetector dupDetector, String str) throws JsonParseException {
        if (dupDetector.m62350c(str)) {
            Object objM62349b = dupDetector.m62349b();
            throw new JsonParseException(objM62349b instanceof JsonParser ? (JsonParser) objM62349b : null, "Duplicate field '" + str + "'");
        }
    }

    /* JADX INFO: renamed from: o */
    public static JsonReadContext m62355o(DupDetector dupDetector) {
        return new JsonReadContext(null, dupDetector, 0, 1, 0);
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: b */
    public String mo62057b() {
        return this.f69713f;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: c */
    public Object mo62058c() {
        return this.f69714g;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: i */
    public void mo62064i(Object obj) {
        this.f69714g = obj;
    }

    /* JADX INFO: renamed from: l */
    public JsonReadContext m62356l() {
        this.f69714g = null;
        return this.f69710c;
    }

    /* JADX INFO: renamed from: m */
    public JsonReadContext m62357m(int i3, int i4) {
        JsonReadContext jsonReadContext = this.f69712e;
        if (jsonReadContext == null) {
            DupDetector dupDetector = this.f69711d;
            jsonReadContext = new JsonReadContext(this, dupDetector == null ? null : dupDetector.m62348a(), 1, i3, i4);
            this.f69712e = jsonReadContext;
        } else {
            jsonReadContext.m62362s(1, i3, i4);
        }
        return jsonReadContext;
    }

    /* JADX INFO: renamed from: n */
    public JsonReadContext m62358n(int i3, int i4) {
        JsonReadContext jsonReadContext = this.f69712e;
        if (jsonReadContext != null) {
            jsonReadContext.m62362s(2, i3, i4);
            return jsonReadContext;
        }
        DupDetector dupDetector = this.f69711d;
        JsonReadContext jsonReadContext2 = new JsonReadContext(this, dupDetector == null ? null : dupDetector.m62348a(), 2, i3, i4);
        this.f69712e = jsonReadContext2;
        return jsonReadContext2;
    }

    /* JADX INFO: renamed from: p */
    public boolean m62359p() {
        int i3 = this.f69463b + 1;
        this.f69463b = i3;
        return this.f69462a != 0 && i3 > 0;
    }

    /* JADX INFO: renamed from: q */
    public DupDetector m62360q() {
        return this.f69711d;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public JsonReadContext mo62060e() {
        return this.f69710c;
    }

    /* JADX INFO: renamed from: s */
    public void m62362s(int i3, int i4, int i5) {
        this.f69462a = i3;
        this.f69463b = -1;
        this.f69715h = i4;
        this.f69716i = i5;
        this.f69713f = null;
        this.f69714g = null;
        DupDetector dupDetector = this.f69711d;
        if (dupDetector != null) {
            dupDetector.m62351d();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m62363t(String str) throws JsonParseException {
        this.f69713f = str;
        DupDetector dupDetector = this.f69711d;
        if (dupDetector != null) {
            m62354k(dupDetector, str);
        }
    }

    /* JADX INFO: renamed from: u */
    public JsonLocation m62364u(ContentReference contentReference) {
        return new JsonLocation(contentReference, -1L, this.f69715h, this.f69716i);
    }

    /* JADX INFO: renamed from: v */
    public JsonReadContext m62365v(DupDetector dupDetector) {
        this.f69711d = dupDetector;
        return this;
    }
}
