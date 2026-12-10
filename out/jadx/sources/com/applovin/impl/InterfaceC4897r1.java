package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.r1 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC4897r1 {

    /* JADX INFO: renamed from: com.applovin.impl.r1$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a extends Exception {

        /* JADX INFO: renamed from: a */
        public final C4318e9 f57646a;

        public a(String str, C4318e9 c4318e9) {
            super(str);
            this.f57646a = c4318e9;
        }

        public a(Throwable th, C4318e9 c4318e9) {
            super(th);
            this.f57646a = c4318e9;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.r1$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class b extends Exception {

        /* JADX INFO: renamed from: a */
        public final int f57647a;

        /* JADX INFO: renamed from: b */
        public final boolean f57648b;

        /* JADX INFO: renamed from: c */
        public final C4318e9 f57649c;

        public b(int i3, int i4, int i5, int i6, C4318e9 c4318e9, boolean z2, Exception exc) {
            StringBuilder sb = new StringBuilder();
            sb.append("AudioTrack init failed ");
            sb.append(i3);
            sb.append(" ");
            sb.append("Config(");
            sb.append(i4);
            sb.append(", ");
            sb.append(i5);
            sb.append(", ");
            sb.append(i6);
            sb.append(")");
            sb.append(z2 ? " (recoverable)" : "");
            super(sb.toString(), exc);
            this.f57647a = i3;
            this.f57648b = z2;
            this.f57649c = c4318e9;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.r1$c */
    /* JADX INFO: loaded from: classes.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo48507a();

        /* JADX INFO: renamed from: a */
        void mo48508a(int i3, long j3, long j4);

        /* JADX INFO: renamed from: a */
        void mo48509a(long j3);

        /* JADX INFO: renamed from: a */
        void mo48510a(Exception exc);

        /* JADX INFO: renamed from: a */
        void mo48511a(boolean z2);

        /* JADX INFO: renamed from: b */
        void mo48512b();

        /* JADX INFO: renamed from: b */
        void mo48513b(long j3);
    }

    /* JADX INFO: renamed from: com.applovin.impl.r1$d */
    public static final class d extends Exception {

        /* JADX INFO: renamed from: a */
        public final long f57650a;

        /* JADX INFO: renamed from: b */
        public final long f57651b;

        public d(long j3, long j4) {
            super("Unexpected audio track timestamp discontinuity: expected " + j4 + ", got " + j3);
            this.f57650a = j3;
            this.f57651b = j4;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.r1$e */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class e extends Exception {

        /* JADX INFO: renamed from: a */
        public final int f57652a;

        /* JADX INFO: renamed from: b */
        public final boolean f57653b;

        /* JADX INFO: renamed from: c */
        public final C4318e9 f57654c;

        public e(int i3, C4318e9 c4318e9, boolean z2) {
            super("AudioTrack write failed: " + i3);
            this.f57653b = z2;
            this.f57652a = i3;
            this.f57654c = c4318e9;
        }
    }

    /* JADX INFO: renamed from: a */
    long mo51077a(boolean z2);

    /* JADX INFO: renamed from: a */
    C4833ph mo51078a();

    /* JADX INFO: renamed from: a */
    void mo51079a(float f3);

    /* JADX INFO: renamed from: a */
    void mo51080a(int i3);

    /* JADX INFO: renamed from: a */
    void mo51081a(C4318e9 c4318e9, int i3, int[] iArr);

    /* JADX INFO: renamed from: a */
    void mo51082a(C4568l1 c4568l1);

    /* JADX INFO: renamed from: a */
    void mo51083a(C4833ph c4833ph);

    /* JADX INFO: renamed from: a */
    void mo51084a(c cVar);

    /* JADX INFO: renamed from: a */
    void mo51085a(C5190v1 c5190v1);

    /* JADX INFO: renamed from: a */
    boolean mo51086a(C4318e9 c4318e9);

    /* JADX INFO: renamed from: a */
    boolean mo51087a(ByteBuffer byteBuffer, long j3, int i3);

    /* JADX INFO: renamed from: b */
    int mo51088b(C4318e9 c4318e9);

    /* JADX INFO: renamed from: b */
    void mo51089b();

    /* JADX INFO: renamed from: b */
    void mo51090b(boolean z2);

    /* JADX INFO: renamed from: c */
    boolean mo51091c();

    /* JADX INFO: renamed from: d */
    void mo51092d();

    /* JADX INFO: renamed from: e */
    void mo51093e();

    /* JADX INFO: renamed from: f */
    void mo51094f();

    /* JADX INFO: renamed from: g */
    boolean mo51095g();

    /* JADX INFO: renamed from: h */
    void mo51096h();

    /* JADX INFO: renamed from: i */
    void mo51097i();

    /* JADX INFO: renamed from: j */
    void mo51098j();

    void pause();

    void reset();
}
