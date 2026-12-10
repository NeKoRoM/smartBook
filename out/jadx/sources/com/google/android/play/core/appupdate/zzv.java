package com.google.android.play.core.appupdate;

/* JADX INFO: loaded from: classes.dex */
final class zzv extends AppUpdateOptions.Builder {

    /* JADX INFO: renamed from: a */
    private int f85621a;

    /* JADX INFO: renamed from: b */
    private boolean f85622b;

    /* JADX INFO: renamed from: c */
    private byte f85623c;

    zzv() {
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions.Builder
    /* JADX INFO: renamed from: a */
    public final AppUpdateOptions mo78922a() {
        if (this.f85623c == 3) {
            return new zzx(this.f85621a, this.f85622b, null);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f85623c & 1) == 0) {
            sb.append(" appUpdateType");
        }
        if ((this.f85623c & 2) == 0) {
            sb.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions.Builder
    /* JADX INFO: renamed from: b */
    public final AppUpdateOptions.Builder mo78923b(boolean z2) {
        this.f85622b = z2;
        this.f85623c = (byte) (this.f85623c | 2);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final AppUpdateOptions.Builder m79000c(int i3) {
        this.f85621a = i3;
        this.f85623c = (byte) (this.f85623c | 1);
        return this;
    }
}
