package com.google.mlkit.p202nl.languageid.internal;

import android.os.SystemClock;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.OnLifecycleEvent;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_language_id_common.zzhm;
import com.google.android.gms.internal.mlkit_language_id_common.zzhs;
import com.google.android.gms.internal.mlkit_language_id_common.zzhu;
import com.google.android.gms.internal.mlkit_language_id_common.zzhw;
import com.google.android.gms.internal.mlkit_language_id_common.zzhx;
import com.google.android.gms.internal.mlkit_language_id_common.zzhy;
import com.google.android.gms.internal.mlkit_language_id_common.zzhz;
import com.google.android.gms.internal.mlkit_language_id_common.zziu;
import com.google.android.gms.internal.mlkit_language_id_common.zziv;
import com.google.android.gms.internal.mlkit_language_id_common.zziy;
import com.google.android.gms.internal.mlkit_language_id_common.zzja;
import com.google.android.gms.internal.mlkit_language_id_common.zzjb;
import com.google.android.gms.internal.mlkit_language_id_common.zzjd;
import com.google.android.gms.internal.mlkit_language_id_common.zzla;
import com.google.android.gms.internal.mlkit_language_id_common.zzli;
import com.google.android.gms.internal.mlkit_language_id_common.zzlk;
import com.google.android.gms.internal.mlkit_language_id_common.zzll;
import com.google.android.gms.internal.mlkit_language_id_common.zzlt;
import com.google.android.gms.internal.mlkit_language_id_common.zzr;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.p202nl.languageid.IdentifiedLanguage;
import com.google.mlkit.p202nl.languageid.LanguageIdentificationOptions;
import com.google.mlkit.p202nl.languageid.LanguageIdentifier;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public class LanguageIdentifierImpl implements LanguageIdentifier {

    /* JADX INFO: renamed from: b */
    private final LanguageIdentificationOptions f93475b;

    /* JADX INFO: renamed from: c */
    private final zzli f93476c;

    /* JADX INFO: renamed from: d */
    private final zzlk f93477d;

    /* JADX INFO: renamed from: f */
    private final Executor f93478f;

    /* JADX INFO: renamed from: g */
    private final AtomicReference f93479g;

    /* JADX INFO: renamed from: h */
    private final CancellationTokenSource f93480h = new CancellationTokenSource();

    /* JADX INFO: renamed from: i */
    private final zzhw f93481i;

    @KeepForSdk
    public static final class Factory {

        /* JADX INFO: renamed from: a */
        private final zzli f93482a;

        /* JADX INFO: renamed from: b */
        private final zzg f93483b;

        /* JADX INFO: renamed from: c */
        private final ExecutorSelector f93484c;

        public Factory(zzg zzgVar, ExecutorSelector executorSelector) {
            this.f93483b = zzgVar;
            this.f93484c = executorSelector;
            this.f93482a = zzlt.zzb(true != zzgVar.m87872m() ? "play-services-mlkit-language-id" : "language-id");
        }

        /* JADX INFO: renamed from: a */
        public LanguageIdentifier m87867a(LanguageIdentificationOptions languageIdentificationOptions) {
            this.f93483b.m87871l(languageIdentificationOptions);
            return LanguageIdentifierImpl.m87861a(languageIdentificationOptions, this.f93483b, this.f93482a, this.f93484c);
        }
    }

    private LanguageIdentifierImpl(LanguageIdentificationOptions languageIdentificationOptions, zzg zzgVar, zzli zzliVar, Executor executor) {
        this.f93475b = languageIdentificationOptions;
        this.f93476c = zzliVar;
        this.f93478f = executor;
        this.f93479g = new AtomicReference(zzgVar);
        this.f93481i = zzgVar.m87872m() ? zzhw.TYPE_THICK : zzhw.TYPE_THIN;
        this.f93477d = zzlk.zza(MlKitContext.m87749c().m87754b());
    }

    /* JADX INFO: renamed from: a */
    public static LanguageIdentifier m87861a(LanguageIdentificationOptions languageIdentificationOptions, zzg zzgVar, zzli zzliVar, ExecutorSelector executorSelector) {
        LanguageIdentifierImpl languageIdentifierImpl = new LanguageIdentifierImpl(languageIdentificationOptions, zzgVar, zzliVar, executorSelector.m87741a(languageIdentificationOptions.m87854b()));
        zzli zzliVar2 = languageIdentifierImpl.f93476c;
        zzhz zzhzVar = new zzhz();
        zzhzVar.zzc(languageIdentifierImpl.f93481i);
        zziu zziuVar = new zziu();
        zziuVar.zzf(m87863k(languageIdentifierImpl.f93475b.m87853a()));
        zzhzVar.zze(zziuVar.zzi());
        zzliVar2.zzc(zzll.zzg(zzhzVar, 1), zzhy.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE);
        ((zzg) languageIdentifierImpl.f93479g.get()).m87765d();
        return languageIdentifierImpl;
    }

    /* JADX INFO: renamed from: h */
    private final void m87862h(long j3, boolean z2, zzjd zzjdVar, zzja zzjaVar, zzhx zzhxVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j3;
        this.f93476c.zze(new zzf(this, jElapsedRealtime, z2, zzhxVar, zzjdVar, zzjaVar), zzhy.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f93477d.zzc(this.f93481i == zzhw.TYPE_THICK ? 24603 : 24602, zzhxVar.zza(), jCurrentTimeMillis - jElapsedRealtime, jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: k */
    private static final zzhu m87863k(Float f3) {
        zzhs zzhsVar = new zzhs();
        zzhsVar.zza(Float.valueOf(f3 == null ? -1.0f : f3.floatValue()));
        return zzhsVar.zzb();
    }

    @Override // com.google.mlkit.p202nl.languageid.LanguageIdentifier
    /* JADX INFO: renamed from: E0 */
    public final Task mo87856E0(final String str) {
        Preconditions.checkNotNull(str, "Text can not be null");
        final zzg zzgVar = (zzg) this.f93479g.get();
        Preconditions.checkState(zzgVar != null, "LanguageIdentification has been closed");
        final boolean zM87763b = true ^ zzgVar.m87763b();
        return zzgVar.m87762a(this.f93478f, new Callable() { // from class: com.google.mlkit.nl.languageid.internal.zze
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f93492b.m87865d(zzgVar, str, zM87763b);
            }
        }, this.f93480h.getToken());
    }

    /* JADX INFO: renamed from: c */
    final /* synthetic */ zzla m87864c(long j3, boolean z2, zzhx zzhxVar, zzjd zzjdVar, zzja zzjaVar) {
        zziu zziuVar = new zziu();
        zziuVar.zzf(m87863k(this.f93475b.m87853a()));
        zzhm zzhmVar = new zzhm();
        zzhmVar.zza(Long.valueOf(j3));
        zzhmVar.zzc(Boolean.valueOf(z2));
        zzhmVar.zzb(zzhxVar);
        zziuVar.zze(zzhmVar.zzd());
        if (zzjdVar != null) {
            zziuVar.zzd(zzjdVar);
        }
        if (zzjaVar != null) {
            zziuVar.zzc(zzjaVar);
        }
        zzhz zzhzVar = new zzhz();
        zzhzVar.zzc(this.f93481i);
        zzhzVar.zze(zziuVar.zzi());
        return zzll.zzf(zzhzVar);
    }

    @Override // com.google.mlkit.p202nl.languageid.LanguageIdentifier, java.io.Closeable, java.lang.AutoCloseable
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void close() {
        zzg zzgVar = (zzg) this.f93479g.getAndSet(null);
        if (zzgVar == null) {
            return;
        }
        this.f93480h.cancel();
        zzgVar.m87767f(this.f93478f);
        zzli zzliVar = this.f93476c;
        zzhz zzhzVar = new zzhz();
        zzhzVar.zzc(this.f93481i);
        zziu zziuVar = new zziu();
        zziuVar.zzf(m87863k(this.f93475b.m87853a()));
        zzhzVar.zze(zziuVar.zzi());
        zzliVar.zzc(zzll.zzg(zzhzVar, 1), zzhy.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE);
    }

    /* JADX INFO: renamed from: d */
    final /* synthetic */ String m87865d(zzg zzgVar, String str, boolean z2) {
        zzja zzjaVarZzc;
        Float fM87853a = this.f93475b.m87853a();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            String strM87869j = zzgVar.m87869j(str.substring(0, Math.min(str.length(), 200)), fM87853a != null ? fM87853a.floatValue() : 0.5f);
            if (strM87869j == null) {
                zzjaVarZzc = null;
            } else {
                zziy zziyVar = new zziy();
                zziv zzivVar = new zziv();
                zzivVar.zzb(strM87869j);
                zziyVar.zzb(zzivVar.zzc());
                zzjaVarZzc = zziyVar.zzc();
            }
            m87862h(jElapsedRealtime, z2, null, zzjaVarZzc, zzhx.NO_ERROR);
            return strM87869j;
        } catch (RuntimeException e3) {
            m87862h(jElapsedRealtime, z2, null, null, zzhx.UNKNOWN_ERROR);
            throw e3;
        }
    }

    /* JADX INFO: renamed from: e */
    final /* synthetic */ List m87866e(zzg zzgVar, String str, boolean z2) {
        Float fM87853a = this.f93475b.m87853a();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            List<IdentifiedLanguage> listM87870k = zzgVar.m87870k(str.substring(0, Math.min(str.length(), 200)), fM87853a != null ? fM87853a.floatValue() : 0.01f);
            zzr zzrVar = new zzr();
            for (IdentifiedLanguage identifiedLanguage : listM87870k) {
                zziv zzivVar = new zziv();
                zzivVar.zzb(identifiedLanguage.m87851b());
                zzivVar.zza(Float.valueOf(identifiedLanguage.m87850a()));
                zzrVar.zzb(zzivVar.zzc());
            }
            zzjb zzjbVar = new zzjb();
            zzjbVar.zzb(zzrVar.zzc());
            m87862h(jElapsedRealtime, z2, zzjbVar.zzc(), null, zzhx.NO_ERROR);
            return listM87870k;
        } catch (RuntimeException e3) {
            m87862h(jElapsedRealtime, z2, null, null, zzhx.UNKNOWN_ERROR);
            throw e3;
        }
    }

    @Override // com.google.android.gms.common.api.OptionalModuleApi
    public final Feature[] getOptionalFeatures() {
        return this.f93481i == zzhw.TYPE_THICK ? OptionalModuleUtils.f93342a : new Feature[]{OptionalModuleUtils.f93353l};
    }
}
