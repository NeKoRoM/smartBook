package org.jose4j.jwx;

import java.security.Key;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.jose4j.base64url.Base64Url;
import org.jose4j.jca.ProviderContext;
import org.jose4j.jwa.AlgorithmConstraints;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class JsonWebStructure {

    /* JADX INFO: renamed from: j */
    private static final ProviderContext f186459j = new ProviderContext();

    /* JADX INFO: renamed from: c */
    private byte[] f186462c;

    /* JADX INFO: renamed from: d */
    private Key f186463d;

    /* JADX INFO: renamed from: f */
    protected String f186465f;

    /* JADX INFO: renamed from: a */
    protected Base64Url f186460a = new Base64Url();

    /* JADX INFO: renamed from: b */
    protected Headers f186461b = new Headers();

    /* JADX INFO: renamed from: e */
    protected boolean f186464e = true;

    /* JADX INFO: renamed from: g */
    private AlgorithmConstraints f186466g = AlgorithmConstraints.f186331c;

    /* JADX INFO: renamed from: h */
    private Set f186467h = Collections.emptySet();

    /* JADX INFO: renamed from: i */
    private ProviderContext f186468i = f186459j;

    /* JADX INFO: renamed from: a */
    protected void m164019a() throws JoseException {
        List<String> listAsList;
        Object objM164014c = this.f186461b.m164014c("crit");
        if (objM164014c != null) {
            if (objM164014c instanceof List) {
                listAsList = (List) objM164014c;
            } else {
                if (!(objM164014c instanceof String[])) {
                    throw new JoseException("crit header value not an array (" + objM164014c.getClass() + ").");
                }
                listAsList = Arrays.asList((String[]) objM164014c);
            }
            for (String str : listAsList) {
                if (!this.f186467h.contains(str) && !mo163998m(str)) {
                    throw new JoseException("Unrecognized header '" + str + "' marked as critical.");
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m164020b(String str, String str2) throws JoseException {
        if (str == null || str.length() == 0) {
            throw new JoseException("The " + str2 + " cannot be empty.");
        }
    }

    /* JADX INFO: renamed from: c */
    protected AlgorithmConstraints m164021c() {
        return this.f186466g;
    }

    /* JADX INFO: renamed from: d */
    public String m164022d() {
        return m164024f("alg");
    }

    /* JADX INFO: renamed from: e */
    protected String m164023e() {
        return this.f186461b.m164012a();
    }

    /* JADX INFO: renamed from: f */
    public String m164024f(String str) {
        return this.f186461b.m164015d(str);
    }

    /* JADX INFO: renamed from: g */
    public Headers m164025g() {
        return this.f186461b;
    }

    /* JADX INFO: renamed from: h */
    protected byte[] m164026h() {
        return this.f186462c;
    }

    /* JADX INFO: renamed from: i */
    public Key m164027i() {
        return this.f186463d;
    }

    /* JADX INFO: renamed from: j */
    public String m164028j() {
        return m164024f("kid");
    }

    /* JADX INFO: renamed from: k */
    protected ProviderContext m164029k() {
        return this.f186468i;
    }

    /* JADX INFO: renamed from: l */
    public boolean m164030l() {
        return this.f186464e;
    }

    /* JADX INFO: renamed from: m */
    protected boolean mo163998m(String str) {
        return false;
    }

    /* JADX INFO: renamed from: n */
    protected void mo163999n() {
    }

    /* JADX INFO: renamed from: o */
    public void m164031o(AlgorithmConstraints algorithmConstraints) {
        this.f186466g = algorithmConstraints;
    }

    /* JADX INFO: renamed from: p */
    public void m164032p(String str) {
        m164035t("alg", str);
    }

    /* JADX INFO: renamed from: q */
    public void m164033q(String str) {
        mo163918r(CompactSerializer.m164010a(str));
        this.f186465f = str;
    }

    /* JADX INFO: renamed from: r */
    protected abstract void mo163918r(String[] strArr);

    /* JADX INFO: renamed from: s */
    protected void m164034s(String str) throws JoseException {
        m164020b(str, "Encoded Header");
        this.f186461b.m164016e(str);
    }

    /* JADX INFO: renamed from: t */
    public void m164035t(String str, String str2) {
        this.f186461b.m164018g(str, str2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(m164025g().m164013b());
        if (this.f186465f != null) {
            sb.append("->");
            sb.append(this.f186465f);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    protected void m164036u(byte[] bArr) {
        this.f186462c = bArr;
    }

    /* JADX INFO: renamed from: v */
    public void m164037v(Key key) {
        Key key2 = this.f186463d;
        if (key != null ? key2 == null || !key.equals(key2) : key2 != null) {
            mo163999n();
        }
        this.f186463d = key;
    }
}
