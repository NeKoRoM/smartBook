package com.google.mlkit.common.model;

import android.net.Uri;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.internal.mlkit_common.zzq;
import com.google.android.gms.internal.mlkit_common.zzr;

/* JADX INFO: loaded from: classes11.dex */
public class LocalModel {

    /* JADX INFO: renamed from: a */
    private final String f93293a;

    /* JADX INFO: renamed from: b */
    private final String f93294b;

    /* JADX INFO: renamed from: c */
    private final Uri f93295c;

    /* JADX INFO: renamed from: d */
    private final boolean f93296d;

    /* JADX INFO: loaded from: classes5.dex */
    public static class Builder {
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocalModel)) {
            return false;
        }
        LocalModel localModel = (LocalModel) obj;
        return Objects.equal(this.f93293a, localModel.f93293a) && Objects.equal(this.f93294b, localModel.f93294b) && Objects.equal(this.f93295c, localModel.f93295c) && this.f93296d == localModel.f93296d;
    }

    public int hashCode() {
        return Objects.hashCode(this.f93293a, this.f93294b, this.f93295c, Boolean.valueOf(this.f93296d));
    }

    public String toString() {
        zzq zzqVarZza = zzr.zza(this);
        zzqVarZza.zza("absoluteFilePath", this.f93293a);
        zzqVarZza.zza("assetFilePath", this.f93294b);
        zzqVarZza.zza("uri", this.f93295c);
        zzqVarZza.zzb("isManifestFile", this.f93296d);
        return zzqVarZza.toString();
    }
}
