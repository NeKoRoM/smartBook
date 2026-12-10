package com.google.mlkit.p202nl.languageid.thin.internal;

import android.content.Context;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_language_id.zzhl;
import com.google.android.gms.internal.mlkit_language_id.zzht;
import com.google.android.gms.internal.mlkit_language_id.zzhu;
import com.google.android.gms.internal.mlkit_language_id.zzhv;
import com.google.android.gms.internal.mlkit_language_id.zzhw;
import com.google.android.gms.internal.mlkit_language_id.zzir;
import com.google.android.gms.internal.mlkit_language_id.zzko;
import com.google.android.gms.internal.mlkit_language_id.zzkq;
import com.google.android.gms.internal.mlkit_language_id.zzks;
import com.google.android.gms.internal.mlkit_language_id.zzku;
import com.google.android.gms.internal.mlkit_language_id.zzlh;
import com.google.android.gms.internal.mlkit_language_id.zzli;
import com.google.android.gms.internal.mlkit_language_id.zzlq;
import com.google.android.gms.internal.mlkit_language_id.zzs;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.p202nl.languageid.IdentifiedLanguage;
import com.google.mlkit.p202nl.languageid.LanguageIdentificationOptions;
import com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierDelegate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzb implements LanguageIdentifierDelegate {

    /* JADX INFO: renamed from: f */
    private static final zzs f93508f = zzs.zzj("com.google.android.gms.mlkit.langid", "com.google.android.gms.mlkit.nlclassifier", "com.google.android.gms.tflite_dynamite");

    /* JADX INFO: renamed from: a */
    private final Context f93509a;

    /* JADX INFO: renamed from: b */
    private final LanguageIdentificationOptions f93510b;

    /* JADX INFO: renamed from: c */
    private final zzlh f93511c = zzlq.zzb("play-services-mlkit-language-id");

    /* JADX INFO: renamed from: d */
    private boolean f93512d;

    /* JADX INFO: renamed from: e */
    private zzko f93513e;

    zzb(Context context, LanguageIdentificationOptions languageIdentificationOptions) {
        this.f93509a = context;
        this.f93510b = languageIdentificationOptions;
    }

    /* JADX INFO: renamed from: c */
    private final void m87873c(long j3, zzhu zzhuVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        zzlh zzlhVar = this.f93511c;
        zzhw zzhwVar = new zzhw();
        zzhwVar.zzc(zzht.TYPE_THIN);
        zzir zzirVar = new zzir();
        zzhl zzhlVar = new zzhl();
        zzhlVar.zza(Long.valueOf(jElapsedRealtime - j3));
        zzhlVar.zzb(zzhuVar);
        zzirVar.zzb(zzhlVar.zzc());
        zzhwVar.zze(zzirVar.zzc());
        zzlhVar.zzc(zzli.zze(zzhwVar), zzhv.ON_DEVICE_LANGUAGE_IDENTIFICATION_LOAD);
    }

    @Override // com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierDelegate
    /* JADX INFO: renamed from: a */
    public final List mo87858a(String str, float f3) throws MlKitException {
        if (this.f93513e == null) {
            m87874b();
        }
        try {
            List<zzks> listZzd = ((zzko) Preconditions.checkNotNull(this.f93513e)).zzd(str, f3);
            ArrayList arrayList = new ArrayList();
            for (zzks zzksVar : listZzd) {
                arrayList.add(new IdentifiedLanguage(zzksVar.zzb(), zzksVar.zza()));
            }
            return arrayList;
        } catch (RemoteException e3) {
            throw new MlKitException("Failed to run language identifier.", 14, e3);
        }
    }

    /* JADX INFO: renamed from: b */
    final void m87874b() throws MlKitException {
        if (this.f93513e != null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (GoogleApiAvailabilityLight.getInstance().getApkVersion(this.f93509a) < 211800000) {
            m87873c(jElapsedRealtime, zzhu.OPTIONAL_MODULE_NOT_AVAILABLE);
            throw new MlKitException("Language identification module is not supported on current google play service version, please upgrade", 14);
        }
        if (!OptionalModuleUtils.m87771a(this.f93509a, f93508f)) {
            if (!this.f93512d) {
                OptionalModuleUtils.m87773c(this.f93509a, zzs.zzj("langid", "nlclassifier", "tflite_dynamite"));
                this.f93512d = true;
            }
            m87873c(jElapsedRealtime, zzhu.OPTIONAL_MODULE_NOT_AVAILABLE);
            throw new MlKitException("Waiting for the langid optional module to be downloaded. Please wait.", 14);
        }
        try {
            zzko zzkoVarZzd = zzkq.zza(DynamiteModule.load(this.f93509a, DynamiteModule.PREFER_REMOTE, "com.google.android.gms.mlkit.langid").instantiate("com.google.android.gms.mlkit.langid.LanguageIdentifierCreator")).zzd(ObjectWrapper.wrap(this.f93509a), new zzku(this.f93510b.m87853a()));
            this.f93513e = zzkoVarZzd;
            try {
                zzkoVarZzd.zze();
                m87873c(jElapsedRealtime, zzhu.NO_ERROR);
            } catch (RemoteException e3) {
                this.f93513e = null;
                m87873c(jElapsedRealtime, zzhu.OPTIONAL_MODULE_INIT_ERROR);
                throw new MlKitException("Failed to init language identifier.", 13, e3);
            }
        } catch (RemoteException e4) {
            m87873c(jElapsedRealtime, zzhu.OPTIONAL_MODULE_CREATE_ERROR);
            throw new MlKitException("Failed to create thin language identifier.", 13, e4);
        } catch (DynamiteModule.LoadingException e5) {
            m87873c(jElapsedRealtime, zzhu.OPTIONAL_MODULE_NOT_AVAILABLE);
            throw new MlKitException("Waiting for the langid optional module to be downloaded. Please wait.", 14, e5);
        }
    }

    @Override // com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierDelegate
    public final void init() throws MlKitException {
        m87874b();
    }

    @Override // com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierDelegate
    public final void release() {
        zzko zzkoVar = this.f93513e;
        if (zzkoVar != null) {
            try {
                zzkoVar.zzf();
            } catch (RemoteException unused) {
                Log.e("ThinLanguageIdentifier", "Failed to release language identifier.");
            }
            this.f93513e = null;
        }
    }
}
