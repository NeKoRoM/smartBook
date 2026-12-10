package com.jakewharton.threetenabp;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import org.threeten.p424bp.zone.ZoneRulesInitializer;

/* JADX INFO: loaded from: classes5.dex */
public final class AndroidThreeTen {

    /* JADX INFO: renamed from: a */
    private static final AtomicBoolean f104962a = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public static void m99273a(Context context) {
        m99274b(context, "org/threeten/bp/TZDB.dat");
    }

    /* JADX INFO: renamed from: b */
    public static void m99274b(Context context, String str) {
        if (f104962a.getAndSet(true)) {
            return;
        }
        ZoneRulesInitializer.setInitializer(new AssetsZoneRulesInitializer(context, str));
    }
}
