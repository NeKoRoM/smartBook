package com.google.android.gms.internal.mlkit_language_id_common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ValueEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
final class zzas implements ValueEncoderContext {
    private boolean zza = false;
    private boolean zzb = false;
    private FieldDescriptor zzc;
    private final zzao zzd;

    zzas(zzao zzaoVar) {
        this.zzd = zzaoVar;
    }

    private final void zzb() {
        if (this.zza) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.zza = true;
    }

    @NonNull
    public final ValueEncoderContext add(double d3) throws IOException {
        zzb();
        this.zzd.zza(this.zzc, d3, this.zzb);
        return this;
    }

    @NonNull
    public final ValueEncoderContext add(float f3) throws IOException {
        zzb();
        this.zzd.zzb(this.zzc, f3, this.zzb);
        return this;
    }

    @NonNull
    public final ValueEncoderContext add(int i3) throws IOException {
        zzb();
        this.zzd.zzd(this.zzc, i3, this.zzb);
        return this;
    }

    @NonNull
    public final ValueEncoderContext add(long j3) throws IOException {
        zzb();
        this.zzd.zze(this.zzc, j3, this.zzb);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public final ValueEncoderContext add(@Nullable String str) throws IOException {
        zzb();
        this.zzd.zzc(this.zzc, str, this.zzb);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public final ValueEncoderContext add(boolean z2) throws IOException {
        zzb();
        this.zzd.zzd(this.zzc, z2 ? 1 : 0, this.zzb);
        return this;
    }

    @NonNull
    public final ValueEncoderContext add(@NonNull byte[] bArr) throws IOException {
        zzb();
        this.zzd.zzc(this.zzc, bArr, this.zzb);
        return this;
    }

    final void zza(FieldDescriptor fieldDescriptor, boolean z2) {
        this.zza = false;
        this.zzc = fieldDescriptor;
        this.zzb = z2;
    }
}
