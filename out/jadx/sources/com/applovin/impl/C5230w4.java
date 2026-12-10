package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import com.applovin.impl.sdk.C5018j;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.w4 */
/* JADX INFO: loaded from: classes14.dex */
public class C5230w4 extends AbstractViewOnClickListenerC4284dc {

    /* JADX INFO: renamed from: f */
    private C5018j f59974f;

    /* JADX INFO: renamed from: g */
    private List f59975g;

    /* JADX INFO: renamed from: h */
    private final AtomicBoolean f59976h;

    /* JADX INFO: renamed from: i */
    private List f59977i;

    /* JADX INFO: renamed from: com.applovin.impl.w4$a */
    /* JADX INFO: loaded from: classes5.dex */
    public enum a {
        RECENT_ADS,
        COUNT
    }

    public C5230w4(Context context) {
        super(context);
        this.f59976h = new AtomicBoolean();
        this.f59977i = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    private List m53333a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C5158u6((C5195v6) it.next(), this.f53947a));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m53334a(List list, C5018j c5018j) {
        Activity activityM52072m0;
        this.f59974f = c5018j;
        this.f59975g = list;
        if (!(this.f53947a instanceof Activity) && (activityM52072m0 = c5018j.m52072m0()) != null) {
            this.f53947a = activityM52072m0;
        }
        if (list != null && this.f59976h.compareAndSet(false, true)) {
            this.f59977i = m53333a(this.f59975g);
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.v70
            @Override // java.lang.Runnable
            public final void run() {
                this.f59818b.notifyDataSetChanged();
            }
        });
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: b */
    protected int mo46357b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: c */
    protected List mo46358c(int i3) {
        return this.f59977i;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: d */
    protected int mo46359d(int i3) {
        return this.f59977i.size();
    }

    /* JADX INFO: renamed from: d */
    public List m53335d() {
        return this.f59975g;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: e */
    protected C4245cc mo46360e(int i3) {
        return new C4365fj("RECENT ADS");
    }

    /* JADX INFO: renamed from: e */
    public C5018j m53336e() {
        return this.f59974f;
    }

    /* JADX INFO: renamed from: f */
    public boolean m53337f() {
        return this.f59977i.size() == 0;
    }

    /* JADX INFO: renamed from: g */
    public void m53338g() {
        this.f59976h.compareAndSet(true, false);
    }

    public String toString() {
        return "CreativeDebuggerListAdapter{isInitialized=" + this.f59976h.get() + "}";
    }
}
