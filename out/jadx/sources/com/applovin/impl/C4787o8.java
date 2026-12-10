package com.applovin.impl;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.applovin.impl.o8 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4787o8 extends AbstractC4121a2 {

    /* JADX INFO: renamed from: e */
    private RandomAccessFile f57097e;

    /* JADX INFO: renamed from: f */
    private Uri f57098f;

    /* JADX INFO: renamed from: g */
    private long f57099g;

    /* JADX INFO: renamed from: h */
    private boolean f57100h;

    /* JADX INFO: renamed from: com.applovin.impl.o8$a */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static boolean m50381b(Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.o8$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static class b extends C4462i5 {
        public b(String str, Throwable th, int i3) {
            super(str, th, i3);
        }

        public b(Throwable th, int i3) {
            super(th, i3);
        }
    }

    public C4787o8() {
        super(false);
    }

    /* JADX INFO: renamed from: a */
    private static RandomAccessFile m50379a(Uri uri) throws b {
        try {
            return new RandomAccessFile((String) AbstractC4198b1.m46363a((Object) uri.getPath()), "r");
        } catch (FileNotFoundException e3) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new b(e3, (AbstractC5288xp.f60487a < 21 || !a.m50381b(e3.getCause())) ? 2005 : 2006);
            }
            throw new b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e3, 1004);
        } catch (SecurityException e4) {
            throw new b(e4, 2006);
        } catch (RuntimeException e5) {
            throw new b(e5, 2000);
        }
    }

    @Override // com.applovin.impl.InterfaceC4351f5
    /* JADX INFO: renamed from: a */
    public int mo45800a(byte[] bArr, int i3, int i4) throws b {
        if (i4 == 0) {
            return 0;
        }
        if (this.f57099g == 0) {
            return -1;
        }
        try {
            int i5 = ((RandomAccessFile) AbstractC5288xp.m53932a((Object) this.f57097e)).read(bArr, i3, (int) Math.min(this.f57099g, i4));
            if (i5 > 0) {
                this.f57099g -= (long) i5;
                m45736d(i5);
            }
            return i5;
        } catch (IOException e3) {
            throw new b(e3, 2000);
        }
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: a */
    public long mo46749a(C4535k5 c4535k5) throws b {
        Uri uri = c4535k5.f55699a;
        this.f57098f = uri;
        m45734b(c4535k5);
        RandomAccessFile randomAccessFileM50379a = m50379a(uri);
        this.f57097e = randomAccessFileM50379a;
        try {
            randomAccessFileM50379a.seek(c4535k5.f55705g);
            long length = c4535k5.f55706h;
            if (length == -1) {
                length = this.f57097e.length() - c4535k5.f55705g;
            }
            this.f57099g = length;
            if (length < 0) {
                throw new b(null, null, AdError.REMOTE_ADS_SERVICE_ERROR);
            }
            this.f57100h = true;
            m45735c(c4535k5);
            return this.f57099g;
        } catch (IOException e3) {
            throw new b(e3, 2000);
        }
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: c */
    public Uri mo46750c() {
        return this.f57098f;
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    public void close() {
        this.f57098f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f57097e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f57097e = null;
                if (this.f57100h) {
                    this.f57100h = false;
                    m45738g();
                }
            } catch (IOException e3) {
                throw new b(e3, 2000);
            }
        } catch (Throwable th) {
            this.f57097e = null;
            if (this.f57100h) {
                this.f57100h = false;
                m45738g();
            }
            throw th;
        }
    }
}
