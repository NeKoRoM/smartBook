package org.jose4j.jwk;

import java.io.Serializable;
import java.security.Key;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jose4j.json.JsonUtil;
import org.jose4j.lang.JoseException;
import org.jose4j.lang.JsonHelp;

/* JADX INFO: loaded from: classes9.dex */
public abstract class JsonWebKey implements Serializable {

    /* JADX INFO: renamed from: b */
    private String f186404b;

    /* JADX INFO: renamed from: c */
    private String f186405c;

    /* JADX INFO: renamed from: d */
    private String f186406d;

    /* JADX INFO: renamed from: f */
    private List f186407f;

    /* JADX INFO: renamed from: g */
    protected Map f186408g;

    /* JADX INFO: renamed from: h */
    protected Key f186409h;

    /* JADX INFO: loaded from: classes12.dex */
    public static class Factory {
        /* JADX INFO: renamed from: a */
        public static JsonWebKey m163954a(String str) {
            return m163955b(JsonUtil.m163843a(str));
        }

        /* JADX INFO: renamed from: b */
        public static JsonWebKey m163955b(Map map) throws JoseException {
            String strM163943g = JsonWebKey.m163943g(map, "kty");
            strM163943g.hashCode();
            switch (strM163943g) {
                case "EC":
                    return new EllipticCurveJsonWebKey(map);
                case "RSA":
                    return new RsaJsonWebKey(map);
                case "oct":
                    return new OctetSequenceJsonWebKey(map);
                default:
                    throw new JoseException("Unknown key type algorithm: '" + strM163943g + "'");
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public enum OutputControlLevel {
        INCLUDE_PRIVATE,
        INCLUDE_SYMMETRIC,
        PUBLIC_ONLY
    }

    protected JsonWebKey(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f186408g = linkedHashMap;
        linkedHashMap.putAll(map);
        m163949k("kty", "use", "kid", "alg", "key_ops");
        m163952o(m163941e(map, "use"));
        m163951n(m163941e(map, "kid"));
        m163950m(m163941e(map, "alg"));
        if (map.containsKey("key_ops")) {
            this.f186407f = JsonHelp.m164076b(map, "key_ops");
        }
    }

    /* JADX INFO: renamed from: e */
    protected static String m163941e(Map map, String str) {
        return JsonHelp.m164077c(map, str);
    }

    /* JADX INFO: renamed from: f */
    protected static String m163942f(Map map, String str, boolean z2) {
        String strM163941e = m163941e(map, str);
        if (strM163941e != null || !z2) {
            return strM163941e;
        }
        throw new JoseException("Missing required '" + str + "' parameter.");
    }

    /* JADX INFO: renamed from: g */
    protected static String m163943g(Map map, String str) {
        return m163942f(map, str, true);
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo163944a(Map map, OutputControlLevel outputControlLevel);

    /* JADX INFO: renamed from: b */
    public Key m163945b() {
        return this.f186409h;
    }

    /* JADX INFO: renamed from: c */
    public String m163946c() {
        return this.f186405c;
    }

    /* JADX INFO: renamed from: d */
    public abstract String mo163937d();

    public String getAlgorithm() {
        return this.f186406d;
    }

    /* JADX INFO: renamed from: i */
    public String m163947i() {
        return this.f186404b;
    }

    /* JADX INFO: renamed from: j */
    protected void m163948j(String str, Object obj, Map map) {
        if (obj != null) {
            map.put(str, obj);
        }
    }

    /* JADX INFO: renamed from: k */
    protected void m163949k(String... strArr) {
        for (String str : strArr) {
            this.f186408g.remove(str);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m163950m(String str) {
        this.f186406d = str;
    }

    /* JADX INFO: renamed from: n */
    public void m163951n(String str) {
        this.f186405c = str;
    }

    /* JADX INFO: renamed from: o */
    public void m163952o(String str) {
        this.f186404b = str;
    }

    /* JADX INFO: renamed from: p */
    public Map m163953p(OutputControlLevel outputControlLevel) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("kty", mo163937d());
        m163948j("kid", m163946c(), linkedHashMap);
        m163948j("use", m163947i(), linkedHashMap);
        m163948j("key_ops", this.f186407f, linkedHashMap);
        m163948j("alg", getAlgorithm(), linkedHashMap);
        mo163944a(linkedHashMap, outputControlLevel);
        linkedHashMap.putAll(this.f186408g);
        return linkedHashMap;
    }

    public String toString() {
        return getClass().getName() + m163953p(OutputControlLevel.PUBLIC_ONLY);
    }
}
