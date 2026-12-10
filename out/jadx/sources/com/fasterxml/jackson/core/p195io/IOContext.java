package com.fasterxml.jackson.core.p195io;

import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.util.BufferRecycler;
import com.fasterxml.jackson.core.util.TextBuffer;

/* JADX INFO: loaded from: classes13.dex */
public class IOContext {

    /* JADX INFO: renamed from: a */
    protected final ContentReference f69635a;

    /* JADX INFO: renamed from: b */
    protected final Object f69636b;

    /* JADX INFO: renamed from: c */
    protected JsonEncoding f69637c;

    /* JADX INFO: renamed from: d */
    protected final boolean f69638d;

    /* JADX INFO: renamed from: e */
    protected final BufferRecycler f69639e;

    /* JADX INFO: renamed from: f */
    protected byte[] f69640f;

    /* JADX INFO: renamed from: g */
    protected byte[] f69641g;

    /* JADX INFO: renamed from: h */
    protected byte[] f69642h;

    /* JADX INFO: renamed from: i */
    protected char[] f69643i;

    /* JADX INFO: renamed from: j */
    protected char[] f69644j;

    /* JADX INFO: renamed from: k */
    protected char[] f69645k;

    public IOContext(BufferRecycler bufferRecycler, ContentReference contentReference, boolean z2) {
        this.f69639e = bufferRecycler;
        this.f69635a = contentReference;
        this.f69636b = contentReference.m62250n();
        this.f69638d = z2;
    }

    /* JADX INFO: renamed from: v */
    private IllegalArgumentException m62253v() {
        return new IllegalArgumentException("Trying to release buffer smaller than original");
    }

    /* JADX INFO: renamed from: a */
    protected final void m62254a(Object obj) {
        if (obj != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
    }

    /* JADX INFO: renamed from: b */
    protected final void m62255b(byte[] bArr, byte[] bArr2) {
        if (bArr != bArr2 && bArr.length < bArr2.length) {
            throw m62253v();
        }
    }

    /* JADX INFO: renamed from: c */
    protected final void m62256c(char[] cArr, char[] cArr2) {
        if (cArr != cArr2 && cArr.length < cArr2.length) {
            throw m62253v();
        }
    }

    /* JADX INFO: renamed from: d */
    public byte[] m62257d() {
        m62254a(this.f69642h);
        byte[] bArrM62777a = this.f69639e.m62777a(3);
        this.f69642h = bArrM62777a;
        return bArrM62777a;
    }

    /* JADX INFO: renamed from: e */
    public char[] m62258e() {
        m62254a(this.f69644j);
        char[] cArrM62779c = this.f69639e.m62779c(1);
        this.f69644j = cArrM62779c;
        return cArrM62779c;
    }

    /* JADX INFO: renamed from: f */
    public char[] m62259f(int i3) {
        m62254a(this.f69645k);
        char[] cArrM62780d = this.f69639e.m62780d(3, i3);
        this.f69645k = cArrM62780d;
        return cArrM62780d;
    }

    /* JADX INFO: renamed from: g */
    public byte[] m62260g() {
        m62254a(this.f69640f);
        byte[] bArrM62777a = this.f69639e.m62777a(0);
        this.f69640f = bArrM62777a;
        return bArrM62777a;
    }

    /* JADX INFO: renamed from: h */
    public char[] m62261h() {
        m62254a(this.f69643i);
        char[] cArrM62779c = this.f69639e.m62779c(0);
        this.f69643i = cArrM62779c;
        return cArrM62779c;
    }

    /* JADX INFO: renamed from: i */
    public char[] m62262i(int i3) {
        m62254a(this.f69643i);
        char[] cArrM62780d = this.f69639e.m62780d(0, i3);
        this.f69643i = cArrM62780d;
        return cArrM62780d;
    }

    /* JADX INFO: renamed from: j */
    public byte[] m62263j() {
        m62254a(this.f69641g);
        byte[] bArrM62777a = this.f69639e.m62777a(1);
        this.f69641g = bArrM62777a;
        return bArrM62777a;
    }

    /* JADX INFO: renamed from: k */
    public TextBuffer m62264k() {
        return new TextBuffer(this.f69639e);
    }

    /* JADX INFO: renamed from: l */
    public ContentReference m62265l() {
        return this.f69635a;
    }

    /* JADX INFO: renamed from: m */
    public JsonEncoding m62266m() {
        return this.f69637c;
    }

    /* JADX INFO: renamed from: n */
    public boolean m62267n() {
        return this.f69638d;
    }

    /* JADX INFO: renamed from: o */
    public void m62268o(byte[] bArr) {
        if (bArr != null) {
            m62255b(bArr, this.f69642h);
            this.f69642h = null;
            this.f69639e.m62785i(3, bArr);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m62269p(char[] cArr) {
        if (cArr != null) {
            m62256c(cArr, this.f69644j);
            this.f69644j = null;
            this.f69639e.m62786j(1, cArr);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m62270q(char[] cArr) {
        if (cArr != null) {
            m62256c(cArr, this.f69645k);
            this.f69645k = null;
            this.f69639e.m62786j(3, cArr);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m62271r(byte[] bArr) {
        if (bArr != null) {
            m62255b(bArr, this.f69640f);
            this.f69640f = null;
            this.f69639e.m62785i(0, bArr);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m62272s(char[] cArr) {
        if (cArr != null) {
            m62256c(cArr, this.f69643i);
            this.f69643i = null;
            this.f69639e.m62786j(0, cArr);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m62273t(byte[] bArr) {
        if (bArr != null) {
            m62255b(bArr, this.f69641g);
            this.f69641g = null;
            this.f69639e.m62785i(1, bArr);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m62274u(JsonEncoding jsonEncoding) {
        this.f69637c = jsonEncoding;
    }
}
