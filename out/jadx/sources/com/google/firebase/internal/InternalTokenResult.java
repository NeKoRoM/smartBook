package com.google.firebase.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes12.dex */
@KeepForSdk
public class InternalTokenResult {

    /* JADX INFO: renamed from: a */
    private String f91109a;

    public boolean equals(Object obj) {
        if (obj instanceof InternalTokenResult) {
            return Objects.equal(this.f91109a, ((InternalTokenResult) obj).f91109a);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.f91109a);
    }

    public String toString() {
        return Objects.toStringHelper(this).add("token", this.f91109a).toString();
    }
}
