package com.google.mlkit.p202nl.translate.internal;

import com.google.mlkit.common.sdkinternal.LazyInstanceMap;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.p202nl.translate.TranslatorOptions;

/* JADX INFO: loaded from: classes14.dex */
public final class zzi extends LazyInstanceMap {

    /* JADX INFO: renamed from: a */
    private final zzae f93612a;

    /* JADX INFO: renamed from: b */
    private final ModelFileHelper f93613b;

    /* JADX INFO: renamed from: c */
    private final zzq f93614c;

    public zzi(zzae zzaeVar, ModelFileHelper modelFileHelper, zzq zzqVar) {
        this.f93612a = zzaeVar;
        this.f93613b = modelFileHelper;
        this.f93614c = zzqVar;
    }

    @Override // com.google.mlkit.common.sdkinternal.LazyInstanceMap
    protected final /* bridge */ /* synthetic */ Object create(Object obj) {
        TranslatorOptions translatorOptions = (TranslatorOptions) obj;
        String strM87883b = translatorOptions.m87883b();
        String strM87884c = translatorOptions.m87884c();
        return new TranslateJni(this.f93612a, this.f93614c.m87946a(translatorOptions.m87882a()), this.f93613b, strM87883b, strM87884c);
    }
}
