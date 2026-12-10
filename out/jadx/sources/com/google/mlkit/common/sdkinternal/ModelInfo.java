package com.google.mlkit.common.sdkinternal;

import android.net.Uri;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class ModelInfo {

    /* JADX INFO: renamed from: a */
    private final String f93323a;

    /* JADX INFO: renamed from: b */
    private final Uri f93324b;

    /* JADX INFO: renamed from: c */
    private final String f93325c;

    /* JADX INFO: renamed from: d */
    private final ModelType f93326d;

    public ModelInfo(String str, Uri uri, String str2, ModelType modelType) {
        this.f93323a = str;
        this.f93324b = uri;
        this.f93325c = str2;
        this.f93326d = modelType;
    }

    /* JADX INFO: renamed from: a */
    public String m87758a() {
        return this.f93325c;
    }

    /* JADX INFO: renamed from: b */
    public String m87759b() {
        return this.f93323a;
    }

    /* JADX INFO: renamed from: c */
    public ModelType m87760c() {
        return this.f93326d;
    }

    /* JADX INFO: renamed from: d */
    public Uri m87761d() {
        return this.f93324b;
    }
}
