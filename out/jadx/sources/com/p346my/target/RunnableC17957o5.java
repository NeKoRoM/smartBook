package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.p346my.target.mediation.AdNetworkLoader;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.o5 */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC17957o5 implements Runnable, AdNetworkLoader.AdParamsListener {

    /* JADX INFO: renamed from: a */
    public final C18124y8 f128741a = C18124y8.m118361a(10000);

    /* JADX INFO: renamed from: b */
    public final String f128742b;

    /* JADX INFO: renamed from: c */
    public final Context f128743c;

    /* JADX INFO: renamed from: d */
    public final List f128744d;

    /* JADX INFO: renamed from: e */
    public final Map f128745e;

    /* JADX INFO: renamed from: f */
    public volatile a f128746f;

    /* JADX INFO: renamed from: g */
    public volatile int f128747g;

    /* JADX INFO: renamed from: com.my.target.o5$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo117529a(Map map);
    }

    public RunnableC17957o5(String str, List list, Context context, a aVar) {
        this.f128742b = str;
        this.f128744d = list;
        this.f128743c = context;
        this.f128746f = aVar;
        this.f128747g = list.size();
        this.f128745e = this.f128747g == 0 ? Collections.emptyMap() : new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public void m117527a() {
        synchronized (this) {
            try {
                a aVar = this.f128746f;
                if (aVar == null) {
                    AbstractC17864ja.m117087a("MediationParamsLoader: onResult has already been called");
                    return;
                }
                this.f128746f = null;
                aVar.mo117529a(this.f128745e);
                this.f128741a.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m117528b() {
        if (this.f128747g == 0) {
            AbstractC17864ja.m117087a("MediationParamsLoader: empty loaders list, direct onResult call");
            m117527a();
            return;
        }
        AbstractC17864ja.m117087a("MediationParamsLoader: params loading started, loaders count: " + this.f128747g);
        this.f128741a.m118363a(this);
        for (AdNetworkLoader adNetworkLoader : this.f128744d) {
            AbstractC17864ja.m117087a("MediationParamsLoader: loading params for " + adNetworkLoader);
            adNetworkLoader.setAdParamsListener(this);
            adNetworkLoader.loadParams(this.f128742b, this.f128743c);
        }
    }

    @Override // com.my.target.mediation.AdNetworkLoader.AdParamsListener
    public void onLoad(AdNetworkLoader adNetworkLoader, Map map, String str) {
        synchronized (this) {
            try {
                if (this.f128746f == null) {
                    AbstractC17864ja.m117087a("MediationParamsLoader: onResult has already been called, skipping params processing");
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    AbstractC17864ja.m117087a("MediationParamsLoader: mediation params is received for " + adNetworkLoader);
                    if (!map.isEmpty()) {
                        this.f128745e.putAll(map);
                    }
                } else {
                    AbstractC17864ja.m117087a("MediationParamsLoader: failed to get params in " + adNetworkLoader + " with error - " + str);
                }
                this.f128747g--;
                if (this.f128747g > 0) {
                    return;
                }
                m117527a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC17864ja.m117087a("MediationParamsLoader: loading timeout");
        Iterator it = this.f128744d.iterator();
        while (it.hasNext()) {
            ((AdNetworkLoader) it.next()).setAdParamsListener(null);
        }
        m117527a();
    }
}
