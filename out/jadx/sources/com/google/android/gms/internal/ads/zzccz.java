package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.common.util.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes10.dex */
public final class zzccz implements zzgd {
    private final Context zza;
    private final zzgd zzb;
    private final String zzc;
    private final int zzd;
    private final boolean zze;
    private InputStream zzf;
    private boolean zzg;
    private Uri zzh;
    private volatile zzbax zzi;
    private boolean zzj = false;
    private boolean zzk = false;
    private zzgi zzl;

    public zzccz(Context context, zzgd zzgdVar, String str, int i3, zzhd zzhdVar, zzccy zzccyVar) {
        this.zza = context;
        this.zzb = zzgdVar;
        this.zzc = str;
        this.zzd = i3;
        new AtomicLong(-1L);
        this.zze = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbW)).booleanValue();
    }

    private final boolean zzg() {
        if (!this.zze) {
            return false;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzes)).booleanValue() || this.zzj) {
            return ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzet)).booleanValue() && !this.zzk;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzn
    public final int zza(byte[] bArr, int i3, int i4) throws IOException {
        if (!this.zzg) {
            throw new IOException("Attempt to read closed CacheDataSource.");
        }
        InputStream inputStream = this.zzf;
        return inputStream != null ? inputStream.read(bArr, i3, i4) : this.zzb.zza(bArr, i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final long zzb(zzgi zzgiVar) throws IOException {
        Long l2;
        if (this.zzg) {
            throw new IOException("Attempt to open an already open CacheDataSource.");
        }
        this.zzg = true;
        Uri uri = zzgiVar.zza;
        this.zzh = uri;
        this.zzl = zzgiVar;
        this.zzi = zzbax.zza(uri);
        zzbau zzbauVarZzb = null;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzep)).booleanValue()) {
            if (this.zzi != null) {
                this.zzi.zzh = zzgiVar.zze;
                this.zzi.zzi = zzfxf.zzc(this.zzc);
                this.zzi.zzj = this.zzd;
                zzbauVarZzb = com.google.android.gms.ads.internal.zzv.zzc().zzb(this.zzi);
            }
            if (zzbauVarZzb != null && zzbauVarZzb.zze()) {
                this.zzj = zzbauVarZzb.zzg();
                this.zzk = zzbauVarZzb.zzf();
                if (!zzg()) {
                    this.zzf = zzbauVarZzb.zzc();
                    return -1L;
                }
            }
        } else if (this.zzi != null) {
            this.zzi.zzh = zzgiVar.zze;
            this.zzi.zzi = zzfxf.zzc(this.zzc);
            this.zzi.zzj = this.zzd;
            if (this.zzi.zzg) {
                l2 = (Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzer);
            } else {
                l2 = (Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzeq);
            }
            long jLongValue = l2.longValue();
            com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime();
            com.google.android.gms.ads.internal.zzv.zzd();
            Future futureZza = zzbbi.zza(this.zza, this.zzi);
            try {
                try {
                    zzbbj zzbbjVar = (zzbbj) futureZza.get(jLongValue, TimeUnit.MILLISECONDS);
                    zzbbjVar.zzd();
                    this.zzj = zzbbjVar.zzf();
                    this.zzk = zzbbjVar.zze();
                    zzbbjVar.zza();
                    if (!zzg()) {
                        this.zzf = zzbbjVar.zzc();
                    }
                } catch (InterruptedException unused) {
                    futureZza.cancel(false);
                    Thread.currentThread().interrupt();
                } catch (ExecutionException | TimeoutException unused2) {
                    futureZza.cancel(false);
                }
            } catch (Throwable unused3) {
            }
            com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime();
            throw null;
        }
        if (this.zzi != null) {
            zzgg zzggVarZza = zzgiVar.zza();
            zzggVarZza.zzd(Uri.parse(this.zzi.zza));
            this.zzl = zzggVarZza.zze();
        }
        return this.zzb.zzb(this.zzl);
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final Uri zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final void zzd() throws IOException {
        if (!this.zzg) {
            throw new IOException("Attempt to close an already closed CacheDataSource.");
        }
        this.zzg = false;
        this.zzh = null;
        InputStream inputStream = this.zzf;
        if (inputStream == null) {
            this.zzb.zzd();
        } else {
            IOUtils.closeQuietly(inputStream);
            this.zzf = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final /* synthetic */ Map zze() {
        return Collections.emptyMap();
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final void zzf(zzhd zzhdVar) {
    }
}
