package com.google.mlkit.common.model;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzq;
import com.google.android.gms.internal.mlkit_common.zzr;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.BaseModel;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public abstract class RemoteModel {

    /* JADX INFO: renamed from: e */
    private static final Map f93297e = new EnumMap(BaseModel.class);

    /* JADX INFO: renamed from: f */
    public static final Map f93298f = new EnumMap(BaseModel.class);

    /* JADX INFO: renamed from: a */
    private final String f93299a;

    /* JADX INFO: renamed from: b */
    private final BaseModel f93300b;

    /* JADX INFO: renamed from: c */
    private final ModelType f93301c;

    /* JADX INFO: renamed from: d */
    private String f93302d;

    protected RemoteModel(String str, BaseModel baseModel, ModelType modelType) {
        Preconditions.checkArgument(TextUtils.isEmpty(str) == (baseModel != null), "One of cloud model name and base model cannot be empty");
        this.f93299a = str;
        this.f93300b = baseModel;
        this.f93301c = modelType;
    }

    /* JADX INFO: renamed from: a */
    public String m87724a() {
        return this.f93302d;
    }

    /* JADX INFO: renamed from: b */
    public String m87725b() {
        return this.f93299a;
    }

    /* JADX INFO: renamed from: c */
    public String mo87726c() {
        String str = this.f93299a;
        if (str != null) {
            return str;
        }
        return (String) f93298f.get(this.f93300b);
    }

    /* JADX INFO: renamed from: d */
    public ModelType m87727d() {
        return this.f93301c;
    }

    /* JADX INFO: renamed from: e */
    public String mo87728e() {
        String str = this.f93299a;
        if (str != null) {
            return str;
        }
        return "COM.GOOGLE.BASE_".concat(String.valueOf((String) f93298f.get(this.f93300b)));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RemoteModel)) {
            return false;
        }
        RemoteModel remoteModel = (RemoteModel) obj;
        return Objects.equal(this.f93299a, remoteModel.f93299a) && Objects.equal(this.f93300b, remoteModel.f93300b) && Objects.equal(this.f93301c, remoteModel.f93301c);
    }

    public int hashCode() {
        return Objects.hashCode(this.f93299a, this.f93300b, this.f93301c);
    }

    public String toString() {
        zzq zzqVarZzb = zzr.zzb("RemoteModel");
        zzqVarZzb.zza("modelName", this.f93299a);
        zzqVarZzb.zza("baseModel", this.f93300b);
        zzqVarZzb.zza("modelType", this.f93301c);
        return zzqVarZzb.toString();
    }
}
