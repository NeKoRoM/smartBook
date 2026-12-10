package com.google.android.gms.ads.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzc extends BaseGmsClient {
    protected zzc(Context context, Looper looper, int i3, BaseGmsClient.BaseConnectionCallbacks baseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener baseOnConnectionFailedListener, String str) {
        super(context, looper, i3, baseConnectionCallbacks, baseOnConnectionFailedListener, null);
    }
}
