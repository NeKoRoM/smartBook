package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.FormatSchema;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.PrettyPrinter;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.p195io.CharacterEscapes;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class JsonGeneratorDelegate extends JsonGenerator {

    /* JADX INFO: renamed from: g */
    protected JsonGenerator f69945g;

    /* JADX INFO: renamed from: h */
    protected boolean f69946h;

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: A1 */
    public void mo61902A1() {
        this.f69945g.mo61902A1();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: B0 */
    public void mo61903B0(String str) {
        this.f69945g.mo61903B0(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: B1 */
    public void mo61904B1(Object obj) {
        this.f69945g.mo61904B1(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: C1 */
    public void mo61905C1(Object obj, int i3) {
        this.f69945g.mo61905C1(obj, i3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: D0 */
    public void mo61906D0() {
        this.f69945g.mo61906D0();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: F0 */
    public void mo61907F0(double d3) {
        this.f69945g.mo61907F0(d3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: G0 */
    public void mo61908G0(float f3) {
        this.f69945g.mo61908G0(f3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: H0 */
    public void mo61909H0(int i3) {
        this.f69945g.mo61909H0(i3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: H1 */
    public void mo61910H1(SerializableString serializableString) {
        this.f69945g.mo61910H1(serializableString);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: J */
    public JsonGenerator mo61911J(PrettyPrinter prettyPrinter) {
        this.f69945g.mo61911J(prettyPrinter);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: K */
    public JsonGenerator mo61912K(SerializableString serializableString) {
        this.f69945g.mo61912K(serializableString);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: K0 */
    public void mo61913K0(long j3) {
        this.f69945g.mo61913K0(j3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: K1 */
    public void mo61914K1(String str) {
        this.f69945g.mo61914K1(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: L0 */
    public void mo61915L0(String str) {
        this.f69945g.mo61915L0(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: M0 */
    public void mo61916M0(BigDecimal bigDecimal) {
        this.f69945g.mo61916M0(bigDecimal);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: O1 */
    public void mo61917O1(char[] cArr, int i3, int i4) {
        this.f69945g.mo61917O1(cArr, i3, i4);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: Q */
    public void mo61918Q(FormatSchema formatSchema) {
        this.f69945g.mo61918Q(formatSchema);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: T1 */
    public void mo61920T1(Object obj) throws JsonGenerationException {
        this.f69945g.mo61920T1(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: U0 */
    public void mo61921U0(BigInteger bigInteger) {
        this.f69945g.mo61921U0(bigInteger);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: V0 */
    public void mo61922V0(short s2) {
        this.f69945g.mo61922V0(s2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: W */
    public void mo61923W(double[] dArr, int i3, int i4) {
        this.f69945g.mo61923W(dArr, i3, i4);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: W0 */
    public void mo61924W0(Object obj) {
        if (this.f69946h) {
            this.f69945g.mo61924W0(obj);
            return;
        }
        if (obj == null) {
            mo61906D0();
            return;
        }
        ObjectCodec objectCodecMo61952m = mo61952m();
        if (objectCodecMo61952m != null) {
            objectCodecMo61952m.mo62078c(this, obj);
        } else {
            m61936e(obj);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: X0 */
    public void mo61925X0(Object obj) throws JsonGenerationException {
        this.f69945g.mo61925X0(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: Y */
    public void mo61927Y(int[] iArr, int i3, int i4) {
        this.f69945g.mo61927Y(iArr, i3, i4);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: Z */
    public void mo61928Z(long[] jArr, int i3, int i4) {
        this.f69945g.mo61928Z(jArr, i3, i4);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: Z0 */
    public void mo61929Z0(Object obj) throws JsonGenerationException {
        this.f69945g.mo61929Z0(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: b0 */
    public int mo61933b0(Base64Variant base64Variant, InputStream inputStream, int i3) {
        return this.f69945g.mo61933b0(base64Variant, inputStream, i3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f69945g.close();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public void flush() {
        this.f69945g.flush();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: g */
    public boolean mo61937g() {
        return this.f69945g.mo61937g();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: h */
    public boolean mo61938h() {
        return this.f69945g.mo61938h();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: h1 */
    public void mo61940h1(String str) {
        this.f69945g.mo61940h1(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: i */
    public boolean mo61941i() {
        return this.f69945g.mo61941i();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: i0 */
    public void mo61942i0(Base64Variant base64Variant, byte[] bArr, int i3, int i4) {
        this.f69945g.mo61942i0(base64Variant, bArr, i3, i4);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: i1 */
    public void mo61943i1(char c3) {
        this.f69945g.mo61943i1(c3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: j */
    public boolean mo61944j() {
        return this.f69945g.mo61944j();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: j1 */
    public void mo61946j1(SerializableString serializableString) {
        this.f69945g.mo61946j1(serializableString);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: k */
    public JsonGenerator mo61947k(JsonGenerator.Feature feature) {
        this.f69945g.mo61947k(feature);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: k1 */
    public void mo61949k1(String str) {
        this.f69945g.mo61949k1(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: l */
    public CharacterEscapes mo61950l() {
        return this.f69945g.mo61950l();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: l0 */
    public void mo61951l0(boolean z2) {
        this.f69945g.mo61951l0(z2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: m */
    public ObjectCodec mo61952m() {
        return this.f69945g.mo61952m();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: m1 */
    public void mo61953m1(char[] cArr, int i3, int i4) {
        this.f69945g.mo61953m1(cArr, i3, i4);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: n */
    public int mo61954n() {
        return this.f69945g.mo61954n();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: p */
    public JsonStreamContext mo61956p() {
        return this.f69945g.mo61956p();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: q */
    public PrettyPrinter mo61957q() {
        return this.f69945g.mo61957q();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: r */
    public boolean mo61958r(JsonGenerator.Feature feature) {
        return this.f69945g.mo61958r(feature);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: r0 */
    public void mo61959r0(Object obj) throws JsonGenerationException {
        this.f69945g.mo61959r0(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: r1 */
    public void mo61960r1(String str) {
        this.f69945g.mo61960r1(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: s */
    public JsonGenerator mo61961s(int i3, int i4) {
        this.f69945g.mo61961s(i3, i4);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: s0 */
    public void mo61962s0() {
        this.f69945g.mo61962s0();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: s1 */
    public void mo61963s1() {
        this.f69945g.mo61963s1();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: t */
    public JsonGenerator mo61964t(int i3, int i4) {
        this.f69945g.mo61964t(i3, i4);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: u */
    public JsonGenerator mo61965u(CharacterEscapes characterEscapes) {
        this.f69945g.mo61965u(characterEscapes);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: v */
    public void mo61966v(Object obj) {
        this.f69945g.mo61966v(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: w */
    public JsonGenerator mo61967w(int i3) {
        this.f69945g.mo61967w(i3);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: w0 */
    public void mo61968w0() {
        this.f69945g.mo61968w0();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: w1 */
    public void mo61969w1(int i3) {
        this.f69945g.mo61969w1(i3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: x1 */
    public void mo61971x1(Object obj) {
        this.f69945g.mo61971x1(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: y0 */
    public void mo61972y0(long j3) {
        this.f69945g.mo61972y0(j3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: y1 */
    public void mo61973y1(Object obj, int i3) {
        this.f69945g.mo61973y1(obj, i3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: z0 */
    public void mo61974z0(SerializableString serializableString) {
        this.f69945g.mo61974z0(serializableString);
    }
}
