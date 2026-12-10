package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zf */
/* JADX INFO: loaded from: classes11.dex */
public interface InterfaceC22887zf {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zf$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a extends Exception {

        /* JADX INFO: renamed from: b */
        public final k80 f161872b;

        public a(InterfaceC22755xf.b bVar, k80 k80Var) {
            super(bVar);
            this.f161872b = k80Var;
        }

        public a(String str, k80 k80Var) {
            super(str);
            this.f161872b = k80Var;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zf$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class b extends Exception {

        /* JADX INFO: renamed from: b */
        public final int f161873b;

        /* JADX INFO: renamed from: c */
        public final boolean f161874c;

        /* JADX INFO: renamed from: d */
        public final k80 f161875d;

        public b(int i3, int i4, int i5, int i6, k80 k80Var, boolean z2, @Nullable RuntimeException runtimeException) {
            StringBuilder sb = new StringBuilder("AudioTrack init failed ");
            sb.append(i3);
            sb.append(" Config(");
            sb.append(i4);
            sb.append(", ");
            sb.append(i5);
            sb.append(", ");
            sb.append(i6);
            sb.append(")");
            sb.append(z2 ? " (recoverable)" : "");
            super(sb.toString(), runtimeException);
            this.f161873b = i3;
            this.f161874c = z2;
            this.f161875d = k80Var;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zf$c */
    public interface c {
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zf$d */
    public static final class d extends Exception {
        public d(long j3, long j4) {
            super("Unexpected audio track timestamp discontinuity: expected " + j4 + ", got " + j3);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zf$e */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class e extends Exception {

        /* JADX INFO: renamed from: b */
        public final int f161876b;

        /* JADX INFO: renamed from: c */
        public final boolean f161877c;

        /* JADX INFO: renamed from: d */
        public final k80 f161878d;

        public e(int i3, k80 k80Var, boolean z2) {
            super(C22550uc.m141386a("AudioTrack write failed: ", i3));
            this.f161877c = z2;
            this.f161876b = i3;
            this.f161878d = k80Var;
        }
    }

    /* JADX INFO: renamed from: a */
    long mo140533a(boolean z2);

    /* JADX INFO: renamed from: a */
    void mo140534a(int i3);

    /* JADX INFO: renamed from: a */
    void mo140535a(ac1 ac1Var);

    /* JADX INFO: renamed from: a */
    void mo140536a(k80 k80Var, @Nullable int[] iArr) throws a;

    /* JADX INFO: renamed from: a */
    void mo140537a(@Nullable lc1 lc1Var);

    /* JADX INFO: renamed from: a */
    void mo140538a(C22068mg c22068mg);

    /* JADX INFO: renamed from: a */
    void mo140539a(C22443sf c22443sf);

    /* JADX INFO: renamed from: a */
    boolean mo140541a();

    /* JADX INFO: renamed from: a */
    boolean mo140542a(k80 k80Var);

    /* JADX INFO: renamed from: a */
    boolean mo140543a(ByteBuffer byteBuffer, long j3, int i3) throws b, e;

    /* JADX INFO: renamed from: b */
    int mo140544b(k80 k80Var);

    /* JADX INFO: renamed from: b */
    void mo140545b();

    /* JADX INFO: renamed from: b */
    void mo140546b(boolean z2);

    /* JADX INFO: renamed from: c */
    void mo140547c();

    /* JADX INFO: renamed from: d */
    void mo140548d() throws e;

    /* JADX INFO: renamed from: e */
    boolean mo140549e();

    /* JADX INFO: renamed from: f */
    void mo140550f();

    void flush();

    /* JADX INFO: renamed from: g */
    void mo140551g();

    ac1 getPlaybackParameters();

    void pause();

    void play();

    void setVolume(float f3);
}
