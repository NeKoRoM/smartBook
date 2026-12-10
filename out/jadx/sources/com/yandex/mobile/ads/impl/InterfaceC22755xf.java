package com.yandex.mobile.ads.impl;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xf */
/* JADX INFO: loaded from: classes8.dex */
public interface InterfaceC22755xf {

    /* JADX INFO: renamed from: a */
    public static final ByteBuffer f160874a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xf$a */
    public static final class a {

        /* JADX INFO: renamed from: e */
        public static final a f160875e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a */
        public final int f160876a;

        /* JADX INFO: renamed from: b */
        public final int f160877b;

        /* JADX INFO: renamed from: c */
        public final int f160878c;

        /* JADX INFO: renamed from: d */
        public final int f160879d;

        public a(int i3, int i4, int i5) {
            this.f160876a = i3;
            this.f160877b = i4;
            this.f160878c = i5;
            this.f160879d = u12.m141324e(i5) ? u12.m141307b(i5, i4) : -1;
        }

        public final String toString() {
            return "AudioFormat[sampleRate=" + this.f160876a + ", channelCount=" + this.f160877b + ", encoding=" + this.f160878c + ']';
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xf$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class b extends Exception {
        public b(a aVar) {
            super("Unhandled format: " + aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    a mo136703a(a aVar) throws b;

    /* JADX INFO: renamed from: a */
    void mo134966a(ByteBuffer byteBuffer);

    /* JADX INFO: renamed from: a */
    boolean mo136705a();

    /* JADX INFO: renamed from: b */
    void mo136706b();

    /* JADX INFO: renamed from: c */
    ByteBuffer mo136707c();

    /* JADX INFO: renamed from: d */
    void mo136708d();

    void flush();

    boolean isActive();
}
