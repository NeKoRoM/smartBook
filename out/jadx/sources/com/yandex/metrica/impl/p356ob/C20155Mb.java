package com.yandex.metrica.impl.p356ob;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Mb */
/* JADX INFO: loaded from: classes5.dex */
public final class C20155Mb {

    /* JADX INFO: renamed from: a */
    private AbstractRunnableC20116Km f145682a;

    /* JADX INFO: renamed from: b */
    private volatile boolean f145683b;

    /* JADX INFO: renamed from: c */
    private final InterfaceExecutorC21005sn f145684c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Mb$a */
    public static final class a extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ b f145686b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C20279Rb f145687c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ long f145688d;

        a(b bVar, C20279Rb c20279Rb, long j3) {
            this.f145686b = bVar;
            this.f145687c = c20279Rb;
            this.f145688d = j3;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() {
            if (C20155Mb.this.f145683b) {
                return;
            }
            this.f145686b.m130792a(true);
            this.f145687c.m131169a();
            ((C20978rn) C20155Mb.this.f145684c).m132899a(C20155Mb.m130789b(C20155Mb.this), this.f145688d, TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Mb$b */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private volatile boolean f145689a;

        public b(boolean z2) {
            this.f145689a = z2;
        }

        public /* synthetic */ b(boolean z2, int i3) {
            this((i3 & 1) != 0 ? false : z2);
        }

        /* JADX INFO: renamed from: a */
        public final void m130792a(boolean z2) {
            this.f145689a = z2;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m130793a() {
            return this.f145689a;
        }
    }

    public C20155Mb(@NotNull C21054ui c21054ui, @NotNull b bVar, @NotNull Random random, @NotNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NotNull C20279Rb c20279Rb) {
        this.f145684c = interfaceExecutorC21005sn;
        this.f145682a = new a(bVar, c20279Rb, c21054ui.m133121b());
        if (bVar.m130793a()) {
            AbstractRunnableC20116Km abstractRunnableC20116Km = this.f145682a;
            if (abstractRunnableC20116Km == null) {
                Intrinsics.m151734B("periodicRunnable");
            }
            abstractRunnableC20116Km.run();
            return;
        }
        long jMo151841j = random.mo151841j(c21054ui.m133120a() + 1);
        AbstractRunnableC20116Km abstractRunnableC20116Km2 = this.f145682a;
        if (abstractRunnableC20116Km2 == null) {
            Intrinsics.m151734B("periodicRunnable");
        }
        ((C20978rn) interfaceExecutorC21005sn).m132899a(abstractRunnableC20116Km2, jMo151841j, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AbstractRunnableC20116Km m130789b(C20155Mb c20155Mb) {
        AbstractRunnableC20116Km abstractRunnableC20116Km = c20155Mb.f145682a;
        if (abstractRunnableC20116Km == null) {
            Intrinsics.m151734B("periodicRunnable");
        }
        return abstractRunnableC20116Km;
    }

    /* JADX INFO: renamed from: a */
    public final void m130791a() {
        this.f145683b = true;
        InterfaceExecutorC21005sn interfaceExecutorC21005sn = this.f145684c;
        AbstractRunnableC20116Km abstractRunnableC20116Km = this.f145682a;
        if (abstractRunnableC20116Km == null) {
            Intrinsics.m151734B("periodicRunnable");
        }
        ((C20978rn) interfaceExecutorC21005sn).m132897a(abstractRunnableC20116Km);
    }
}
