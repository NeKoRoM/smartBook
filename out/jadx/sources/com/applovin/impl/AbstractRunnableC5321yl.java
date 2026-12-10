package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.applovin.impl.yl */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractRunnableC5321yl implements Runnable {

    /* JADX INFO: renamed from: a */
    protected final C5018j f60696a;

    /* JADX INFO: renamed from: b */
    protected final String f60697b;

    /* JADX INFO: renamed from: c */
    protected final C5030n f60698c;

    /* JADX INFO: renamed from: d */
    private final Context f60699d;

    /* JADX INFO: renamed from: f */
    private String f60700f;

    /* JADX INFO: renamed from: g */
    private boolean f60701g;

    public AbstractRunnableC5321yl(String str, C5018j c5018j) {
        this(str, c5018j, false, null);
    }

    public AbstractRunnableC5321yl(String str, C5018j c5018j, String str2) {
        this(str, c5018j, false, str2);
    }

    public AbstractRunnableC5321yl(String str, C5018j c5018j, boolean z2) {
        this(str, c5018j, z2, null);
    }

    public AbstractRunnableC5321yl(String str, C5018j c5018j, boolean z2, String str2) {
        this.f60697b = str;
        this.f60696a = c5018j;
        this.f60698c = c5018j.m52003I();
        this.f60699d = C5018j.m51984m();
        this.f60701g = z2;
        this.f60700f = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m54182a(Thread thread, long j3) {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("name", thread.getState().name());
        if (StringUtils.isValidString(this.f60700f)) {
            mapHashMap.put("details", this.f60700f);
        }
        this.f60696a.m51997D().m49510a(C4540ka.f55759a0, this.f60697b, (Map) mapHashMap);
        if (C5030n.m52216a()) {
            this.f60698c.m52234k(this.f60697b, "Task has been executing for over " + TimeUnit.MILLISECONDS.toSeconds(j3) + " seconds");
        }
    }

    /* JADX INFO: renamed from: a */
    public Context m54183a() {
        return this.f60699d;
    }

    /* JADX INFO: renamed from: a */
    public void m54184a(String str) {
        this.f60700f = str;
    }

    /* JADX INFO: renamed from: a */
    public void m54185a(Throwable th) {
        Map map = CollectionUtils.map("source", this.f60697b);
        map.put("top_main_method", th.toString());
        map.put("details", StringUtils.emptyIfNull(this.f60700f));
        this.f60696a.m51997D().m49512a(C4540ka.f55758Z, map);
    }

    /* JADX INFO: renamed from: a */
    public void m54186a(boolean z2) {
        this.f60701g = z2;
    }

    /* JADX INFO: renamed from: b */
    public C5018j m54187b() {
        return this.f60696a;
    }

    /* JADX INFO: renamed from: b */
    public ScheduledFuture m54188b(final Thread thread, final long j3) {
        if (j3 <= 0) {
            return null;
        }
        return this.f60696a.m52066i0().m52704b(new C4516jn(this.f60696a, "timeout:" + this.f60697b, new Runnable() { // from class: com.applovin.impl.t90
            @Override // java.lang.Runnable
            public final void run() {
                this.f59227b.m54182a(thread, j3);
            }
        }), C5137tm.b.TIMEOUT, j3);
    }

    /* JADX INFO: renamed from: c */
    public String m54189c() {
        return this.f60697b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m54190d() {
        return this.f60701g;
    }
}
