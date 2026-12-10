package com.applovin.impl;

import android.os.Handler;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.applovin.impl.u4 */
/* JADX INFO: loaded from: classes9.dex */
public final class C5156u4 {

    /* JADX INFO: renamed from: a */
    private final C5030n f59394a;

    /* JADX INFO: renamed from: b */
    private final Handler f59395b;

    /* JADX INFO: renamed from: c */
    private final Set f59396c = new HashSet();

    /* JADX INFO: renamed from: d */
    private final AtomicInteger f59397d = new AtomicInteger();

    /* JADX INFO: renamed from: com.applovin.impl.u4$b */
    /* JADX INFO: loaded from: classes5.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo51207a();

        /* JADX INFO: renamed from: b */
        boolean mo51208b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.u4$c */
    /* JADX INFO: loaded from: classes10.dex */
    static class c {

        /* JADX INFO: renamed from: a */
        private final String f59398a;

        /* JADX INFO: renamed from: b */
        private final b f59399b;

        /* JADX INFO: renamed from: c */
        private final long f59400c;

        private c(String str, long j3, b bVar) {
            this.f59398a = str;
            this.f59400c = j3;
            this.f59399b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public b m52828a() {
            return this.f59399b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public long m52830b() {
            return this.f59400c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public String m52833c() {
            return this.f59398a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            String str = this.f59398a;
            String str2 = ((c) obj).f59398a;
            if (str != null) {
                return str.equalsIgnoreCase(str2);
            }
            return str2 == null;
        }

        public int hashCode() {
            String str = this.f59398a;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "CountdownProxy{identifier='" + this.f59398a + "', countdownStepMillis=" + this.f59400c + '}';
        }
    }

    public C5156u4(Handler handler, C5018j c5018j) {
        if (handler == null) {
            throw new IllegalArgumentException("No handler specified.");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.f59395b = handler;
        this.f59394a = c5018j.m52003I();
    }

    /* JADX INFO: renamed from: a */
    private void m52821a(final c cVar, final int i3) {
        this.f59395b.postDelayed(new Runnable() { // from class: com.applovin.impl.u60
            @Override // java.lang.Runnable
            public final void run() {
                this.f59419b.m52823b(cVar, i3);
            }
        }, cVar.m52830b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m52823b(c cVar, int i3) {
        b bVarM52828a = cVar.m52828a();
        if (!bVarM52828a.mo51208b()) {
            if (C5030n.m52216a()) {
                this.f59394a.m52227a("CountdownManager", "Ending countdown for " + cVar.m52833c());
                return;
            }
            return;
        }
        if (this.f59397d.get() != i3) {
            if (C5030n.m52216a()) {
                this.f59394a.m52234k("CountdownManager", "Killing duplicate countdown from previous generation: " + cVar.m52833c());
                return;
            }
            return;
        }
        try {
            bVarM52828a.mo51207a();
            m52821a(cVar, i3);
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f59394a.m52228a("CountdownManager", "Encountered error on countdown step for: " + cVar.m52833c(), th);
            }
            m52824a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52824a() {
        if (C5030n.m52216a()) {
            this.f59394a.m52227a("CountdownManager", "Removing all countdowns...");
        }
        m52827c();
        this.f59396c.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m52825a(String str, long j3, b bVar) {
        if (j3 <= 0) {
            throw new IllegalArgumentException("Invalid step specified.");
        }
        if (this.f59395b == null) {
            throw new IllegalArgumentException("No handler specified.");
        }
        if (C5030n.m52216a()) {
            this.f59394a.m52227a("CountdownManager", "Adding countdown: " + str);
        }
        this.f59396c.add(new c(str, j3, bVar));
    }

    /* JADX INFO: renamed from: b */
    public void m52826b() {
        HashSet<c> hashSet = new HashSet(this.f59396c);
        if (C5030n.m52216a()) {
            this.f59394a.m52227a("CountdownManager", "Starting " + hashSet.size() + " countdowns...");
        }
        int iIncrementAndGet = this.f59397d.incrementAndGet();
        for (c cVar : hashSet) {
            if (C5030n.m52216a()) {
                this.f59394a.m52227a("CountdownManager", "Starting countdown: " + cVar.m52833c() + " for generation " + iIncrementAndGet + "...");
            }
            m52821a(cVar, iIncrementAndGet);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m52827c() {
        if (C5030n.m52216a()) {
            this.f59394a.m52227a("CountdownManager", "Stopping countdowns...");
        }
        this.f59397d.incrementAndGet();
        this.f59395b.removeCallbacksAndMessages(null);
    }
}
