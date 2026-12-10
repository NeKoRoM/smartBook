package org.jose4j.jwa;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.jose4j.jwa.Algorithm;
import org.jose4j.lang.ExceptionHelp;
import org.jose4j.lang.InvalidAlgorithmException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes3.dex */
public class AlgorithmFactory<A extends Algorithm> {

    /* JADX INFO: renamed from: a */
    private final Logger f186342a;

    /* JADX INFO: renamed from: b */
    private String f186343b;

    /* JADX INFO: renamed from: c */
    private final Map f186344c = new LinkedHashMap();

    public AlgorithmFactory(String str, Class cls) {
        this.f186343b = str;
        this.f186342a = LoggerFactory.m165260j(getClass().getName() + "->" + cls.getSimpleName());
    }

    /* JADX INFO: renamed from: c */
    private boolean m163896c(Algorithm algorithm) {
        try {
            return algorithm.isAvailable();
        } catch (Throwable th) {
            this.f186342a.mo165240b("Unexpected problem checking for availability of " + algorithm.mo163893c() + " algorithm: " + ExceptionHelp.m164074a(th));
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public Algorithm m163897a(String str) throws InvalidAlgorithmException {
        Algorithm algorithm = (Algorithm) this.f186344c.get(str);
        if (algorithm != null) {
            return algorithm;
        }
        throw new InvalidAlgorithmException(str + " is an unknown, unsupported or unavailable " + this.f186343b + " algorithm (not one of " + m163898b() + ").");
    }

    /* JADX INFO: renamed from: b */
    public Set m163898b() {
        return Collections.unmodifiableSet(this.f186344c.keySet());
    }

    /* JADX INFO: renamed from: d */
    public void m163899d(Algorithm algorithm) {
        String strMo163893c = algorithm.mo163893c();
        if (!m163896c(algorithm)) {
            this.f186342a.mo165241c("{} is unavailable so will not be registered for {} algorithms.", strMo163893c, this.f186343b);
        } else {
            this.f186344c.put(strMo163893c, algorithm);
            this.f186342a.mo165248k("{} registered for {} algorithm {}", algorithm, this.f186343b, strMo163893c);
        }
    }
}
