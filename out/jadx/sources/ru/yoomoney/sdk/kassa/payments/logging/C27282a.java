package ru.yoomoney.sdk.kassa.payments.logging;

import android.content.Context;
import android.util.Log;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.metrics.C27317g1;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.utils.C27871f;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.logging.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C27282a implements InterfaceC27313f0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27313f0 f192615a;

    /* JADX INFO: renamed from: b */
    public final boolean f192616b;

    /* JADX INFO: renamed from: c */
    public final Context f192617c;

    public C27282a(C27317g1 reporter, boolean z2, Context context) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(context, "context");
        this.f192615a = reporter;
        this.f192616b = z2;
        this.f192617c = context;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0
    /* JADX INFO: renamed from: a */
    public final void mo167018a(String name, String arg) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(arg, "arg");
        if (this.f192616b && C27871f.m167198a(this.f192617c)) {
            Log.d("ANALYTICS_EVENT", name + " - " + arg);
        }
        this.f192615a.mo167018a(name, arg);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0
    /* JADX INFO: renamed from: a */
    public final void mo167019a(boolean z2) {
        Intrinsics.m151744j("close3dsScreen", "name");
        if (this.f192616b && C27871f.m167198a(this.f192617c)) {
            Log.d("ANALYTICS_EVENT", "close3dsScreen - " + z2);
        }
        this.f192615a.mo167019a(z2);
    }

    @Override // ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0
    /* JADX INFO: renamed from: c */
    public final void mo167020c(String name, List list) {
        Intrinsics.m151744j(name, "name");
        if (this.f192616b && C27871f.m167198a(this.f192617c)) {
            if (list == null) {
                Log.d("ANALYTICS_EVENT", name);
            } else {
                Log.d("ANALYTICS_EVENT", name + ' ' + CollectionsKt.m151091E0(list, StringUtils.COMMA, null, null, 0, null, null, 62, null));
            }
        }
        this.f192615a.mo167020c(name, list);
    }
}
