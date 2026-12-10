package com.yandex.mobile.ads.impl;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes11.dex */
public interface pq0 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pq0$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C22262a {

        /* JADX INFO: renamed from: a */
        public final tq0 f156823a;

        /* JADX INFO: renamed from: b */
        public final MediaFormat f156824b;

        /* JADX INFO: renamed from: c */
        public final k80 f156825c;

        /* JADX INFO: renamed from: d */
        @Nullable
        public final Surface f156826d;

        /* JADX INFO: renamed from: e */
        @Nullable
        public final MediaCrypto f156827e;

        private C22262a(tq0 tq0Var, MediaFormat mediaFormat, k80 k80Var, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto) {
            this.f156823a = tq0Var;
            this.f156824b = mediaFormat;
            this.f156825c = k80Var;
            this.f156826d = surface;
            this.f156827e = mediaCrypto;
        }

        /* JADX INFO: renamed from: a */
        public static C22262a m139853a(tq0 tq0Var, MediaFormat mediaFormat, k80 k80Var, @Nullable MediaCrypto mediaCrypto) {
            return new C22262a(tq0Var, mediaFormat, k80Var, null, mediaCrypto);
        }

        /* JADX INFO: renamed from: a */
        public static C22262a m139854a(tq0 tq0Var, MediaFormat mediaFormat, k80 k80Var, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto) {
            return new C22262a(tq0Var, mediaFormat, k80Var, surface, mediaCrypto);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pq0$b */
    /* JADX INFO: loaded from: classes10.dex */
    public interface InterfaceC22263b {
        /* JADX INFO: renamed from: a */
        pq0 mo138199a(C22262a c22262a) throws IOException;
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pq0$c */
    /* JADX INFO: loaded from: classes.dex */
    public interface InterfaceC22264c {
        /* JADX INFO: renamed from: a */
        void mo135949a(long j3);
    }

    /* JADX INFO: renamed from: a */
    int mo138182a(MediaCodec.BufferInfo bufferInfo);

    /* JADX INFO: renamed from: a */
    MediaFormat mo138183a();

    /* JADX INFO: renamed from: a */
    void mo138184a(int i3);

    /* JADX INFO: renamed from: a */
    void mo138185a(int i3, int i4, long j3, int i5);

    @RequiresApi
    /* JADX INFO: renamed from: a */
    void mo138186a(int i3, long j3);

    /* JADX INFO: renamed from: a */
    void mo138187a(int i3, C22405rs c22405rs, long j3);

    @RequiresApi
    /* JADX INFO: renamed from: a */
    void mo138188a(Bundle bundle);

    @RequiresApi
    /* JADX INFO: renamed from: a */
    void mo138189a(Surface surface);

    @RequiresApi
    /* JADX INFO: renamed from: a */
    void mo138190a(InterfaceC22264c interfaceC22264c, Handler handler);

    /* JADX INFO: renamed from: a */
    void mo138191a(boolean z2, int i3);

    /* JADX INFO: renamed from: b */
    int mo138192b();

    @Nullable
    /* JADX INFO: renamed from: b */
    ByteBuffer mo138193b(int i3);

    @Nullable
    /* JADX INFO: renamed from: c */
    ByteBuffer mo138194c(int i3);

    void flush();

    void release();
}
