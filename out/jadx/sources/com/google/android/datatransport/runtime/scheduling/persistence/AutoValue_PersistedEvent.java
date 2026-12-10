package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;

/* JADX INFO: loaded from: classes.dex */
final class AutoValue_PersistedEvent extends PersistedEvent {

    /* JADX INFO: renamed from: a */
    private final long f73230a;

    /* JADX INFO: renamed from: b */
    private final TransportContext f73231b;

    /* JADX INFO: renamed from: c */
    private final EventInternal f73232c;

    AutoValue_PersistedEvent(long j3, TransportContext transportContext, EventInternal eventInternal) {
        this.f73230a = j3;
        if (transportContext == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f73231b = transportContext;
        if (eventInternal == null) {
            throw new NullPointerException("Null event");
        }
        this.f73232c = eventInternal;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    /* JADX INFO: renamed from: b */
    public EventInternal mo66999b() {
        return this.f73232c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    /* JADX INFO: renamed from: c */
    public long mo67000c() {
        return this.f73230a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent
    /* JADX INFO: renamed from: d */
    public TransportContext mo67001d() {
        return this.f73231b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PersistedEvent)) {
            return false;
        }
        PersistedEvent persistedEvent = (PersistedEvent) obj;
        return this.f73230a == persistedEvent.mo67000c() && this.f73231b.equals(persistedEvent.mo67001d()) && this.f73232c.equals(persistedEvent.mo66999b());
    }

    public int hashCode() {
        long j3 = this.f73230a;
        return this.f73232c.hashCode() ^ ((((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003) ^ this.f73231b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f73230a + ", transportContext=" + this.f73231b + ", event=" + this.f73232c + "}";
    }
}
