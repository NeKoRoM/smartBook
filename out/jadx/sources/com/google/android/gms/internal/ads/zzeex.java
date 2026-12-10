package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.annotation.Nullable;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
public final class zzeex {

    @Nullable
    private MeasurementManagerFutures zza;
    private final Context zzb;

    zzeex(Context context) {
        this.zzb = context;
    }

    public final ListenableFuture zza() {
        try {
            MeasurementManagerFutures measurementManagerFuturesM39318a = MeasurementManagerFutures.m39318a(this.zzb);
            this.zza = measurementManagerFuturesM39318a;
            return measurementManagerFuturesM39318a == null ? zzgei.zzg(new IllegalStateException("MeasurementManagerFutures is null")) : measurementManagerFuturesM39318a.mo39319b();
        } catch (Exception e3) {
            return zzgei.zzg(e3);
        }
    }

    public final ListenableFuture zzb(Uri uri, InputEvent inputEvent) {
        try {
            MeasurementManagerFutures measurementManagerFutures = this.zza;
            Objects.requireNonNull(measurementManagerFutures);
            return measurementManagerFutures.mo39320c(uri, inputEvent);
        } catch (Exception e3) {
            return zzgei.zzg(e3);
        }
    }
}
