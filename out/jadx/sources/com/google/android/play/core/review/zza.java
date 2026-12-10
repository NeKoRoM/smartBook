package com.google.android.play.core.review;

import android.app.PendingIntent;

/* JADX INFO: loaded from: classes10.dex */
final class zza extends ReviewInfo {

    /* JADX INFO: renamed from: b */
    private final PendingIntent f85710b;

    /* JADX INFO: renamed from: c */
    private final boolean f85711c;

    zza(PendingIntent pendingIntent, boolean z2) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f85710b = pendingIntent;
        this.f85711c = z2;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    /* JADX INFO: renamed from: c */
    final PendingIntent mo79023c() {
        return this.f85710b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReviewInfo) {
            ReviewInfo reviewInfo = (ReviewInfo) obj;
            if (this.f85710b.equals(reviewInfo.mo79023c()) && this.f85711c == reviewInfo.zzb()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f85710b.hashCode() ^ 1000003) * 1000003) ^ (true != this.f85711c ? 1237 : 1231);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f85710b.toString() + ", isNoOp=" + this.f85711c + "}";
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    final boolean zzb() {
        return this.f85711c;
    }
}
