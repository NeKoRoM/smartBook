package com.google.android.gms.internal.mlkit_language_id;

/* JADX INFO: loaded from: classes.dex */
final class zzag implements zzal {
    private final int zza;
    private final zzak zzb;

    zzag(int i3, zzak zzakVar) {
        this.zza = i3;
        this.zzb = zzakVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return zzal.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzal)) {
            return false;
        }
        zzal zzalVar = (zzal) obj;
        return this.zza == zzalVar.zza() && this.zzb.equals(zzalVar.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.zza ^ 14552422) + (this.zzb.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.zza + "intEncoding=" + this.zzb + ')';
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzal
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzal
    public final zzak zzb() {
        return this.zzb;
    }
}
