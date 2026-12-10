package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Hex;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: loaded from: classes7.dex */
public final class zzfrl {
    private static final Object zza = new Object();
    private final Context zzb;
    private final SharedPreferences zzc;
    private final String zzd;
    private final zzfqs zze;
    private boolean zzf;

    public zzfrl(@NonNull Context context, @NonNull int i3, @NonNull zzfqs zzfqsVar, boolean z2) {
        this.zzf = false;
        this.zzb = context;
        this.zzd = Integer.toString(i3 - 1);
        this.zzc = context.getSharedPreferences("pcvmspf", 0);
        this.zze = zzfqsVar;
        this.zzf = z2;
    }

    private final File zze(@NonNull String str) {
        return new File(new File(this.zzb.getDir("pccache", 0), this.zzd), str);
    }

    private static String zzf(@NonNull zzaxy zzaxyVar) {
        zzaxz zzaxzVarZzd = zzayb.zzd();
        zzaxzVarZzd.zze(zzaxyVar.zzc().zzk());
        zzaxzVarZzd.zza(zzaxyVar.zzc().zzj());
        zzaxzVarZzd.zzb(zzaxyVar.zzc().zza());
        zzaxzVarZzd.zzd(zzaxyVar.zzc().zzc());
        zzaxzVarZzd.zzc(zzaxyVar.zzc().zzb());
        return Hex.bytesToStringLowercase(((zzayb) zzaxzVarZzd.zzbr()).zzaV());
    }

    private final String zzg() {
        return "FBAMTD".concat(String.valueOf(this.zzd));
    }

    private final String zzh() {
        return "LATMTD".concat(String.valueOf(this.zzd));
    }

    private final void zzi(int i3, long j3) {
        this.zze.zza(i3, j3);
    }

    private final void zzj(int i3, long j3, String str) {
        this.zze.zzb(i3, j3, str);
    }

    @Nullable
    private final zzayb zzk(int i3) {
        String string = i3 == 1 ? this.zzc.getString(zzh(), null) : this.zzc.getString(zzg(), null);
        if (string == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            byte[] bArrStringToBytes = Hex.stringToBytes(string);
            zzgxp zzgxpVar = zzgxp.zzb;
            return zzayb.zzi(zzgxp.zzv(bArrStringToBytes, 0, bArrStringToBytes.length), this.zzf ? zzgyh.zza() : zzgyh.zzb());
        } catch (zzgzm unused) {
            return null;
        } catch (NullPointerException unused2) {
            zzi(2029, jCurrentTimeMillis);
            return null;
        } catch (RuntimeException unused3) {
            zzi(2032, jCurrentTimeMillis);
            return null;
        }
    }

    public final boolean zza(@NonNull zzaxy zzaxyVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            try {
                if (!zzfrf.zze(new File(zze(zzaxyVar.zzc().zzk()), "pcbc"), zzaxyVar.zzd().zzA())) {
                    zzi(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN, jCurrentTimeMillis);
                    return false;
                }
                String strZzf = zzf(zzaxyVar);
                SharedPreferences.Editor editorEdit = this.zzc.edit();
                editorEdit.putString(zzh(), strZzf);
                boolean zCommit = editorEdit.commit();
                if (zCommit) {
                    zzi(5015, jCurrentTimeMillis);
                } else {
                    zzi(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_SUCCESS, jCurrentTimeMillis);
                }
                return zCommit;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzb(@NonNull zzaxy zzaxyVar, @Nullable zzfrk zzfrkVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            try {
                zzayb zzaybVarZzk = zzk(1);
                String strZzk = zzaxyVar.zzc().zzk();
                if (zzaybVarZzk != null && zzaybVarZzk.zzk().equals(strZzk)) {
                    zzi(4014, jCurrentTimeMillis);
                    return false;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                File fileZze = zze(strZzk);
                if (fileZze.exists()) {
                    zzj(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_TIMED_OUT, jCurrentTimeMillis2, "d:" + (true != fileZze.isDirectory() ? "0" : "1") + ",f:" + (true != fileZze.isFile() ? "0" : "1"));
                    zzi(4015, jCurrentTimeMillis2);
                } else if (!fileZze.mkdirs()) {
                    zzj(4024, jCurrentTimeMillis2, "cw:".concat(true != fileZze.canWrite() ? "0" : "1"));
                    zzi(4015, jCurrentTimeMillis2);
                    return false;
                }
                File fileZze2 = zze(strZzk);
                File file = new File(fileZze2, "pcam.jar");
                File file2 = new File(fileZze2, "pcbc");
                if (!zzfrf.zze(file, zzaxyVar.zzf().zzA())) {
                    zzi(4016, jCurrentTimeMillis);
                    return false;
                }
                if (!zzfrf.zze(file2, zzaxyVar.zzd().zzA())) {
                    zzi(4017, jCurrentTimeMillis);
                    return false;
                }
                if (zzfrkVar != null && !zzfrkVar.zza(file)) {
                    zzi(4018, jCurrentTimeMillis);
                    zzfrf.zzd(fileZze2);
                    return false;
                }
                String strZzf = zzf(zzaxyVar);
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                String string = this.zzc.getString(zzh(), null);
                SharedPreferences.Editor editorEdit = this.zzc.edit();
                editorEdit.putString(zzh(), strZzf);
                if (string != null) {
                    editorEdit.putString(zzg(), string);
                }
                if (!editorEdit.commit()) {
                    zzi(4019, jCurrentTimeMillis3);
                    return false;
                }
                HashSet hashSet = new HashSet();
                zzayb zzaybVarZzk2 = zzk(1);
                if (zzaybVarZzk2 != null) {
                    hashSet.add(zzaybVarZzk2.zzk());
                }
                zzayb zzaybVarZzk3 = zzk(2);
                if (zzaybVarZzk3 != null) {
                    hashSet.add(zzaybVarZzk3.zzk());
                }
                for (File file3 : new File(this.zzb.getDir("pccache", 0), this.zzd).listFiles()) {
                    if (!hashSet.contains(file3.getName())) {
                        zzfrf.zzd(file3);
                    }
                }
                zzi(5014, jCurrentTimeMillis);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public final zzfrd zzc(int i3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            try {
                zzayb zzaybVarZzk = zzk(1);
                if (zzaybVarZzk == null) {
                    zzi(IronSourceConstants.NT_INSTANCE_COLLECT_TOKEN_FAILED, jCurrentTimeMillis);
                    return null;
                }
                File fileZze = zze(zzaybVarZzk.zzk());
                File file = new File(fileZze, "pcam.jar");
                if (!file.exists()) {
                    file = new File(fileZze, "pcam");
                }
                File file2 = new File(fileZze, "pcbc");
                File file3 = new File(fileZze, "pcopt");
                zzi(5016, jCurrentTimeMillis);
                return new zzfrd(zzaybVarZzk, file, file2, file3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzd(int i3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            try {
                zzayb zzaybVarZzk = zzk(1);
                if (zzaybVarZzk == null) {
                    zzi(4025, jCurrentTimeMillis);
                    return false;
                }
                File fileZze = zze(zzaybVarZzk.zzk());
                if (!new File(fileZze, "pcam.jar").exists()) {
                    zzi(4026, jCurrentTimeMillis);
                    return false;
                }
                if (new File(fileZze, "pcbc").exists()) {
                    zzi(5019, jCurrentTimeMillis);
                    return true;
                }
                zzi(4027, jCurrentTimeMillis);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
