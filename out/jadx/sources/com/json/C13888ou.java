package com.json;

import android.text.TextUtils;
import com.json.AbstractC13653k7;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.LoadWhileShowSupportState;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.json.mediationsdk.logger.IronLog;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.ironsource.ou */
/* JADX INFO: loaded from: classes12.dex */
public class C13888ou<Smash extends AbstractC13653k7<?>> {

    /* JADX INFO: renamed from: d */
    AbstractC13653k7<?> f102449d;

    /* JADX INFO: renamed from: e */
    private final List<String> f102450e;

    /* JADX INFO: renamed from: f */
    private final int f102451f;

    /* JADX INFO: renamed from: h */
    InterfaceC13925pu f102453h;

    /* JADX INFO: renamed from: a */
    ConcurrentHashMap<String, CopyOnWriteArrayList<Smash>> f102446a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    private String f102447b = "";

    /* JADX INFO: renamed from: c */
    private String f102448c = "";

    /* JADX INFO: renamed from: g */
    private final Timer f102452g = new Timer();

    /* JADX INFO: renamed from: i */
    private final int f102454i = 5;

    /* JADX INFO: renamed from: com.ironsource.ou$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a extends TimerTask {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f102455a;

        a(String str) {
            this.f102455a = str;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("removing waterfall with id " + this.f102455a + " from memory");
                C13888ou.this.f102446a.remove(this.f102455a);
                ironLog.verbose("waterfall size is currently " + C13888ou.this.f102446a.size());
            } finally {
                cancel();
            }
        }
    }

    public C13888ou(List<String> list, int i3, InterfaceC13925pu interfaceC13925pu) {
        this.f102450e = list;
        this.f102451f = i3;
        this.f102453h = interfaceC13925pu;
    }

    /* JADX INFO: renamed from: a */
    private void m97338a() {
        for (Smash smash : m97344b()) {
            if (!smash.equals(this.f102449d)) {
                smash.m95645M();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private synchronized boolean m97339e() {
        AbstractC13653k7<?> abstractC13653k7;
        abstractC13653k7 = this.f102449d;
        return abstractC13653k7 != null && abstractC13653k7.m95643C() && this.f102449d.m95655h().equals(this.f102448c);
    }

    /* JADX INFO: renamed from: a */
    public void m97340a(C13501g2.a aVar, CopyOnWriteArrayList<Smash> copyOnWriteArrayList, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("updating new waterfall with id " + str);
        m97338a();
        if (aVar == C13501g2.a.AUTOMATIC_LOAD_WHILE_SHOW || aVar == C13501g2.a.MANUAL_WITH_LOAD_ON_SHOW) {
            this.f102446a.put(str, copyOnWriteArrayList);
            if (!TextUtils.isEmpty(this.f102448c)) {
                if (m97339e()) {
                    ironLog.verbose("ad from previous waterfall " + this.f102448c + " is still showing - the current waterfall " + this.f102447b + " will be deleted instead");
                    String str2 = this.f102447b;
                    this.f102447b = this.f102448c;
                    this.f102448c = str2;
                }
                this.f102452g.schedule(new a(this.f102448c), this.f102451f);
            }
        } else {
            this.f102446a.clear();
            this.f102446a.put(str, copyOnWriteArrayList);
        }
        this.f102448c = this.f102447b;
        this.f102447b = str;
        if (this.f102446a.size() > 5) {
            this.f102453h.mo95043a(this.f102446a.size());
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m97341a(AbstractC13653k7<?> abstractC13653k7) {
        IronLog.INTERNAL.verbose();
        AbstractC13653k7<?> abstractC13653k8 = this.f102449d;
        if (abstractC13653k8 != null && !abstractC13653k8.equals(abstractC13653k7)) {
            this.f102449d.m95645M();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x004b A[Catch: all -> 0x0012, TRY_LEAVE, TryCatch #0 {all -> 0x0012, blocks: (B:3:0x0001, B:31:0x004b, B:6:0x0008, B:8:0x000d, B:13:0x0014, B:15:0x0018, B:18:0x001f, B:20:0x0023, B:23:0x0030, B:25:0x0034, B:27:0x003c), top: B:36:0x0001 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x004b, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public synchronized boolean m97342a(C13501g2.a aVar, String str, String str2, LoadWhileShowSupportState loadWhileShowSupportState, AdapterBaseInterface adapterBaseInterface, IronSource.AD_UNIT ad_unit) {
        boolean z2;
        AbstractC13653k7<?> abstractC13653k7;
        try {
            if (!m97343a(adapterBaseInterface, ad_unit, str)) {
                z2 = true;
                if ((aVar == C13501g2.a.AUTOMATIC_LOAD_WHILE_SHOW || aVar == C13501g2.a.MANUAL_WITH_LOAD_ON_SHOW) && (abstractC13653k7 = this.f102449d) != null && abstractC13653k7.m95643C() && ((loadWhileShowSupportState == LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_NETWORK && this.f102449d.mo94947c().equals(str)) || ((loadWhileShowSupportState == LoadWhileShowSupportState.NONE || this.f102450e.contains(str2)) && this.f102449d.m95661n().equals(str2)))) {
                }
                if (!z2) {
                    IronLog.INTERNAL.verbose(str + " will not be added to the auction request");
                }
            }
            z2 = false;
            if (!z2) {
                IronLog.INTERNAL.verbose(str + " will not be added to the auction request");
            }
        } catch (Throwable th) {
            throw th;
        }
        return z2;
    }

    /* JADX INFO: renamed from: a */
    public boolean m97343a(AdapterBaseInterface adapterBaseInterface, IronSource.AD_UNIT ad_unit, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (ContextProvider.getInstance().getCurrentActiveActivity() != null || !(adapterBaseInterface instanceof AdapterSettingsInterface) || !((AdapterSettingsInterface) adapterBaseInterface).isUsingActivityBeforeImpression(ad_unit)) {
            return false;
        }
        ironLog.verbose(str + " - is using activity before impression and activity is null");
        return true;
    }

    /* JADX INFO: renamed from: b */
    public List<Smash> m97344b() {
        CopyOnWriteArrayList<Smash> copyOnWriteArrayList = this.f102446a.get(this.f102447b);
        return copyOnWriteArrayList == null ? new CopyOnWriteArrayList() : copyOnWriteArrayList;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m97345b(AbstractC13653k7<?> abstractC13653k7) {
        IronLog.INTERNAL.verbose();
        this.f102449d = abstractC13653k7;
    }

    /* JADX INFO: renamed from: c */
    public String m97346c() {
        return this.f102447b;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC13653k7<?> m97347d() {
        return this.f102449d;
    }
}
