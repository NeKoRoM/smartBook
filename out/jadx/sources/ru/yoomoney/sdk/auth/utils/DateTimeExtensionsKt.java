package ru.yoomoney.sdk.auth.utils;

import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;
import org.jetbrains.annotations.NotNull;
import org.threeten.p424bp.zone.TzdbZoneRulesProvider;
import org.threeten.p424bp.zone.ZoneRulesProvider;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m150671d2 = {"initThreeTen", "", "", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DateTimeExtensionsKt {
    public static final void initThreeTen(@NotNull Object obj) {
        Intrinsics.m151744j(obj, "<this>");
        if (ZoneRulesProvider.getAvailableZoneIds().isEmpty()) {
            ClassLoader classLoader = obj.getClass().getClassLoader();
            Intrinsics.m151741g(classLoader);
            InputStream resourceAsStream = classLoader.getResourceAsStream("TZDB.dat");
            try {
                TzdbZoneRulesProvider tzdbZoneRulesProvider = new TzdbZoneRulesProvider(resourceAsStream);
                CloseableKt.m151481a(resourceAsStream, null);
                ZoneRulesProvider.registerProvider(tzdbZoneRulesProvider);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(resourceAsStream, th);
                    throw th2;
                }
            }
        }
    }
}
