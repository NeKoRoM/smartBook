package org.jose4j.jwe;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import org.jose4j.jwa.AlgorithmInfo;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.ByteUtil;

/* JADX INFO: loaded from: classes12.dex */
public class AesGcmContentEncryptionAlgorithm extends AlgorithmInfo implements ContentEncryptionAlgorithm {

    /* JADX INFO: renamed from: f */
    private ContentEncryptionKeyDescriptor f186364f;

    /* JADX INFO: renamed from: g */
    private SimpleAeadCipher f186365g;

    /* JADX INFO: loaded from: classes.dex */
    public static class Aes128Gcm extends AesGcmContentEncryptionAlgorithm {
        public Aes128Gcm() {
            super("A128GCM", 128);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class Aes192Gcm extends AesGcmContentEncryptionAlgorithm {
        public Aes192Gcm() {
            super("A192GCM", PsExtractor.AUDIO_STREAM);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class Aes256Gcm extends AesGcmContentEncryptionAlgorithm {
        public Aes256Gcm() {
            super("A256GCM", 256);
        }
    }

    public AesGcmContentEncryptionAlgorithm(String str, int i3) {
        m163904h(str);
        m163905i("AES/GCM/NoPadding");
        m163906j(KeyPersuasion.SYMMETRIC);
        m163907k("AES");
        this.f186364f = new ContentEncryptionKeyDescriptor(ByteUtil.m164062c(i3), "AES");
        this.f186365g = new SimpleAeadCipher(m163903g(), 16);
    }

    @Override // org.jose4j.jwa.Algorithm
    public boolean isAvailable() {
        return this.f186365g.m163924c(this.f186351a, m163911l().m163917b(), 12, mo163893c());
    }

    /* JADX INFO: renamed from: l */
    public ContentEncryptionKeyDescriptor m163911l() {
        return this.f186364f;
    }
}
