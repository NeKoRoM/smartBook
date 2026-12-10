package com.google.mlkit.p202nl.languageid;

import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByNative;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_language_id_common.zze;
import com.google.android.gms.internal.mlkit_language_id_common.zzf;
import com.google.android.gms.internal.mlkit_language_id_common.zzg;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@UsedByNative("language_id_jni.cc")
public final class IdentifiedLanguage {

    /* JADX INFO: renamed from: a */
    private final String f93465a;

    /* JADX INFO: renamed from: b */
    private final float f93466b;

    @UsedByNative("language_id_jni.cc")
    @KeepForSdk
    public IdentifiedLanguage(@NonNull String str, float f3) {
        this.f93465a = str;
        this.f93466b = f3;
    }

    /* JADX INFO: renamed from: a */
    public float m87850a() {
        return this.f93466b;
    }

    /* JADX INFO: renamed from: b */
    public String m87851b() {
        return this.f93465a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IdentifiedLanguage)) {
            return false;
        }
        IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage) obj;
        return Float.compare(identifiedLanguage.f93466b, this.f93466b) == 0 && zzg.zza(this.f93465a, identifiedLanguage.f93465a);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f93465a, Float.valueOf(this.f93466b)});
    }

    public String toString() {
        zze zzeVarZza = zzf.zza(this);
        zzeVarZza.zzb("languageTag", this.f93465a);
        zzeVarZza.zza("confidence", this.f93466b);
        return zzeVarZza.toString();
    }
}
