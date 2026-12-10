package org.jose4j.jwk;

import java.math.BigInteger;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jose4j.keys.BigEndianBigInteger;
import org.jose4j.keys.X509Util;
import org.jose4j.lang.JoseException;
import org.jose4j.lang.JsonHelp;

/* JADX INFO: loaded from: classes10.dex */
public abstract class PublicJsonWebKey extends JsonWebKey {

    /* JADX INFO: renamed from: i */
    protected boolean f186420i;

    /* JADX INFO: renamed from: j */
    protected PrivateKey f186421j;

    /* JADX INFO: renamed from: k */
    protected String f186422k;

    /* JADX INFO: renamed from: l */
    private List f186423l;

    /* JADX INFO: renamed from: m */
    private String f186424m;

    /* JADX INFO: renamed from: n */
    private String f186425n;

    /* JADX INFO: renamed from: o */
    private String f186426o;

    /* JADX INFO: loaded from: classes7.dex */
    public static class Factory {
    }

    protected PublicJsonWebKey(Map map, String str) throws JoseException {
        super(map);
        this.f186422k = str;
        if (map.containsKey("x5c")) {
            List listM164076b = JsonHelp.m164076b(map, "x5c");
            this.f186423l = new ArrayList(listM164076b.size());
            X509Util x509UtilM164057b = X509Util.m164057b(str);
            Iterator it = listM164076b.iterator();
            while (it.hasNext()) {
                this.f186423l.add(x509UtilM164057b.m164058a((String) it.next()));
            }
        }
        this.f186424m = JsonWebKey.m163941e(map, "x5t");
        this.f186425n = JsonWebKey.m163941e(map, "x5t#S256");
        this.f186426o = JsonWebKey.m163941e(map, "x5u");
        m163949k("x5c", "x5t#S256", "x5t", "x5u");
    }

    @Override // org.jose4j.jwk.JsonWebKey
    /* JADX INFO: renamed from: a */
    protected void mo163944a(Map map, JsonWebKey.OutputControlLevel outputControlLevel) {
        mo163939s(map);
        if (this.f186423l != null) {
            X509Util x509Util = new X509Util();
            ArrayList arrayList = new ArrayList(this.f186423l.size());
            Iterator it = this.f186423l.iterator();
            while (it.hasNext()) {
                arrayList.add(x509Util.m164059c((X509Certificate) it.next()));
            }
            map.put("x5c", arrayList);
        }
        m163948j("x5t", this.f186424m, map);
        m163948j("x5t#S256", this.f186425n, map);
        m163948j("x5u", this.f186426o, map);
        if (this.f186420i || outputControlLevel == JsonWebKey.OutputControlLevel.INCLUDE_PRIVATE) {
            mo163938r(map);
        }
    }

    /* JADX INFO: renamed from: q */
    void m163957q() {
        X509Certificate x509CertificateM163959u = m163959u();
        if (x509CertificateM163959u == null || x509CertificateM163959u.getPublicKey().equals(m163960v())) {
            return;
        }
        throw new IllegalArgumentException("The key in the first certificate MUST match the bare public key represented by other members of the JWK. Public key = " + m163960v() + " cert = " + x509CertificateM163959u);
    }

    /* JADX INFO: renamed from: r */
    protected abstract void mo163938r(Map map);

    /* JADX INFO: renamed from: s */
    protected abstract void mo163939s(Map map);

    /* JADX INFO: renamed from: t */
    BigInteger m163958t(Map map, String str, boolean z2) {
        return BigEndianBigInteger.m164039a(JsonWebKey.m163942f(map, str, z2));
    }

    /* JADX INFO: renamed from: u */
    public X509Certificate m163959u() {
        List list = this.f186423l;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (X509Certificate) this.f186423l.get(0);
    }

    /* JADX INFO: renamed from: v */
    public PublicKey m163960v() {
        return (PublicKey) this.f186409h;
    }

    /* JADX INFO: renamed from: w */
    void m163961w(Map map, String str, BigInteger bigInteger) {
        map.put(str, BigEndianBigInteger.m164041c(bigInteger));
    }

    /* JADX INFO: renamed from: x */
    void m163962x(Map map, String str, BigInteger bigInteger, int i3) {
        map.put(str, BigEndianBigInteger.m164042d(bigInteger, i3));
    }
}
