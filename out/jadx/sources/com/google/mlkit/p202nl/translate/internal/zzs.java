package com.google.mlkit.p202nl.translate.internal;

import android.os.SystemClock;
import com.google.android.gms.internal.mlkit_translate.zzoa;
import com.google.android.gms.internal.mlkit_translate.zzoc;
import com.google.android.gms.internal.mlkit_translate.zzoo;
import com.google.android.gms.internal.mlkit_translate.zzop;
import com.google.android.gms.internal.mlkit_translate.zzoq;
import com.google.android.gms.internal.mlkit_translate.zzor;
import com.google.android.gms.internal.mlkit_translate.zzov;
import com.google.android.gms.internal.mlkit_translate.zzsb;
import com.google.android.gms.internal.mlkit_translate.zzsc;
import com.google.android.gms.internal.mlkit_translate.zzte;
import com.google.android.gms.internal.mlkit_translate.zztv;
import com.google.android.gms.internal.mlkit_translate.zzup;
import com.google.android.gms.internal.mlkit_translate.zzuy;
import com.google.android.gms.internal.mlkit_translate.zzva;
import com.google.android.gms.internal.mlkit_translate.zzvb;
import com.google.android.gms.internal.mlkit_translate.zzvc;
import com.google.android.gms.internal.mlkit_translate.zzvd;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.ModelType;

/* JADX INFO: loaded from: classes14.dex */
public final class zzs {

    /* JADX INFO: renamed from: a */
    private final zzuy f93623a;

    /* JADX INFO: renamed from: b */
    private final zzva f93624b;

    /* JADX INFO: renamed from: c */
    private final zzte f93625c;

    /* synthetic */ zzs(zzuy zzuyVar, zzva zzvaVar, zzte zzteVar, zzr zzrVar) {
        this.f93623a = zzuyVar;
        this.f93625c = zzteVar;
        this.f93624b = zzvaVar;
    }

    /* JADX INFO: renamed from: B */
    private final zzsb m87947B(zzoc zzocVar) {
        zzsb zzsbVar = new zzsb();
        zzsbVar.zze(this.f93625c);
        zzsbVar.zzb(zzocVar);
        return zzsbVar;
    }

    /* JADX INFO: renamed from: a */
    private final void m87948a(zzsb zzsbVar, zzoq zzoqVar) {
        zzor zzorVar = new zzor();
        zzorVar.zze(zzoo.TYPE_THICK);
        zzorVar.zzj(zzsbVar.zzj());
        this.f93623a.zzd(zzvd.zzf(zzorVar), zzoqVar);
    }

    /* JADX INFO: renamed from: b */
    private final void m87949b(zzsc zzscVar, zzoq zzoqVar) {
        zzsb zzsbVar = new zzsb();
        zzsbVar.zze(this.f93625c);
        zzsbVar.zzg(zzscVar);
        m87948a(zzsbVar, zzoqVar);
    }

    /* JADX INFO: renamed from: A */
    public final void m87950A(String str, boolean z2, long j3, Task task) {
        zztv.zzd("translate-inference").zzb(j3);
        zzop zzopVar = task.isSuccessful() ? zzop.NO_ERROR : zzop.UNKNOWN_ERROR;
        zzoa zzoaVar = new zzoa();
        zzoaVar.zza(Long.valueOf(j3));
        zzoaVar.zzc(Boolean.valueOf(z2));
        zzoaVar.zzb(zzopVar);
        zzsb zzsbVarM87947B = m87947B(zzoaVar.zzd());
        zzsbVarM87947B.zzc(Integer.valueOf(str.length()));
        zzsbVarM87947B.zzf(Integer.valueOf(task.isSuccessful() ? ((String) task.getResult()).length() : -1));
        Exception exception = task.getException();
        if (exception != null) {
            if (exception.getCause() instanceof zzk) {
                zzsbVarM87947B.zzd(Integer.valueOf(((zzk) exception.getCause()).m87941a()));
            } else if (exception.getCause() instanceof zzm) {
                zzsbVarM87947B.zzh(Integer.valueOf(((zzm) exception.getCause()).m87942a()));
            }
        }
        m87948a(zzsbVarM87947B, zzoq.ON_DEVICE_TRANSLATOR_TRANSLATE);
        zzva zzvaVar = this.f93624b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzvaVar.zzc(24605, zzopVar.zza(), jCurrentTimeMillis - j3, jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: c */
    final void m87951c(RemoteModel remoteModel, zzop zzopVar, boolean z2, ModelType modelType, zzov zzovVar) {
        zzup zzupVarZzg = zzvd.zzg();
        zzvb zzvbVarZzh = zzvc.zzh();
        zzvbVarZzh.zzf(true);
        zzvbVarZzh.zzd(modelType);
        zzvbVarZzh.zzb(zzopVar);
        zzvbVarZzh.zza(zzovVar);
        this.f93623a.zzf(zzupVarZzg, remoteModel, zzvbVarZzh.zzh());
    }

    /* JADX INFO: renamed from: d */
    final void m87952d(RemoteModel remoteModel, boolean z2, int i3) {
        zzup zzupVarZzg = zzvd.zzg();
        zzvb zzvbVarZzh = zzvc.zzh();
        zzvbVarZzh.zzf(true);
        zzvbVarZzh.zzd(remoteModel.m87727d());
        zzvbVarZzh.zza(zzov.FAILED);
        zzvbVarZzh.zzb(zzop.DOWNLOAD_FAILED);
        zzvbVarZzh.zzc(i3);
        this.f93623a.zzf(zzupVarZzg, remoteModel, zzvbVarZzh.zzh());
    }

    /* JADX INFO: renamed from: e */
    final void m87953e() {
        m87949b(zzsc.DOWNLOAD_MANAGER_CANNOT_RESUME, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: f */
    final void m87954f() {
        m87949b(zzsc.DOWNLOAD_MANAGER_DEVICE_NOT_FOUND, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: g */
    final void m87955g() {
        m87949b(zzsc.DOWNLOAD_MANAGER_FILE_ALREADY_EXISTS, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: h */
    final void m87956h() {
        m87949b(zzsc.DOWNLOAD_MANAGER_FILE_ERROR, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: i */
    final void m87957i() {
        m87949b(zzsc.DOWNLOAD_MANAGER_HTTP_DATA_ERROR, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: j */
    final void m87958j(int i3) {
        zzsc zzscVarZzb = zzsc.zzb(i3);
        if (zzscVarZzb == zzsc.NO_ERROR) {
            m87949b(zzsc.DOWNLOAD_MANAGER_HTTP_UNKNOWN_STATUS, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
        } else {
            m87949b(zzscVarZzb, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
        }
    }

    /* JADX INFO: renamed from: k */
    final void m87959k() {
        m87949b(zzsc.DOWNLOAD_MANAGER_INSUFFICIENT_SPACE, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: l */
    final void m87960l() {
        m87949b(zzsc.DOWNLOAD_MANAGER_SERVICE_MISSING, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: m */
    final void m87961m() {
        m87949b(zzsc.DOWNLOAD_MANAGER_TOO_MANY_REDIRECTS, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: n */
    final void m87962n() {
        m87949b(zzsc.DOWNLOAD_MANAGER_UNHANDLED_HTTP_CODE, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: o */
    final void m87963o() {
        m87949b(zzsc.DOWNLOAD_MANAGER_UNKNOWN_ERROR, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: p */
    final void m87964p() {
        m87949b(zzsc.NO_ERROR, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: q */
    public final void m87965q(long j3, Exception exc) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j3;
        zztv.zzd("translate-load").zzb(jElapsedRealtime);
        zzoa zzoaVar = new zzoa();
        zzoaVar.zza(Long.valueOf(jElapsedRealtime));
        if (exc != null) {
            zzoaVar.zzb(zzop.UNKNOWN_ERROR);
        }
        zzsb zzsbVarM87947B = m87947B(zzoaVar.zzd());
        if (exc != null && (exc.getCause() instanceof zzk)) {
            zzsbVarM87947B.zzd(Integer.valueOf(((zzk) exc.getCause()).m87941a()));
        }
        m87948a(zzsbVarM87947B, zzoq.ON_DEVICE_TRANSLATOR_LOAD);
    }

    /* JADX INFO: renamed from: r */
    final void m87966r() {
        m87949b(zzsc.METADATA_FILE_UNAVAILABLE, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: s */
    final void m87967s() {
        m87949b(zzsc.METADATA_HASH_NOT_FOUND, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: t */
    final void m87968t() {
        m87949b(zzsc.METADATA_JSON_INVALID, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: u */
    final void m87969u() {
        m87949b(zzsc.METADATA_ENTRY_NOT_FOUND, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: v */
    final void m87970v() {
        m87949b(zzsc.POST_DOWNLOAD_MOVE_FILE_FAILED, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: w */
    final void m87971w() {
        m87949b(zzsc.POST_DOWNLOAD_FILE_NOT_FOUND, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: x */
    final void m87972x() {
        m87949b(zzsc.POST_DOWNLOAD_UNZIP_FAILED, zzoq.ON_DEVICE_TRANSLATOR_DOWNLOAD);
    }

    /* JADX INFO: renamed from: y */
    final void m87973y() {
        m87949b(zzsc.RAPID_RESPONSE_COULD_NOT_BE_WRITTEN, zzoq.ON_DEVICE_TRANSLATOR_LOAD);
    }

    /* JADX INFO: renamed from: z */
    public final void m87974z() {
        m87948a(m87947B(new zzoa().zzd()), zzoq.ON_DEVICE_TRANSLATOR_CREATE);
    }
}
