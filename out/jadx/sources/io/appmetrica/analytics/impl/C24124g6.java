package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g6 */
/* JADX INFO: loaded from: classes3.dex */
public final class C24124g6 extends C24134gg {

    /* JADX INFO: renamed from: f */
    public final Context f164860f;

    /* JADX INFO: renamed from: g */
    public final C23710Pg f164861g;

    /* JADX INFO: renamed from: h */
    public final C23824Ub f164862h;

    /* JADX INFO: renamed from: i */
    public final C24361p6 f164863i;

    public C24124g6(@NotNull Context context, @NotNull C24118g0 c24118g0, @Nullable InterfaceC24004bk interfaceC24004bk, @NotNull C23710Pg c23710Pg) {
        super(c24118g0, interfaceC24004bk, c23710Pg);
        this.f164860f = context;
        this.f164861g = c23710Pg;
        this.f164862h = C24385q4.m145682i().m145693j();
        this.f164863i = new C24361p6(context);
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC23757Rg
    /* JADX INFO: renamed from: a */
    public final synchronized void mo144527a() {
        try {
            if (this.f163798c) {
                return;
            }
            this.f163798c = true;
            if (this.f164862h.m144636a(MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA)) {
                this.f164863i.m145657a(this.f164861g);
            } else {
                this.f163796a.m145157c();
                this.f163798c = false;
                super.mo144527a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final void m145189a(@NotNull C23710Pg c23710Pg) {
        if (c23710Pg.f163717a.f163864g != 0) {
            this.f164863i.m145657a(c23710Pg);
            return;
        }
        Intent intentM144034a = AbstractC23399Cj.m144034a(this.f164860f);
        C23794T5 c23794t5 = c23710Pg.f163717a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23794t5.f163861d = 5890;
        intentM144034a.putExtras(c23794t5.m144610d(c23710Pg.f163721e.m144789c()));
        try {
            this.f164860f.startService(intentM144034a);
        } catch (Throwable unused) {
            this.f164863i.m145657a(c23710Pg);
        }
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC23757Rg
    /* JADX INFO: renamed from: c */
    public final boolean mo144531c() {
        m145189a(this.f164861g);
        return false;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC23757Rg, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        mo144527a();
        return Unit.f175455a;
    }
}
