package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.KotlinVersion;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sg */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC24449sg implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        TimePassedChecker timePassedChecker = new TimePassedChecker();
        SystemTimeProvider systemTimeProvider = new SystemTimeProvider();
        C24395qe c24395qeM145391w = C24235ka.f165164C.m145391w();
        if (timePassedChecker.didTimePassMillis(c24395qeM145391w.m145728f(), TimeUnit.DAYS.toMillis(1L), "[ReportKotlinVersionTask]")) {
            KotlinVersion kotlinVersion = KotlinVersion.CURRENT;
            Pair pairM150704a = TuplesKt.m150704a("major", Integer.valueOf(kotlinVersion.getMajor()));
            Pair pairM150704a2 = TuplesKt.m150704a("minor", Integer.valueOf(kotlinVersion.getMinor()));
            Pair pairM150704a3 = TuplesKt.m150704a("patch", Integer.valueOf(kotlinVersion.getPatch()));
            StringBuilder sb = new StringBuilder();
            sb.append(kotlinVersion.getMajor());
            sb.append('.');
            sb.append(kotlinVersion.getMinor());
            sb.append('.');
            sb.append(kotlinVersion.getPatch());
            Map mapO = MapsKt.m151210o(pairM150704a, pairM150704a2, pairM150704a3, TuplesKt.m150704a("version", sb.toString()));
            C24110fj c24110fj = AbstractC23472Fi.f163245a;
            c24110fj.getClass();
            c24110fj.m145146a(new C24057dj("kotlin_version", mapO));
            c24395qeM145391w.m145722c(systemTimeProvider.currentTimeMillis()).m145629b();
        }
    }
}
