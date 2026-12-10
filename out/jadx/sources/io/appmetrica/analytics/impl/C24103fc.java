package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.billinginterface.internal.BillingType;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import java.lang.reflect.Field;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fc */
/* JADX INFO: loaded from: classes7.dex */
public final class C24103fc extends C24256l5 {

    /* JADX INFO: renamed from: m */
    public final C24504uj f164798m;

    public C24103fc(@NonNull Context context, @NonNull C23937Z4 c23937z4, @NonNull C23384C4 c23384c4, @NonNull AbstractC24069e5 abstractC24069e5, @NonNull C24139gl c24139gl, @NonNull InterfaceC23371Bg interfaceC23371Bg, @NonNull ICommonExecutor iCommonExecutor, int i3, @NonNull C24504uj c24504uj, @NonNull C24626zb c24626zb) {
        super(context, c23937z4, c23384c4, abstractC24069e5, c24139gl, interfaceC23371Bg, iCommonExecutor, i3, c24626zb);
        this.f164798m = c24504uj;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24175i3 m145138a(@NonNull C24076ec c24076ec) {
        String str;
        BillingType billingType;
        Field field;
        Context context = this.f165250c;
        IHandlerExecutor iHandlerExecutorM145893a = this.f164798m.m145893a();
        Executor executorM145898f = this.f164798m.m145898f();
        try {
            Class<?> clsFindClass = ReflectionUtils.findClass("com.android.billingclient.BuildConfig");
            str = (String) ((clsFindClass == null || (field = clsFindClass.getField("VERSION_NAME")) == null) ? null : field.get(null));
        } catch (Throwable unused) {
            str = null;
        }
        if (str == null || StringsKt.m158041n0(str) || StringsKt.m157971R(str, "2.", false, 2, null) || StringsKt.m157971R(str, "3.", false, 2, null) || StringsKt.m157971R(str, "4.", false, 2, null)) {
            billingType = BillingType.NONE;
        } else {
            billingType = (!StringsKt.m157971R(str, "5.", false, 2, null) && StringsKt.m157971R(str, "6.", false, 2, null)) ? BillingType.LIBRARY_V6 : BillingType.LIBRARY_V6;
        }
        return new C24175i3(context, iHandlerExecutorM145893a, executorM145898f, billingType, new C24067e3(C23762Rl.m144537a(C24409r2.class).m144573a(this.f165250c)), new C24041d3(c24076ec, C24235ka.m145367h().m145389u().m145897e()));
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final C23493Gf m145139b(@NonNull C24076ec c24076ec) {
        C23467Fd c23467Fd = new C23467Fd(c24076ec);
        Objects.requireNonNull(c24076ec);
        return new C23493Gf(c23467Fd, new C24050dc(c24076ec), c24076ec);
    }
}
