package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.facebook.ads.AdError;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes14.dex */
public final class j70 extends AbstractC21736hi {

    /* JADX INFO: renamed from: e */
    @Nullable
    private RandomAccessFile f154083e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private Uri f154084f;

    /* JADX INFO: renamed from: g */
    private long f154085g;

    /* JADX INFO: renamed from: h */
    private boolean f154086h;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j70$a */
    @RequiresApi
    private static final class C21846a {
        /* JADX INFO: Access modifiers changed from: private */
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static boolean m137694a(@Nullable Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j70$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C21847b implements InterfaceC21568et.a {
        @Override // com.yandex.mobile.ads.impl.InterfaceC21568et.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC21568et mo135984a() {
            return new j70();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j70$c */
    /* JADX INFO: loaded from: classes.dex */
    public static class C21848c extends C21626ft {
        public C21848c(int i3, @Nullable String str, @Nullable FileNotFoundException fileNotFoundException) {
            super(i3, str, fileNotFoundException);
        }

        public C21848c(Exception exc, int i3) {
            super(exc, i3);
        }
    }

    public j70() {
        super(false);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    /* JADX INFO: renamed from: a */
    public final long mo135066a(C21884jt c21884jt) throws C21848c {
        Uri uri = c21884jt.f154280a;
        this.f154084f = uri;
        m137023b(c21884jt);
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f154083e = randomAccessFile;
            try {
                randomAccessFile.seek(c21884jt.f154285f);
                long length = c21884jt.f154286g;
                if (length == -1) {
                    length = this.f154083e.length() - c21884jt.f154285f;
                }
                this.f154085g = length;
                if (length < 0) {
                    throw new C21848c(AdError.REMOTE_ADS_SERVICE_ERROR, null, null);
                }
                this.f154086h = true;
                m137025c(c21884jt);
                return this.f154085g;
            } catch (IOException e3) {
                throw new C21848c(e3, 2000);
            }
        } catch (FileNotFoundException e4) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new C21848c(e4, (u12.f159069a < 21 || !C21846a.m137694a(e4.getCause())) ? 2005 : 2006);
            }
            throw new C21848c(1004, "uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=" + uri.getPath() + ",query=" + uri.getQuery() + ",fragment=" + uri.getFragment(), e4);
        } catch (SecurityException e5) {
            throw new C21848c(e5, 2006);
        } catch (RuntimeException e6) {
            throw new C21848c(e6, 2000);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    public final void close() throws C21848c {
        this.f154084f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f154083e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f154083e = null;
                if (this.f154086h) {
                    this.f154086h = false;
                    m137026e();
                }
            } catch (IOException e3) {
                throw new C21848c(e3, 2000);
            }
        } catch (Throwable th) {
            this.f154083e = null;
            if (this.f154086h) {
                this.f154086h = false;
                m137026e();
            }
            throw th;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21568et
    @Nullable
    public final Uri getUri() {
        return this.f154084f;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21369bt
    public final int read(byte[] bArr, int i3, int i4) throws C21848c {
        if (i4 == 0) {
            return 0;
        }
        long j3 = this.f154085g;
        if (j3 == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f154083e;
            int i5 = u12.f159069a;
            int i6 = randomAccessFile.read(bArr, i3, (int) Math.min(j3, i4));
            if (i6 > 0) {
                this.f154085g -= (long) i6;
                m137024c(i6);
            }
            return i6;
        } catch (IOException e3) {
            throw new C21848c(e3, 2000);
        }
    }
}
