package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.L4 */
/* JADX INFO: loaded from: classes5.dex */
public final class C23602L4 implements InterfaceC23365Ba, InterfaceC23761Rk, InterfaceC23415Da {

    /* JADX INFO: renamed from: a */
    public final Context f163515a;

    /* JADX INFO: renamed from: b */
    public final C23937Z4 f163516b;

    /* JADX INFO: renamed from: c */
    public final C23401Cl f163517c;

    /* JADX INFO: renamed from: d */
    public final C23805Tg f163518d;

    /* JADX INFO: renamed from: e */
    public final C23764S f163519e;

    /* JADX INFO: renamed from: f */
    public final C23769S4 f163520f;

    /* JADX INFO: renamed from: g */
    public final C24194im f163521g;

    /* JADX INFO: renamed from: h */
    public ArrayList f163522h;

    /* JADX INFO: renamed from: i */
    public final C23962a5 f163523i;

    /* JADX INFO: renamed from: j */
    public final C23395Cf f163524j;

    /* JADX INFO: renamed from: k */
    public final C24176i4 f163525k;

    /* JADX INFO: renamed from: l */
    public final C23517Hf f163526l;

    /* JADX INFO: renamed from: m */
    public final Object f163527m;

    public C23602L4(@NonNull Context context, @NonNull C23546Ik c23546Ik, @NonNull C23937Z4 c23937z4, @NonNull C23409D4 c23409d4, @NonNull C23395Cf c23395Cf) {
        this(context, c23546Ik, c23937z4, c23409d4, new C23805Tg(c23409d4.f163091b), c23395Cf, new C23962a5(), new C23650N4(), new C23764S(new C23717Q(), new C23645N(), new C23597L(), C24235ka.m145367h().m145389u().m145893a(), "ServicePublic"), new C23517Hf());
    }

    public C23602L4(Context context, C23546Ik c23546Ik, C23937Z4 c23937z4, C23409D4 c23409d4, C23805Tg c23805Tg, C23395Cf c23395Cf, C23962a5 c23962a5, C23650N4 c23650n4, C23764S c23764s, C23517Hf c23517Hf) {
        this.f163522h = new ArrayList();
        this.f163527m = new Object();
        Context applicationContext = context.getApplicationContext();
        this.f163515a = applicationContext;
        this.f163516b = c23937z4;
        this.f163518d = c23805Tg;
        this.f163523i = c23962a5;
        this.f163520f = C23650N4.m144402a(this);
        C23401Cl c23401ClM144267a = c23546Ik.m144267a(applicationContext, c23937z4, c23409d4.f163090a);
        this.f163517c = c23401ClM144267a;
        this.f163519e = c23764s;
        c23764s.mo144543a(applicationContext, c23401ClM144267a.m144049e());
        this.f163525k = AbstractC24203j4.m145339a(c23401ClM144267a, c23764s, applicationContext);
        this.f163521g = c23650n4.m144403a(this, c23401ClM144267a);
        this.f163524j = c23395Cf;
        this.f163526l = c23517Hf;
        c23546Ik.m144268a(c23937z4, this);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24176i4 m144318a() {
        return this.f163525k;
    }

    /* JADX INFO: renamed from: a */
    public final void m144319a(@Nullable ResultReceiver resultReceiver) {
        this.f163526l.m144224a(new C23578K4(resultReceiver));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23365Ba
    /* JADX INFO: renamed from: a */
    public final void mo143978a(@NonNull C23384C4 c23384c4) {
        C23805Tg c23805Tg = this.f163518d;
        c23805Tg.f163884a = c23805Tg.f163884a.mergeFrom(c23384c4);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23415Da
    /* JADX INFO: renamed from: a */
    public final void mo144072a(@NonNull C23409D4 c23409d4) {
        this.f163517c.m144041a(c23409d4.f163090a);
        mo143978a(c23409d4.f163091b);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144320a(@NonNull C23530I4 c23530i4) {
        this.f163523i.f164339a.add(c23530i4);
        ResultReceiverC23361B6.m143976a(c23530i4.f163368c, this.f163525k.m145317a(AbstractC23523Hl.m144226a(this.f163517c.m144049e().f164908l)));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23761Rk
    /* JADX INFO: renamed from: a */
    public final void mo144321a(@NonNull EnumC23594Kk enumC23594Kk, @Nullable C24139gl c24139gl) {
        synchronized (this.f163527m) {
            try {
                for (C23823Ua c23823Ua : this.f163522h) {
                    ResultReceiverC23361B6.m143975a(c23823Ua.f163902a, enumC23594Kk, this.f163525k.m145317a(c23823Ua.f163904c));
                }
                this.f163522h.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m144322a(@NonNull C23794T5 c23794t5, @NonNull C23530I4 c23530i4) {
        C23769S4 c23769s4 = this.f163520f;
        c23769s4.getClass();
        c23769s4.m144395a(c23794t5, new C23745R4(c23530i4));
    }

    /* JADX INFO: renamed from: a */
    public final void m144323a(@Nullable C23823Ua c23823Ua) {
        ResultReceiver resultReceiver;
        HashMap map;
        List<String> list;
        HashMap map2 = new HashMap();
        if (c23823Ua != null) {
            list = c23823Ua.f163903b;
            resultReceiver = c23823Ua.f163902a;
            map = c23823Ua.f163904c;
        } else {
            resultReceiver = null;
            map = map2;
            list = null;
        }
        boolean zM144044a = this.f163517c.m144044a(list, map);
        if (!zM144044a) {
            ResultReceiverC23361B6.m143976a(resultReceiver, this.f163525k.m145317a(map));
        }
        if (!this.f163517c.m144051g()) {
            if (zM144044a) {
                ResultReceiverC23361B6.m143976a(resultReceiver, this.f163525k.m145317a(map));
                return;
            }
            return;
        }
        synchronized (this.f163527m) {
            if (zM144044a && c23823Ua != null) {
                try {
                    this.f163522h.add(c23823Ua);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f163521g.m145335b();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23761Rk
    /* JADX INFO: renamed from: a */
    public final void mo144324a(@NonNull C24139gl c24139gl) {
        this.f163519e.f163805c = c24139gl;
        synchronized (this.f163527m) {
            try {
                for (C23530I4 c23530i4 : this.f163523i.f164339a) {
                    ResultReceiverC23361B6.m143976a(c23530i4.f163368c, this.f163525k.m145317a(AbstractC23523Hl.m144226a(c24139gl.f164908l)));
                }
                ArrayList arrayList = new ArrayList();
                for (C23823Ua c23823Ua : this.f163522h) {
                    if (AbstractC24059dl.m145043a(c24139gl, c23823Ua.f163903b, c23823Ua.f163904c, new C23775Sa())) {
                        ResultReceiverC23361B6.m143976a(c23823Ua.f163902a, this.f163525k.m145317a(c23823Ua.f163904c));
                    } else {
                        arrayList.add(c23823Ua);
                    }
                }
                this.f163522h = new ArrayList(arrayList);
                if (!arrayList.isEmpty()) {
                    this.f163521g.m145335b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23365Ba
    @NonNull
    /* JADX INFO: renamed from: b */
    public final C23937Z4 mo143979b() {
        return this.f163516b;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m144325b(@NonNull C23530I4 c23530i4) {
        this.f163523i.f164339a.remove(c23530i4);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23365Ba
    @NonNull
    /* JADX INFO: renamed from: c */
    public final CounterConfigurationReporterType mo143980c() {
        return CounterConfigurationReporterType.COMMUTATION;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public final C23384C4 m144326d() {
        return this.f163518d.f163884a;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public final C23395Cf m144327e() {
        return this.f163524j;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23365Ba
    @NonNull
    public final Context getContext() {
        return this.f163515a;
    }
}
