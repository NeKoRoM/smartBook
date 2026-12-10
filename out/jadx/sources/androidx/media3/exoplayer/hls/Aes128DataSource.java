package androidx.media3.exoplayer.hls;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceInputStream;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes8.dex */
class Aes128DataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final DataSource f41683a;

    /* JADX INFO: renamed from: b */
    private final byte[] f41684b;

    /* JADX INFO: renamed from: c */
    private final byte[] f41685c;

    /* JADX INFO: renamed from: d */
    private CipherInputStream f41686d;

    public Aes128DataSource(DataSource dataSource, byte[] bArr, byte[] bArr2) {
        this.f41683a = dataSource;
        this.f41684b = bArr;
        this.f41685c = bArr2;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public final long mo33106b(DataSpec dataSpec) {
        try {
            Cipher cipherM35051d = m35051d();
            try {
                cipherM35051d.init(2, new SecretKeySpec(this.f41684b, "AES"), new IvParameterSpec(this.f41685c));
                DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(this.f41683a, dataSpec);
                this.f41686d = new CipherInputStream(dataSourceInputStream, cipherM35051d);
                dataSourceInputStream.m33121b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e3) {
                throw new RuntimeException(e3);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e4) {
            throw new RuntimeException(e4);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: c */
    public final void mo33107c(TransferListener transferListener) {
        Assertions.m32644e(transferListener);
        this.f41683a.mo33107c(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        if (this.f41686d != null) {
            this.f41686d = null;
            this.f41683a.close();
        }
    }

    /* JADX INFO: renamed from: d */
    protected Cipher m35051d() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // androidx.media3.datasource.DataSource
    public final Map getResponseHeaders() {
        return this.f41683a.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri getUri() {
        return this.f41683a.getUri();
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        Assertions.m32644e(this.f41686d);
        int i5 = this.f41686d.read(bArr, i3, i4);
        if (i5 < 0) {
            return -1;
        }
        return i5;
    }
}
