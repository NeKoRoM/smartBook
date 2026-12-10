package com.google.android.play.core.appupdate;

/* JADX INFO: loaded from: classes2.dex */
final class zzx extends AppUpdateOptions {

    /* JADX INFO: renamed from: a */
    private final int f85624a;

    /* JADX INFO: renamed from: b */
    private final boolean f85625b;

    /* synthetic */ zzx(int i3, boolean z2, zzw zzwVar) {
        this.f85624a = i3;
        this.f85625b = z2;
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions
    /* JADX INFO: renamed from: a */
    public final boolean mo78920a() {
        return this.f85625b;
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions
    /* JADX INFO: renamed from: b */
    public final int mo78921b() {
        return this.f85624a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AppUpdateOptions) {
            AppUpdateOptions appUpdateOptions = (AppUpdateOptions) obj;
            if (this.f85624a == appUpdateOptions.mo78921b() && this.f85625b == appUpdateOptions.mo78920a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f85624a ^ 1000003) * 1000003) ^ (true != this.f85625b ? 1237 : 1231);
    }

    public final String toString() {
        return "AppUpdateOptions{appUpdateType=" + this.f85624a + ", allowAssetPackDeletion=" + this.f85625b + "}";
    }
}
