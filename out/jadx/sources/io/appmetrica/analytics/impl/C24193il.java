package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.il */
/* JADX INFO: loaded from: classes7.dex */
public final class C24193il implements InterfaceC24272ll {

    /* JADX INFO: renamed from: a */
    public volatile C24139gl f165067a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList f165068b = new CopyOnWriteArrayList();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C24139gl m145331a() {
        C24139gl c24139gl = this.f165067a;
        if (c24139gl != null) {
            return c24139gl;
        }
        Intrinsics.m151734B("startupState");
        return null;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24272ll
    /* JADX INFO: renamed from: a */
    public final void mo143955a(@NotNull C24139gl c24139gl) {
        this.f165067a = c24139gl;
        Iterator it = this.f165068b.iterator();
        while (it.hasNext()) {
            ((InterfaceC24272ll) it.next()).mo143955a(c24139gl);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m145332a(@NotNull InterfaceC24272ll interfaceC24272ll) {
        this.f165068b.add(interfaceC24272ll);
        if (this.f165067a != null) {
            C24139gl c24139gl = this.f165067a;
            if (c24139gl == null) {
                Intrinsics.m151734B("startupState");
                c24139gl = null;
            }
            interfaceC24272ll.mo143955a(c24139gl);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m145333b(@NotNull Context context) {
        String strOptStringOrNull;
        ProtobufStateStorage<Object> protobufStateStorageM144573a = C23762Rl.m144537a(C24246kl.class).m144573a(context);
        C24456sn c24456snM145944a = C24235ka.m145367h().m145368A().m145944a();
        synchronized (c24456snM145944a) {
            strOptStringOrNull = JsonUtils.optStringOrNull(c24456snM145944a.f165723a.m145906a(), "device_id");
        }
        mo143955a(new C24139gl(strOptStringOrNull, c24456snM145944a.m145812a(), (C24246kl) protobufStateStorageM144573a.read()));
    }

    /* JADX INFO: renamed from: b */
    public final void m145334b(@NotNull InterfaceC24272ll interfaceC24272ll) {
        this.f165068b.remove(interfaceC24272ll);
    }
}
