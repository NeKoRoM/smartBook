package org.jose4j.jwk;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Map;
import org.jose4j.keys.EcKeyUtil;
import org.jose4j.keys.EllipticCurves;

/* JADX INFO: loaded from: classes13.dex */
public class EllipticCurveJsonWebKey extends PublicJsonWebKey {

    /* JADX INFO: renamed from: p */
    private String f186402p;

    public EllipticCurveJsonWebKey(Map map) {
        this(map, null);
    }

    public EllipticCurveJsonWebKey(Map map, String str) {
        super(map, str);
        String strM163942f = JsonWebKey.m163942f(map, "crv", true);
        this.f186402p = strM163942f;
        ECParameterSpec eCParameterSpecM164051c = EllipticCurves.m164051c(strM163942f);
        BigInteger bigIntegerM163958t = m163958t(map, "x", true);
        BigInteger bigIntegerM163958t2 = m163958t(map, "y", true);
        EcKeyUtil ecKeyUtil = new EcKeyUtil(str, null);
        this.f186409h = ecKeyUtil.m164048e(bigIntegerM163958t, bigIntegerM163958t2, eCParameterSpecM164051c);
        m163957q();
        if (map.containsKey(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D)) {
            this.f186421j = ecKeyUtil.m164047d(m163958t(map, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, false), eCParameterSpecM164051c);
        }
        m163949k("crv", "x", "y", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
    }

    /* JADX INFO: renamed from: y */
    private int m163934y() {
        return (int) Math.ceil(((double) EllipticCurves.m164051c(m163940z()).getCurve().getField().getFieldSize()) / 8.0d);
    }

    /* JADX INFO: renamed from: A */
    public ECPublicKey m163935A() {
        return (ECPublicKey) this.f186409h;
    }

    /* JADX INFO: renamed from: B */
    public ECPrivateKey m163936B() {
        return (ECPrivateKey) this.f186421j;
    }

    @Override // org.jose4j.jwk.JsonWebKey
    /* JADX INFO: renamed from: d */
    public String mo163937d() {
        return "EC";
    }

    @Override // org.jose4j.jwk.PublicJsonWebKey
    /* JADX INFO: renamed from: r */
    protected void mo163938r(Map map) {
        ECPrivateKey eCPrivateKeyM163936B = m163936B();
        if (eCPrivateKeyM163936B != null) {
            m163962x(map, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, eCPrivateKeyM163936B.getS(), m163934y());
        }
    }

    @Override // org.jose4j.jwk.PublicJsonWebKey
    /* JADX INFO: renamed from: s */
    protected void mo163939s(Map map) {
        ECPoint w2 = m163935A().getW();
        int iM163934y = m163934y();
        m163962x(map, "x", w2.getAffineX(), iM163934y);
        m163962x(map, "y", w2.getAffineY(), iM163934y);
        map.put("crv", m163940z());
    }

    /* JADX INFO: renamed from: z */
    public String m163940z() {
        return this.f186402p;
    }
}
