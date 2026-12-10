package io.appmetrica.analytics.location.impl;

import android.location.Location;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.locationapi.internal.LocationFilter;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.t */
/* JADX INFO: loaded from: classes10.dex */
public final class C24663t {

    /* JADX INFO: renamed from: a */
    public LocationFilter f166140a;

    /* JADX INFO: renamed from: d */
    public Location f166143d;

    /* JADX INFO: renamed from: e */
    public long f166144e;

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList f166142c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b */
    public final TimePassedChecker f166141b = new TimePassedChecker();

    public C24663t(LocationFilter locationFilter) {
        this.f166140a = locationFilter;
    }
}
