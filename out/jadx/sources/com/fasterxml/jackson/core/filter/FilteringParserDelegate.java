package com.fasterxml.jackson.core.filter;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.util.JsonParserDelegate;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes9.dex */
public class FilteringParserDelegate extends JsonParserDelegate {

    /* JADX INFO: renamed from: g */
    protected TokenFilter f69588g;

    /* JADX INFO: renamed from: h */
    protected boolean f69589h;

    /* JADX INFO: renamed from: i */
    protected TokenFilter.Inclusion f69590i;

    /* JADX INFO: renamed from: j */
    protected JsonToken f69591j;

    /* JADX INFO: renamed from: k */
    protected JsonToken f69592k;

    /* JADX INFO: renamed from: l */
    protected TokenFilterContext f69593l;

    /* JADX INFO: renamed from: m */
    protected TokenFilterContext f69594m;

    /* JADX INFO: renamed from: n */
    protected TokenFilter f69595n;

    /* JADX INFO: renamed from: o */
    protected int f69596o;

    public FilteringParserDelegate(JsonParser jsonParser, TokenFilter tokenFilter, TokenFilter.Inclusion inclusion, boolean z2) {
        super(jsonParser);
        this.f69588g = tokenFilter;
        this.f69595n = tokenFilter;
        this.f69593l = TokenFilterContext.m62199r(tokenFilter);
        this.f69590i = inclusion;
        this.f69589h = z2;
    }

    /* JADX INFO: renamed from: H1 */
    private JsonToken m62173H1(TokenFilterContext tokenFilterContext) throws JsonParseException {
        this.f69594m = tokenFilterContext;
        JsonToken jsonTokenM62213x = tokenFilterContext.m62213x();
        if (jsonTokenM62213x != null) {
            return jsonTokenM62213x;
        }
        while (tokenFilterContext != this.f69593l) {
            tokenFilterContext = this.f69594m.m62209t(tokenFilterContext);
            this.f69594m = tokenFilterContext;
            if (tokenFilterContext == null) {
                throw m62005b("Unexpected problem: chain of filtered context broken");
            }
            JsonToken jsonTokenM62213x2 = tokenFilterContext.m62213x();
            if (jsonTokenM62213x2 != null) {
                return jsonTokenM62213x2;
            }
        }
        throw m62005b("Internal error: failed to locate expected buffered tokens");
    }

    /* JADX INFO: renamed from: R1 */
    private final boolean m62174R1() {
        int i3 = this.f69596o;
        if (i3 != 0 && !this.f69589h) {
            return false;
        }
        this.f69596o = i3 + 1;
        return true;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: B0 */
    public long mo61984B0() {
        return this.f69947f.mo61984B0();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: B1 */
    public JsonParser mo61985B1() throws JsonParseException {
        JsonToken jsonToken = this.f69591j;
        if (jsonToken != JsonToken.START_OBJECT && jsonToken != JsonToken.START_ARRAY) {
            return this;
        }
        int i3 = 1;
        while (true) {
            JsonToken jsonTokenMo62019j1 = mo62019j1();
            if (jsonTokenMo62019j1 == null) {
                return this;
            }
            if (jsonTokenMo62019j1.m62072i()) {
                i3++;
            } else if (jsonTokenMo62019j1.m62071g() && (i3 = i3 - 1) == 0) {
                return this;
            }
        }
    }

    /* JADX INFO: renamed from: C1 */
    protected JsonStreamContext m62175C1() {
        TokenFilterContext tokenFilterContext = this.f69594m;
        return tokenFilterContext != null ? tokenFilterContext : this.f69593l;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: D0 */
    public long mo61986D0(long j3) {
        return this.f69947f.mo61986D0(j3);
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: F0 */
    public String mo61987F0() {
        return this.f69591j == JsonToken.FIELD_NAME ? mo62011h() : this.f69947f.mo61987F0();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: G0 */
    public String mo61988G0(String str) {
        return this.f69591j == JsonToken.FIELD_NAME ? mo62011h() : this.f69947f.mo61988G0(str);
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: H0 */
    public boolean mo61989H0() {
        return this.f69591j != null;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: J */
    public int mo61990J() {
        return this.f69947f.mo61990J();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: K */
    public long mo61991K() {
        return this.f69947f.mo61991K();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: K0 */
    public boolean mo61992K0() {
        if (this.f69591j == JsonToken.FIELD_NAME) {
            return false;
        }
        return this.f69947f.mo61992K0();
    }

    /* JADX INFO: renamed from: K1 */
    protected final JsonToken m62176K1() {
        TokenFilter tokenFilterM62203m;
        JsonToken jsonTokenM62177O1;
        JsonToken jsonTokenM62177O2;
        JsonToken jsonTokenM62177O3;
        while (true) {
            JsonToken jsonTokenMo62019j1 = this.f69947f.mo62019j1();
            if (jsonTokenMo62019j1 == null) {
                this.f69591j = jsonTokenMo62019j1;
                return jsonTokenMo62019j1;
            }
            int iM62068c = jsonTokenMo62019j1.m62068c();
            if (iM62068c != 1) {
                if (iM62068c != 2) {
                    if (iM62068c == 3) {
                        TokenFilter tokenFilter = this.f69595n;
                        TokenFilter tokenFilter2 = TokenFilter.f69598a;
                        if (tokenFilter == tokenFilter2) {
                            this.f69593l = this.f69593l.m62206p(tokenFilter, true);
                            this.f69591j = jsonTokenMo62019j1;
                            return jsonTokenMo62019j1;
                        }
                        if (tokenFilter == null) {
                            this.f69947f.mo61985B1();
                        } else {
                            TokenFilter tokenFilterM62203m2 = this.f69593l.m62203m(tokenFilter);
                            if (tokenFilterM62203m2 == null) {
                                this.f69947f.mo61985B1();
                            } else {
                                if (tokenFilterM62203m2 != tokenFilter2) {
                                    tokenFilterM62203m2 = tokenFilterM62203m2.mo62179d();
                                }
                                this.f69595n = tokenFilterM62203m2;
                                if (tokenFilterM62203m2 == tokenFilter2) {
                                    this.f69593l = this.f69593l.m62206p(tokenFilterM62203m2, true);
                                    this.f69591j = jsonTokenMo62019j1;
                                    return jsonTokenMo62019j1;
                                }
                                if (tokenFilterM62203m2 != null && this.f69590i == TokenFilter.Inclusion.INCLUDE_NON_NULL) {
                                    this.f69593l = this.f69593l.m62206p(tokenFilterM62203m2, true);
                                    this.f69591j = jsonTokenMo62019j1;
                                    return jsonTokenMo62019j1;
                                }
                                TokenFilterContext tokenFilterContextM62206p = this.f69593l.m62206p(tokenFilterM62203m2, false);
                                this.f69593l = tokenFilterContextM62206p;
                                if (this.f69590i == TokenFilter.Inclusion.INCLUDE_ALL_AND_PATH && (jsonTokenM62177O2 = m62177O1(tokenFilterContextM62206p)) != null) {
                                    this.f69591j = jsonTokenM62177O2;
                                    return jsonTokenM62177O2;
                                }
                            }
                        }
                    } else if (iM62068c != 4) {
                        if (iM62068c != 5) {
                            TokenFilter tokenFilter3 = this.f69595n;
                            TokenFilter tokenFilter4 = TokenFilter.f69598a;
                            if (tokenFilter3 == tokenFilter4) {
                                this.f69591j = jsonTokenMo62019j1;
                                return jsonTokenMo62019j1;
                            }
                            if (tokenFilter3 != null && ((tokenFilterM62203m = this.f69593l.m62203m(tokenFilter3)) == tokenFilter4 || (tokenFilterM62203m != null && tokenFilterM62203m.m62197t(this.f69947f)))) {
                                if (m62174R1()) {
                                    this.f69591j = jsonTokenMo62019j1;
                                    return jsonTokenMo62019j1;
                                }
                            }
                        } else {
                            String strMo62031r = this.f69947f.mo62031r();
                            TokenFilter tokenFilterM62215z = this.f69593l.m62215z(strMo62031r);
                            TokenFilter tokenFilter5 = TokenFilter.f69598a;
                            if (tokenFilterM62215z == tokenFilter5) {
                                this.f69595n = tokenFilterM62215z;
                                this.f69591j = jsonTokenMo62019j1;
                                return jsonTokenMo62019j1;
                            }
                            if (tokenFilterM62215z == null) {
                                this.f69947f.mo62019j1();
                                this.f69947f.mo61985B1();
                            } else {
                                TokenFilter tokenFilterMo62182p = tokenFilterM62215z.mo62182p(strMo62031r);
                                if (tokenFilterMo62182p == null) {
                                    this.f69947f.mo62019j1();
                                    this.f69947f.mo61985B1();
                                } else {
                                    this.f69595n = tokenFilterMo62182p;
                                    if (tokenFilterMo62182p == tokenFilter5) {
                                        if (!m62174R1()) {
                                            this.f69947f.mo62019j1();
                                            this.f69947f.mo61985B1();
                                        } else if (this.f69590i == TokenFilter.Inclusion.INCLUDE_ALL_AND_PATH) {
                                            this.f69591j = jsonTokenMo62019j1;
                                            return jsonTokenMo62019j1;
                                        }
                                    } else if (this.f69590i != TokenFilter.Inclusion.ONLY_INCLUDE_ALL && (jsonTokenM62177O1 = m62177O1(this.f69593l)) != null) {
                                        this.f69591j = jsonTokenM62177O1;
                                        return jsonTokenM62177O1;
                                    }
                                }
                            }
                        }
                    }
                }
                boolean zM62212w = this.f69593l.m62212w();
                TokenFilter tokenFilterM62210u = this.f69593l.m62210u();
                if (tokenFilterM62210u != null && tokenFilterM62210u != TokenFilter.f69598a) {
                    tokenFilterM62210u.m62183b();
                }
                TokenFilterContext tokenFilterContextMo62060e = this.f69593l.mo62060e();
                this.f69593l = tokenFilterContextMo62060e;
                this.f69595n = tokenFilterContextMo62060e.m62210u();
                if (zM62212w) {
                    this.f69591j = jsonTokenMo62019j1;
                    return jsonTokenMo62019j1;
                }
            } else {
                TokenFilter tokenFilter6 = this.f69595n;
                TokenFilter tokenFilter7 = TokenFilter.f69598a;
                if (tokenFilter6 == tokenFilter7) {
                    this.f69593l = this.f69593l.m62207q(tokenFilter6, true);
                    this.f69591j = jsonTokenMo62019j1;
                    return jsonTokenMo62019j1;
                }
                if (tokenFilter6 == null) {
                    this.f69947f.mo61985B1();
                } else {
                    TokenFilter tokenFilterM62203m3 = this.f69593l.m62203m(tokenFilter6);
                    if (tokenFilterM62203m3 == null) {
                        this.f69947f.mo61985B1();
                    } else {
                        if (tokenFilterM62203m3 != tokenFilter7) {
                            tokenFilterM62203m3 = tokenFilterM62203m3.mo62180e();
                        }
                        this.f69595n = tokenFilterM62203m3;
                        if (tokenFilterM62203m3 == tokenFilter7) {
                            this.f69593l = this.f69593l.m62207q(tokenFilterM62203m3, true);
                            this.f69591j = jsonTokenMo62019j1;
                            return jsonTokenMo62019j1;
                        }
                        if (tokenFilterM62203m3 != null && this.f69590i == TokenFilter.Inclusion.INCLUDE_NON_NULL) {
                            this.f69593l = this.f69593l.m62207q(tokenFilterM62203m3, true);
                            this.f69591j = jsonTokenMo62019j1;
                            return jsonTokenMo62019j1;
                        }
                        TokenFilterContext tokenFilterContextM62207q = this.f69593l.m62207q(tokenFilterM62203m3, false);
                        this.f69593l = tokenFilterContextM62207q;
                        if (this.f69590i == TokenFilter.Inclusion.INCLUDE_ALL_AND_PATH && (jsonTokenM62177O3 = m62177O1(tokenFilterContextM62207q)) != null) {
                            this.f69591j = jsonTokenM62177O3;
                            return jsonTokenM62177O3;
                        }
                    }
                }
            }
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: L0 */
    public final boolean mo61993L0(JsonToken jsonToken) {
        return this.f69591j == jsonToken;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: M0 */
    public boolean mo61994M0(int i3) {
        JsonToken jsonToken = this.f69591j;
        if (jsonToken == null) {
            return i3 == 0;
        }
        return jsonToken.m62068c() == i3;
    }

    /* JADX INFO: renamed from: O1 */
    protected final JsonToken m62177O1(TokenFilterContext tokenFilterContext) {
        TokenFilter tokenFilterM62203m;
        while (true) {
            JsonToken jsonTokenMo62019j1 = this.f69947f.mo62019j1();
            if (jsonTokenMo62019j1 == null) {
                return jsonTokenMo62019j1;
            }
            int iM62068c = jsonTokenMo62019j1.m62068c();
            boolean z2 = false;
            if (iM62068c != 1) {
                if (iM62068c != 2) {
                    if (iM62068c == 3) {
                        TokenFilter tokenFilterM62203m2 = this.f69593l.m62203m(this.f69595n);
                        if (tokenFilterM62203m2 == null) {
                            this.f69947f.mo61985B1();
                        } else {
                            TokenFilter tokenFilter = TokenFilter.f69598a;
                            if (tokenFilterM62203m2 != tokenFilter) {
                                tokenFilterM62203m2 = tokenFilterM62203m2.mo62179d();
                            }
                            this.f69595n = tokenFilterM62203m2;
                            if (tokenFilterM62203m2 == tokenFilter) {
                                this.f69593l = this.f69593l.m62206p(tokenFilterM62203m2, true);
                                return m62173H1(tokenFilterContext);
                            }
                            if (tokenFilterM62203m2 != null && this.f69590i == TokenFilter.Inclusion.INCLUDE_NON_NULL) {
                                this.f69593l = this.f69593l.m62206p(tokenFilterM62203m2, true);
                                return m62173H1(tokenFilterContext);
                            }
                            this.f69593l = this.f69593l.m62206p(tokenFilterM62203m2, false);
                        }
                    } else if (iM62068c != 4) {
                        if (iM62068c != 5) {
                            TokenFilter tokenFilter2 = this.f69595n;
                            TokenFilter tokenFilter3 = TokenFilter.f69598a;
                            if (tokenFilter2 == tokenFilter3) {
                                return m62173H1(tokenFilterContext);
                            }
                            if (tokenFilter2 != null && ((tokenFilterM62203m = this.f69593l.m62203m(tokenFilter2)) == tokenFilter3 || (tokenFilterM62203m != null && tokenFilterM62203m.m62197t(this.f69947f)))) {
                                if (m62174R1()) {
                                    return m62173H1(tokenFilterContext);
                                }
                            }
                        } else {
                            String strMo62031r = this.f69947f.mo62031r();
                            TokenFilter tokenFilterM62215z = this.f69593l.m62215z(strMo62031r);
                            TokenFilter tokenFilter4 = TokenFilter.f69598a;
                            if (tokenFilterM62215z == tokenFilter4) {
                                this.f69595n = tokenFilterM62215z;
                                return m62173H1(tokenFilterContext);
                            }
                            if (tokenFilterM62215z == null) {
                                this.f69947f.mo62019j1();
                                this.f69947f.mo61985B1();
                            } else {
                                TokenFilter tokenFilterMo62182p = tokenFilterM62215z.mo62182p(strMo62031r);
                                if (tokenFilterMo62182p == null) {
                                    this.f69947f.mo62019j1();
                                    this.f69947f.mo61985B1();
                                } else {
                                    this.f69595n = tokenFilterMo62182p;
                                    if (tokenFilterMo62182p != tokenFilter4) {
                                        continue;
                                    } else {
                                        if (m62174R1()) {
                                            return m62173H1(tokenFilterContext);
                                        }
                                        this.f69595n = this.f69593l.m62215z(strMo62031r);
                                    }
                                }
                            }
                        }
                    }
                }
                TokenFilter tokenFilterM62210u = this.f69593l.m62210u();
                if (tokenFilterM62210u != null && tokenFilterM62210u != TokenFilter.f69598a) {
                    tokenFilterM62210u.m62183b();
                }
                TokenFilterContext tokenFilterContext2 = this.f69593l;
                if (tokenFilterContext2 == tokenFilterContext && tokenFilterContext2.m62212w()) {
                    z2 = true;
                }
                TokenFilterContext tokenFilterContextMo62060e = this.f69593l.mo62060e();
                this.f69593l = tokenFilterContextMo62060e;
                this.f69595n = tokenFilterContextMo62060e.m62210u();
                if (z2) {
                    return jsonTokenMo62019j1;
                }
            } else {
                TokenFilter tokenFilter5 = this.f69595n;
                TokenFilter tokenFilter6 = TokenFilter.f69598a;
                if (tokenFilter5 == tokenFilter6) {
                    this.f69593l = this.f69593l.m62207q(tokenFilter5, true);
                    return jsonTokenMo62019j1;
                }
                if (tokenFilter5 == null) {
                    this.f69947f.mo61985B1();
                } else {
                    TokenFilter tokenFilterM62203m3 = this.f69593l.m62203m(tokenFilter5);
                    if (tokenFilterM62203m3 == null) {
                        this.f69947f.mo61985B1();
                    } else {
                        if (tokenFilterM62203m3 != tokenFilter6) {
                            tokenFilterM62203m3 = tokenFilterM62203m3.mo62180e();
                        }
                        this.f69595n = tokenFilterM62203m3;
                        if (tokenFilterM62203m3 == tokenFilter6) {
                            this.f69593l = this.f69593l.m62207q(tokenFilterM62203m3, true);
                            return m62173H1(tokenFilterContext);
                        }
                        if (tokenFilterM62203m3 != null && this.f69590i == TokenFilter.Inclusion.INCLUDE_NON_NULL) {
                            this.f69593l = this.f69593l.m62206p(tokenFilterM62203m3, true);
                            return m62173H1(tokenFilterContext);
                        }
                        this.f69593l = this.f69593l.m62207q(tokenFilterM62203m3, false);
                    }
                }
            }
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: Q */
    public JsonParser.NumberType mo61995Q() {
        return this.f69947f.mo61995Q();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: W */
    public Number mo61998W() {
        return this.f69947f.mo61998W();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: W0 */
    public boolean mo61999W0() {
        return this.f69591j == JsonToken.START_ARRAY;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: X0 */
    public boolean mo62000X0() {
        return this.f69591j == JsonToken.START_OBJECT;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: b0 */
    public JsonStreamContext mo62006b0() {
        return m62175C1();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: g */
    public void mo62010g() {
        JsonToken jsonToken = this.f69591j;
        if (jsonToken != null) {
            this.f69592k = jsonToken;
            this.f69591j = null;
        }
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: h */
    public String mo62011h() {
        JsonStreamContext jsonStreamContextM62175C1 = m62175C1();
        JsonToken jsonToken = this.f69591j;
        if (jsonToken != JsonToken.START_OBJECT && jsonToken != JsonToken.START_ARRAY) {
            return jsonStreamContextM62175C1.mo62057b();
        }
        JsonStreamContext jsonStreamContextMo62060e = jsonStreamContextM62175C1.mo62060e();
        if (jsonStreamContextMo62060e == null) {
            return null;
        }
        return jsonStreamContextMo62060e.mo62057b();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: i */
    public JsonToken mo62014i() {
        return this.f69591j;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: i0 */
    public short mo62015i0() {
        return this.f69947f.mo62015i0();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j */
    public final int mo62017j() {
        JsonToken jsonToken = this.f69591j;
        if (jsonToken == null) {
            return 0;
        }
        return jsonToken.m62068c();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j0 */
    public String mo62018j0() {
        return this.f69591j == JsonToken.FIELD_NAME ? mo62011h() : this.f69947f.mo62018j0();
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0179  */
    /* JADX WARN: Code duplicated, block: B:124:0x019e  */
    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j1 */
    public JsonToken mo62019j1() throws JsonParseException {
        TokenFilter tokenFilterM62203m;
        JsonToken jsonTokenM62177O1;
        boolean zM62212w;
        TokenFilter tokenFilterM62210u;
        TokenFilter tokenFilterM62203m2;
        JsonToken jsonTokenM62177O2;
        TokenFilter tokenFilterMo62182p;
        JsonToken jsonTokenM62177O3;
        TokenFilter tokenFilterM62203m3;
        JsonToken jsonToken;
        if (!this.f69589h && (jsonToken = this.f69591j) != null && this.f69594m == null && jsonToken.m62070e() && !this.f69593l.m62212w() && this.f69590i == TokenFilter.Inclusion.ONLY_INCLUDE_ALL && this.f69595n == TokenFilter.f69598a) {
            this.f69591j = null;
            return null;
        }
        TokenFilterContext tokenFilterContextM62209t = this.f69594m;
        if (tokenFilterContextM62209t != null) {
            while (true) {
                JsonToken jsonTokenM62213x = tokenFilterContextM62209t.m62213x();
                if (jsonTokenM62213x != null) {
                    this.f69591j = jsonTokenM62213x;
                    return jsonTokenM62213x;
                }
                TokenFilterContext tokenFilterContext = this.f69593l;
                if (tokenFilterContextM62209t == tokenFilterContext) {
                    this.f69594m = null;
                    if (!tokenFilterContextM62209t.m62061f()) {
                        JsonToken jsonTokenMo62014i = this.f69947f.mo62014i();
                        if (jsonTokenMo62014i == JsonToken.FIELD_NAME) {
                            break;
                        }
                        this.f69591j = jsonTokenMo62014i;
                        return jsonTokenMo62014i;
                    }
                    JsonToken jsonTokenMo62034s = this.f69947f.mo62034s();
                    this.f69591j = jsonTokenMo62034s;
                    return jsonTokenMo62034s;
                }
                tokenFilterContextM62209t = tokenFilterContext.m62209t(tokenFilterContextM62209t);
                this.f69594m = tokenFilterContextM62209t;
                if (tokenFilterContextM62209t == null) {
                    throw m62005b("Unexpected problem: chain of filtered context broken");
                }
            }
        }
        JsonToken jsonTokenMo62019j1 = this.f69947f.mo62019j1();
        if (jsonTokenMo62019j1 == null) {
            this.f69591j = jsonTokenMo62019j1;
            return jsonTokenMo62019j1;
        }
        int iM62068c = jsonTokenMo62019j1.m62068c();
        if (iM62068c == 1) {
            TokenFilter tokenFilter = this.f69595n;
            TokenFilter tokenFilter2 = TokenFilter.f69598a;
            if (tokenFilter == tokenFilter2) {
                this.f69593l = this.f69593l.m62207q(tokenFilter, true);
                this.f69591j = jsonTokenMo62019j1;
                return jsonTokenMo62019j1;
            }
            if (tokenFilter == null || (tokenFilterM62203m = this.f69593l.m62203m(tokenFilter)) == null) {
                this.f69947f.mo61985B1();
            } else {
                if (tokenFilterM62203m != tokenFilter2) {
                    tokenFilterM62203m = tokenFilterM62203m.mo62180e();
                }
                this.f69595n = tokenFilterM62203m;
                if (tokenFilterM62203m == tokenFilter2) {
                    this.f69593l = this.f69593l.m62207q(tokenFilterM62203m, true);
                    this.f69591j = jsonTokenMo62019j1;
                    return jsonTokenMo62019j1;
                }
                if (tokenFilterM62203m != null && this.f69590i == TokenFilter.Inclusion.INCLUDE_NON_NULL) {
                    this.f69593l = this.f69593l.m62207q(tokenFilterM62203m, true);
                    this.f69591j = jsonTokenMo62019j1;
                    return jsonTokenMo62019j1;
                }
                TokenFilterContext tokenFilterContextM62207q = this.f69593l.m62207q(tokenFilterM62203m, false);
                this.f69593l = tokenFilterContextM62207q;
                if (this.f69590i == TokenFilter.Inclusion.INCLUDE_ALL_AND_PATH && (jsonTokenM62177O1 = m62177O1(tokenFilterContextM62207q)) != null) {
                    this.f69591j = jsonTokenM62177O1;
                    return jsonTokenM62177O1;
                }
            }
        } else if (iM62068c == 2) {
            zM62212w = this.f69593l.m62212w();
            tokenFilterM62210u = this.f69593l.m62210u();
            if (tokenFilterM62210u != null && tokenFilterM62210u != TokenFilter.f69598a) {
                tokenFilterM62210u.m62183b();
            }
            TokenFilterContext tokenFilterContextMo62060e = this.f69593l.mo62060e();
            this.f69593l = tokenFilterContextMo62060e;
            this.f69595n = tokenFilterContextMo62060e.m62210u();
            if (zM62212w) {
                this.f69591j = jsonTokenMo62019j1;
                return jsonTokenMo62019j1;
            }
        } else if (iM62068c == 3) {
            TokenFilter tokenFilter3 = this.f69595n;
            TokenFilter tokenFilter4 = TokenFilter.f69598a;
            if (tokenFilter3 == tokenFilter4) {
                this.f69593l = this.f69593l.m62206p(tokenFilter3, true);
                this.f69591j = jsonTokenMo62019j1;
                return jsonTokenMo62019j1;
            }
            if (tokenFilter3 == null || (tokenFilterM62203m2 = this.f69593l.m62203m(tokenFilter3)) == null) {
                this.f69947f.mo61985B1();
            } else {
                if (tokenFilterM62203m2 != tokenFilter4) {
                    tokenFilterM62203m2 = tokenFilterM62203m2.mo62179d();
                }
                this.f69595n = tokenFilterM62203m2;
                if (tokenFilterM62203m2 == tokenFilter4) {
                    this.f69593l = this.f69593l.m62206p(tokenFilterM62203m2, true);
                    this.f69591j = jsonTokenMo62019j1;
                    return jsonTokenMo62019j1;
                }
                if (tokenFilterM62203m2 != null && this.f69590i == TokenFilter.Inclusion.INCLUDE_NON_NULL) {
                    this.f69593l = this.f69593l.m62206p(tokenFilterM62203m2, true);
                    this.f69591j = jsonTokenMo62019j1;
                    return jsonTokenMo62019j1;
                }
                TokenFilterContext tokenFilterContextM62206p = this.f69593l.m62206p(tokenFilterM62203m2, false);
                this.f69593l = tokenFilterContextM62206p;
                if (this.f69590i == TokenFilter.Inclusion.INCLUDE_ALL_AND_PATH && (jsonTokenM62177O2 = m62177O1(tokenFilterContextM62206p)) != null) {
                    this.f69591j = jsonTokenM62177O2;
                    return jsonTokenM62177O2;
                }
            }
        } else if (iM62068c == 4) {
            zM62212w = this.f69593l.m62212w();
            tokenFilterM62210u = this.f69593l.m62210u();
            if (tokenFilterM62210u != null) {
                tokenFilterM62210u.m62183b();
            }
            TokenFilterContext tokenFilterContextMo62060e2 = this.f69593l.mo62060e();
            this.f69593l = tokenFilterContextMo62060e2;
            this.f69595n = tokenFilterContextMo62060e2.m62210u();
            if (zM62212w) {
                this.f69591j = jsonTokenMo62019j1;
                return jsonTokenMo62019j1;
            }
        } else if (iM62068c != 5) {
            TokenFilter tokenFilter5 = this.f69595n;
            TokenFilter tokenFilter6 = TokenFilter.f69598a;
            if (tokenFilter5 == tokenFilter6) {
                this.f69591j = jsonTokenMo62019j1;
                return jsonTokenMo62019j1;
            }
            if (tokenFilter5 != null && (((tokenFilterM62203m3 = this.f69593l.m62203m(tokenFilter5)) == tokenFilter6 || (tokenFilterM62203m3 != null && tokenFilterM62203m3.m62197t(this.f69947f))) && m62174R1())) {
                this.f69591j = jsonTokenMo62019j1;
                return jsonTokenMo62019j1;
            }
        } else {
            String strMo62031r = this.f69947f.mo62031r();
            TokenFilter tokenFilterM62215z = this.f69593l.m62215z(strMo62031r);
            TokenFilter tokenFilter7 = TokenFilter.f69598a;
            if (tokenFilterM62215z == tokenFilter7) {
                this.f69595n = tokenFilterM62215z;
                this.f69591j = jsonTokenMo62019j1;
                return jsonTokenMo62019j1;
            }
            if (tokenFilterM62215z == null || (tokenFilterMo62182p = tokenFilterM62215z.mo62182p(strMo62031r)) == null) {
                this.f69947f.mo62019j1();
                this.f69947f.mo61985B1();
            } else {
                this.f69595n = tokenFilterMo62182p;
                if (tokenFilterMo62182p == tokenFilter7) {
                    if (!m62174R1()) {
                        this.f69947f.mo62019j1();
                        this.f69947f.mo61985B1();
                    } else if (this.f69590i == TokenFilter.Inclusion.INCLUDE_ALL_AND_PATH) {
                        this.f69591j = jsonTokenMo62019j1;
                        return jsonTokenMo62019j1;
                    }
                }
                if (this.f69590i != TokenFilter.Inclusion.ONLY_INCLUDE_ALL && (jsonTokenM62177O3 = m62177O1(this.f69593l)) != null) {
                    this.f69591j = jsonTokenM62177O3;
                    return jsonTokenM62177O3;
                }
            }
        }
        return m62176K1();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: k */
    public BigInteger mo62020k() {
        return this.f69947f.mo62020k();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: k0 */
    public char[] mo62021k0() {
        return this.f69591j == JsonToken.FIELD_NAME ? mo62011h().toCharArray() : this.f69947f.mo62021k0();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: k1 */
    public JsonToken mo62022k1() throws JsonParseException {
        JsonToken jsonTokenMo62019j1 = mo62019j1();
        return jsonTokenMo62019j1 == JsonToken.FIELD_NAME ? mo62019j1() : jsonTokenMo62019j1;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: l0 */
    public int mo62024l0() {
        return this.f69591j == JsonToken.FIELD_NAME ? mo62011h().length() : this.f69947f.mo62024l0();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: m */
    public byte[] mo62025m(Base64Variant base64Variant) {
        return this.f69947f.mo62025m(base64Variant);
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: n */
    public byte mo62027n() {
        return this.f69947f.mo62027n();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: q */
    public JsonLocation mo62030q() {
        return this.f69947f.mo62030q();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r */
    public String mo62031r() {
        JsonStreamContext jsonStreamContextM62175C1 = m62175C1();
        JsonToken jsonToken = this.f69591j;
        if (jsonToken != JsonToken.START_OBJECT && jsonToken != JsonToken.START_ARRAY) {
            return jsonStreamContextM62175C1.mo62057b();
        }
        JsonStreamContext jsonStreamContextMo62060e = jsonStreamContextM62175C1.mo62060e();
        if (jsonStreamContextMo62060e == null) {
            return null;
        }
        return jsonStreamContextMo62060e.mo62057b();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r0 */
    public int mo62032r0() {
        if (this.f69591j == JsonToken.FIELD_NAME) {
            return 0;
        }
        return this.f69947f.mo62032r0();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r1 */
    public int mo62033r1(Base64Variant base64Variant, OutputStream outputStream) {
        return this.f69947f.mo62033r1(base64Variant, outputStream);
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: s */
    public JsonToken mo62034s() {
        return this.f69591j;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: s0 */
    public JsonLocation mo62035s0() {
        return this.f69947f.mo62035s0();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: t */
    public final int mo62037t() {
        return mo62017j();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: u */
    public BigDecimal mo62038u() {
        return this.f69947f.mo62038u();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: v */
    public double mo62039v() {
        return this.f69947f.mo62039v();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: w */
    public Object mo62040w() {
        return this.f69947f.mo62040w();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: x */
    public float mo62043x() {
        return this.f69947f.mo62043x();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: y0 */
    public int mo62045y0() {
        return this.f69947f.mo62045y0();
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: z0 */
    public int mo62047z0(int i3) {
        return this.f69947f.mo62047z0(i3);
    }
}
