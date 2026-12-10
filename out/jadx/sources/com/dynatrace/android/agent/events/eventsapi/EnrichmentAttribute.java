package com.dynatrace.android.agent.events.eventsapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public class EnrichmentAttribute implements Comparable<EnrichmentAttribute> {

    /* JADX INFO: renamed from: g */
    private static final OverridingStrategy f68810g = new OverridingStrategy() { // from class: com.dynatrace.android.agent.events.eventsapi.EnrichmentAttribute.1
    };

    /* JADX INFO: renamed from: h */
    private static final OverridingStrategy f68811h = new OverridingStrategy() { // from class: com.dynatrace.android.agent.events.eventsapi.EnrichmentAttribute.2
    };

    /* JADX INFO: renamed from: b */
    private final String f68812b;

    /* JADX INFO: renamed from: c */
    private final Object f68813c;

    /* JADX INFO: renamed from: d */
    private final OverridingStrategy f68814d;

    /* JADX INFO: renamed from: f */
    private final boolean f68815f;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(EnrichmentAttribute enrichmentAttribute) {
        return this.f68812b.compareTo(enrichmentAttribute.f68812b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EnrichmentAttribute enrichmentAttribute = (EnrichmentAttribute) obj;
        return Objects.equals(this.f68812b, enrichmentAttribute.f68812b) && Objects.equals(this.f68813c, enrichmentAttribute.f68813c) && Objects.equals(this.f68814d, enrichmentAttribute.f68814d) && this.f68815f == enrichmentAttribute.f68815f;
    }

    public int hashCode() {
        return Objects.hash(this.f68812b, this.f68813c, this.f68814d, Boolean.valueOf(this.f68815f));
    }

    public String toString() {
        return "EnrichmentAttribute{key='" + this.f68812b + "', value=" + this.f68813c + ", overridingStrategy=" + this.f68814d + ", addToOverridableKeys=" + this.f68815f + '}';
    }
}
