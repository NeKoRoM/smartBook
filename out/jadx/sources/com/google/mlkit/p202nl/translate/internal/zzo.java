package com.google.mlkit.p202nl.translate.internal;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
final class zzo {

    /* JADX INFO: renamed from: a */
    String f93617a;

    /* JADX INFO: renamed from: b */
    String f93618b;

    /* JADX INFO: renamed from: c */
    String f93619c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ TranslateJni f93620d;

    /* synthetic */ zzo(TranslateJni translateJni, zzn zznVar) {
        this.f93620d = translateJni;
    }

    /* JADX INFO: renamed from: b */
    private static final String m87943b(File file) {
        if (file.exists()) {
            return file.getPath();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    final void m87944a(String str, String str2, String str3) {
        this.f93620d.f93527d.m87917a(str2, str3);
        File file = new File(str, zzae.m87912d(str2, str3));
        File file2 = new File(str, zzae.m87911c(str2, str3));
        File file3 = new File(str, zzae.m87913e(str2, str3));
        this.f93617a = m87943b(file);
        this.f93618b = m87943b(file2);
        this.f93619c = m87943b(file3);
    }
}
