package com.google.firebase.remoteconfig.interop.rollouts;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_RolloutsState extends RolloutsState {

    /* JADX INFO: renamed from: a */
    private final Set f92072a;

    AutoValue_RolloutsState(Set set) {
        if (set == null) {
            throw new NullPointerException("Null rolloutAssignments");
        }
        this.f92072a = set;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutsState
    /* JADX INFO: renamed from: b */
    public Set mo86656b() {
        return this.f92072a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RolloutsState) {
            return this.f92072a.equals(((RolloutsState) obj).mo86656b());
        }
        return false;
    }

    public int hashCode() {
        return this.f92072a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f92072a + "}";
    }
}
