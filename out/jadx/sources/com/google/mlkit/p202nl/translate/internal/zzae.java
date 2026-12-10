package com.google.mlkit.p202nl.translate.internal;

import com.google.android.gms.internal.mlkit_translate.zzaq;
import com.google.android.gms.internal.mlkit_translate.zzi;
import com.google.android.gms.internal.mlkit_translate.zztc;
import com.google.android.gms.internal.mlkit_translate.zzvy;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzae {

    /* JADX INFO: renamed from: a */
    private final zzvy f93560a;

    /* JADX INFO: renamed from: b */
    private final zzq f93561b;

    /* JADX INFO: renamed from: c */
    private final ModelFileHelper f93562c;

    /* JADX INFO: renamed from: d */
    private final zzad f93563d;

    public zzae(zzvy zzvyVar, zzad zzadVar, zzq zzqVar, ModelFileHelper modelFileHelper) {
        this.f93560a = zzvyVar;
        this.f93563d = zzadVar;
        this.f93561b = zzqVar;
        this.f93562c = modelFileHelper;
    }

    /* JADX INFO: renamed from: c */
    static final String m87911c(String str, String str2) {
        return String.format("fallback_to_pb_%s.pb.bin", m87916h(str, str2));
    }

    /* JADX INFO: renamed from: d */
    static final String m87912d(String str, String str2) {
        return String.format("nmt_rapid_response_%s.pb.bin", m87916h(str, str2));
    }

    /* JADX INFO: renamed from: e */
    static final String m87913e(String str, String str2) {
        return String.format("stt_rapid_response_%s.pb.bin", m87916h(str, str2));
    }

    /* JADX INFO: renamed from: f */
    static final void m87914f(File file, String str, String str2) throws IOException {
        File file2 = new File(file, str);
        if (zzi.zzb(str2)) {
            if (file2.exists()) {
                file2.delete();
                return;
            }
            return;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            fileOutputStream.write(zzaq.zzd().zze(str2));
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    static final void m87915g(File file, String str, String str2) {
        new File(file, m87912d(str, str2)).delete();
        new File(file, m87913e(str, str2)).delete();
        new File(file, m87911c(str, str2)).delete();
    }

    /* JADX INFO: renamed from: h */
    private static String m87916h(String str, String str2) {
        return String.format("%s_%s", str, str2);
    }

    /* JADX INFO: renamed from: a */
    final void m87917a(String str, String str2) {
        File fileM87813f = this.f93562c.m87813f(zzac.m87909c(str, str2), ModelType.TRANSLATE, false);
        String strM87916h = m87916h(str, str2);
        try {
            zzc.m87925a(fileM87813f);
            m87914f(fileM87813f, m87912d(str, str2), this.f93563d.f93559a.zzf(String.format("nl_translate_rapid_response_nmt_%s", strM87916h)));
            m87914f(fileM87813f, m87911c(str, str2), this.f93563d.f93559a.zzf(String.format("nl_translate_rapid_response_pbmt_%s", strM87916h)));
            m87914f(fileM87813f, m87913e(str, str2), this.f93563d.f93559a.zzf(String.format("nl_translate_rapid_response_stt_%s", strM87916h)));
        } catch (IOException unused) {
            zztc zztcVar = new zztc();
            zztcVar.zza(str);
            zztcVar.zzb(str2);
            this.f93561b.m87946a(zztcVar.zzc()).m87973y();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m87918b() {
        this.f93560a.zza(zzvy.zza);
    }
}
