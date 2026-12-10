package com.google.mlkit.common.model;

import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.internal.mlkit_common.zzq;
import com.google.android.gms.internal.mlkit_common.zzr;

/* JADX INFO: loaded from: classes4.dex */
public abstract class RemoteModelSource {

    /* JADX INFO: renamed from: a */
    private final String f93306a;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (obj.getClass().equals(getClass())) {
            return Objects.equal(this.f93306a, ((RemoteModelSource) obj).f93306a);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.f93306a);
    }

    public String toString() {
        zzq zzqVarZzb = zzr.zzb("RemoteModelSource");
        zzqVarZzb.zza("firebaseModelName", this.f93306a);
        return zzqVarZzb.toString();
    }
}
