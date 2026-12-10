package androidx.browser.browseractions;

import android.app.PendingIntent;
import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class BrowserActionItem {

    /* JADX INFO: renamed from: a */
    private final String f3647a;

    /* JADX INFO: renamed from: b */
    private final PendingIntent f3648b;

    /* JADX INFO: renamed from: c */
    private int f3649c;

    /* JADX INFO: renamed from: d */
    private Uri f3650d;

    /* JADX INFO: renamed from: e */
    private Runnable f3651e;

    /* JADX INFO: renamed from: a */
    public PendingIntent m1976a() {
        PendingIntent pendingIntent = this.f3648b;
        if (pendingIntent != null) {
            return pendingIntent;
        }
        throw new IllegalStateException("Can't call getAction on BrowserActionItem with null action.");
    }

    /* JADX INFO: renamed from: b */
    public int m1977b() {
        return this.f3649c;
    }

    /* JADX INFO: renamed from: c */
    public Uri m1978c() {
        return this.f3650d;
    }

    /* JADX INFO: renamed from: d */
    Runnable m1979d() {
        return this.f3651e;
    }

    /* JADX INFO: renamed from: e */
    public String m1980e() {
        return this.f3647a;
    }
}
