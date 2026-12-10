package org.jose4j.jws;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.Key;
import org.jose4j.jwa.AlgorithmConstraints;
import org.jose4j.jwa.AlgorithmFactoryFactory;
import org.jose4j.jwa.CryptoPrimitive;
import org.jose4j.jwx.CompactSerializer;
import org.jose4j.jwx.JsonWebStructure;
import org.jose4j.lang.IntegrityException;
import org.jose4j.lang.InvalidAlgorithmException;
import org.jose4j.lang.JoseException;
import org.jose4j.lang.StringUtil;

/* JADX INFO: loaded from: classes8.dex */
public class JsonWebSignature extends JsonWebStructure {

    /* JADX INFO: renamed from: k */
    private byte[] f186435k;

    /* JADX INFO: renamed from: l */
    private String f186436l = C16907C.UTF8_NAME;

    /* JADX INFO: renamed from: m */
    private String f186437m;

    /* JADX INFO: renamed from: n */
    private Boolean f186438n;

    /* JADX INFO: renamed from: o */
    private CryptoPrimitive f186439o;

    public JsonWebSignature() {
        if (Boolean.getBoolean("org.jose4j.jws.default-allow-none")) {
            return;
        }
        m164031o(AlgorithmConstraints.f186332d);
    }

    /* JADX INFO: renamed from: E */
    private byte[] m163984E() throws JoseException {
        if (!m163992G()) {
            return StringUtil.m164079a(CompactSerializer.m164011b(m164023e(), m163988A()));
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(StringUtil.m164079a(m164023e()));
            byteArrayOutputStream.write(46);
            byteArrayOutputStream.write(this.f186435k);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e3) {
            throw new JoseException("This should never happen from a ByteArrayOutputStream", e3);
        }
    }

    /* JADX INFO: renamed from: F */
    private String m163985F() {
        return StringUtil.m164083e(this.f186435k, this.f186436l);
    }

    /* JADX INFO: renamed from: w */
    private CryptoPrimitive m163986w() throws InvalidAlgorithmException {
        JsonWebSignatureAlgorithm jsonWebSignatureAlgorithmM164000x = m164000x();
        Key keyM164027i = m164027i();
        if (m164030l()) {
            jsonWebSignatureAlgorithmM164000x.mo163972d(keyM164027i);
        }
        return jsonWebSignatureAlgorithmM164000x.mo163971b(keyM164027i, m164029k());
    }

    /* JADX INFO: renamed from: y */
    private JsonWebSignatureAlgorithm m163987y(boolean z2) throws InvalidAlgorithmException {
        String strM164022d = m164022d();
        if (strM164022d == null) {
            throw new InvalidAlgorithmException("Signature algorithm header (alg) not set.");
        }
        if (z2) {
            m164021c().m163895a(strM164022d);
        }
        return (JsonWebSignatureAlgorithm) AlgorithmFactoryFactory.m163900a().m163902b().m163897a(strM164022d);
    }

    /* JADX INFO: renamed from: A */
    public String m163988A() {
        String str = this.f186437m;
        return str != null ? str : this.f186460a.m163818e(this.f186435k);
    }

    /* JADX INFO: renamed from: B */
    public String m163989B() {
        return this.f186460a.m163818e(m163991D());
    }

    /* JADX INFO: renamed from: C */
    public String m163990C() throws IntegrityException {
        if (Boolean.getBoolean("org.jose4j.jws.getPayload-skip-verify") || m163997L()) {
            return m163985F();
        }
        throw new IntegrityException("JWS signature is invalid.");
    }

    /* JADX INFO: renamed from: D */
    protected byte[] m163991D() {
        return m164026h();
    }

    /* JADX INFO: renamed from: G */
    protected boolean m163992G() {
        Object objM164014c = this.f186461b.m164014c("b64");
        return (objM164014c == null || !(objM164014c instanceof Boolean) || ((Boolean) objM164014c).booleanValue()) ? false : true;
    }

    /* JADX INFO: renamed from: H */
    public void m163993H(String str) {
        this.f186437m = str;
        this.f186435k = this.f186460a.m163814a(str);
    }

    /* JADX INFO: renamed from: I */
    public void m163994I(String str) {
        this.f186435k = StringUtil.m164080b(str, this.f186436l);
        this.f186437m = null;
    }

    /* JADX INFO: renamed from: J */
    protected void m163995J(byte[] bArr) {
        m164036u(bArr);
    }

    /* JADX INFO: renamed from: K */
    public void m163996K() throws JoseException {
        CryptoPrimitive cryptoPrimitiveM163986w = this.f186439o;
        if (cryptoPrimitiveM163986w == null) {
            cryptoPrimitiveM163986w = m163986w();
        }
        m163995J(m164000x().mo163973e(cryptoPrimitiveM163986w, m163984E()));
    }

    /* JADX INFO: renamed from: L */
    public boolean m163997L() throws JoseException {
        JsonWebSignatureAlgorithm jsonWebSignatureAlgorithmM164000x = m164000x();
        Key keyM164027i = m164027i();
        if (m164030l()) {
            jsonWebSignatureAlgorithmM164000x.mo163970a(keyM164027i);
        }
        if (this.f186438n == null) {
            m164019a();
            this.f186438n = Boolean.valueOf(jsonWebSignatureAlgorithmM164000x.mo163974f(m163991D(), keyM164027i, m163984E(), m164029k()));
        }
        return this.f186438n.booleanValue();
    }

    @Override // org.jose4j.jwx.JsonWebStructure
    /* JADX INFO: renamed from: m */
    protected boolean mo163998m(String str) {
        return "b64".equals(str);
    }

    @Override // org.jose4j.jwx.JsonWebStructure
    /* JADX INFO: renamed from: n */
    protected void mo163999n() {
        this.f186438n = null;
    }

    @Override // org.jose4j.jwx.JsonWebStructure
    /* JADX INFO: renamed from: r */
    protected void mo163918r(String[] strArr) throws JoseException {
        if (strArr.length != 3) {
            throw new JoseException("A JWS Compact Serialization must have exactly 3 parts separated by period ('.') characters");
        }
        m164034s(strArr[0]);
        if (m163992G()) {
            m163994I(strArr[1]);
        } else {
            m163993H(strArr[1]);
        }
        m163995J(this.f186460a.m163814a(strArr[2]));
    }

    /* JADX INFO: renamed from: x */
    public JsonWebSignatureAlgorithm m164000x() throws InvalidAlgorithmException {
        return m163987y(true);
    }

    /* JADX INFO: renamed from: z */
    public String m164001z() throws JoseException {
        String strM163988A;
        m163996K();
        if (m163992G()) {
            strM163988A = m163985F();
            if (strM163988A.contains(".")) {
                throw new JoseException("per https://tools.ietf.org/html/rfc7797#section-5.2 when using the JWS Compact Serialization, unencoded non-detached payloads using period ('.') characters would cause parsing errors; such payloads MUST NOT be used with the JWS Compact Serialization.");
            }
        } else {
            strM163988A = m163988A();
        }
        return CompactSerializer.m164011b(m164023e(), strM163988A, m163989B());
    }
}
