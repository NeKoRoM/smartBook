package com.google.android.gms.internal.mlkit_language_id;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.ConfigurationCompat;
import androidx.core.os.LocaleListCompat;
import com.google.android.gms.common.internal.LibraryVersion;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.CommonUtils;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes13.dex */
public final class zzlh {

    @Nullable
    private static zzs zza;
    private static final zzu zzb = zzu.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    private final String zzc;
    private final String zzd;
    private final zzlg zze;
    private final SharedPrefManager zzf;
    private final Task zzg;
    private final Task zzh;
    private final String zzi;
    private final int zzj;
    private final Map zzk = new HashMap();
    private final Map zzl = new HashMap();

    public zzlh(Context context, final SharedPrefManager sharedPrefManager, zzlg zzlgVar, String str) {
        this.zzc = context.getPackageName();
        this.zzd = CommonUtils.m87739a(context);
        this.zzf = sharedPrefManager;
        this.zze = zzlgVar;
        zzlr.zza();
        this.zzi = str;
        this.zzg = MLTaskExecutor.m87742b().m87746c(new Callable() { // from class: com.google.android.gms.internal.mlkit_language_id.zzld
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zza();
            }
        });
        MLTaskExecutor mLTaskExecutorM87742b = MLTaskExecutor.m87742b();
        sharedPrefManager.getClass();
        this.zzh = mLTaskExecutorM87742b.m87746c(new Callable() { // from class: com.google.android.gms.internal.mlkit_language_id.zzle
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return sharedPrefManager.m87783h();
            }
        });
        zzu zzuVar = zzb;
        this.zzj = zzuVar.containsKey(str) ? DynamiteModule.getRemoteVersion(context, (String) zzuVar.get(str)) : -1;
    }

    @NonNull
    private static synchronized zzs zzd() {
        try {
            zzs zzsVar = zza;
            if (zzsVar != null) {
                return zzsVar;
            }
            LocaleListCompat localeListCompatM27427a = ConfigurationCompat.m27427a(Resources.getSystem().getConfiguration());
            zzp zzpVar = new zzp();
            for (int i3 = 0; i3 < localeListCompatM27427a.m27444g(); i3++) {
                zzpVar.zzb(CommonUtils.m87740b(localeListCompatM27427a.m27442d(i3)));
            }
            zzs zzsVarZzc = zzpVar.zzc();
            zza = zzsVarZzc;
            return zzsVarZzc;
        } catch (Throwable th) {
            throw th;
        }
    }

    final /* synthetic */ String zza() throws Exception {
        return LibraryVersion.getInstance().getVersion(this.zzi);
    }

    final /* synthetic */ void zzb(zzkz zzkzVar, zzhv zzhvVar, String str) {
        zzkzVar.zza(zzhvVar);
        String strZzc = zzkzVar.zzc();
        zzjt zzjtVar = new zzjt();
        zzjtVar.zzb(this.zzc);
        zzjtVar.zzc(this.zzd);
        zzjtVar.zzh(zzd());
        zzjtVar.zzg(Boolean.TRUE);
        zzjtVar.zzl(strZzc);
        zzjtVar.zzj(str);
        zzjtVar.zzi(this.zzh.isSuccessful() ? (String) this.zzh.getResult() : this.zzf.m87783h());
        zzjtVar.zzd(10);
        zzjtVar.zzk(Integer.valueOf(this.zzj));
        zzkzVar.zzb(zzjtVar);
        this.zze.zza(zzkzVar);
    }

    public final void zzc(final zzkz zzkzVar, final zzhv zzhvVar) {
        final String version = this.zzg.isSuccessful() ? (String) this.zzg.getResult() : LibraryVersion.getInstance().getVersion(this.zzi);
        MLTaskExecutor.m87743f().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_language_id.zzlf
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(zzkzVar, zzhvVar, version);
            }
        });
    }
}
