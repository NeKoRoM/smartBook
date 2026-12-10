package com.applovin.impl;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.gd */
/* JADX INFO: loaded from: classes13.dex */
public interface InterfaceC4396gd {

    /* JADX INFO: renamed from: com.applovin.impl.gd$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C4506jd f54714a;

        /* JADX INFO: renamed from: b */
        public final MediaFormat f54715b;

        /* JADX INFO: renamed from: c */
        public final C4318e9 f54716c;

        /* JADX INFO: renamed from: d */
        public final Surface f54717d;

        /* JADX INFO: renamed from: e */
        public final MediaCrypto f54718e;

        /* JADX INFO: renamed from: f */
        public final int f54719f;

        /* JADX INFO: renamed from: g */
        public final boolean f54720g;

        private a(C4506jd c4506jd, MediaFormat mediaFormat, C4318e9 c4318e9, Surface surface, MediaCrypto mediaCrypto, int i3, boolean z2) {
            this.f54714a = c4506jd;
            this.f54715b = mediaFormat;
            this.f54716c = c4318e9;
            this.f54717d = surface;
            this.f54718e = mediaCrypto;
            this.f54719f = i3;
            this.f54720g = z2;
        }

        /* JADX INFO: renamed from: a */
        public static a m48260a(C4506jd c4506jd, MediaFormat mediaFormat, C4318e9 c4318e9, MediaCrypto mediaCrypto) {
            return new a(c4506jd, mediaFormat, c4318e9, null, mediaCrypto, 0, false);
        }

        /* JADX INFO: renamed from: a */
        public static a m48261a(C4506jd c4506jd, MediaFormat mediaFormat, C4318e9 c4318e9, Surface surface, MediaCrypto mediaCrypto) {
            return new a(c4506jd, mediaFormat, c4318e9, surface, mediaCrypto, 0, false);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.gd$b */
    public interface b {

        /* JADX INFO: renamed from: a */
        public static final b f54721a = new C5173ul.c();

        /* JADX INFO: renamed from: a */
        InterfaceC4396gd mo48185a(a aVar);
    }

    /* JADX INFO: renamed from: com.applovin.impl.gd$c */
    /* JADX INFO: loaded from: classes8.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo48262a(InterfaceC4396gd interfaceC4396gd, long j3, long j4);
    }

    /* JADX INFO: renamed from: a */
    int mo48165a(MediaCodec.BufferInfo bufferInfo);

    /* JADX INFO: renamed from: a */
    ByteBuffer mo48166a(int i3);

    /* JADX INFO: renamed from: a */
    void mo48167a();

    /* JADX INFO: renamed from: a */
    void mo48168a(int i3, int i4, int i5, long j3, int i6);

    /* JADX INFO: renamed from: a */
    void mo48169a(int i3, int i4, C5341z4 c5341z4, long j3, int i5);

    /* JADX INFO: renamed from: a */
    void mo48170a(int i3, long j3);

    /* JADX INFO: renamed from: a */
    void mo48171a(int i3, boolean z2);

    /* JADX INFO: renamed from: a */
    void mo48172a(Bundle bundle);

    /* JADX INFO: renamed from: a */
    void mo48173a(Surface surface);

    /* JADX INFO: renamed from: a */
    void mo48174a(c cVar, Handler handler);

    /* JADX INFO: renamed from: b */
    ByteBuffer mo48175b(int i3);

    /* JADX INFO: renamed from: b */
    void mo48176b();

    /* JADX INFO: renamed from: c */
    void mo48177c(int i3);

    /* JADX INFO: renamed from: c */
    boolean mo48178c();

    /* JADX INFO: renamed from: d */
    int mo48179d();

    /* JADX INFO: renamed from: e */
    MediaFormat mo48180e();
}
