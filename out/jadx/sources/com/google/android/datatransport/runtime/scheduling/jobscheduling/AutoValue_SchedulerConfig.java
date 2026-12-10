package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.time.Clock;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
final class AutoValue_SchedulerConfig extends SchedulerConfig {

    /* JADX INFO: renamed from: a */
    private final Clock f73148a;

    /* JADX INFO: renamed from: b */
    private final Map f73149b;

    AutoValue_SchedulerConfig(Clock clock, Map map) {
        if (clock == null) {
            throw new NullPointerException("Null clock");
        }
        this.f73148a = clock;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f73149b = map;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    /* JADX INFO: renamed from: e */
    Clock mo66930e() {
        return this.f73148a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig)) {
            return false;
        }
        SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
        return this.f73148a.equals(schedulerConfig.mo66930e()) && this.f73149b.equals(schedulerConfig.mo66931h());
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    /* JADX INFO: renamed from: h */
    Map mo66931h() {
        return this.f73149b;
    }

    public int hashCode() {
        return ((this.f73148a.hashCode() ^ 1000003) * 1000003) ^ this.f73149b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f73148a + ", values=" + this.f73149b + "}";
    }
}
