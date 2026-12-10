package org.jose4j.jwk;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Map;
import org.jose4j.keys.RsaKeyUtil;

/* JADX INFO: loaded from: classes7.dex */
public class RsaJsonWebKey extends PublicJsonWebKey {
    public RsaJsonWebKey(Map map) {
        this(map, null);
    }

    public RsaJsonWebKey(Map map, String str) {
        super(map, str);
        BigInteger bigIntegerM163958t = m163958t(map, C13832nb.f102296q, true);
        BigInteger bigIntegerM163958t2 = m163958t(map, "e", true);
        RsaKeyUtil rsaKeyUtil = new RsaKeyUtil(str, null);
        this.f186409h = rsaKeyUtil.m164056g(bigIntegerM163958t, bigIntegerM163958t2);
        m163957q();
        if (map.containsKey(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D)) {
            BigInteger bigIntegerM163958t3 = m163958t(map, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, false);
            if (map.containsKey(TtmlNode.TAG_P)) {
                this.f186421j = rsaKeyUtil.m164055f(bigIntegerM163958t, bigIntegerM163958t2, bigIntegerM163958t3, m163958t(map, TtmlNode.TAG_P, false), m163958t(map, CampaignEx.JSON_KEY_AD_Q, false), m163958t(map, "dp", false), m163958t(map, "dq", false), m163958t(map, "qi", false));
            } else {
                this.f186421j = rsaKeyUtil.m164054e(bigIntegerM163958t, bigIntegerM163958t3);
            }
        }
        m163949k(C13832nb.f102296q, "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "dp", "dq", "qi");
    }

    @Override // org.jose4j.jwk.JsonWebKey
    /* JADX INFO: renamed from: d */
    public String mo163937d() {
        return "RSA";
    }

    @Override // org.jose4j.jwk.PublicJsonWebKey
    /* JADX INFO: renamed from: r */
    protected void mo163938r(Map map) {
        RSAPrivateKey rSAPrivateKeyM163963y = m163963y();
        if (rSAPrivateKeyM163963y != null) {
            m163961w(map, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, rSAPrivateKeyM163963y.getPrivateExponent());
            if (rSAPrivateKeyM163963y instanceof RSAPrivateCrtKey) {
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) rSAPrivateKeyM163963y;
                m163961w(map, TtmlNode.TAG_P, rSAPrivateCrtKey.getPrimeP());
                m163961w(map, CampaignEx.JSON_KEY_AD_Q, rSAPrivateCrtKey.getPrimeQ());
                m163961w(map, "dp", rSAPrivateCrtKey.getPrimeExponentP());
                m163961w(map, "dq", rSAPrivateCrtKey.getPrimeExponentQ());
                m163961w(map, "qi", rSAPrivateCrtKey.getCrtCoefficient());
            }
        }
    }

    @Override // org.jose4j.jwk.PublicJsonWebKey
    /* JADX INFO: renamed from: s */
    protected void mo163939s(Map map) {
        RSAPublicKey rSAPublicKeyM163964z = m163964z();
        m163961w(map, C13832nb.f102296q, rSAPublicKeyM163964z.getModulus());
        m163961w(map, "e", rSAPublicKeyM163964z.getPublicExponent());
    }

    /* JADX INFO: renamed from: y */
    public RSAPrivateKey m163963y() {
        return (RSAPrivateKey) this.f186421j;
    }

    /* JADX INFO: renamed from: z */
    public RSAPublicKey m163964z() {
        return (RSAPublicKey) this.f186409h;
    }
}
