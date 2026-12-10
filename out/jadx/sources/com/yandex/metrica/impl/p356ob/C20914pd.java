package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pd */
/* JADX INFO: loaded from: classes9.dex */
public class C20914pd {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C20405Wc.a f148400a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private Long f148401b;

    /* JADX INFO: renamed from: c */
    private long f148402c;

    /* JADX INFO: renamed from: d */
    private long f148403d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private Location f148404e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private C20143M.b.a f148405f;

    public C20914pd(@NonNull C20405Wc.a aVar, long j3, long j4, @NonNull Location location, @NonNull C20143M.b.a aVar2, @Nullable Long l2) {
        this.f148400a = aVar;
        this.f148401b = l2;
        this.f148402c = j3;
        this.f148403d = j4;
        this.f148404e = location;
        this.f148405f = aVar2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20143M.b.a m132767a() {
        return this.f148405f;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public Long m132768b() {
        return this.f148401b;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public Location m132769c() {
        return this.f148404e;
    }

    /* JADX INFO: renamed from: d */
    public long m132770d() {
        return this.f148403d;
    }

    /* JADX INFO: renamed from: e */
    public long m132771e() {
        return this.f148402c;
    }

    public String toString() {
        return "LocationWrapper{collectionMode=" + this.f148400a + ", mIncrementalId=" + this.f148401b + ", mReceiveTimestamp=" + this.f148402c + ", mReceiveElapsedRealtime=" + this.f148403d + ", mLocation=" + this.f148404e + ", mChargeType=" + this.f148405f + '}';
    }
}
