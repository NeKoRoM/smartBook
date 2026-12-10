package io.appmetrica.analytics.impl;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.D5 */
/* JADX INFO: loaded from: classes8.dex */
public final class C23410D5 implements InterfaceC23363B8, InterfaceC23678O8 {

    /* JADX INFO: renamed from: a */
    public final C23604L6 f163093a;

    /* JADX INFO: renamed from: b */
    public final Set f163094b;

    /* JADX INFO: renamed from: c */
    public final AtomicLong f163095c;

    public C23410D5(@NotNull C23604L6 c23604l6) {
        this.f163093a = c23604l6;
        Set setI = SetsKt.m151246i(Integer.valueOf(EnumC23871Wa.EVENT_CLIENT_EXTERNAL_ATTRIBUTION.m144698a()), Integer.valueOf(EnumC23871Wa.EVENT_TYPE_APP_UPDATE.m144698a()), Integer.valueOf(EnumC23871Wa.EVENT_TYPE_FIRST_ACTIVATION.m144698a()), Integer.valueOf(EnumC23871Wa.EVENT_TYPE_INIT.m144698a()), Integer.valueOf(EnumC23871Wa.EVENT_TYPE_SEND_AD_REVENUE_EVENT.m144698a()), Integer.valueOf(EnumC23871Wa.EVENT_TYPE_SEND_ECOMMERCE_EVENT.m144698a()), Integer.valueOf(EnumC23871Wa.EVENT_TYPE_SEND_REFERRER.m144698a()), Integer.valueOf(EnumC23871Wa.EVENT_TYPE_SEND_REVENUE_EVENT.m144698a()));
        this.f163094b = setI;
        this.f163095c = new AtomicLong(c23604l6.m144334a(setI));
        c23604l6.m144340a(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23678O8
    /* JADX INFO: renamed from: a */
    public final void mo144057a() {
        this.f163095c.set(this.f163093a.m144334a(this.f163094b));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23678O8
    /* JADX INFO: renamed from: a */
    public final void mo144058a(@NotNull List<Integer> list) {
        int i3 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (this.f163094b.contains(Integer.valueOf(((Number) it.next()).intValue())) && (i3 = i3 + 1) < 0) {
                    CollectionsKt.m151051w();
                }
            }
        }
        this.f163095c.addAndGet(i3);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23678O8
    /* JADX INFO: renamed from: b */
    public final void mo144059b(@NotNull List<Integer> list) {
        int i3 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (this.f163094b.contains(Integer.valueOf(((Number) it.next()).intValue())) && (i3 = i3 + 1) < 0) {
                    CollectionsKt.m151051w();
                }
            }
        }
        this.f163095c.addAndGet(-i3);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23363B8
    /* JADX INFO: renamed from: b */
    public final boolean mo143977b() {
        return this.f163095c.get() > 0;
    }
}
