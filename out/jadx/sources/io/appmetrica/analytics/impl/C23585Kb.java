package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.coreapi.internal.control.ToggleObserver;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Kb */
/* JADX INFO: loaded from: classes14.dex */
public final class C23585Kb implements InterfaceC23513Hb, ToggleObserver {

    /* JADX INFO: renamed from: a */
    public final ArrayList f163492a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final IHandlerExecutor f163493b = C24235ka.m145367h().m145389u().m145895c();

    /* JADX INFO: renamed from: c */
    public C23500Gm f163494c;

    /* JADX INFO: renamed from: d */
    public boolean f163495d;

    /* JADX INFO: renamed from: a */
    public static final void m144298a(C23585Kb c23585Kb, LocationControllerObserver locationControllerObserver, boolean z2) {
        c23585Kb.f163492a.add(locationControllerObserver);
        if (z2) {
            if (c23585Kb.f163495d) {
                locationControllerObserver.startLocationTracking();
            } else {
                locationControllerObserver.stopLocationTracking();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m144299a(C23585Kb c23585Kb, boolean z2) {
        if (c23585Kb.f163495d != z2) {
            c23585Kb.f163495d = z2;
            Function1 function1 = z2 ? C23537Ib.f163376a : C23561Jb.f163456a;
            Iterator it = c23585Kb.f163492a.iterator();
            while (it.hasNext()) {
                function1.invoke((LocationControllerObserver) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m144300a(@Nullable Toggle toggle) {
        C23500Gm c23500Gm = new C23500Gm(toggle);
        this.f163494c = c23500Gm;
        c23500Gm.f163301c.registerObserver(this, true);
    }

    /* JADX INFO: renamed from: a */
    public final void m144301a(@NotNull final LocationControllerObserver locationControllerObserver, final boolean z2) {
        this.f163493b.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.ho
            @Override // java.lang.Runnable
            public final void run() {
                C23585Kb.m144298a(this.f164992b, locationControllerObserver, z2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m144302a(@NotNull Object obj) {
        C23500Gm c23500Gm = this.f163494c;
        if (c23500Gm == null) {
            Intrinsics.m151734B("togglesHolder");
            c23500Gm = null;
        }
        c23500Gm.f163300b.m145983a(obj);
    }

    /* JADX INFO: renamed from: a */
    public final void m144303a(boolean z2) {
        C23500Gm c23500Gm = this.f163494c;
        if (c23500Gm == null) {
            Intrinsics.m151734B("togglesHolder");
            c23500Gm = null;
        }
        c23500Gm.f163299a.m144652a(z2);
    }

    /* JADX INFO: renamed from: b */
    public final void m144304b(@NotNull Object obj) {
        C23500Gm c23500Gm = this.f163494c;
        if (c23500Gm == null) {
            Intrinsics.m151734B("togglesHolder");
            c23500Gm = null;
        }
        c23500Gm.f163300b.m145984b(obj);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.ToggleObserver
    public final void onStateChanged(final boolean z2) {
        this.f163493b.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.io
            @Override // java.lang.Runnable
            public final void run() {
                C23585Kb.m144299a(this.f165073b, z2);
            }
        });
    }
}
