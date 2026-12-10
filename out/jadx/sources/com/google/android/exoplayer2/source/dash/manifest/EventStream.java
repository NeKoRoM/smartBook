package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class EventStream {

    /* JADX INFO: renamed from: a */
    public final EventMessage[] f77707a;

    /* JADX INFO: renamed from: b */
    public final long[] f77708b;

    /* JADX INFO: renamed from: c */
    public final String f77709c;

    /* JADX INFO: renamed from: d */
    public final String f77710d;

    /* JADX INFO: renamed from: e */
    public final long f77711e;

    public EventStream(String str, String str2, long j3, long[] jArr, EventMessage[] eventMessageArr) {
        this.f77709c = str;
        this.f77710d = str2;
        this.f77711e = j3;
        this.f77708b = jArr;
        this.f77707a = eventMessageArr;
    }

    /* JADX INFO: renamed from: a */
    public String m71468a() {
        return this.f77709c + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + this.f77710d;
    }
}
