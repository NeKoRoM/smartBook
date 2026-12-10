package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.JsonToken;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes.dex */
public class TokenFilterContext extends JsonStreamContext {

    /* JADX INFO: renamed from: c */
    protected final TokenFilterContext f69603c;

    /* JADX INFO: renamed from: d */
    protected TokenFilterContext f69604d;

    /* JADX INFO: renamed from: e */
    protected String f69605e;

    /* JADX INFO: renamed from: f */
    protected TokenFilter f69606f;

    /* JADX INFO: renamed from: g */
    protected boolean f69607g;

    /* JADX INFO: renamed from: h */
    protected boolean f69608h;

    protected TokenFilterContext(int i3, TokenFilterContext tokenFilterContext, TokenFilter tokenFilter, boolean z2) {
        this.f69462a = i3;
        this.f69603c = tokenFilterContext;
        this.f69606f = tokenFilter;
        this.f69463b = -1;
        this.f69607g = z2;
        this.f69608h = false;
    }

    /* JADX INFO: renamed from: k */
    private void m62198k(JsonGenerator jsonGenerator) {
        TokenFilter tokenFilter = this.f69606f;
        if (tokenFilter == null || tokenFilter == TokenFilter.f69598a) {
            return;
        }
        TokenFilterContext tokenFilterContext = this.f69603c;
        if (tokenFilterContext != null) {
            tokenFilterContext.m62198k(jsonGenerator);
        }
        if (this.f69607g) {
            if (this.f69608h) {
                this.f69608h = false;
                jsonGenerator.mo61903B0(this.f69605e);
                return;
            }
            return;
        }
        this.f69607g = true;
        int i3 = this.f69462a;
        if (i3 != 2) {
            if (i3 == 1) {
                jsonGenerator.mo61963s1();
            }
        } else {
            jsonGenerator.mo61902A1();
            if (this.f69608h) {
                this.f69608h = false;
                jsonGenerator.mo61903B0(this.f69605e);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static TokenFilterContext m62199r(TokenFilter tokenFilter) {
        return new TokenFilterContext(0, null, tokenFilter, true);
    }

    /* JADX INFO: renamed from: A */
    public void m62200A() {
        this.f69606f = null;
        for (TokenFilterContext tokenFilterContext = this.f69603c; tokenFilterContext != null; tokenFilterContext = tokenFilterContext.f69603c) {
            this.f69603c.f69606f = null;
        }
    }

    /* JADX INFO: renamed from: B */
    public void m62201B(JsonGenerator jsonGenerator) {
        TokenFilter tokenFilter = this.f69606f;
        if (tokenFilter == null || tokenFilter == TokenFilter.f69598a) {
            return;
        }
        TokenFilterContext tokenFilterContext = this.f69603c;
        if (tokenFilterContext != null) {
            tokenFilterContext.m62198k(jsonGenerator);
        }
        if (this.f69607g) {
            if (this.f69608h) {
                jsonGenerator.mo61903B0(this.f69605e);
                return;
            }
            return;
        }
        this.f69607g = true;
        int i3 = this.f69462a;
        if (i3 == 2) {
            jsonGenerator.mo61902A1();
            jsonGenerator.mo61903B0(this.f69605e);
        } else if (i3 == 1) {
            jsonGenerator.mo61963s1();
        }
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: b */
    public final String mo62057b() {
        return this.f69605e;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: c */
    public Object mo62058c() {
        return null;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: i */
    public void mo62064i(Object obj) {
    }

    /* JADX INFO: renamed from: l */
    protected void m62202l(StringBuilder sb) {
        TokenFilterContext tokenFilterContext = this.f69603c;
        if (tokenFilterContext != null) {
            tokenFilterContext.m62202l(sb);
        }
        int i3 = this.f69462a;
        if (i3 != 2) {
            if (i3 != 1) {
                sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                return;
            }
            sb.append('[');
            sb.append(m62056a());
            sb.append(']');
            return;
        }
        sb.append('{');
        if (this.f69605e != null) {
            sb.append('\"');
            sb.append(this.f69605e);
            sb.append('\"');
        } else {
            sb.append('?');
        }
        sb.append('}');
    }

    /* JADX INFO: renamed from: m */
    public TokenFilter m62203m(TokenFilter tokenFilter) {
        int i3 = this.f69462a;
        if (i3 == 2) {
            return tokenFilter;
        }
        int i4 = this.f69463b + 1;
        this.f69463b = i4;
        return i3 == 1 ? tokenFilter.mo62181h(i4) : tokenFilter.m62195r(i4);
    }

    /* JADX INFO: renamed from: n */
    public TokenFilterContext m62204n(JsonGenerator jsonGenerator) {
        if (this.f69607g) {
            jsonGenerator.mo61962s0();
        }
        TokenFilter tokenFilter = this.f69606f;
        if (tokenFilter != null && tokenFilter != TokenFilter.f69598a) {
            tokenFilter.m62183b();
        }
        return this.f69603c;
    }

    /* JADX INFO: renamed from: o */
    public TokenFilterContext m62205o(JsonGenerator jsonGenerator) {
        if (this.f69607g) {
            jsonGenerator.mo61968w0();
        }
        TokenFilter tokenFilter = this.f69606f;
        if (tokenFilter != null && tokenFilter != TokenFilter.f69598a) {
            tokenFilter.m62184c();
        }
        return this.f69603c;
    }

    /* JADX INFO: renamed from: p */
    public TokenFilterContext m62206p(TokenFilter tokenFilter, boolean z2) {
        TokenFilterContext tokenFilterContext = this.f69604d;
        if (tokenFilterContext != null) {
            return tokenFilterContext.m62214y(1, tokenFilter, z2);
        }
        TokenFilterContext tokenFilterContext2 = new TokenFilterContext(1, this, tokenFilter, z2);
        this.f69604d = tokenFilterContext2;
        return tokenFilterContext2;
    }

    /* JADX INFO: renamed from: q */
    public TokenFilterContext m62207q(TokenFilter tokenFilter, boolean z2) {
        TokenFilterContext tokenFilterContext = this.f69604d;
        if (tokenFilterContext != null) {
            return tokenFilterContext.m62214y(2, tokenFilter, z2);
        }
        TokenFilterContext tokenFilterContext2 = new TokenFilterContext(2, this, tokenFilter, z2);
        this.f69604d = tokenFilterContext2;
        return tokenFilterContext2;
    }

    /* JADX INFO: renamed from: s */
    public void m62208s(JsonGenerator jsonGenerator) {
        if (this.f69608h) {
            this.f69608h = false;
            jsonGenerator.mo61903B0(this.f69605e);
        }
    }

    /* JADX INFO: renamed from: t */
    public TokenFilterContext m62209t(TokenFilterContext tokenFilterContext) {
        TokenFilterContext tokenFilterContext2 = this.f69603c;
        if (tokenFilterContext2 == tokenFilterContext) {
            return this;
        }
        while (tokenFilterContext2 != null) {
            TokenFilterContext tokenFilterContext3 = tokenFilterContext2.f69603c;
            if (tokenFilterContext3 == tokenFilterContext) {
                return tokenFilterContext2;
            }
            tokenFilterContext2 = tokenFilterContext3;
        }
        return null;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        m62202l(sb);
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public TokenFilter m62210u() {
        return this.f69606f;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final TokenFilterContext mo62060e() {
        return this.f69603c;
    }

    /* JADX INFO: renamed from: w */
    public boolean m62212w() {
        return this.f69607g;
    }

    /* JADX INFO: renamed from: x */
    public JsonToken m62213x() {
        if (!this.f69607g) {
            this.f69607g = true;
            return this.f69462a == 2 ? JsonToken.START_OBJECT : JsonToken.START_ARRAY;
        }
        if (!this.f69608h || this.f69462a != 2) {
            return null;
        }
        this.f69608h = false;
        return JsonToken.FIELD_NAME;
    }

    /* JADX INFO: renamed from: y */
    protected TokenFilterContext m62214y(int i3, TokenFilter tokenFilter, boolean z2) {
        this.f69462a = i3;
        this.f69606f = tokenFilter;
        this.f69463b = -1;
        this.f69605e = null;
        this.f69607g = z2;
        this.f69608h = false;
        return this;
    }

    /* JADX INFO: renamed from: z */
    public TokenFilter m62215z(String str) {
        this.f69605e = str;
        this.f69608h = true;
        return this.f69606f;
    }
}
