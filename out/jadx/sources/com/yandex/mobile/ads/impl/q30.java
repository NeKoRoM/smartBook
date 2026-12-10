package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import android.os.Parcel;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class q30 implements lw1 {

    /* JADX INFO: renamed from: a */
    private final C22520ts f157090a = new C22520ts();

    /* JADX INFO: renamed from: b */
    private final ow1 f157091b = new ow1();

    /* JADX INFO: renamed from: c */
    private final ArrayDeque f157092c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    private int f157093d;

    /* JADX INFO: renamed from: e */
    private boolean f157094e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q30$a */
    final class C22289a extends pw1 {
        C22289a() {
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC21504dw
        /* JADX INFO: renamed from: h */
        public final void mo135584h() {
            q30.this.m139942a(this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q30$b */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class C22290b implements kw1 {

        /* JADX INFO: renamed from: b */
        private final long f157096b;

        /* JADX INFO: renamed from: c */
        private final yf0<C22460ss> f157097c;

        public C22290b(long j3, yf0<C22460ss> yf0Var) {
            this.f157096b = j3;
            this.f157097c = yf0Var;
        }

        @Override // com.yandex.mobile.ads.impl.kw1
        /* JADX INFO: renamed from: a */
        public final int mo135110a() {
            return 1;
        }

        @Override // com.yandex.mobile.ads.impl.kw1
        /* JADX INFO: renamed from: a */
        public final int mo135111a(long j3) {
            return this.f157096b > j3 ? 0 : -1;
        }

        @Override // com.yandex.mobile.ads.impl.kw1
        /* JADX INFO: renamed from: a */
        public final long mo135112a(int i3) {
            if (i3 == 0) {
                return this.f157096b;
            }
            throw new IllegalArgumentException();
        }

        @Override // com.yandex.mobile.ads.impl.kw1
        /* JADX INFO: renamed from: b */
        public final List<C22460ss> mo135113b(long j3) {
            return j3 >= this.f157096b ? this.f157097c : yf0.m143224h();
        }
    }

    public q30() {
        for (int i3 = 0; i3 < 2; i3++) {
            this.f157092c.addFirst(new C22289a());
        }
        this.f157093d = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m139942a(pw1 pw1Var) {
        if (this.f157092c.size() >= 2) {
            throw new IllegalStateException();
        }
        if (this.f157092c.contains(pw1Var)) {
            throw new IllegalArgumentException();
        }
        pw1Var.mo134512b();
        this.f157092c.addFirst(pw1Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    @Nullable
    /* JADX INFO: renamed from: a */
    public final pw1 mo139944a() throws C21373bw {
        if (this.f157094e) {
            throw new IllegalStateException();
        }
        if (this.f157093d != 2 || this.f157092c.isEmpty()) {
            return null;
        }
        pw1 pw1Var = (pw1) this.f157092c.removeFirst();
        if (this.f157091b.m134519f()) {
            pw1Var.m134513b(4);
        } else {
            ow1 ow1Var = this.f157091b;
            long j3 = ow1Var.f151163f;
            C22520ts c22520ts = this.f157090a;
            ByteBuffer byteBuffer = ow1Var.f151161d;
            byteBuffer.getClass();
            byte[] bArrArray = byteBuffer.array();
            c22520ts.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.unmarshall(bArrArray, 0, bArrArray.length);
            parcelObtain.setDataPosition(0);
            Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
            parcelObtain.recycle();
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
            parcelableArrayList.getClass();
            pw1Var.m139912a(this.f157091b.f151163f, new C22290b(j3, C21677gk.m136727a(C22460ss.f158449t, parcelableArrayList)), 0L);
        }
        this.f157091b.mo134512b();
        this.f157093d = 0;
        return pw1Var;
    }

    @Override // com.yandex.mobile.ads.impl.lw1
    /* JADX INFO: renamed from: a */
    public final void mo134085a(long j3) {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    /* JADX INFO: renamed from: a */
    public final void mo139945a(ow1 ow1Var) throws C21373bw {
        if (this.f157094e) {
            throw new IllegalStateException();
        }
        if (this.f157093d != 1) {
            throw new IllegalStateException();
        }
        if (this.f157091b != ow1Var) {
            throw new IllegalArgumentException();
        }
        this.f157093d = 2;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    @Nullable
    /* JADX INFO: renamed from: b */
    public final ow1 mo139946b() throws C21373bw {
        if (this.f157094e) {
            throw new IllegalStateException();
        }
        if (this.f157093d != 0) {
            return null;
        }
        this.f157093d = 1;
        return this.f157091b;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    public final void flush() {
        if (this.f157094e) {
            throw new IllegalStateException();
        }
        this.f157091b.mo134512b();
        this.f157093d = 0;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    public final void release() {
        this.f157094e = true;
    }
}
