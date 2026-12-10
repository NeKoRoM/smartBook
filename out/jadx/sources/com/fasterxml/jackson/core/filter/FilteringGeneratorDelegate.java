package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.util.JsonGeneratorDelegate;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class FilteringGeneratorDelegate extends JsonGeneratorDelegate {

    /* JADX INFO: renamed from: i */
    protected boolean f69583i;

    /* JADX INFO: renamed from: j */
    protected TokenFilter.Inclusion f69584j;

    /* JADX INFO: renamed from: k */
    protected TokenFilterContext f69585k;

    /* JADX INFO: renamed from: l */
    protected TokenFilter f69586l;

    /* JADX INFO: renamed from: m */
    protected int f69587m;

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: A1 */
    public void mo61902A1() {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            this.f69585k = this.f69585k.m62207q(tokenFilter, false);
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter == tokenFilter2) {
            this.f69585k = this.f69585k.m62207q(tokenFilter, true);
            this.f69945g.mo61902A1();
            return;
        }
        TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
        if (tokenFilterM62203m == null) {
            return;
        }
        if (tokenFilterM62203m != tokenFilter2) {
            tokenFilterM62203m = tokenFilterM62203m.mo62180e();
        }
        if (tokenFilterM62203m == tokenFilter2) {
            m62169f2();
            this.f69585k = this.f69585k.m62207q(tokenFilterM62203m, true);
            this.f69945g.mo61902A1();
        } else {
            if (tokenFilterM62203m == null || this.f69584j != TokenFilter.Inclusion.INCLUDE_NON_NULL) {
                this.f69585k = this.f69585k.m62207q(tokenFilterM62203m, false);
                return;
            }
            m62170h2(false);
            this.f69585k = this.f69585k.m62207q(tokenFilterM62203m, true);
            this.f69945g.mo61902A1();
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: B0 */
    public void mo61903B0(String str) {
        TokenFilter tokenFilterM62215z = this.f69585k.m62215z(str);
        if (tokenFilterM62215z == null) {
            this.f69586l = null;
            return;
        }
        TokenFilter tokenFilter = TokenFilter.f69598a;
        if (tokenFilterM62215z == tokenFilter) {
            this.f69586l = tokenFilterM62215z;
            this.f69945g.mo61903B0(str);
            return;
        }
        TokenFilter tokenFilterMo62182p = tokenFilterM62215z.mo62182p(str);
        this.f69586l = tokenFilterMo62182p;
        if (tokenFilterMo62182p == tokenFilter) {
            m62171i2();
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: B1 */
    public void mo61904B1(Object obj) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            this.f69585k = this.f69585k.m62207q(tokenFilter, false);
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter == tokenFilter2) {
            this.f69585k = this.f69585k.m62207q(tokenFilter, true);
            this.f69945g.mo61904B1(obj);
            return;
        }
        TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
        if (tokenFilterM62203m == null) {
            return;
        }
        if (tokenFilterM62203m != tokenFilter2) {
            tokenFilterM62203m = tokenFilterM62203m.mo62180e();
        }
        if (tokenFilterM62203m == tokenFilter2) {
            m62169f2();
            this.f69585k = this.f69585k.m62207q(tokenFilterM62203m, true);
            this.f69945g.mo61904B1(obj);
        } else {
            if (tokenFilterM62203m == null || this.f69584j != TokenFilter.Inclusion.INCLUDE_NON_NULL) {
                this.f69585k = this.f69585k.m62207q(tokenFilterM62203m, false);
                return;
            }
            m62170h2(false);
            this.f69585k = this.f69585k.m62207q(tokenFilterM62203m, true);
            this.f69945g.mo61904B1(obj);
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: C1 */
    public void mo61905C1(Object obj, int i3) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            this.f69585k = this.f69585k.m62207q(tokenFilter, false);
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter == tokenFilter2) {
            this.f69585k = this.f69585k.m62207q(tokenFilter, true);
            this.f69945g.mo61905C1(obj, i3);
            return;
        }
        TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
        if (tokenFilterM62203m == null) {
            return;
        }
        if (tokenFilterM62203m != tokenFilter2) {
            tokenFilterM62203m = tokenFilterM62203m.mo62180e();
        }
        if (tokenFilterM62203m != tokenFilter2) {
            this.f69585k = this.f69585k.m62207q(tokenFilterM62203m, false);
            return;
        }
        m62169f2();
        this.f69585k = this.f69585k.m62207q(tokenFilterM62203m, true);
        this.f69945g.mo61905C1(obj, i3);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: D0 */
    public void mo61906D0() {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter != tokenFilter2) {
            TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
            if (tokenFilterM62203m == null) {
                return;
            }
            if (tokenFilterM62203m != tokenFilter2 && !tokenFilterM62203m.m62187i()) {
                return;
            } else {
                m62169f2();
            }
        }
        this.f69945g.mo61906D0();
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: F0 */
    public void mo61907F0(double d3) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter != tokenFilter2) {
            TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
            if (tokenFilterM62203m == null) {
                return;
            }
            if (tokenFilterM62203m != tokenFilter2 && !tokenFilterM62203m.m62188j(d3)) {
                return;
            } else {
                m62169f2();
            }
        }
        this.f69945g.mo61907F0(d3);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: G0 */
    public void mo61908G0(float f3) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter != tokenFilter2) {
            TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
            if (tokenFilterM62203m == null) {
                return;
            }
            if (tokenFilterM62203m != tokenFilter2 && !tokenFilterM62203m.m62189k(f3)) {
                return;
            } else {
                m62169f2();
            }
        }
        this.f69945g.mo61908G0(f3);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: H0 */
    public void mo61909H0(int i3) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter != tokenFilter2) {
            TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
            if (tokenFilterM62203m == null) {
                return;
            }
            if (tokenFilterM62203m != tokenFilter2 && !tokenFilterM62203m.m62190l(i3)) {
                return;
            } else {
                m62169f2();
            }
        }
        this.f69945g.mo61909H0(i3);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: H1 */
    public void mo61910H1(SerializableString serializableString) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter != tokenFilter2) {
            TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
            if (tokenFilterM62203m == null) {
                return;
            }
            if (tokenFilterM62203m != tokenFilter2 && !tokenFilterM62203m.m62196s(serializableString.getValue())) {
                return;
            } else {
                m62169f2();
            }
        }
        this.f69945g.mo61910H1(serializableString);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: K0 */
    public void mo61913K0(long j3) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter != tokenFilter2) {
            TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
            if (tokenFilterM62203m == null) {
                return;
            }
            if (tokenFilterM62203m != tokenFilter2 && !tokenFilterM62203m.m62191m(j3)) {
                return;
            } else {
                m62169f2();
            }
        }
        this.f69945g.mo61913K0(j3);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: K1 */
    public void mo61914K1(String str) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter != tokenFilter2) {
            TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
            if (tokenFilterM62203m == null) {
                return;
            }
            if (tokenFilterM62203m != tokenFilter2 && !tokenFilterM62203m.m62196s(str)) {
                return;
            } else {
                m62169f2();
            }
        }
        this.f69945g.mo61914K1(str);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: L0 */
    public void mo61915L0(String str) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter != tokenFilter2) {
            TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
            if (tokenFilterM62203m == null) {
                return;
            }
            if (tokenFilterM62203m != tokenFilter2 && !tokenFilterM62203m.m62194q()) {
                return;
            } else {
                m62169f2();
            }
        }
        this.f69945g.mo61915L0(str);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: M0 */
    public void mo61916M0(BigDecimal bigDecimal) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter != tokenFilter2) {
            TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
            if (tokenFilterM62203m == null) {
                return;
            }
            if (tokenFilterM62203m != tokenFilter2 && !tokenFilterM62203m.m62192n(bigDecimal)) {
                return;
            } else {
                m62169f2();
            }
        }
        this.f69945g.mo61916M0(bigDecimal);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: O1 */
    public void mo61917O1(char[] cArr, int i3, int i4) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter != tokenFilter2) {
            String str = new String(cArr, i3, i4);
            TokenFilter tokenFilterM62203m = this.f69585k.m62203m(this.f69586l);
            if (tokenFilterM62203m == null) {
                return;
            }
            if (tokenFilterM62203m != tokenFilter2 && !tokenFilterM62203m.m62196s(str)) {
                return;
            } else {
                m62169f2();
            }
        }
        this.f69945g.mo61917O1(cArr, i3, i4);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: T1 */
    public void mo61920T1(Object obj) throws JsonGenerationException {
        if (this.f69586l != null) {
            this.f69945g.mo61920T1(obj);
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: U0 */
    public void mo61921U0(BigInteger bigInteger) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter != tokenFilter2) {
            TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
            if (tokenFilterM62203m == null) {
                return;
            }
            if (tokenFilterM62203m != tokenFilter2 && !tokenFilterM62203m.m62193o(bigInteger)) {
                return;
            } else {
                m62169f2();
            }
        }
        this.f69945g.mo61921U0(bigInteger);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: V0 */
    public void mo61922V0(short s2) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter != tokenFilter2) {
            TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
            if (tokenFilterM62203m == null) {
                return;
            }
            if (tokenFilterM62203m != tokenFilter2 && !tokenFilterM62203m.m62190l(s2)) {
                return;
            } else {
                m62169f2();
            }
        }
        this.f69945g.mo61922V0(s2);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: X0 */
    public void mo61925X0(Object obj) throws JsonGenerationException {
        if (this.f69586l != null) {
            this.f69945g.mo61925X0(obj);
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: Z0 */
    public void mo61929Z0(Object obj) throws JsonGenerationException {
        if (this.f69586l != null) {
            this.f69945g.mo61929Z0(obj);
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: b0 */
    public int mo61933b0(Base64Variant base64Variant, InputStream inputStream, int i3) {
        if (m62168b2()) {
            return this.f69945g.mo61933b0(base64Variant, inputStream, i3);
        }
        return -1;
    }

    /* JADX INFO: renamed from: b2 */
    protected boolean m62168b2() {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return false;
        }
        if (tokenFilter == TokenFilter.f69598a) {
            return true;
        }
        if (!tokenFilter.m62185f()) {
            return false;
        }
        m62169f2();
        return true;
    }

    /* JADX INFO: renamed from: f2 */
    protected void m62169f2() {
        m62170h2(true);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: h1 */
    public void mo61940h1(String str) {
        if (this.f69586l != null) {
            this.f69945g.mo61940h1(str);
        }
    }

    /* JADX INFO: renamed from: h2 */
    protected void m62170h2(boolean z2) {
        if (z2) {
            this.f69587m++;
        }
        TokenFilter.Inclusion inclusion = this.f69584j;
        if (inclusion == TokenFilter.Inclusion.INCLUDE_ALL_AND_PATH) {
            this.f69585k.m62201B(this.f69945g);
        } else if (inclusion == TokenFilter.Inclusion.INCLUDE_NON_NULL) {
            this.f69585k.m62208s(this.f69945g);
        }
        if (!z2 || this.f69583i) {
            return;
        }
        this.f69585k.m62200A();
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: i0 */
    public void mo61942i0(Base64Variant base64Variant, byte[] bArr, int i3, int i4) {
        if (m62168b2()) {
            this.f69945g.mo61942i0(base64Variant, bArr, i3, i4);
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: i1 */
    public void mo61943i1(char c3) {
        if (m62172j2()) {
            this.f69945g.mo61943i1(c3);
        }
    }

    /* JADX INFO: renamed from: i2 */
    protected void m62171i2() {
        this.f69587m++;
        TokenFilter.Inclusion inclusion = this.f69584j;
        if (inclusion == TokenFilter.Inclusion.INCLUDE_ALL_AND_PATH) {
            this.f69585k.m62201B(this.f69945g);
        } else if (inclusion == TokenFilter.Inclusion.INCLUDE_NON_NULL) {
            this.f69585k.m62208s(this.f69945g);
        }
        if (this.f69583i) {
            return;
        }
        this.f69585k.m62200A();
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: j1 */
    public void mo61946j1(SerializableString serializableString) {
        if (m62172j2()) {
            this.f69945g.mo61946j1(serializableString);
        }
    }

    /* JADX INFO: renamed from: j2 */
    protected boolean m62172j2() {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return false;
        }
        if (tokenFilter == TokenFilter.f69598a) {
            return true;
        }
        if (!tokenFilter.m62194q()) {
            return false;
        }
        m62169f2();
        return true;
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: k1 */
    public void mo61949k1(String str) {
        if (m62172j2()) {
            this.f69945g.mo61949k1(str);
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: l0 */
    public void mo61951l0(boolean z2) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter != tokenFilter2) {
            TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
            if (tokenFilterM62203m == null) {
                return;
            }
            if (tokenFilterM62203m != tokenFilter2 && !tokenFilterM62203m.m62186g(z2)) {
                return;
            } else {
                m62169f2();
            }
        }
        this.f69945g.mo61951l0(z2);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: m1 */
    public void mo61953m1(char[] cArr, int i3, int i4) {
        if (m62172j2()) {
            this.f69945g.mo61953m1(cArr, i3, i4);
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: p */
    public JsonStreamContext mo61956p() {
        return this.f69585k;
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: r1 */
    public void mo61960r1(String str) {
        if (m62172j2()) {
            this.f69945g.mo61960r1(str);
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: s0 */
    public void mo61962s0() {
        TokenFilterContext tokenFilterContextM62204n = this.f69585k.m62204n(this.f69945g);
        this.f69585k = tokenFilterContextM62204n;
        if (tokenFilterContextM62204n != null) {
            this.f69586l = tokenFilterContextM62204n.m62210u();
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: s1 */
    public void mo61963s1() {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            this.f69585k = this.f69585k.m62206p(null, false);
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter == tokenFilter2) {
            this.f69585k = this.f69585k.m62206p(tokenFilter, true);
            this.f69945g.mo61963s1();
            return;
        }
        TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
        this.f69586l = tokenFilterM62203m;
        if (tokenFilterM62203m == null) {
            this.f69585k = this.f69585k.m62206p(null, false);
            return;
        }
        if (tokenFilterM62203m != tokenFilter2) {
            this.f69586l = tokenFilterM62203m.mo62179d();
        }
        TokenFilter tokenFilter3 = this.f69586l;
        if (tokenFilter3 == tokenFilter2) {
            m62169f2();
            this.f69585k = this.f69585k.m62206p(this.f69586l, true);
            this.f69945g.mo61963s1();
        } else {
            if (tokenFilter3 == null || this.f69584j != TokenFilter.Inclusion.INCLUDE_NON_NULL) {
                this.f69585k = this.f69585k.m62206p(tokenFilter3, false);
                return;
            }
            m62170h2(false);
            this.f69585k = this.f69585k.m62206p(this.f69586l, true);
            this.f69945g.mo61963s1();
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: w0 */
    public void mo61968w0() {
        TokenFilterContext tokenFilterContextM62205o = this.f69585k.m62205o(this.f69945g);
        this.f69585k = tokenFilterContextM62205o;
        if (tokenFilterContextM62205o != null) {
            this.f69586l = tokenFilterContextM62205o.m62210u();
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: w1 */
    public void mo61969w1(int i3) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            this.f69585k = this.f69585k.m62206p(null, false);
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter == tokenFilter2) {
            this.f69585k = this.f69585k.m62206p(tokenFilter, true);
            this.f69945g.mo61969w1(i3);
            return;
        }
        TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
        this.f69586l = tokenFilterM62203m;
        if (tokenFilterM62203m == null) {
            this.f69585k = this.f69585k.m62206p(null, false);
            return;
        }
        if (tokenFilterM62203m != tokenFilter2) {
            this.f69586l = tokenFilterM62203m.mo62179d();
        }
        TokenFilter tokenFilter3 = this.f69586l;
        if (tokenFilter3 == tokenFilter2) {
            m62169f2();
            this.f69585k = this.f69585k.m62206p(this.f69586l, true);
            this.f69945g.mo61969w1(i3);
        } else {
            if (tokenFilter3 == null || this.f69584j != TokenFilter.Inclusion.INCLUDE_NON_NULL) {
                this.f69585k = this.f69585k.m62206p(tokenFilter3, false);
                return;
            }
            m62170h2(false);
            this.f69585k = this.f69585k.m62206p(this.f69586l, true);
            this.f69945g.mo61969w1(i3);
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: x1 */
    public void mo61971x1(Object obj) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            this.f69585k = this.f69585k.m62206p(null, false);
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter == tokenFilter2) {
            this.f69585k = this.f69585k.m62206p(tokenFilter, true);
            this.f69945g.mo61971x1(obj);
            return;
        }
        TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
        this.f69586l = tokenFilterM62203m;
        if (tokenFilterM62203m == null) {
            this.f69585k = this.f69585k.m62206p(null, false);
            return;
        }
        if (tokenFilterM62203m != tokenFilter2) {
            this.f69586l = tokenFilterM62203m.mo62179d();
        }
        TokenFilter tokenFilter3 = this.f69586l;
        if (tokenFilter3 != tokenFilter2) {
            this.f69585k = this.f69585k.m62206p(tokenFilter3, false);
            return;
        }
        m62169f2();
        this.f69585k = this.f69585k.m62206p(this.f69586l, true);
        this.f69945g.mo61971x1(obj);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: y0 */
    public void mo61972y0(long j3) {
        mo61903B0(Long.toString(j3));
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: y1 */
    public void mo61973y1(Object obj, int i3) {
        TokenFilter tokenFilter = this.f69586l;
        if (tokenFilter == null) {
            this.f69585k = this.f69585k.m62206p(null, false);
            return;
        }
        TokenFilter tokenFilter2 = TokenFilter.f69598a;
        if (tokenFilter == tokenFilter2) {
            this.f69585k = this.f69585k.m62206p(tokenFilter, true);
            this.f69945g.mo61973y1(obj, i3);
            return;
        }
        TokenFilter tokenFilterM62203m = this.f69585k.m62203m(tokenFilter);
        this.f69586l = tokenFilterM62203m;
        if (tokenFilterM62203m == null) {
            this.f69585k = this.f69585k.m62206p(null, false);
            return;
        }
        if (tokenFilterM62203m != tokenFilter2) {
            this.f69586l = tokenFilterM62203m.mo62179d();
        }
        TokenFilter tokenFilter3 = this.f69586l;
        if (tokenFilter3 != tokenFilter2) {
            this.f69585k = this.f69585k.m62206p(tokenFilter3, false);
            return;
        }
        m62169f2();
        this.f69585k = this.f69585k.m62206p(this.f69586l, true);
        this.f69945g.mo61973y1(obj, i3);
    }

    @Override // com.fasterxml.jackson.core.util.JsonGeneratorDelegate, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: z0 */
    public void mo61974z0(SerializableString serializableString) {
        TokenFilter tokenFilterM62215z = this.f69585k.m62215z(serializableString.getValue());
        if (tokenFilterM62215z == null) {
            this.f69586l = null;
            return;
        }
        TokenFilter tokenFilter = TokenFilter.f69598a;
        if (tokenFilterM62215z == tokenFilter) {
            this.f69586l = tokenFilterM62215z;
            this.f69945g.mo61974z0(serializableString);
            return;
        }
        TokenFilter tokenFilterMo62182p = tokenFilterM62215z.mo62182p(serializableString.getValue());
        this.f69586l = tokenFilterMo62182p;
        if (tokenFilterMo62182p == tokenFilter) {
            m62171i2();
        }
    }
}
