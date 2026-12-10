package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.location.Location;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ho0 {

    /* JADX INFO: renamed from: f */
    @NotNull
    private static final Object f153274f = new Object();

    /* JADX INFO: renamed from: g */
    @Nullable
    private static volatile ho0 f153275g;

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f153276h = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ko0 f153277a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final jo0 f153278b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final wp1 f153279c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final rq1 f153280d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Context f153281e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ho0$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C21745a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static ho0 m137076a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            if (ho0.f153275g == null) {
                synchronized (ho0.f153274f) {
                    try {
                        if (ho0.f153275g == null) {
                            ho0.f153275g = new ho0(context);
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            ho0 ho0Var = ho0.f153275g;
            if (ho0Var != null) {
                return ho0Var;
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    /* synthetic */ ho0(Context context) {
        ko0 ko0Var = new ko0();
        jo0 jo0Var = new jo0();
        int i3 = wp1.f160607l;
        this(context, ko0Var, jo0Var, wp1.C22708a.m142505a(), new rq1());
    }

    private ho0(Context context, ko0 ko0Var, jo0 jo0Var, wp1 wp1Var, rq1 rq1Var) {
        this.f153277a = ko0Var;
        this.f153278b = jo0Var;
        this.f153279c = wp1Var;
        this.f153280d = rq1Var;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f153281e = applicationContext;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    @Nullable
    /* JADX INFO: renamed from: c */
    public final Location m137075c() {
        Location locationM138295a;
        synchronized (f153274f) {
            try {
                if (this.f153279c.m142495d()) {
                    rq1 rq1Var = this.f153280d;
                    Context context = this.f153281e;
                    rq1Var.getClass();
                    Intrinsics.m151744j(context, "context");
                    if (rq1.m140442a(context)) {
                        locationM138295a = null;
                    } else {
                        jo0 jo0Var = this.f153278b;
                        Context context2 = this.f153281e;
                        jo0Var.getClass();
                        ArrayList arrayListM137813a = jo0.m137813a(context2);
                        List listC = CollectionsKt.m151031c();
                        Iterator it = arrayListM137813a.iterator();
                        while (it.hasNext()) {
                            Location locationMo136124a = ((io0) it.next()).mo136124a();
                            if (locationMo136124a != null) {
                                listC.add(locationMo136124a);
                            }
                        }
                        locationM138295a = this.f153277a.m138295a(CollectionsKt.m151029a(listC));
                    }
                } else {
                    locationM138295a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return locationM138295a;
    }
}
