package com.monetization.ads.exo.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.monetization.ads.exo.scheduler.Requirements;
import com.yandex.mobile.ads.impl.C22910zw;
import com.yandex.mobile.ads.impl.fk1;
import com.yandex.mobile.ads.impl.ob2;
import com.yandex.mobile.ads.impl.oo0;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.w00;
import com.yandex.mobile.ads.impl.wc2;
import com.yandex.mobile.ads.impl.x00;
import com.yandex.mobile.ads.impl.y00;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.monetization.ads.exo.offline.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C17654c {

    /* JADX INFO: renamed from: h */
    public static final Requirements f127645h = new Requirements(1);

    /* JADX INFO: renamed from: a */
    private final b f127646a;

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArraySet<c> f127647b;

    /* JADX INFO: renamed from: c */
    private int f127648c;

    /* JADX INFO: renamed from: d */
    private boolean f127649d;

    /* JADX INFO: renamed from: e */
    private int f127650e;

    /* JADX INFO: renamed from: f */
    private boolean f127651f;

    /* JADX INFO: renamed from: g */
    private List<C17653b> f127652g;

    /* JADX INFO: renamed from: com.monetization.ads.exo.offline.c$a */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final C17653b f127653a;

        /* JADX INFO: renamed from: b */
        public final boolean f127654b;

        /* JADX INFO: renamed from: c */
        public final List<C17653b> f127655c;

        public a(C17653b c17653b, boolean z2, ArrayList arrayList, @Nullable Exception exc) {
            this.f127653a = c17653b;
            this.f127654b = z2;
            this.f127655c = arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.monetization.ads.exo.offline.c$b */
    /* JADX INFO: loaded from: classes8.dex */
    static final class b extends Handler {

        /* JADX INFO: renamed from: a */
        private final HandlerThread f127656a;

        /* JADX INFO: renamed from: b */
        private final wc2 f127657b;

        /* JADX INFO: renamed from: c */
        private final y00 f127658c;

        /* JADX INFO: renamed from: d */
        private final Handler f127659d;

        /* JADX INFO: renamed from: e */
        private final ArrayList<C17653b> f127660e;

        /* JADX INFO: renamed from: f */
        private final HashMap<String, d> f127661f;

        /* JADX INFO: renamed from: g */
        private int f127662g;

        /* JADX INFO: renamed from: h */
        private boolean f127663h;

        /* JADX INFO: renamed from: i */
        private int f127664i;

        /* JADX INFO: renamed from: j */
        private int f127665j;

        /* JADX INFO: renamed from: k */
        private int f127666k;

        public b(HandlerThread handlerThread, C17652a c17652a, C22910zw c22910zw, Handler handler, boolean z2) {
            super(handlerThread.getLooper());
            this.f127656a = handlerThread;
            this.f127657b = c17652a;
            this.f127658c = c22910zw;
            this.f127659d = handler;
            this.f127664i = 3;
            this.f127665j = 5;
            this.f127663h = z2;
            this.f127660e = new ArrayList<>();
            this.f127661f = new HashMap<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static int m116313a(C17653b c17653b, C17653b c17653b2) {
            long j3 = c17653b.f127639c;
            long j4 = c17653b2.f127639c;
            int i3 = u12.f159069a;
            if (j3 < j4) {
                return -1;
            }
            return j3 == j4 ? 0 : 1;
        }

        /* JADX INFO: renamed from: a */
        private int m116314a(String str) {
            for (int i3 = 0; i3 < this.f127660e.size(); i3++) {
                if (this.f127660e.get(i3).f127637a.f127613b.equals(str)) {
                    return i3;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: a */
        private C17653b m116315a(C17653b c17653b) {
            int i3 = c17653b.f127638b;
            if (i3 == 3 || i3 == 4) {
                throw new IllegalStateException();
            }
            int iM116314a = m116314a(c17653b.f127637a.f127613b);
            if (iM116314a == -1) {
                this.f127660e.add(c17653b);
                Collections.sort(this.f127660e, new C17661j());
            } else {
                boolean z2 = c17653b.f127639c != this.f127660e.get(iM116314a).f127639c;
                this.f127660e.set(iM116314a, c17653b);
                if (z2) {
                    Collections.sort(this.f127660e, new C17661j());
                }
            }
            try {
                ((C17652a) this.f127657b).m116295a(c17653b);
            } catch (IOException e3) {
                oo0.m139502a("DownloadManager", "Failed to update index.", e3);
            }
            this.f127659d.obtainMessage(2, new a(c17653b, false, new ArrayList(this.f127660e), null)).sendToTarget();
            return c17653b;
        }

        /* JADX INFO: renamed from: a */
        private C17653b m116316a(C17653b c17653b, int i3, int i4) {
            if (i3 == 3 || i3 == 4) {
                throw new IllegalStateException();
            }
            return m116315a(new C17653b(c17653b.f127637a, i3, c17653b.f127639c, System.currentTimeMillis(), c17653b.f127641e, i4, 0, c17653b.f127644h));
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        private C17653b m116317a(String str, boolean z2) {
            int iM116314a = m116314a(str);
            if (iM116314a != -1) {
                return this.f127660e.get(iM116314a);
            }
            if (!z2) {
                return null;
            }
            try {
                return ((C17652a) this.f127657b).m116296b(str);
            } catch (IOException e3) {
                oo0.m139502a("DownloadManager", "Failed to load download: " + str, e3);
                return null;
            }
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0053 A[LOOP:1: B:19:0x004b->B:21:0x0053, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:25:0x008a A[LOOP:2: B:23:0x0084->B:25:0x008a, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:34:0x00df A[LOOP:3: B:32:0x00d7->B:34:0x00df, LOOP_END] */
        /* JADX INFO: renamed from: a */
        private void m116318a() {
            int i3;
            int i4;
            ArrayList arrayList;
            int i5;
            ArrayList arrayList2 = new ArrayList();
            try {
                try {
                    w00 w00VarM116292a = ((C17652a) this.f127657b).m116292a(3, 4);
                    while (true) {
                        try {
                            C17652a.a aVar = (C17652a.a) w00VarM116292a;
                            if (!aVar.m116301a(aVar.m116302b() + 1)) {
                                break;
                            } else {
                                arrayList2.add(((C17652a.a) w00VarM116292a).m116300a());
                            }
                            for (i3 = 0; i3 < this.f127660e.size(); i3++) {
                                ArrayList<C17653b> arrayList3 = this.f127660e;
                                C17653b c17653b = arrayList3.get(i3);
                                arrayList3.set(i3, new C17653b(c17653b.f127637a, 5, c17653b.f127639c, System.currentTimeMillis(), c17653b.f127641e, 0, 0, c17653b.f127644h));
                            }
                            for (i4 = 0; i4 < arrayList2.size(); i4++) {
                                ArrayList<C17653b> arrayList4 = this.f127660e;
                                C17653b c17653b2 = (C17653b) arrayList2.get(i4);
                                arrayList4.add(new C17653b(c17653b2.f127637a, 5, c17653b2.f127639c, System.currentTimeMillis(), c17653b2.f127641e, 0, 0, c17653b2.f127644h));
                            }
                            Collections.sort(this.f127660e, new C17661j());
                            ((C17652a) this.f127657b).m116298c();
                            arrayList = new ArrayList(this.f127660e);
                            for (i5 = 0; i5 < this.f127660e.size(); i5++) {
                                this.f127659d.obtainMessage(2, new a(this.f127660e.get(i5), false, arrayList, null)).sendToTarget();
                            }
                            m116321b();
                        } catch (Throwable th) {
                            try {
                                ((C17652a.a) w00VarM116292a).close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                        oo0.m139503b("DownloadManager", "Failed to load downloads.");
                    }
                    ((C17652a.a) w00VarM116292a).close();
                } catch (IOException unused) {
                    oo0.m139503b("DownloadManager", "Failed to load downloads.");
                }
                ((C17652a) this.f127657b).m116298c();
            } catch (IOException e3) {
                oo0.m139502a("DownloadManager", "Failed to update index.", e3);
            }
            while (i3 < this.f127660e.size()) {
                ArrayList<C17653b> arrayList5 = this.f127660e;
                C17653b c17653b3 = arrayList5.get(i3);
                arrayList5.set(i3, new C17653b(c17653b3.f127637a, 5, c17653b3.f127639c, System.currentTimeMillis(), c17653b3.f127641e, 0, 0, c17653b3.f127644h));
            }
            while (i4 < arrayList2.size()) {
                ArrayList<C17653b> arrayList6 = this.f127660e;
                C17653b c17653b4 = (C17653b) arrayList2.get(i4);
                arrayList6.add(new C17653b(c17653b4.f127637a, 5, c17653b4.f127639c, System.currentTimeMillis(), c17653b4.f127641e, 0, 0, c17653b4.f127644h));
            }
            Collections.sort(this.f127660e, new C17661j());
            arrayList = new ArrayList(this.f127660e);
            while (i5 < this.f127660e.size()) {
                this.f127659d.obtainMessage(2, new a(this.f127660e.get(i5), false, arrayList, null)).sendToTarget();
            }
            m116321b();
        }

        /* JADX INFO: renamed from: a */
        private void m116319a(C17653b c17653b, int i3) {
            if (i3 == 0) {
                if (c17653b.f127638b == 1) {
                    m116316a(c17653b, 0, 0);
                }
            } else if (i3 != c17653b.f127642f) {
                int i4 = c17653b.f127638b;
                if (i4 == 0 || i4 == 2) {
                    i4 = 1;
                }
                m116315a(new C17653b(c17653b.f127637a, i4, c17653b.f127639c, System.currentTimeMillis(), c17653b.f127641e, i3, 0, c17653b.f127644h));
            }
        }

        /* JADX INFO: renamed from: b */
        private void m116321b() {
            int i3 = 0;
            for (int i4 = 0; i4 < this.f127660e.size(); i4++) {
                C17653b c17653b = this.f127660e.get(i4);
                d dVar = this.f127661f.get(c17653b.f127637a.f127613b);
                int i5 = c17653b.f127638b;
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 == 2) {
                            dVar.getClass();
                            if (dVar.f127670e) {
                                throw new IllegalStateException();
                            }
                            if (this.f127663h || this.f127662g != 0 || i3 >= this.f127664i) {
                                m116316a(c17653b, 0, 0);
                                dVar.m116328a(false);
                            }
                        } else {
                            if (i5 != 5 && i5 != 7) {
                                throw new IllegalStateException();
                            }
                            if (dVar == null) {
                                d dVar2 = new d(c17653b.f127637a, ((C22910zw) this.f127658c).m143632a(c17653b.f127637a), c17653b.f127644h, true, this.f127665j, this);
                                this.f127661f.put(c17653b.f127637a.f127613b, dVar2);
                                dVar2.start();
                            } else if (!dVar.f127670e) {
                                dVar.m116328a(false);
                            }
                        }
                    } else if (dVar != null) {
                        if (dVar.f127670e) {
                            throw new IllegalStateException();
                        }
                        dVar.m116328a(false);
                    }
                } else if (dVar != null) {
                    if (dVar.f127670e) {
                        throw new IllegalStateException();
                    }
                    dVar.m116328a(false);
                } else if (this.f127663h || this.f127662g != 0 || this.f127666k >= this.f127664i) {
                    dVar = null;
                } else {
                    C17653b c17653bM116316a = m116316a(c17653b, 2, 0);
                    dVar = new d(c17653bM116316a.f127637a, ((C22910zw) this.f127658c).m143632a(c17653bM116316a.f127637a), c17653bM116316a.f127644h, false, this.f127665j, this);
                    this.f127661f.put(c17653bM116316a.f127637a.f127613b, dVar);
                    int i6 = this.f127666k;
                    this.f127666k = i6 + 1;
                    if (i6 == 0) {
                        sendEmptyMessageDelayed(11, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                    }
                    dVar.start();
                }
                if (dVar != null && !dVar.f127670e) {
                    i3++;
                }
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            w00 w00VarM116292a = null;
            i = 0;
            int i3 = 0;
            switch (message.what) {
                case 0:
                    this.f127662g = message.arg1;
                    try {
                        ((C17652a) this.f127657b).m116297b();
                        w00VarM116292a = ((C17652a) this.f127657b).m116292a(0, 1, 2, 5, 7);
                        while (true) {
                            C17652a.a aVar = (C17652a.a) w00VarM116292a;
                            if (!aVar.m116301a(aVar.m116302b() + 1)) {
                                this.f127659d.obtainMessage(0, new ArrayList(this.f127660e)).sendToTarget();
                                m116321b();
                                i3 = 1;
                                this.f127659d.obtainMessage(1, i3, this.f127661f.size()).sendToTarget();
                                return;
                            }
                            this.f127660e.add(((C17652a.a) w00VarM116292a).m116300a());
                        }
                    } catch (IOException e3) {
                        oo0.m139502a("DownloadManager", "Failed to load index.", e3);
                        this.f127660e.clear();
                    } finally {
                        u12.m141297a((Closeable) w00VarM116292a);
                    }
                    break;
                case 1:
                    this.f127663h = message.arg1 != 0;
                    m116321b();
                    i3 = 1;
                    this.f127659d.obtainMessage(1, i3, this.f127661f.size()).sendToTarget();
                    return;
                case 2:
                    this.f127662g = message.arg1;
                    m116321b();
                    i3 = 1;
                    this.f127659d.obtainMessage(1, i3, this.f127661f.size()).sendToTarget();
                    return;
                case 3:
                    String str = (String) message.obj;
                    int i4 = message.arg1;
                    if (str != null) {
                        C17653b c17653bM116317a = m116317a(str, false);
                        if (c17653bM116317a != null) {
                            m116319a(c17653bM116317a, i4);
                        } else {
                            try {
                                ((C17652a) this.f127657b).m116294a(i4, str);
                            } catch (IOException e4) {
                                oo0.m139502a("DownloadManager", "Failed to set manual stop reason: ".concat(str), e4);
                            }
                        }
                        break;
                    } else {
                        for (int i5 = 0; i5 < this.f127660e.size(); i5++) {
                            m116319a(this.f127660e.get(i5), i4);
                        }
                        try {
                            ((C17652a) this.f127657b).m116293a(i4);
                        } catch (IOException e5) {
                            oo0.m139502a("DownloadManager", "Failed to set manual stop reason", e5);
                        }
                        break;
                    }
                    m116321b();
                    i3 = 1;
                    this.f127659d.obtainMessage(1, i3, this.f127661f.size()).sendToTarget();
                    return;
                case 4:
                    this.f127664i = message.arg1;
                    m116321b();
                    i3 = 1;
                    this.f127659d.obtainMessage(1, i3, this.f127661f.size()).sendToTarget();
                    return;
                case 5:
                    this.f127665j = message.arg1;
                    i3 = 1;
                    this.f127659d.obtainMessage(1, i3, this.f127661f.size()).sendToTarget();
                    return;
                case 6:
                    DownloadRequest downloadRequest = (DownloadRequest) message.obj;
                    int i6 = message.arg1;
                    C17653b c17653bM116317a2 = m116317a(downloadRequest.f127613b, true);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (c17653bM116317a2 != null) {
                        int i7 = c17653bM116317a2.f127638b;
                        long j3 = (i7 == 5 || i7 == 3 || i7 == 4) ? jCurrentTimeMillis : c17653bM116317a2.f127639c;
                        m116315a(new C17653b(c17653bM116317a2.f127637a.m116277a(downloadRequest), (i7 == 5 || i7 == 7) ? 7 : i6 != 0 ? 1 : 0, j3, jCurrentTimeMillis, -1L, i6, 0, new x00()));
                    } else {
                        m116315a(new C17653b(downloadRequest, i6 != 0 ? 1 : 0, jCurrentTimeMillis, jCurrentTimeMillis, -1L, i6, 0, new x00()));
                    }
                    m116321b();
                    i3 = 1;
                    this.f127659d.obtainMessage(1, i3, this.f127661f.size()).sendToTarget();
                    return;
                case 7:
                    String str2 = (String) message.obj;
                    C17653b c17653bM116317a3 = m116317a(str2, true);
                    if (c17653bM116317a3 == null) {
                        oo0.m139503b("DownloadManager", "Failed to remove nonexistent download: " + str2);
                    } else {
                        m116316a(c17653bM116317a3, 5, 0);
                        m116321b();
                    }
                    i3 = 1;
                    this.f127659d.obtainMessage(1, i3, this.f127661f.size()).sendToTarget();
                    return;
                case 8:
                    m116318a();
                    i3 = 1;
                    this.f127659d.obtainMessage(1, i3, this.f127661f.size()).sendToTarget();
                    return;
                case 9:
                    d dVar = (d) message.obj;
                    String str3 = dVar.f127667b.f127613b;
                    this.f127661f.remove(str3);
                    boolean z2 = dVar.f127670e;
                    if (!z2) {
                        int i8 = this.f127666k - 1;
                        this.f127666k = i8;
                        if (i8 == 0) {
                            removeMessages(11);
                        }
                    }
                    if (!dVar.f127673h) {
                        Exception exc = dVar.f127674i;
                        if (exc != null) {
                            oo0.m139502a("DownloadManager", "Task failed: " + dVar.f127667b + ", " + z2, exc);
                        }
                        C17653b c17653bM116317a4 = m116317a(str3, false);
                        c17653bM116317a4.getClass();
                        int i9 = c17653bM116317a4.f127638b;
                        if (i9 != 2) {
                            if (i9 != 5 && i9 != 7) {
                                throw new IllegalStateException();
                            }
                            if (!z2) {
                                throw new IllegalStateException();
                            }
                            if (i9 == 7) {
                                int i10 = c17653bM116317a4.f127642f;
                                m116316a(c17653bM116317a4, i10 == 0 ? 0 : 1, i10);
                                m116321b();
                            } else {
                                this.f127660e.remove(m116314a(c17653bM116317a4.f127637a.f127613b));
                                try {
                                    ((C17652a) this.f127657b).m116299c(c17653bM116317a4.f127637a.f127613b);
                                } catch (IOException unused) {
                                    oo0.m139503b("DownloadManager", "Failed to remove from database");
                                }
                                this.f127659d.obtainMessage(2, new a(c17653bM116317a4, true, new ArrayList(this.f127660e), null)).sendToTarget();
                            }
                        } else {
                            if (z2) {
                                throw new IllegalStateException();
                            }
                            C17653b c17653b = new C17653b(c17653bM116317a4.f127637a, exc == null ? 3 : 4, c17653bM116317a4.f127639c, System.currentTimeMillis(), c17653bM116317a4.f127641e, c17653bM116317a4.f127642f, exc == null ? 0 : 1, c17653bM116317a4.f127644h);
                            this.f127660e.remove(m116314a(c17653b.f127637a.f127613b));
                            try {
                                ((C17652a) this.f127657b).m116295a(c17653b);
                            } catch (IOException e6) {
                                oo0.m139502a("DownloadManager", "Failed to update index.", e6);
                            }
                            this.f127659d.obtainMessage(2, new a(c17653b, false, new ArrayList(this.f127660e), exc)).sendToTarget();
                        }
                        m116321b();
                        break;
                    } else {
                        m116321b();
                    }
                    this.f127659d.obtainMessage(1, i3, this.f127661f.size()).sendToTarget();
                    return;
                case 10:
                    d dVar2 = (d) message.obj;
                    int i11 = message.arg1;
                    int i12 = message.arg2;
                    int i13 = u12.f159069a;
                    long j4 = ((((long) i11) & 4294967295L) << 32) | (4294967295L & ((long) i12));
                    C17653b c17653bM116317a5 = m116317a(dVar2.f127667b.f127613b, false);
                    c17653bM116317a5.getClass();
                    if (j4 == c17653bM116317a5.f127641e || j4 == -1) {
                        return;
                    }
                    m116315a(new C17653b(c17653bM116317a5.f127637a, c17653bM116317a5.f127638b, c17653bM116317a5.f127639c, System.currentTimeMillis(), j4, c17653bM116317a5.f127642f, c17653bM116317a5.f127643g, c17653bM116317a5.f127644h));
                    return;
                case 11:
                    for (int i14 = 0; i14 < this.f127660e.size(); i14++) {
                        C17653b c17653b2 = this.f127660e.get(i14);
                        if (c17653b2.f127638b == 2) {
                            try {
                                ((C17652a) this.f127657b).m116295a(c17653b2);
                            } catch (IOException e7) {
                                oo0.m139502a("DownloadManager", "Failed to update index.", e7);
                            }
                        }
                    }
                    sendEmptyMessageDelayed(11, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                    return;
                case 12:
                    Iterator<d> it = this.f127661f.values().iterator();
                    while (it.hasNext()) {
                        it.next().m116328a(true);
                    }
                    try {
                        ((C17652a) this.f127657b).m116297b();
                        break;
                    } catch (IOException e8) {
                        oo0.m139502a("DownloadManager", "Failed to update index.", e8);
                    }
                    this.f127660e.clear();
                    this.f127656a.quit();
                    synchronized (this) {
                        notifyAll();
                        break;
                    }
                    return;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.offline.c$c */
    /* JADX INFO: loaded from: classes12.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo116322a(C17654c c17654c, C17653b c17653b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.monetization.ads.exo.offline.c$d */
    /* JADX INFO: loaded from: classes14.dex */
    static class d extends Thread implements InterfaceC17655d.a {

        /* JADX INFO: renamed from: b */
        private final DownloadRequest f127667b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC17655d f127668c;

        /* JADX INFO: renamed from: d */
        private final x00 f127669d;

        /* JADX INFO: renamed from: e */
        private final boolean f127670e;

        /* JADX INFO: renamed from: f */
        private final int f127671f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private volatile b f127672g;

        /* JADX INFO: renamed from: h */
        private volatile boolean f127673h;

        /* JADX INFO: renamed from: i */
        @Nullable
        private Exception f127674i;

        /* JADX INFO: renamed from: j */
        private long f127675j;

        private d(DownloadRequest downloadRequest, InterfaceC17655d interfaceC17655d, x00 x00Var, boolean z2, int i3, b bVar) {
            this.f127667b = downloadRequest;
            this.f127668c = interfaceC17655d;
            this.f127669d = x00Var;
            this.f127670e = z2;
            this.f127671f = i3;
            this.f127672g = bVar;
            this.f127675j = -1L;
        }

        /* JADX INFO: renamed from: a */
        public final void m116327a(long j3, long j4, float f3) {
            this.f127669d.f160707a = j4;
            this.f127669d.f160708b = f3;
            if (j3 != this.f127675j) {
                this.f127675j = j3;
                b bVar = this.f127672g;
                if (bVar != null) {
                    bVar.obtainMessage(10, (int) (j3 >> 32), (int) j3, this).sendToTarget();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m116328a(boolean z2) {
            if (z2) {
                this.f127672g = null;
            }
            if (this.f127673h) {
                return;
            }
            this.f127673h = true;
            this.f127668c.cancel();
            interrupt();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                if (this.f127670e) {
                    this.f127668c.remove();
                } else {
                    long j3 = -1;
                    int i3 = 0;
                    while (!this.f127673h) {
                        try {
                            this.f127668c.mo116329a(this);
                            break;
                        } catch (IOException e3) {
                            if (!this.f127673h) {
                                long j4 = this.f127669d.f160707a;
                                if (j4 != j3) {
                                    j3 = j4;
                                    i3 = 0;
                                }
                                int i4 = i3 + 1;
                                if (i4 > this.f127671f) {
                                    throw e3;
                                }
                                Thread.sleep(Math.min(i3 * 1000, 5000));
                                i3 = i4;
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception e4) {
                this.f127674i = e4;
            }
            b bVar = this.f127672g;
            if (bVar != null) {
                bVar.obtainMessage(9, this).sendToTarget();
            }
        }
    }

    public C17654c(Context context, C17652a c17652a, C22910zw c22910zw) {
        context.getApplicationContext();
        this.f127649d = true;
        this.f127652g = Collections.emptyList();
        this.f127647b = new CopyOnWriteArraySet<>();
        Handler handlerM141311b = u12.m141311b(new Handler.Callback() { // from class: com.monetization.ads.exo.offline.h
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f127684b.m116305a(message);
            }
        });
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadManager");
        handlerThread.start();
        b bVar = new b(handlerThread, c17652a, c22910zw, handlerM141311b, this.f127649d);
        this.f127646a = bVar;
        int iM136214a = new fk1(context, new fk1.InterfaceC21616b() { // from class: com.monetization.ads.exo.offline.i
            @Override // com.yandex.mobile.ads.impl.fk1.InterfaceC21616b
            /* JADX INFO: renamed from: a */
            public final void mo116335a(fk1 fk1Var, int i3) {
                this.f127685a.m116304a(fk1Var, i3);
            }
        }).m136214a();
        this.f127650e = iM136214a;
        this.f127648c = 1;
        bVar.obtainMessage(0, iM136214a, 0).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m116304a(fk1 fk1Var, int i3) {
        fk1Var.getClass();
        if (this.f127650e != i3) {
            this.f127650e = i3;
            this.f127648c++;
            this.f127646a.obtainMessage(2, i3, 0).sendToTarget();
        }
        boolean zM116306b = m116306b();
        Iterator<c> it = this.f127647b.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        if (zM116306b) {
            Iterator<c> it2 = this.f127647b.iterator();
            while (it2.hasNext()) {
                it2.next().getClass();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m116305a(Message message) {
        int i3 = message.what;
        if (i3 == 0) {
            this.f127652g = Collections.unmodifiableList((List) message.obj);
            boolean zM116306b = m116306b();
            Iterator<c> it = this.f127647b.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
            if (zM116306b) {
                Iterator<c> it2 = this.f127647b.iterator();
                while (it2.hasNext()) {
                    it2.next().getClass();
                }
            }
        } else if (i3 == 1) {
            int i4 = message.arg1;
            int i5 = message.arg2;
            int i6 = this.f127648c - i4;
            this.f127648c = i6;
            if (i5 == 0 && i6 == 0) {
                Iterator<c> it3 = this.f127647b.iterator();
                while (it3.hasNext()) {
                    it3.next().getClass();
                }
            }
        } else {
            if (i3 != 2) {
                throw new IllegalStateException();
            }
            a aVar = (a) message.obj;
            this.f127652g = Collections.unmodifiableList(aVar.f127655c);
            C17653b c17653b = aVar.f127653a;
            boolean zM116306b2 = m116306b();
            if (aVar.f127654b) {
                Iterator<c> it4 = this.f127647b.iterator();
                while (it4.hasNext()) {
                    it4.next().getClass();
                }
            } else {
                Iterator<c> it5 = this.f127647b.iterator();
                while (it5.hasNext()) {
                    it5.next().mo116322a(this, c17653b);
                }
            }
            if (zM116306b2) {
                Iterator<c> it6 = this.f127647b.iterator();
                while (it6.hasNext()) {
                    it6.next().getClass();
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m116306b() {
        boolean z2;
        if (!this.f127649d && this.f127650e != 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= this.f127652g.size()) {
                    z2 = false;
                    break;
                }
                if (this.f127652g.get(i3).f127638b == 0) {
                    z2 = true;
                    break;
                }
                i3++;
            }
        } else {
            z2 = false;
            break;
        }
        boolean z3 = this.f127651f != z2;
        this.f127651f = z2;
        return z3;
    }

    /* JADX INFO: renamed from: a */
    public final void m116308a() {
        if (this.f127649d) {
            this.f127649d = false;
            this.f127648c++;
            this.f127646a.obtainMessage(1, 0, 0).sendToTarget();
            boolean zM116306b = m116306b();
            Iterator<c> it = this.f127647b.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
            if (zM116306b) {
                Iterator<c> it2 = this.f127647b.iterator();
                while (it2.hasNext()) {
                    it2.next().getClass();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116309a(DownloadRequest downloadRequest) {
        this.f127648c++;
        this.f127646a.obtainMessage(6, 0, 0, downloadRequest).sendToTarget();
    }

    /* JADX INFO: renamed from: a */
    public final void m116310a(c cVar) {
        this.f127647b.remove(cVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m116311a(ob2 ob2Var) {
        this.f127647b.add(ob2Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m116312a(String str) {
        this.f127648c++;
        this.f127646a.obtainMessage(7, str).sendToTarget();
    }
}
