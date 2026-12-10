package org.apache.commons.p422io.input;

import com.json.C14170v8;
import java.time.Instant;

/* JADX INFO: loaded from: classes11.dex */
public class TimestampedObserver extends ObservableInputStream.Observer {

    /* JADX INFO: renamed from: a */
    private volatile Instant f185037a;

    /* JADX INFO: renamed from: b */
    private final Instant f185038b;

    @Override // org.apache.commons.io.input.ObservableInputStream.Observer
    /* JADX INFO: renamed from: a */
    public void mo162675a() {
        this.f185037a = Instant.now();
    }

    public String toString() {
        return "TimestampedObserver [openInstant=" + this.f185038b + ", closeInstant=" + this.f185037a + C14170v8.i.f104248e;
    }
}
