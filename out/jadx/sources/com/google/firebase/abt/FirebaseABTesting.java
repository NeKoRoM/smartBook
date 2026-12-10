package com.google.firebase.abt;

import android.content.Context;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Provider;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public class FirebaseABTesting {

    /* JADX INFO: renamed from: a */
    private final Provider f88794a;

    /* JADX INFO: renamed from: b */
    private final String f88795b;

    /* JADX INFO: renamed from: c */
    private Integer f88796c = null;

    /* JADX INFO: loaded from: classes4.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface OriginService {
    }

    public FirebaseABTesting(Context context, Provider provider, String str) {
        this.f88794a = provider;
        this.f88795b = str;
    }

    /* JADX INFO: renamed from: a */
    private void m82327a(AnalyticsConnector.ConditionalUserProperty conditionalUserProperty) {
        ((AnalyticsConnector) this.f88794a.get()).mo82355f(conditionalUserProperty);
    }

    /* JADX INFO: renamed from: b */
    private void m82328b(List list) {
        ArrayDeque arrayDeque = new ArrayDeque(m82331f());
        int iM82334i = m82334i();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbtExperimentInfo abtExperimentInfo = (AbtExperimentInfo) it.next();
            while (arrayDeque.size() >= iM82334i) {
                m82335k(((AnalyticsConnector.ConditionalUserProperty) arrayDeque.pollFirst()).f88820b);
            }
            AnalyticsConnector.ConditionalUserProperty conditionalUserPropertyM82326f = abtExperimentInfo.m82326f(this.f88795b);
            m82327a(conditionalUserPropertyM82326f);
            arrayDeque.offer(conditionalUserPropertyM82326f);
        }
    }

    /* JADX INFO: renamed from: c */
    private static List m82329c(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbtExperimentInfo.m82321b((Map) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    private boolean m82330d(List list, AbtExperimentInfo abtExperimentInfo) {
        String strM82323c = abtExperimentInfo.m82323c();
        String strM82325e = abtExperimentInfo.m82325e();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbtExperimentInfo abtExperimentInfo2 = (AbtExperimentInfo) it.next();
            if (abtExperimentInfo2.m82323c().equals(strM82323c) && abtExperimentInfo2.m82325e().equals(strM82325e)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private List m82331f() {
        return ((AnalyticsConnector) this.f88794a.get()).mo82353d(this.f88795b, "");
    }

    /* JADX INFO: renamed from: g */
    private ArrayList m82332g(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbtExperimentInfo abtExperimentInfo = (AbtExperimentInfo) it.next();
            if (!m82330d(list2, abtExperimentInfo)) {
                arrayList.add(abtExperimentInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private ArrayList m82333h(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbtExperimentInfo abtExperimentInfo = (AbtExperimentInfo) it.next();
            if (!m82330d(list2, abtExperimentInfo)) {
                arrayList.add(abtExperimentInfo.m82326f(this.f88795b));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    private int m82334i() {
        if (this.f88796c == null) {
            this.f88796c = Integer.valueOf(((AnalyticsConnector) this.f88794a.get()).mo82352c(this.f88795b));
        }
        return this.f88796c.intValue();
    }

    /* JADX INFO: renamed from: k */
    private void m82335k(String str) {
        ((AnalyticsConnector) this.f88794a.get()).clearConditionalUserProperty(str, null, null);
    }

    /* JADX INFO: renamed from: l */
    private void m82336l(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m82335k(((AnalyticsConnector.ConditionalUserProperty) it.next()).f88820b);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m82337n(List list) throws AbtException {
        if (list.isEmpty()) {
            m82340j();
            return;
        }
        List listM82339e = m82339e();
        m82336l(m82333h(listM82339e, list));
        m82328b(m82332g(list, listM82339e));
    }

    /* JADX INFO: renamed from: o */
    private void m82338o() throws AbtException {
        if (this.f88794a.get() == null) {
            throw new AbtException("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
    }

    /* JADX INFO: renamed from: e */
    public List m82339e() throws AbtException {
        m82338o();
        List listM82331f = m82331f();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM82331f.iterator();
        while (it.hasNext()) {
            arrayList.add(AbtExperimentInfo.m82320a((AnalyticsConnector.ConditionalUserProperty) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public void m82340j() throws AbtException {
        m82338o();
        m82336l(m82331f());
    }

    /* JADX INFO: renamed from: m */
    public void m82341m(List list) throws AbtException {
        m82338o();
        if (list == null) {
            throw new IllegalArgumentException("The replacementExperiments list is null.");
        }
        m82337n(m82329c(list));
    }
}
