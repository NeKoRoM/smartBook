package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.M7 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC23629M7 {

    /* JADX INFO: renamed from: a */
    public final Context f163564a;

    /* JADX INFO: renamed from: b */
    public final ProtobufStateStorage f163565b;

    /* JADX INFO: renamed from: c */
    public final AbstractC23677O7 f163566c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC23907Xm f163567d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC23595Kl f163568e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC24243ki f163569f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC24190ii f163570g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC24621z6 f163571h;

    /* JADX INFO: renamed from: i */
    public InterfaceC23653N7 f163572i;

    public AbstractC23629M7(Context context, ProtobufStateStorage protobufStateStorage, AbstractC23677O7 abstractC23677O7, InterfaceC23907Xm interfaceC23907Xm, InterfaceC23595Kl interfaceC23595Kl, InterfaceC24243ki interfaceC24243ki, InterfaceC24190ii interfaceC24190ii, InterfaceC24621z6 interfaceC24621z6, InterfaceC23653N7 interfaceC23653N7) {
        this.f163564a = context;
        this.f163565b = protobufStateStorage;
        this.f163566c = abstractC23677O7;
        this.f163567d = interfaceC23907Xm;
        this.f163568e = interfaceC23595Kl;
        this.f163569f = interfaceC24243ki;
        this.f163570g = interfaceC24190ii;
        this.f163571h = interfaceC24621z6;
        this.f163572i = interfaceC23653N7;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC23653N7 m144378a() {
        return this.f163572i;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC23725Q7 m144379a(@NotNull InterfaceC23725Q7 interfaceC23725Q7) {
        InterfaceC23725Q7 interfaceC23725Q7M144382c;
        this.f163571h.mo144148a(this.f163564a);
        synchronized (this) {
            m144381b(interfaceC23725Q7);
            interfaceC23725Q7M144382c = m144382c();
        }
        return interfaceC23725Q7M144382c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final InterfaceC23725Q7 m144380b() {
        this.f163571h.mo144148a(this.f163564a);
        return m144382c();
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m144381b(@NotNull InterfaceC23725Q7 interfaceC23725Q7) {
        boolean z2;
        try {
            if (interfaceC23725Q7.mo144221a() == EnumC23701P7.f163701b) {
                return false;
            }
            if (Intrinsics.m151739e(interfaceC23725Q7, this.f163572i.mo144274b())) {
                return false;
            }
            List listMo144273a = (List) this.f163567d.invoke(this.f163572i.mo144273a(), interfaceC23725Q7);
            boolean z3 = listMo144273a != null;
            if (listMo144273a == null) {
                listMo144273a = this.f163572i.mo144273a();
            }
            if (this.f163566c.mo143985a(interfaceC23725Q7, this.f163572i.mo144274b())) {
                z2 = true;
            } else {
                interfaceC23725Q7 = (InterfaceC23725Q7) this.f163572i.mo144274b();
                z2 = false;
            }
            if (z2 || z3) {
                InterfaceC23653N7 interfaceC23653N7 = this.f163572i;
                InterfaceC23653N7 interfaceC23653N8 = (InterfaceC23653N7) this.f163568e.invoke(interfaceC23725Q7, listMo144273a);
                this.f163572i = interfaceC23653N8;
                this.f163565b.save(interfaceC23653N8);
                AbstractC24529vi.m145916a("Update distribution data: %s -> %s", interfaceC23653N7, this.f163572i);
            }
            return z2;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized InterfaceC23725Q7 m144382c() {
        try {
            if (!this.f163570g.mo144163a()) {
                InterfaceC23725Q7 interfaceC23725Q7 = (InterfaceC23725Q7) this.f163569f.invoke();
                this.f163570g.mo144164b();
                if (interfaceC23725Q7 != null) {
                    m144381b(interfaceC23725Q7);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (InterfaceC23725Q7) this.f163572i.mo144274b();
    }
}
