package com.applovin.impl;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.applovin.impl.p1 */
/* JADX INFO: loaded from: classes9.dex */
public interface InterfaceC4817p1 {

    /* JADX INFO: renamed from: a */
    public static final ByteBuffer f57330a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: com.applovin.impl.p1$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a {

        /* JADX INFO: renamed from: e */
        public static final a f57331e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a */
        public final int f57332a;

        /* JADX INFO: renamed from: b */
        public final int f57333b;

        /* JADX INFO: renamed from: c */
        public final int f57334c;

        /* JADX INFO: renamed from: d */
        public final int f57335d;

        public a(int i3, int i4, int i5) {
            this.f57332a = i3;
            this.f57333b = i4;
            this.f57334c = i5;
            this.f57335d = AbstractC5288xp.m53994g(i5) ? AbstractC5288xp.m53958b(i5, i4) : -1;
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f57332a + ", channelCount=" + this.f57333b + ", encoding=" + this.f57334c + ']';
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.p1$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class b extends Exception {
        public b(a aVar) {
            super("Unhandled format: " + aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    a mo50579a(a aVar);

    /* JADX INFO: renamed from: a */
    void mo46220a(ByteBuffer byteBuffer);

    /* JADX INFO: renamed from: b */
    void mo50581b();

    /* JADX INFO: renamed from: c */
    boolean mo50583c();

    /* JADX INFO: renamed from: d */
    ByteBuffer mo50584d();

    /* JADX INFO: renamed from: e */
    void mo50585e();

    /* JADX INFO: renamed from: f */
    boolean mo46223f();

    void reset();
}
