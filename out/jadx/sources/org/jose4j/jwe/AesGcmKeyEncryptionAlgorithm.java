package org.jose4j.jwe;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import org.jose4j.jwa.AlgorithmInfo;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.ByteUtil;

/* JADX INFO: loaded from: classes4.dex */
public class AesGcmKeyEncryptionAlgorithm extends AlgorithmInfo implements KeyManagementAlgorithm {

    /* JADX INFO: renamed from: f */
    private SimpleAeadCipher f186366f;

    /* JADX INFO: renamed from: g */
    private int f186367g;

    /* JADX INFO: loaded from: classes5.dex */
    public static class Aes128Gcm extends AesGcmKeyEncryptionAlgorithm {
        public Aes128Gcm() {
            super("A128GCMKW", ByteUtil.m164062c(128));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class Aes192Gcm extends AesGcmKeyEncryptionAlgorithm {
        public Aes192Gcm() {
            super("A192GCMKW", ByteUtil.m164062c(PsExtractor.AUDIO_STREAM));
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class Aes256Gcm extends AesGcmKeyEncryptionAlgorithm {
        public Aes256Gcm() {
            super("A256GCMKW", ByteUtil.m164062c(256));
        }
    }

    public AesGcmKeyEncryptionAlgorithm(String str, int i3) {
        m163904h(str);
        m163905i("AES/GCM/NoPadding");
        m163906j(KeyPersuasion.SYMMETRIC);
        m163907k("oct");
        this.f186366f = new SimpleAeadCipher(m163903g(), 16);
        this.f186367g = i3;
    }

    @Override // org.jose4j.jwa.Algorithm
    public boolean isAvailable() {
        return this.f186366f.m163924c(this.f186351a, this.f186367g, 12, mo163893c());
    }
}
