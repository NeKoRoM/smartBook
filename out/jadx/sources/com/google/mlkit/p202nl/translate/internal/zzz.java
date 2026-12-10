package com.google.mlkit.p202nl.translate.internal;

import com.google.mlkit.p202nl.translate.TranslateRemoteModel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zzz {

    /* JADX INFO: renamed from: a */
    private final zzg f93634a;

    /* JADX INFO: renamed from: b */
    private final zzy f93635b;

    /* JADX INFO: renamed from: c */
    private final Map f93636c = new HashMap();

    public zzz(zzy zzyVar, zzg zzgVar) {
        this.f93635b = zzyVar;
        this.f93634a = zzgVar;
    }

    /* JADX INFO: renamed from: a */
    public final zzab m87980a(TranslateRemoteModel translateRemoteModel, boolean z2) {
        String strM87876g = TranslateRemoteModel.m87876g(zzac.m87908b(translateRemoteModel.m87877f()));
        synchronized (this.f93636c) {
            try {
                if (this.f93636c.containsKey(strM87876g)) {
                    return (zzab) this.f93636c.get(strM87876g);
                }
                zzab zzabVar = new zzab(this.f93634a.m87928a(translateRemoteModel), this.f93635b, null);
                if (z2) {
                    this.f93636c.put(strM87876g, zzabVar);
                }
                return zzabVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
