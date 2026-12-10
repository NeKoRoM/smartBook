package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ug */
/* JADX INFO: loaded from: classes.dex */
public class C20359Ug {

    /* JADX INFO: renamed from: a */
    private final Set<C20384Vg> f146438a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private C19985Fg f146439b;

    /* JADX INFO: renamed from: c */
    private boolean f146440c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20027H8 f146441d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final Context f146442e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ug$a */
    /* JADX INFO: loaded from: classes9.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo131455a(@Nullable C19985Fg c19985Fg);
    }

    @WorkerThread
    public C20359Ug(@NonNull Context context) {
        this(context, C20219P0.m130902i().m130928y().m130646a());
    }

    @VisibleForTesting
    C20359Ug(@NonNull Context context, @NonNull C20027H8 c20027h8) {
        this.f146438a = new HashSet();
        this.f146442e = context;
        this.f146441d = c20027h8;
        this.f146439b = c20027h8.m130419g();
        this.f146440c = c20027h8.m130420h();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public C19985Fg m131451a() {
        return this.f146439b;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131452a(@Nullable C19985Fg c19985Fg) {
        this.f146439b = c19985Fg;
        this.f146440c = true;
        this.f146441d.m130410a(c19985Fg);
        this.f146441d.m130413a(true);
        C19985Fg c19985Fg2 = this.f146439b;
        synchronized (this) {
            Iterator<C20384Vg> it = this.f146438a.iterator();
            while (it.hasNext()) {
                it.next().m131500a(c19985Fg2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131453a(@NonNull C20384Vg c20384Vg) {
        this.f146438a.add(c20384Vg);
        if (this.f146440c) {
            c20384Vg.m131500a(this.f146439b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public void m131454b() {
        if (this.f146440c) {
            return;
        }
        Context context = this.f146442e;
        C20219P0 c20219p0M130902i = C20219P0.m130902i();
        Intrinsics.m151743i(c20219p0M130902i, "GlobalServiceLocator.getInstance()");
        C21194zn c21194znM130922s = c20219p0M130902i.m130922s();
        Intrinsics.m151743i(c21194znM130922s, "GlobalServiceLocator.get…).serviceExecutorProvider");
        new C20210Og(this, new C20459Yg(context, c21194znM130922s.m133549b()), new C20060Ig(context), new C20484Zg(context, null, 0 == true ? 1 : 0, 6)).m130883b();
    }
}
