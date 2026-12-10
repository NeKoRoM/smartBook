package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wl */
/* JADX INFO: loaded from: classes12.dex */
abstract class AbstractC22702wl implements lw1 {

    /* JADX INFO: renamed from: a */
    private final ArrayDeque<a> f160569a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b */
    private final ArrayDeque<pw1> f160570b;

    /* JADX INFO: renamed from: c */
    private final PriorityQueue<a> f160571c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private a f160572d;

    /* JADX INFO: renamed from: e */
    private long f160573e;

    /* JADX INFO: renamed from: f */
    private long f160574f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wl$a */
    private static final class a extends ow1 implements Comparable<a> {

        /* JADX INFO: renamed from: k */
        private long f160575k;

        private a() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x002d A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:15:0x002f A[ORIG_RETURN, RETURN] */
        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            a aVar2 = aVar;
            if (m134519f() != aVar2.m134519f()) {
                if (m134519f()) {
                    return 1;
                }
                return -1;
            }
            long j3 = this.f151163f - aVar2.f151163f;
            if (j3 == 0) {
                j3 = this.f160575k - aVar2.f160575k;
                if (j3 == 0) {
                    return 0;
                }
            }
            if (j3 > 0) {
                return 1;
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wl$b */
    /* JADX INFO: loaded from: classes11.dex */
    static final class b extends pw1 {

        /* JADX INFO: renamed from: f */
        private AbstractC21504dw.a<b> f160576f;

        public b(AbstractC21504dw.a<b> aVar) {
            this.f160576f = aVar;
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC21504dw
        /* JADX INFO: renamed from: h */
        public final void mo135584h() {
            this.f160576f.mo135585a(this);
        }
    }

    public AbstractC22702wl() {
        for (int i3 = 0; i3 < 10; i3++) {
            this.f160569a.add(new a());
        }
        this.f160570b = new ArrayDeque<>();
        for (int i4 = 0; i4 < 2; i4++) {
            this.f160570b.add(new b(new AbstractC21504dw.a() { // from class: com.yandex.mobile.ads.impl.mw2
                @Override // com.yandex.mobile.ads.impl.AbstractC21504dw.a
                /* JADX INFO: renamed from: a */
                public final void mo135585a(AbstractC21504dw abstractC21504dw) {
                    this.f155731a.m142460a((AbstractC22702wl.b) abstractC21504dw);
                }
            }));
        }
        this.f160571c = new PriorityQueue<>();
    }

    @Override // com.yandex.mobile.ads.impl.lw1
    /* JADX INFO: renamed from: a */
    public void mo134085a(long j3) {
        this.f160573e = j3;
    }

    /* JADX INFO: renamed from: a */
    protected final void m142460a(pw1 pw1Var) {
        pw1Var.mo134512b();
        this.f160570b.add(pw1Var);
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo141456b(ow1 ow1Var);

    /* JADX INFO: renamed from: c */
    protected abstract kw1 mo141457c();

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo139945a(ow1 ow1Var) throws mw1 {
        if (ow1Var != this.f160572d) {
            throw new IllegalArgumentException();
        }
        a aVar = (a) ow1Var;
        if (aVar.m134518e()) {
            aVar.mo134512b();
            this.f160569a.add(aVar);
        } else {
            long j3 = this.f160574f;
            this.f160574f = 1 + j3;
            aVar.f160575k = j3;
            this.f160571c.add(aVar);
        }
        this.f160572d = null;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    @Nullable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ow1 mo139946b() throws mw1 {
        if (this.f160572d != null) {
            throw new IllegalStateException();
        }
        if (this.f160569a.isEmpty()) {
            return null;
        }
        a aVarPollFirst = this.f160569a.pollFirst();
        this.f160572d = aVarPollFirst;
        return aVarPollFirst;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    @Nullable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public pw1 mo139944a() throws mw1 {
        if (this.f160570b.isEmpty()) {
            return null;
        }
        while (!this.f160571c.isEmpty()) {
            a aVarPeek = this.f160571c.peek();
            int i3 = u12.f159069a;
            if (aVarPeek.f151163f > this.f160573e) {
                break;
            }
            a aVarPoll = this.f160571c.poll();
            if (aVarPoll.m134519f()) {
                pw1 pw1VarPollFirst = this.f160570b.pollFirst();
                pw1VarPollFirst.m134513b(4);
                aVarPoll.mo134512b();
                this.f160569a.add(aVarPoll);
                return pw1VarPollFirst;
            }
            mo141456b(aVarPoll);
            if (mo141459h()) {
                kw1 kw1VarMo141457c = mo141457c();
                pw1 pw1VarPollFirst2 = this.f160570b.pollFirst();
                pw1VarPollFirst2.m139912a(aVarPoll.f151163f, kw1VarMo141457c, Long.MAX_VALUE);
                aVarPoll.mo134512b();
                this.f160569a.add(aVarPoll);
                return pw1VarPollFirst2;
            }
            aVarPoll.mo134512b();
            this.f160569a.add(aVarPoll);
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    protected final pw1 m142463f() {
        return this.f160570b.pollFirst();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22909zv
    public void flush() {
        this.f160574f = 0L;
        this.f160573e = 0L;
        while (!this.f160571c.isEmpty()) {
            a aVarPoll = this.f160571c.poll();
            int i3 = u12.f159069a;
            aVarPoll.mo134512b();
            this.f160569a.add(aVarPoll);
        }
        a aVar = this.f160572d;
        if (aVar != null) {
            aVar.mo134512b();
            this.f160569a.add(aVar);
            this.f160572d = null;
        }
    }

    /* JADX INFO: renamed from: g */
    protected final long m142464g() {
        return this.f160573e;
    }

    /* JADX INFO: renamed from: h */
    protected abstract boolean mo141459h();
}
