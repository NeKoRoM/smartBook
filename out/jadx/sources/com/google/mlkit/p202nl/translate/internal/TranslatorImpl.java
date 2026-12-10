package com.google.mlkit.p202nl.translate.internal;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.OnLifecycleEvent;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_translate.zzak;
import com.google.android.gms.internal.mlkit_translate.zzq;
import com.google.android.gms.internal.mlkit_translate.zzx;
import com.google.android.gms.internal.mlkit_translate.zzy;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.inject.Provider;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.sdkinternal.CloseGuard;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.p202nl.translate.TranslateRemoteModel;
import com.google.mlkit.p202nl.translate.Translator;
import com.google.mlkit.p202nl.translate.TranslatorOptions;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"RestrictedApi"})
public final class TranslatorImpl implements Translator {

    /* JADX INFO: renamed from: k */
    private static final DownloadConditions f93533k = new DownloadConditions.Builder().m87723a();

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f93534l = 0;

    /* JADX INFO: renamed from: b */
    private final TranslatorOptions f93535b;

    /* JADX INFO: renamed from: c */
    private final Provider f93536c;

    /* JADX INFO: renamed from: d */
    private final AtomicReference f93537d;

    /* JADX INFO: renamed from: f */
    private final zzs f93538f;

    /* JADX INFO: renamed from: g */
    private final Executor f93539g;

    /* JADX INFO: renamed from: h */
    private final Task f93540h;

    /* JADX INFO: renamed from: i */
    private final CancellationTokenSource f93541i = new CancellationTokenSource();

    /* JADX INFO: renamed from: j */
    private CloseGuard f93542j;

    /* JADX INFO: loaded from: classes11.dex */
    @KeepForSdk
    public static class Factory {

        /* JADX INFO: renamed from: a */
        private final Provider f93543a;

        /* JADX INFO: renamed from: b */
        private final zzi f93544b;

        /* JADX INFO: renamed from: c */
        private final zzq f93545c;

        /* JADX INFO: renamed from: d */
        private final zzae f93546d;

        /* JADX INFO: renamed from: e */
        private final ExecutorSelector f93547e;

        /* JADX INFO: renamed from: f */
        private final zzp f93548f;

        /* JADX INFO: renamed from: g */
        private final CloseGuard.Factory f93549g;

        public Factory(Provider provider, zzi zziVar, zzq zzqVar, zzae zzaeVar, ExecutorSelector executorSelector, zzp zzpVar, CloseGuard.Factory factory) {
            this.f93547e = executorSelector;
            this.f93548f = zzpVar;
            this.f93543a = provider;
            this.f93545c = zzqVar;
            this.f93544b = zziVar;
            this.f93546d = zzaeVar;
            this.f93549g = factory;
        }

        /* JADX INFO: renamed from: a */
        public final Translator m87899a(TranslatorOptions translatorOptions) {
            zzs zzsVarM87946a = this.f93545c.m87946a(translatorOptions.m87882a());
            TranslatorImpl translatorImpl = new TranslatorImpl(translatorOptions, this.f93543a, (TranslateJni) this.f93544b.get(translatorOptions), zzsVarM87946a, this.f93547e.m87741a(translatorOptions.m87887f()), this.f93548f, null);
            TranslatorImpl.m87895c(translatorImpl, this.f93549g, this.f93546d);
            return translatorImpl;
        }
    }

    /* synthetic */ TranslatorImpl(TranslatorOptions translatorOptions, Provider provider, TranslateJni translateJni, zzs zzsVar, Executor executor, zzp zzpVar, zzar zzarVar) {
        this.f93535b = translatorOptions;
        this.f93536c = provider;
        this.f93537d = new AtomicReference(translateJni);
        this.f93538f = zzsVar;
        this.f93539g = executor;
        this.f93540h = zzpVar.m87803d();
    }

    /* JADX INFO: renamed from: c */
    static /* bridge */ /* synthetic */ void m87895c(final TranslatorImpl translatorImpl, CloseGuard.Factory factory, zzae zzaeVar) {
        translatorImpl.f93542j = factory.m87738a(translatorImpl, 1, new Runnable() { // from class: com.google.mlkit.nl.translate.internal.zzan
            @Override // java.lang.Runnable
            public final void run() {
                this.f93580b.m87897d();
            }
        });
        ((TranslateJni) translatorImpl.f93537d.get()).m87765d();
        translatorImpl.f93538f.m87974z();
        zzaeVar.m87918b();
    }

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Task m87896a(DownloadConditions downloadConditions, Task task) {
        zzy zzyVarZzd;
        Preconditions.checkHandlerThread(MLTaskExecutor.m87742b().m87745a());
        zzq zzqVar = new zzq();
        TranslatorOptions translatorOptions = this.f93535b;
        String strM87885d = translatorOptions.m87885d();
        String strM87886e = translatorOptions.m87886e();
        int i3 = zzac.f93558b;
        if (strM87885d.equals(strM87886e)) {
            zzyVarZzd = zzy.zzj();
        } else {
            zzx zzxVar = new zzx();
            if (!strM87885d.equals("en")) {
                zzxVar.zzc(strM87885d);
            }
            if (!strM87886e.equals("en")) {
                zzxVar.zzc(strM87886e);
            }
            zzyVarZzd = zzxVar.zzd();
        }
        zzak it = zzyVarZzd.iterator();
        while (it.hasNext()) {
            zzqVar.zzc(((zzz) this.f93536c.get()).m87980a(new TranslateRemoteModel.Builder((String) it.next()).m87878a(), true).m87902b(downloadConditions));
        }
        return Tasks.whenAll(zzqVar.zzd());
    }

    @Override // com.google.mlkit.p202nl.translate.Translator
    /* JADX INFO: renamed from: c0 */
    public final Task mo87880c0() {
        final DownloadConditions downloadConditions = f93533k;
        return this.f93540h.continueWithTask(MLTaskExecutor.m87743f(), new Continuation() { // from class: com.google.mlkit.nl.translate.internal.zzaq
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.f93587a.m87896a(downloadConditions, task);
            }
        });
    }

    @Override // com.google.mlkit.p202nl.translate.Translator, java.io.Closeable, java.lang.AutoCloseable
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void close() {
        this.f93542j.close();
    }

    /* JADX INFO: renamed from: d */
    final /* synthetic */ void m87897d() {
        this.f93541i.cancel();
        TranslateJni translateJni = (TranslateJni) this.f93537d.getAndSet(null);
        Preconditions.checkState(translateJni != null);
        translateJni.m87767f(this.f93539g);
    }

    /* JADX INFO: renamed from: e */
    final /* synthetic */ void m87898e(String str, boolean z2, long j3, Task task) {
        this.f93538f.m87950A(str, z2, SystemClock.elapsedRealtime() - j3, task);
    }

    @Override // com.google.mlkit.p202nl.translate.Translator
    /* JADX INFO: renamed from: o0 */
    public final Task mo87881o0(final String str) {
        Preconditions.checkNotNull(str, "Input can't be null");
        final TranslateJni translateJni = (TranslateJni) this.f93537d.get();
        Preconditions.checkState(translateJni != null, "Translator has been closed");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final boolean z2 = !translateJni.m87763b();
        return translateJni.m87762a(this.f93539g, new Callable() { // from class: com.google.mlkit.nl.translate.internal.zzao
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i3 = TranslatorImpl.f93534l;
                return translateJni.m87894k(str);
            }
        }, this.f93541i.getToken()).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.mlkit.nl.translate.internal.zzap
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f93583a.m87898e(str, z2, jElapsedRealtime, task);
            }
        });
    }
}
