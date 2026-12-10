package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationState;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateObserver;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateProvider;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.h2 */
/* JADX INFO: loaded from: classes7.dex */
public final class C24147h2 implements InterfaceC24530vj, ApplicationStateProvider {

    /* JADX INFO: renamed from: a */
    public final HashSet f164937a = new HashSet();

    /* JADX INFO: renamed from: b */
    public final HashSet f164938b = new HashSet();

    /* JADX INFO: renamed from: c */
    public volatile ApplicationState f164939c = ApplicationState.UNKNOWN;

    /* JADX INFO: renamed from: d */
    public final CopyOnWriteArraySet f164940d = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: a */
    public final void m145230a() {
        ApplicationState applicationState = ApplicationState.UNKNOWN;
        if (!this.f164937a.isEmpty()) {
            applicationState = ApplicationState.VISIBLE;
        } else if (!this.f164938b.isEmpty()) {
            applicationState = ApplicationState.BACKGROUND;
        }
        if (this.f164939c != applicationState) {
            this.f164939c = applicationState;
            Iterator it = this.f164940d.iterator();
            while (it.hasNext()) {
                ((ApplicationStateObserver) it.next()).onApplicationStateChanged(this.f164939c);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m145231a(int i3) {
        this.f164937a.remove(Integer.valueOf(i3));
        m145230a();
    }

    /* JADX INFO: renamed from: b */
    public final void m145232b(int i3) {
        this.f164938b.add(Integer.valueOf(i3));
        this.f164937a.remove(Integer.valueOf(i3));
        m145230a();
    }

    /* JADX INFO: renamed from: c */
    public final void m145233c(int i3) {
        this.f164937a.add(Integer.valueOf(i3));
        this.f164938b.remove(Integer.valueOf(i3));
        m145230a();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateProvider
    @NonNull
    public final ApplicationState getCurrentState() {
        return this.f164939c;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24530vj
    public final void onCreate() {
        m145230a();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24530vj
    public final void onDestroy() {
        if (this.f164939c == ApplicationState.VISIBLE) {
            this.f164939c = ApplicationState.BACKGROUND;
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateProvider
    @NonNull
    public final ApplicationState registerStickyObserver(@Nullable ApplicationStateObserver applicationStateObserver) {
        if (applicationStateObserver != null) {
            this.f164940d.add(applicationStateObserver);
        }
        return this.f164939c;
    }
}
