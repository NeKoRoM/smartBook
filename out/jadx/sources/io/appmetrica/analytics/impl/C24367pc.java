package io.appmetrica.analytics.impl;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pc */
/* JADX INFO: loaded from: classes8.dex */
public final class C24367pc implements InterfaceC23363B8, InterfaceC23678O8 {

    /* JADX INFO: renamed from: a */
    public final C23604L6 f165524a;

    /* JADX INFO: renamed from: b */
    public final C24161hg f165525b;

    /* JADX INFO: renamed from: c */
    public final AtomicLong f165526c;

    public C24367pc(@NotNull C23604L6 c23604l6, @NotNull C24161hg c24161hg) {
        this.f165524a = c23604l6;
        this.f165525b = c24161hg;
        this.f165526c = new AtomicLong(c23604l6.m144333a());
        c23604l6.m144340a(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23678O8
    /* JADX INFO: renamed from: a */
    public final void mo144057a() {
        this.f165526c.set(this.f165524a.m144333a());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23678O8
    /* JADX INFO: renamed from: a */
    public final void mo144058a(@NotNull List<Integer> list) {
        this.f165526c.addAndGet(list.size());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23678O8
    /* JADX INFO: renamed from: b */
    public final void mo144059b(@NotNull List<Integer> list) {
        this.f165526c.addAndGet(-list.size());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23363B8
    /* JADX INFO: renamed from: b */
    public final boolean mo143977b() {
        return this.f165526c.get() >= ((long) ((C23446Eg) this.f165525b.m145868a()).f163183j);
    }
}
