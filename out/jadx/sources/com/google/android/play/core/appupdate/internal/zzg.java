package com.google.android.play.core.appupdate.internal;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zzg extends zzb implements zzh {
    public zzg() {
        super("com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
    }

    @Override // com.google.android.play.core.appupdate.internal.zzb
    /* JADX INFO: renamed from: h0 */
    protected final boolean mo78931h0(int i3, Parcel parcel, Parcel parcel2, int i4) {
        if (i3 == 2) {
            Bundle bundle = (Bundle) zzc.m78932a(parcel, Bundle.CREATOR);
            zzc.m78933b(parcel);
            mo78938r(bundle);
            return true;
        }
        if (i3 != 3) {
            return false;
        }
        Bundle bundle2 = (Bundle) zzc.m78932a(parcel, Bundle.CREATOR);
        zzc.m78933b(parcel);
        zzb(bundle2);
        return true;
    }
}
