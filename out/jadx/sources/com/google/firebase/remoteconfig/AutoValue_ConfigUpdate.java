package com.google.firebase.remoteconfig;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_ConfigUpdate extends ConfigUpdate {

    /* JADX INFO: renamed from: a */
    private final Set f91840a;

    AutoValue_ConfigUpdate(Set set) {
        if (set == null) {
            throw new NullPointerException("Null updatedKeys");
        }
        this.f91840a = set;
    }

    @Override // com.google.firebase.remoteconfig.ConfigUpdate
    /* JADX INFO: renamed from: b */
    public Set mo86384b() {
        return this.f91840a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ConfigUpdate) {
            return this.f91840a.equals(((ConfigUpdate) obj).mo86384b());
        }
        return false;
    }

    public int hashCode() {
        return this.f91840a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ConfigUpdate{updatedKeys=" + this.f91840a + "}";
    }
}
