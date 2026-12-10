package com.google.mlkit.p202nl.translate;

import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.BaseModel;
import com.google.mlkit.p202nl.translate.internal.zzac;

/* JADX INFO: loaded from: classes14.dex */
public class TranslateRemoteModel extends RemoteModel {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f93517h = 0;

    /* JADX INFO: renamed from: g */
    private final String f93518g;

    /* JADX INFO: loaded from: classes10.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final String f93519a;

        public Builder(String str) {
            this.f93519a = str;
        }

        /* JADX INFO: renamed from: a */
        public TranslateRemoteModel m87878a() {
            return new TranslateRemoteModel(this.f93519a, null);
        }
    }

    /* synthetic */ TranslateRemoteModel(String str, zzk zzkVar) {
        super(null, BaseModel.TRANSLATE, ModelType.TRANSLATE);
        this.f93518g = str;
    }

    /* JADX INFO: renamed from: g */
    public static String m87876g(String str) {
        return "COM.GOOGLE.BASE_TRANSLATE:".concat(String.valueOf(str));
    }

    @Override // com.google.mlkit.common.model.RemoteModel
    /* JADX INFO: renamed from: c */
    public final String mo87726c() {
        return zzac.m87908b(m87877f());
    }

    @Override // com.google.mlkit.common.model.RemoteModel
    /* JADX INFO: renamed from: e */
    public final String mo87728e() {
        return m87876g(zzac.m87908b(m87877f()));
    }

    @Override // com.google.mlkit.common.model.RemoteModel
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TranslateRemoteModel) && super.equals(obj) && m87877f() == ((TranslateRemoteModel) obj).m87877f();
    }

    /* JADX INFO: renamed from: f */
    public String m87877f() {
        return this.f93518g;
    }

    @Override // com.google.mlkit.common.model.RemoteModel
    public int hashCode() {
        return (super.hashCode() * 31) + m87877f().hashCode();
    }
}
