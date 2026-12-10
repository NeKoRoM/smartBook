package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.SystemClock;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
final class pa1 implements oa1 {

    /* JADX INFO: renamed from: b */
    private final boolean f156638b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Handler f156639c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private EnumC22235b f156640d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private qa1 f156641e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private gy1 f156642f;

    /* JADX INFO: renamed from: g */
    private long f156643g;

    /* JADX INFO: renamed from: h */
    private long f156644h;

    /* JADX INFO: renamed from: i */
    private long f156645i;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pa1$a */
    /* JADX INFO: loaded from: classes.dex */
    private final class RunnableC22234a implements Runnable {
        public RunnableC22234a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            pa1.m139759b(pa1.this);
            pa1.this.m139757a();
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v2 com.yandex.mobile.ads.impl.pa1$b[], still in use, count: 1, list:
      (r6v2 com.yandex.mobile.ads.impl.pa1$b[]) from 0x0029: INVOKE (r6v2 com.yandex.mobile.ads.impl.pa1$b[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pa1$b */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class EnumC22235b {
        f156647b,
        f156648c,
        f156649d;

        static {
            EnumEntriesKt.m151454a(enumC22235bArr);
        }

        private EnumC22235b() {
            super(str, i);
        }

        public static EnumC22235b valueOf(String str) {
            return (EnumC22235b) Enum.valueOf(EnumC22235b.class, str);
        }

        public static EnumC22235b[] values() {
            return (EnumC22235b[]) f156650e.clone();
        }
    }

    public pa1(boolean z2, @NotNull Handler handler) {
        Intrinsics.m151744j(handler, "handler");
        this.f156638b = z2;
        this.f156639c = handler;
        this.f156640d = EnumC22235b.f156647b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m139757a() {
        this.f156640d = EnumC22235b.f156648c;
        this.f156645i = SystemClock.elapsedRealtime();
        long jMin = (long) Math.min(200.0d, this.f156643g);
        if (jMin > 0) {
            this.f156639c.postDelayed(new RunnableC22234a(), jMin);
            return;
        }
        qa1 qa1Var = this.f156641e;
        if (qa1Var != null) {
            qa1Var.mo136581a();
        }
        invalidate();
    }

    /* JADX INFO: renamed from: b */
    public static final void m139759b(pa1 pa1Var) {
        pa1Var.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = jElapsedRealtime - pa1Var.f156645i;
        pa1Var.f156645i = jElapsedRealtime;
        long j4 = pa1Var.f156643g - j3;
        pa1Var.f156643g = j4;
        long jMax = (long) Math.max(0.0d, j4);
        gy1 gy1Var = pa1Var.f156642f;
        if (gy1Var != null) {
            gy1Var.mo136858a(jMax, pa1Var.f156644h - jMax);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m139760c(pa1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m139757a();
    }

    @Override // com.yandex.mobile.ads.impl.oa1
    /* JADX INFO: renamed from: a */
    public final void mo139396a(long j3, @Nullable qa1 qa1Var) {
        invalidate();
        this.f156641e = qa1Var;
        this.f156643g = j3;
        this.f156644h = j3;
        if (this.f156638b) {
            this.f156639c.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ir2
                @Override // java.lang.Runnable
                public final void run() {
                    pa1.m139760c(this.f153894b);
                }
            });
        } else {
            m139757a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.oa1
    /* JADX INFO: renamed from: a */
    public final void mo139397a(@Nullable gy1 gy1Var) {
        this.f156642f = gy1Var;
    }

    @Override // com.yandex.mobile.ads.impl.oa1
    public final void invalidate() {
        EnumC22235b enumC22235b = EnumC22235b.f156647b;
        if (enumC22235b == this.f156640d) {
            return;
        }
        this.f156640d = enumC22235b;
        this.f156641e = null;
        this.f156639c.removeCallbacksAndMessages(null);
    }

    @Override // com.yandex.mobile.ads.impl.oa1
    public final void pause() {
        if (EnumC22235b.f156648c == this.f156640d) {
            this.f156640d = EnumC22235b.f156649d;
            this.f156639c.removeCallbacksAndMessages(null);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j3 = jElapsedRealtime - this.f156645i;
            this.f156645i = jElapsedRealtime;
            long j4 = this.f156643g - j3;
            this.f156643g = j4;
            long jMax = (long) Math.max(0.0d, j4);
            gy1 gy1Var = this.f156642f;
            if (gy1Var != null) {
                gy1Var.mo136858a(jMax, this.f156644h - jMax);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.oa1
    public final void resume() {
        if (EnumC22235b.f156649d == this.f156640d) {
            m139757a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.oa1
    public final void stop() {
        invalidate();
    }
}
