package io.appmetrica.analytics;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import io.appmetrica.analytics.impl.C24485u0;
import io.appmetrica.analytics.impl.C24522vb;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* JADX INFO: loaded from: classes.dex */
public class AppMetricaLibraryAdapter {

    /* JADX INFO: renamed from: a */
    private static C24485u0 f162593a = new C24485u0();

    public static void activate(@NonNull Context context) {
        f162593a.m145862a(context);
    }

    public static void reportEvent(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        C24485u0 c24485u0 = f162593a;
        C24522vb c24522vb = c24485u0.f165798b;
        if (!c24522vb.f165866b.mo143960a((Void) null).f165360a || !c24522vb.f165867c.mo143960a(str).f165360a || !c24522vb.f165868d.mo143960a(str2).f165360a || !c24522vb.f165869e.mo143960a(str3).f165360a) {
            String str4 = "Failed report event from sender: " + str + " with name = " + str2 + " and payload = " + str3;
            PublicLogger.INSTANCE.getAnonymousInstance().warning("[AppMetricaLibraryAdapterProxy]" + str4, new Object[0]);
            return;
        }
        c24485u0.f165799c.getClass();
        c24485u0.f165800d.getClass();
        ModuleEvent.Builder builderWithName = ModuleEvent.newBuilder(4).withName("appmetrica_system_event_42");
        if (str == null) {
            str = "null";
        }
        Pair pairM150704a = TuplesKt.m150704a("sender", str);
        if (str2 == null) {
            str2 = "null";
        }
        Pair pairM150704a2 = TuplesKt.m150704a(NotificationCompat.CATEGORY_EVENT, str2);
        if (str3 == null) {
            str3 = "null";
        }
        ModulesFacade.reportEvent(builderWithName.withAttributes(MapsKt.m151210o(pairM150704a, pairM150704a2, TuplesKt.m150704a("payload", str3))).build());
    }

    @VisibleForTesting
    public static void setProxy(@NonNull C24485u0 c24485u0) {
        f162593a = c24485u0;
    }
}
