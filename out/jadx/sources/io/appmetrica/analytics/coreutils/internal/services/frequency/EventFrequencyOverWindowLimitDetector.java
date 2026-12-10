package io.appmetrica.analytics.coreutils.internal.services.frequency;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¨\u0006\u0010"}, m150671d2 = {"Lio/appmetrica/analytics/coreutils/internal/services/frequency/EventFrequencyOverWindowLimitDetector;", "", "", C14170v8.h.f104159W, "", "detect", "", "window", "", "limitPerWindow", "", "updateParameters", "Lio/appmetrica/analytics/coreutils/internal/services/frequency/EventFrequencyStorage;", C14170v8.a.f103995j, "<init>", "(JILio/appmetrica/analytics/coreutils/internal/services/frequency/EventFrequencyStorage;)V", "core-utils_release"}, m150672k = 1, m150673mv = {1, 6, 0})
public final class EventFrequencyOverWindowLimitDetector {

    /* JADX INFO: renamed from: a */
    private long f162850a;

    /* JADX INFO: renamed from: b */
    private int f162851b;

    /* JADX INFO: renamed from: c */
    private final EventFrequencyStorage f162852c;

    /* JADX INFO: renamed from: d */
    private final SystemTimeProvider f162853d = new SystemTimeProvider();

    public EventFrequencyOverWindowLimitDetector(long j3, int i3, @NotNull EventFrequencyStorage eventFrequencyStorage) {
        this.f162850a = j3;
        this.f162851b = i3;
        this.f162852c = eventFrequencyStorage;
    }

    public final boolean detect(@NotNull String key) {
        long jLongValue;
        long jUptimeMillis = this.f162853d.uptimeMillis();
        EventFrequencyStorage eventFrequencyStorage = this.f162852c;
        Long windowStart = eventFrequencyStorage.getWindowStart(key);
        if (windowStart == null) {
            eventFrequencyStorage.putWindowStart(key, jUptimeMillis);
            jLongValue = jUptimeMillis;
        } else {
            jLongValue = windowStart.longValue();
        }
        long j3 = jUptimeMillis - jLongValue;
        if (j3 < 0 || j3 > this.f162850a) {
            this.f162852c.putWindowStart(key, jUptimeMillis);
            this.f162852c.putWindowOccurrencesCount(key, 1);
            return false;
        }
        Integer windowOccurrencesCount = this.f162852c.getWindowOccurrencesCount(key);
        int iIntValue = (windowOccurrencesCount != null ? windowOccurrencesCount.intValue() : 0) + 1;
        this.f162852c.putWindowOccurrencesCount(key, iIntValue);
        return iIntValue > this.f162851b;
    }

    public final synchronized void updateParameters(long window, int limitPerWindow) {
        this.f162850a = window;
        this.f162851b = limitPerWindow;
    }
}
