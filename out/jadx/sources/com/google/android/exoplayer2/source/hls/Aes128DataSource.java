package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceInputStream;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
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

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class Aes128DataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final DataSource f77781a;

    /* JADX INFO: renamed from: b */
    private final byte[] f77782b;

    /* JADX INFO: renamed from: c */
    private final byte[] f77783c;

    /* JADX INFO: renamed from: d */
    private CipherInputStream f77784d;

    public Aes128DataSource(DataSource dataSource, byte[] bArr, byte[] bArr2) {
        this.f77781a = dataSource;
        this.f77782b = bArr;
        this.f77783c = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public final long mo70779b(DataSpec dataSpec) {
        try {
            Cipher cipherM71499g = m71499g();
            try {
                cipherM71499g.init(2, new SecretKeySpec(this.f77782b, "AES"), new IvParameterSpec(this.f77783c));
                DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(this.f77781a, dataSpec);
                this.f77784d = new CipherInputStream(dataSourceInputStream, cipherM71499g);
                dataSourceInputStream.m73286b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e3) {
                throw new RuntimeException(e3);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e4) {
            throw new RuntimeException(e4);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        if (this.f77784d != null) {
            this.f77784d = null;
            this.f77781a.close();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: d */
    public final void mo70780d(TransferListener transferListener) {
        Assertions.m73586e(transferListener);
        this.f77781a.mo70780d(transferListener);
    }

    /* JADX INFO: renamed from: g */
    protected Cipher m71499g() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public final Map getResponseHeaders() {
        return this.f77781a.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public final Uri getUri() {
        return this.f77781a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        Assertions.m73586e(this.f77784d);
        int i5 = this.f77784d.read(bArr, i3, i4);
        if (i5 < 0) {
            return -1;
        }
        return i5;
    }
}
