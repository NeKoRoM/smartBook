package io.appmetrica.analytics.impl;

import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.V8 */
/* JADX INFO: loaded from: classes11.dex */
public final class C23845V8 extends AbstractC23779Se {

    /* JADX INFO: renamed from: a */
    public final C23543Ih f163945a;

    /* JADX INFO: renamed from: b */
    public final HashMap f163946b;

    /* JADX INFO: renamed from: c */
    public final C23434E4 f163947c;

    public C23845V8(C24123g5 c24123g5) {
        C23543Ih c23543Ih = new C23543Ih(c24123g5);
        this.f163945a = c23543Ih;
        this.f163947c = new C23434E4(c23543Ih);
        this.f163946b = m144662a();
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23779Se
    /* JADX INFO: renamed from: a */
    public final AbstractC23821U8 mo144490a(int i3) {
        LinkedList linkedList = new LinkedList();
        EnumC23871Wa enumC23871WaM144697a = EnumC23871Wa.m144697a(i3);
        C23434E4 c23434e4 = this.f163947c;
        if (c23434e4 != null) {
            c23434e4.m144087a(enumC23871WaM144697a, linkedList);
        }
        AbstractC24261la abstractC24261la = (AbstractC24261la) this.f163946b.get(enumC23871WaM144697a);
        if (abstractC24261la != null) {
            abstractC24261la.mo143959a(linkedList);
        }
        return new C23797T8(linkedList);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final AbstractC24261la m144661a(EnumC23871Wa enumC23871Wa) {
        return (AbstractC24261la) this.f163946b.get(enumC23871Wa);
    }

    /* JADX INFO: renamed from: a */
    public final HashMap m144662a() {
        HashMap map = new HashMap();
        map.put(EnumC23871Wa.EVENT_TYPE_ACTIVATION, new C24144h(this.f163945a));
        map.put(EnumC23871Wa.EVENT_TYPE_START, new C23474Fk(this.f163945a));
        map.put(EnumC23871Wa.EVENT_TYPE_REGULAR, new C23900Xf(this.f163945a));
        C24049db c24049db = new C24049db(this.f163945a);
        map.put(EnumC23871Wa.EVENT_TYPE_EXCEPTION_USER_PROTOBUF, c24049db);
        map.put(EnumC23871Wa.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF, c24049db);
        map.put(EnumC23871Wa.EVENT_TYPE_SEND_REFERRER, c24049db);
        map.put(EnumC23871Wa.EVENT_TYPE_CUSTOM_EVENT, c24049db);
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_SET_SESSION_EXTRA;
        C23543Ih c23543Ih = this.f163945a;
        map.put(enumC23871Wa, new C23350Ak(c23543Ih, c23543Ih.f163405t));
        map.put(EnumC23871Wa.EVENT_TYPE_APP_OPEN, new C24080eg(this.f163945a));
        map.put(EnumC23871Wa.EVENT_TYPE_PURGE_BUFFER, new C24133gf(this.f163945a));
        map.put(EnumC23871Wa.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, new C24439s6(this.f163945a));
        map.put(EnumC23871Wa.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF, new C23636Me(this.f163945a));
        map.put(EnumC23871Wa.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE, new C23763Rm(this.f163945a));
        C23740Qm c23740Qm = new C23740Qm(this.f163945a);
        map.put(EnumC23871Wa.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF, c23740Qm);
        map.put(EnumC23871Wa.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT, c23740Qm);
        map.put(EnumC23871Wa.EVENT_TYPE_ANR, c24049db);
        EnumC23871Wa enumC23871Wa2 = EnumC23871Wa.EVENT_TYPE_APP_ENVIRONMENT_UPDATED;
        C23543Ih c23543Ih2 = this.f163945a;
        map.put(enumC23871Wa2, new C23350Ak(c23543Ih2, c23543Ih2.f163390e));
        EnumC23871Wa enumC23871Wa3 = EnumC23871Wa.EVENT_TYPE_APP_ENVIRONMENT_CLEARED;
        C23543Ih c23543Ih3 = this.f163945a;
        map.put(enumC23871Wa3, new C23350Ak(c23543Ih3, c23543Ih3.f163391f));
        map.put(EnumC23871Wa.EVENT_TYPE_SEND_USER_PROFILE, c24049db);
        EnumC23871Wa enumC23871Wa4 = EnumC23871Wa.EVENT_TYPE_SET_USER_PROFILE_ID;
        C23543Ih c23543Ih4 = this.f163945a;
        map.put(enumC23871Wa4, new C23350Ak(c23543Ih4, c23543Ih4.f163396k));
        map.put(EnumC23871Wa.EVENT_TYPE_SEND_REVENUE_EVENT, c24049db);
        map.put(EnumC23871Wa.EVENT_TYPE_SEND_AD_REVENUE_EVENT, c24049db);
        map.put(EnumC23871Wa.EVENT_TYPE_CLEANUP, c24049db);
        map.put(EnumC23871Wa.EVENT_TYPE_SEND_ECOMMERCE_EVENT, c24049db);
        map.put(EnumC23871Wa.EVENT_TYPE_WEBVIEW_SYNC, c24049db);
        map.put(EnumC23871Wa.EVENT_CLIENT_EXTERNAL_ATTRIBUTION, new C23364B9(this.f163945a));
        return map;
    }

    /* JADX INFO: renamed from: a */
    public final void m144663a(EnumC23871Wa enumC23871Wa, AbstractC24261la abstractC24261la) {
        this.f163946b.put(enumC23871Wa, abstractC24261la);
    }

    /* JADX INFO: renamed from: b */
    public final C23543Ih m144664b() {
        return this.f163945a;
    }
}
