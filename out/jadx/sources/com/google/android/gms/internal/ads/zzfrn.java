package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfrn {
    private static final HashMap zza = new HashMap();
    private final Context zzb;
    private final zzfro zzc;
    private final zzfpp zzd;
    private final zzfpk zze;

    @Nullable
    private zzfrc zzf;
    private final Object zzg = new Object();

    public zzfrn(@NonNull Context context, @NonNull zzfro zzfroVar, @NonNull zzfpp zzfppVar, @NonNull zzfpk zzfpkVar) {
        this.zzb = context;
        this.zzc = zzfroVar;
        this.zzd = zzfppVar;
        this.zze = zzfpkVar;
    }

    private final synchronized Class zzd(@NonNull zzfrd zzfrdVar) throws zzfrm {
        try {
            String strZzk = zzfrdVar.zza().zzk();
            HashMap map = zza;
            Class cls = (Class) map.get(strZzk);
            if (cls != null) {
                return cls;
            }
            try {
                if (!this.zze.zza(zzfrdVar.zzc())) {
                    throw new zzfrm(2026, "VM did not pass signature verification");
                }
                try {
                    File fileZzb = zzfrdVar.zzb();
                    if (!fileZzb.exists()) {
                        fileZzb.mkdirs();
                    }
                    Class<?> clsLoadClass = new DexClassLoader(zzfrdVar.zzc().getAbsolutePath(), fileZzb.getAbsolutePath(), null, this.zzb.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                    map.put(strZzk, clsLoadClass);
                    return clsLoadClass;
                } catch (ClassNotFoundException e3) {
                    e = e3;
                    throw new zzfrm(AdError.REMOTE_ADS_SERVICE_ERROR, e);
                } catch (IllegalArgumentException e4) {
                    e = e4;
                    throw new zzfrm(AdError.REMOTE_ADS_SERVICE_ERROR, e);
                } catch (SecurityException e5) {
                    e = e5;
                    throw new zzfrm(AdError.REMOTE_ADS_SERVICE_ERROR, e);
                }
            } catch (GeneralSecurityException e6) {
                throw new zzfrm(2026, e6);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public final zzfps zza() {
        zzfrc zzfrcVar;
        synchronized (this.zzg) {
            zzfrcVar = this.zzf;
        }
        return zzfrcVar;
    }

    @Nullable
    public final zzfrd zzb() {
        synchronized (this.zzg) {
            try {
                zzfrc zzfrcVar = this.zzf;
                if (zzfrcVar == null) {
                    return null;
                }
                return zzfrcVar.zzf();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzc(@NonNull zzfrd zzfrdVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                zzfrc zzfrcVar = new zzfrc(zzd(zzfrdVar).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.zzb, "msa-r", zzfrdVar.zze(), null, new Bundle(), 2), zzfrdVar, this.zzc, this.zzd);
                if (!zzfrcVar.zzh()) {
                    throw new zzfrm(4000, "init failed");
                }
                int iZze = zzfrcVar.zze();
                if (iZze != 0) {
                    throw new zzfrm(4001, "ci: " + iZze);
                }
                synchronized (this.zzg) {
                    try {
                        zzfrc zzfrcVar2 = this.zzf;
                        if (zzfrcVar2 != null) {
                            try {
                                zzfrcVar2.zzg();
                            } catch (zzfrm e3) {
                                this.zzd.zzc(e3.zza(), -1L, e3);
                            }
                        }
                        this.zzf = zzfrcVar;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.zzd.zzd(3000, System.currentTimeMillis() - jCurrentTimeMillis);
                return true;
            } catch (Exception e4) {
                throw new zzfrm(2004, e4);
            }
        } catch (zzfrm e5) {
            this.zzd.zzc(e5.zza(), System.currentTimeMillis() - jCurrentTimeMillis, e5);
            return false;
        } catch (Exception e6) {
            this.zzd.zzc(4010, System.currentTimeMillis() - jCurrentTimeMillis, e6);
            return false;
        }
    }
}
