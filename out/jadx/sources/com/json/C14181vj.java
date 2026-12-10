package com.json;

import android.text.TextUtils;
import com.json.mediationsdk.C13786r;
import com.json.mediationsdk.LoadWhileShowSupportState;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.logger.IronLog;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.ironsource.vj */
/* JADX INFO: loaded from: classes12.dex */
public class C14181vj {

    /* JADX INFO: renamed from: i */
    private static final String f104324i = "WaterfallLifeCycleHolder";

    /* JADX INFO: renamed from: d */
    private C13786r f104328d;

    /* JADX INFO: renamed from: e */
    private final List<String> f104329e;

    /* JADX INFO: renamed from: f */
    private final int f104330f;

    /* JADX INFO: renamed from: a */
    ConcurrentHashMap<String, CopyOnWriteArrayList<C13786r>> f104325a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    private String f104326b = "";

    /* JADX INFO: renamed from: c */
    private String f104327c = "";

    /* JADX INFO: renamed from: g */
    private final Timer f104331g = new Timer();

    /* JADX INFO: renamed from: h */
    ConcurrentHashMap<String, AdInfo> f104332h = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.ironsource.vj$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a extends TimerTask {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f104333a;

        a(String str) {
            this.f104333a = str;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("removing waterfall with id " + this.f104333a + " from memory");
                C14181vj.this.f104325a.remove(this.f104333a);
                ironLog.verbose("waterfall size is currently " + C14181vj.this.f104325a.size());
                ironLog.verbose("removing adInfo with id " + this.f104333a + " from memory");
                C14181vj.this.f104332h.remove(this.f104333a);
                ironLog.verbose("adInfo size is currently " + C14181vj.this.f104332h.size());
            } finally {
                cancel();
            }
        }
    }

    public C14181vj(List<String> list, int i3) {
        this.f104329e = list;
        this.f104330f = i3;
    }

    /* JADX INFO: renamed from: b */
    private void m98714b() {
        for (C13786r c13786r : m98721c()) {
            if (!c13786r.equals(this.f104328d)) {
                c13786r.mo96906q();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public AdInfo m98715a(String str) {
        if (this.f104332h.containsKey(str)) {
            return this.f104332h.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m98716a(C13786r c13786r) {
        try {
            IronLog.INTERNAL.verbose();
            C13786r c13786r2 = this.f104328d;
            if (c13786r2 != null && !c13786r2.equals(c13786r)) {
                this.f104328d.mo96906q();
            }
            this.f104328d = c13786r;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m98717a(String str, ImpressionData impressionData) {
        if (TextUtils.isEmpty(str) || impressionData == null) {
            return;
        }
        this.f104332h.put(str, new AdInfo(impressionData));
    }

    /* JADX INFO: renamed from: a */
    public void m98718a(CopyOnWriteArrayList<C13786r> copyOnWriteArrayList, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("updating new waterfall with id " + str);
        m98714b();
        this.f104325a.put(str, copyOnWriteArrayList);
        if (!TextUtils.isEmpty(this.f104327c)) {
            if (m98725g()) {
                ironLog.verbose("ad from previous waterfall " + this.f104327c + " is still showing - the current waterfall " + this.f104326b + " will be deleted instead");
                String str2 = this.f104326b;
                this.f104326b = this.f104327c;
                this.f104327c = str2;
            }
            this.f104331g.schedule(new a(this.f104327c), this.f104330f);
        }
        this.f104327c = this.f104326b;
        this.f104326b = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m98719a() {
        return this.f104325a.size() > 5;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX INFO: renamed from: b */
    public synchronized boolean m98720b(C13786r c13786r) {
        boolean z2;
        try {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose();
            if (c13786r == null || c13786r.m96926o()) {
                z2 = true;
            } else {
                z2 = false;
                if (this.f104328d != null && ((c13786r.m96749w() == LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_NETWORK && this.f104328d.mo94947c().equals(c13786r.mo94947c())) || ((c13786r.m96749w() == LoadWhileShowSupportState.NONE || this.f104329e.contains(c13786r.m96923j())) && this.f104328d.m96923j().equals(c13786r.m96923j())))) {
                    z2 = true;
                }
            }
            if (z2 && c13786r != null) {
                ironLog.verbose(c13786r.mo94947c() + " will not be added to the auction request");
            }
        } catch (Throwable th) {
            throw th;
        }
        return !z2;
    }

    /* JADX INFO: renamed from: c */
    public CopyOnWriteArrayList<C13786r> m98721c() {
        CopyOnWriteArrayList<C13786r> copyOnWriteArrayList = this.f104325a.get(this.f104326b);
        return copyOnWriteArrayList == null ? new CopyOnWriteArrayList<>() : copyOnWriteArrayList;
    }

    /* JADX INFO: renamed from: d */
    public String m98722d() {
        return this.f104326b;
    }

    /* JADX INFO: renamed from: e */
    public int m98723e() {
        return this.f104325a.size();
    }

    /* JADX INFO: renamed from: f */
    public C13786r m98724f() {
        return this.f104328d;
    }

    /* JADX INFO: renamed from: g */
    public synchronized boolean m98725g() {
        C13786r c13786r;
        c13786r = this.f104328d;
        return c13786r != null && c13786r.m96748u().equals(this.f104327c);
    }
}
