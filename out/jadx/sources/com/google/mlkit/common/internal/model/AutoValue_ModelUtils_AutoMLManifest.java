package com.google.mlkit.common.internal.model;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_ModelUtils_AutoMLManifest extends ModelUtils.AutoMLManifest {

    /* JADX INFO: renamed from: a */
    private final String f93269a;

    /* JADX INFO: renamed from: b */
    private final String f93270b;

    /* JADX INFO: renamed from: c */
    private final String f93271c;

    @Override // com.google.mlkit.common.internal.model.ModelUtils.AutoMLManifest
    /* JADX INFO: renamed from: a */
    public String mo87704a() {
        return this.f93271c;
    }

    @Override // com.google.mlkit.common.internal.model.ModelUtils.AutoMLManifest
    /* JADX INFO: renamed from: b */
    public String mo87705b() {
        return this.f93270b;
    }

    @Override // com.google.mlkit.common.internal.model.ModelUtils.AutoMLManifest
    /* JADX INFO: renamed from: c */
    public String mo87706c() {
        return this.f93269a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ModelUtils.AutoMLManifest) {
            ModelUtils.AutoMLManifest autoMLManifest = (ModelUtils.AutoMLManifest) obj;
            if (this.f93269a.equals(autoMLManifest.mo87706c()) && this.f93270b.equals(autoMLManifest.mo87705b()) && this.f93271c.equals(autoMLManifest.mo87704a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f93269a.hashCode() ^ 1000003) * 1000003) ^ this.f93270b.hashCode()) * 1000003) ^ this.f93271c.hashCode();
    }

    public final String toString() {
        return "AutoMLManifest{modelType=" + this.f93269a + ", modelFile=" + this.f93270b + ", labelsFile=" + this.f93271c + "}";
    }
}
