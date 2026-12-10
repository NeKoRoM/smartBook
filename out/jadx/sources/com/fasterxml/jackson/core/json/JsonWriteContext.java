package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonStreamContext;

/* JADX INFO: loaded from: classes7.dex */
public class JsonWriteContext extends JsonStreamContext {

    /* JADX INFO: renamed from: c */
    protected final JsonWriteContext f69732c;

    /* JADX INFO: renamed from: d */
    protected DupDetector f69733d;

    /* JADX INFO: renamed from: e */
    protected JsonWriteContext f69734e;

    /* JADX INFO: renamed from: f */
    protected String f69735f;

    /* JADX INFO: renamed from: g */
    protected Object f69736g;

    /* JADX INFO: renamed from: h */
    protected boolean f69737h;

    protected JsonWriteContext(int i3, JsonWriteContext jsonWriteContext, DupDetector dupDetector) {
        this.f69462a = i3;
        this.f69732c = jsonWriteContext;
        this.f69733d = dupDetector;
        this.f69463b = -1;
    }

    protected JsonWriteContext(int i3, JsonWriteContext jsonWriteContext, DupDetector dupDetector, Object obj) {
        this.f69462a = i3;
        this.f69732c = jsonWriteContext;
        this.f69733d = dupDetector;
        this.f69463b = -1;
        this.f69736g = obj;
    }

    /* JADX INFO: renamed from: k */
    private final void m62367k(DupDetector dupDetector, String str) throws JsonGenerationException {
        if (dupDetector.m62350c(str)) {
            Object objM62349b = dupDetector.m62349b();
            throw new JsonGenerationException("Duplicate field '" + str + "'", objM62349b instanceof JsonGenerator ? (JsonGenerator) objM62349b : null);
        }
    }

    /* JADX INFO: renamed from: q */
    public static JsonWriteContext m62368q(DupDetector dupDetector) {
        return new JsonWriteContext(0, null, dupDetector);
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: b */
    public final String mo62057b() {
        return this.f69735f;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: c */
    public Object mo62058c() {
        return this.f69736g;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: i */
    public void mo62064i(Object obj) {
        this.f69736g = obj;
    }

    /* JADX INFO: renamed from: l */
    public JsonWriteContext m62369l() {
        this.f69736g = null;
        return this.f69732c;
    }

    /* JADX INFO: renamed from: m */
    public JsonWriteContext m62370m() {
        JsonWriteContext jsonWriteContext = this.f69734e;
        if (jsonWriteContext != null) {
            return jsonWriteContext.m62376t(1);
        }
        DupDetector dupDetector = this.f69733d;
        JsonWriteContext jsonWriteContext2 = new JsonWriteContext(1, this, dupDetector == null ? null : dupDetector.m62348a());
        this.f69734e = jsonWriteContext2;
        return jsonWriteContext2;
    }

    /* JADX INFO: renamed from: n */
    public JsonWriteContext m62371n(Object obj) {
        JsonWriteContext jsonWriteContext = this.f69734e;
        if (jsonWriteContext != null) {
            return jsonWriteContext.m62377u(1, obj);
        }
        DupDetector dupDetector = this.f69733d;
        JsonWriteContext jsonWriteContext2 = new JsonWriteContext(1, this, dupDetector == null ? null : dupDetector.m62348a(), obj);
        this.f69734e = jsonWriteContext2;
        return jsonWriteContext2;
    }

    /* JADX INFO: renamed from: o */
    public JsonWriteContext m62372o() {
        JsonWriteContext jsonWriteContext = this.f69734e;
        if (jsonWriteContext != null) {
            return jsonWriteContext.m62376t(2);
        }
        DupDetector dupDetector = this.f69733d;
        JsonWriteContext jsonWriteContext2 = new JsonWriteContext(2, this, dupDetector == null ? null : dupDetector.m62348a());
        this.f69734e = jsonWriteContext2;
        return jsonWriteContext2;
    }

    /* JADX INFO: renamed from: p */
    public JsonWriteContext m62373p(Object obj) {
        JsonWriteContext jsonWriteContext = this.f69734e;
        if (jsonWriteContext != null) {
            return jsonWriteContext.m62377u(2, obj);
        }
        DupDetector dupDetector = this.f69733d;
        JsonWriteContext jsonWriteContext2 = new JsonWriteContext(2, this, dupDetector == null ? null : dupDetector.m62348a(), obj);
        this.f69734e = jsonWriteContext2;
        return jsonWriteContext2;
    }

    /* JADX INFO: renamed from: r */
    public DupDetector m62374r() {
        return this.f69733d;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final JsonWriteContext mo62060e() {
        return this.f69732c;
    }

    /* JADX INFO: renamed from: t */
    public JsonWriteContext m62376t(int i3) {
        this.f69462a = i3;
        this.f69463b = -1;
        this.f69735f = null;
        this.f69737h = false;
        this.f69736g = null;
        DupDetector dupDetector = this.f69733d;
        if (dupDetector != null) {
            dupDetector.m62351d();
        }
        return this;
    }

    /* JADX INFO: renamed from: u */
    public JsonWriteContext m62377u(int i3, Object obj) {
        this.f69462a = i3;
        this.f69463b = -1;
        this.f69735f = null;
        this.f69737h = false;
        this.f69736g = obj;
        DupDetector dupDetector = this.f69733d;
        if (dupDetector != null) {
            dupDetector.m62351d();
        }
        return this;
    }

    /* JADX INFO: renamed from: v */
    public JsonWriteContext m62378v(DupDetector dupDetector) {
        this.f69733d = dupDetector;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public int m62379w(String str) throws JsonGenerationException {
        if (this.f69462a != 2 || this.f69737h) {
            return 4;
        }
        this.f69737h = true;
        this.f69735f = str;
        DupDetector dupDetector = this.f69733d;
        if (dupDetector != null) {
            m62367k(dupDetector, str);
        }
        return this.f69463b < 0 ? 0 : 1;
    }

    /* JADX INFO: renamed from: x */
    public int m62380x() {
        int i3 = this.f69462a;
        if (i3 == 2) {
            if (!this.f69737h) {
                return 5;
            }
            this.f69737h = false;
            this.f69463b++;
            return 2;
        }
        if (i3 == 1) {
            int i4 = this.f69463b;
            this.f69463b = i4 + 1;
            return i4 < 0 ? 0 : 1;
        }
        int i5 = this.f69463b + 1;
        this.f69463b = i5;
        return i5 == 0 ? 0 : 3;
    }
}
