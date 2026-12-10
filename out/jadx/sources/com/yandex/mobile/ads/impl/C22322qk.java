package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSink;
import com.unity3d.services.core.p349di.ServiceProvider;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qk */
/* JADX INFO: loaded from: classes10.dex */
public final class C22322qk implements InterfaceC21501dt {

    /* JADX INFO: renamed from: a */
    private final InterfaceC22134nk f157329a;

    /* JADX INFO: renamed from: b */
    private final long f157330b = ServiceProvider.HTTP_CACHE_DISK_SIZE;

    /* JADX INFO: renamed from: c */
    private final int f157331c = CacheDataSink.DEFAULT_BUFFER_SIZE;

    /* JADX INFO: renamed from: d */
    @Nullable
    private C21884jt f157332d;

    /* JADX INFO: renamed from: e */
    private long f157333e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private File f157334f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private OutputStream f157335g;

    /* JADX INFO: renamed from: h */
    private long f157336h;

    /* JADX INFO: renamed from: i */
    private long f157337i;

    /* JADX INFO: renamed from: j */
    private bl1 f157338j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qk$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a extends InterfaceC22134nk.a {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qk$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private InterfaceC22134nk f157339a;

        /* JADX INFO: renamed from: a */
        public final b m140087a(InterfaceC22134nk interfaceC22134nk) {
            this.f157339a = interfaceC22134nk;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C22322qk m140088a() {
            InterfaceC22134nk interfaceC22134nk = this.f157339a;
            interfaceC22134nk.getClass();
            return new C22322qk(interfaceC22134nk);
        }
    }

    public C22322qk(InterfaceC22134nk interfaceC22134nk) {
        this.f157329a = (InterfaceC22134nk) C21988le.m138527a(interfaceC22134nk);
    }

    /* JADX INFO: renamed from: a */
    private void m140085a() throws IOException {
        OutputStream outputStream = this.f157335g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            u12.m141297a((Closeable) this.f157335g);
            this.f157335g = null;
            File file = this.f157334f;
            this.f157334f = null;
            this.f157329a.mo139175a(file, this.f157336h);
        } catch (Throwable th) {
            u12.m141297a((Closeable) this.f157335g);
            this.f157335g = null;
            File file2 = this.f157334f;
            this.f157334f = null;
            file2.delete();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m140086b(C21884jt c21884jt) throws IOException {
        long j3 = c21884jt.f154286g;
        long jMin = j3 != -1 ? Math.min(j3 - this.f157337i, this.f157333e) : -1L;
        InterfaceC22134nk interfaceC22134nk = this.f157329a;
        String str = c21884jt.f154287h;
        int i3 = u12.f159069a;
        this.f157334f = interfaceC22134nk.mo139173a(str, c21884jt.f154285f + this.f157337i, jMin);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f157334f);
        if (this.f157331c > 0) {
            bl1 bl1Var = this.f157338j;
            if (bl1Var == null) {
                this.f157338j = new bl1(fileOutputStream, this.f157331c);
            } else {
                bl1Var.m134532a(fileOutputStream);
            }
            this.f157335g = this.f157338j;
        } else {
            this.f157335g = fileOutputStream;
        }
        this.f157336h = 0L;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21501dt
    /* JADX INFO: renamed from: a */
    public final void mo135560a(C21884jt c21884jt) throws a {
        c21884jt.f154287h.getClass();
        if (c21884jt.f154286g == -1 && (c21884jt.f154288i & 2) == 2) {
            this.f157332d = null;
            return;
        }
        this.f157332d = c21884jt;
        this.f157333e = (c21884jt.f154288i & 4) == 4 ? this.f157330b : Long.MAX_VALUE;
        this.f157337i = 0L;
        try {
            m140086b(c21884jt);
        } catch (IOException e3) {
            throw new a(e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21501dt
    public final void close() throws a {
        if (this.f157332d == null) {
            return;
        }
        try {
            m140085a();
        } catch (IOException e3) {
            throw new a(e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21501dt
    public final void write(byte[] bArr, int i3, int i4) throws a {
        C21884jt c21884jt = this.f157332d;
        if (c21884jt == null) {
            return;
        }
        int i5 = 0;
        while (i5 < i4) {
            try {
                if (this.f157336h == this.f157333e) {
                    m140085a();
                    m140086b(c21884jt);
                }
                int iMin = (int) Math.min(i4 - i5, this.f157333e - this.f157336h);
                OutputStream outputStream = this.f157335g;
                int i6 = u12.f159069a;
                outputStream.write(bArr, i3 + i5, iMin);
                i5 += iMin;
                long j3 = iMin;
                this.f157336h += j3;
                this.f157337i += j3;
            } catch (IOException e3) {
                throw new a(e3);
            }
        }
    }
}
