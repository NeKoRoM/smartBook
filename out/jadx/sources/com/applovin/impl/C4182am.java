package com.applovin.impl;

import android.app.Activity;
import android.text.TextUtils;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.sdk.AppLovinMediationProvider;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.am */
/* JADX INFO: loaded from: classes14.dex */
public class C4182am extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final List f53146h;

    /* JADX INFO: renamed from: i */
    private final Activity f53147i;

    public C4182am(List list, Activity activity, C5018j c5018j) {
        super("TaskAutoInitAdapters", c5018j, true);
        this.f53146h = list;
        this.f53147i = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m46232a(C4793oe c4793oe) {
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Auto-initing adapter: " + c4793oe);
        }
        this.f60696a.m52005K().m49988b(c4793oe, this.f53147i);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f53146h.size() > 0) {
            if (C5030n.m52216a()) {
                C5030n c5030n = this.f60698c;
                String str = this.f60697b;
                StringBuilder sb = new StringBuilder();
                sb.append("Auto-initing ");
                sb.append(this.f53146h.size());
                sb.append(" adapters");
                sb.append(this.f60696a.m52070k0().m53594c() ? " in test mode" : "");
                sb.append("...");
                c5030n.m52227a(str, sb.toString());
            }
            if (TextUtils.isEmpty(this.f60696a.m52009N())) {
                this.f60696a.m52057f(AppLovinMediationProvider.MAX);
            } else if (!this.f60696a.m52095y0()) {
                C5030n.m52223h("AppLovinSdk", "Auto-initing adapters for non-MAX mediation provider: " + this.f60696a.m52009N());
            }
            if (this.f53147i == null) {
                C5030n.m52223h("AppLovinSdk", "\n**********\nAttempting to init 3rd-party SDKs without an Activity instance.\n**********\n");
            }
            for (final C4793oe c4793oe : this.f53146h) {
                if (c4793oe.m50538s()) {
                    this.f60696a.m52066i0().m52702a(new Runnable() { // from class: com.applovin.impl.ts
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f59304b.m46232a(c4793oe);
                        }
                    }, C5137tm.b.MEDIATION);
                } else {
                    this.f60696a.m52003I();
                    if (C5030n.m52216a()) {
                        this.f60696a.m52003I().m52227a(this.f60697b, "Skipping eager auto-init for adapter " + c4793oe);
                    }
                }
            }
        }
    }
}
