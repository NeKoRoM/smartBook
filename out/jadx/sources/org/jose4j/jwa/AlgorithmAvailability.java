package org.jose4j.jwa;

import java.security.Security;
import java.util.Iterator;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes13.dex */
public class AlgorithmAvailability {

    /* JADX INFO: renamed from: a */
    private static Logger f186330a = LoggerFactory.m165259i(AlgorithmAvailability.class);

    /* JADX INFO: renamed from: a */
    public static boolean m163894a(String str, String str2) {
        Set<String> algorithms = Security.getAlgorithms(str);
        Iterator<String> it = algorithms.iterator();
        while (it.hasNext()) {
            if (it.next().equalsIgnoreCase(str2)) {
                return true;
            }
        }
        f186330a.mo165248k("{} is NOT available for {}. Algorithms available from underlying JCE: {}", str2, str, algorithms);
        return false;
    }
}
