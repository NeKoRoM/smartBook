package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.FormatSchema;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.ObjectCodec;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public class JsonParserDelegate extends JsonParser {

    /* JADX INFO: renamed from: f */
    protected JsonParser f69947f;

    public JsonParserDelegate(JsonParser jsonParser) {
        this.f69947f = jsonParser;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: A1 */
    public void mo61983A1(FormatSchema formatSchema) {
        this.f69947f.mo61983A1(formatSchema);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: B0 */
    public long mo61984B0() {
        return this.f69947f.mo61984B0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: B1 */
    public JsonParser mo61985B1() {
        this.f69947f.mo61985B1();
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: D0 */
    public long mo61986D0(long j3) {
        return this.f69947f.mo61986D0(j3);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: F0 */
    public String mo61987F0() {
        return this.f69947f.mo61987F0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: G0 */
    public String mo61988G0(String str) {
        return this.f69947f.mo61988G0(str);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: H0 */
    public boolean mo61989H0() {
        return this.f69947f.mo61989H0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: J */
    public int mo61990J() {
        return this.f69947f.mo61990J();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: K */
    public long mo61991K() {
        return this.f69947f.mo61991K();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: K0 */
    public boolean mo61992K0() {
        return this.f69947f.mo61992K0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: L0 */
    public boolean mo61993L0(JsonToken jsonToken) {
        return this.f69947f.mo61993L0(jsonToken);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: M0 */
    public boolean mo61994M0(int i3) {
        return this.f69947f.mo61994M0(i3);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: Q */
    public JsonParser.NumberType mo61995Q() {
        return this.f69947f.mo61995Q();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: V0 */
    public boolean mo61997V0() {
        return this.f69947f.mo61997V0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: W */
    public Number mo61998W() {
        return this.f69947f.mo61998W();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: W0 */
    public boolean mo61999W0() {
        return this.f69947f.mo61999W0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: X0 */
    public boolean mo62000X0() {
        return this.f69947f.mo62000X0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: Y */
    public Number mo62001Y() {
        return this.f69947f.mo62001Y();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: Z */
    public Object mo62002Z() {
        return this.f69947f.mo62002Z();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: Z0 */
    public boolean mo62003Z0() {
        return this.f69947f.mo62003Z0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: b0 */
    public JsonStreamContext mo62006b0() {
        return this.f69947f.mo62006b0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f69947f.close();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: d */
    public boolean mo62008d() {
        return this.f69947f.mo62008d();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: e */
    public boolean mo62009e() {
        return this.f69947f.mo62009e();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: g */
    public void mo62010g() {
        this.f69947f.mo62010g();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: h */
    public String mo62011h() {
        return this.f69947f.mo62011h();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: h0 */
    public JacksonFeatureSet mo62012h0() {
        return this.f69947f.mo62012h0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: i */
    public JsonToken mo62014i() {
        return this.f69947f.mo62014i();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: i0 */
    public short mo62015i0() {
        return this.f69947f.mo62015i0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j */
    public int mo62017j() {
        return this.f69947f.mo62017j();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j0 */
    public String mo62018j0() {
        return this.f69947f.mo62018j0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j1 */
    public JsonToken mo62019j1() {
        return this.f69947f.mo62019j1();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: k */
    public BigInteger mo62020k() {
        return this.f69947f.mo62020k();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: k0 */
    public char[] mo62021k0() {
        return this.f69947f.mo62021k0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: k1 */
    public JsonToken mo62022k1() {
        return this.f69947f.mo62022k1();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: l0 */
    public int mo62024l0() {
        return this.f69947f.mo62024l0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: m */
    public byte[] mo62025m(Base64Variant base64Variant) {
        return this.f69947f.mo62025m(base64Variant);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: m1 */
    public JsonParser mo62026m1(int i3, int i4) {
        this.f69947f.mo62026m1(i3, i4);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: n */
    public byte mo62027n() {
        return this.f69947f.mo62027n();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: o1 */
    public JsonParser mo62028o1(int i3, int i4) {
        this.f69947f.mo62028o1(i3, i4);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: p */
    public ObjectCodec mo62029p() {
        return this.f69947f.mo62029p();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: q */
    public JsonLocation mo62030q() {
        return this.f69947f.mo62030q();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r */
    public String mo62031r() {
        return this.f69947f.mo62031r();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r0 */
    public int mo62032r0() {
        return this.f69947f.mo62032r0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: r1 */
    public int mo62033r1(Base64Variant base64Variant, OutputStream outputStream) {
        return this.f69947f.mo62033r1(base64Variant, outputStream);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: s */
    public JsonToken mo62034s() {
        return this.f69947f.mo62034s();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: s0 */
    public JsonLocation mo62035s0() {
        return this.f69947f.mo62035s0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: t */
    public int mo62037t() {
        return this.f69947f.mo62037t();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: u */
    public BigDecimal mo62038u() {
        return this.f69947f.mo62038u();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: v */
    public double mo62039v() {
        return this.f69947f.mo62039v();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: w */
    public Object mo62040w() {
        return this.f69947f.mo62040w();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: w0 */
    public Object mo62041w0() {
        return this.f69947f.mo62041w0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: w1 */
    public boolean mo62042w1() {
        return this.f69947f.mo62042w1();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: x */
    public float mo62043x() {
        return this.f69947f.mo62043x();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: x1 */
    public void mo62044x1(Object obj) {
        this.f69947f.mo62044x1(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: y0 */
    public int mo62045y0() {
        return this.f69947f.mo62045y0();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: y1 */
    public JsonParser mo62046y1(int i3) {
        this.f69947f.mo62046y1(i3);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: z0 */
    public int mo62047z0(int i3) {
        return this.f69947f.mo62047z0(i3);
    }
}
