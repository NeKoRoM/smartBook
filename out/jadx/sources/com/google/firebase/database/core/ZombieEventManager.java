package com.google.firebase.database.core;

import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.QuerySpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ZombieEventManager implements EventRegistrationZombieListener {

    /* JADX INFO: renamed from: b */
    private static ZombieEventManager f90562b = new ZombieEventManager();

    /* JADX INFO: renamed from: a */
    final HashMap f90563a = new HashMap();

    private ZombieEventManager() {
    }

    /* JADX INFO: renamed from: b */
    public static ZombieEventManager m84450b() {
        return f90562b;
    }

    /* JADX INFO: renamed from: d */
    private void m84451d(EventRegistration eventRegistration) {
        synchronized (this.f90563a) {
            try {
                List list = (List) this.f90563a.get(eventRegistration);
                boolean z2 = true;
                int i3 = 0;
                if (list != null) {
                    while (true) {
                        if (i3 >= list.size()) {
                            i3 = 0;
                            break;
                        } else {
                            if (list.get(i3) == eventRegistration) {
                                list.remove(i3);
                                i3 = 1;
                                break;
                            }
                            i3++;
                        }
                    }
                    if (list.isEmpty()) {
                        this.f90563a.remove(eventRegistration);
                    }
                }
                if (i3 == 0 && eventRegistration.m84175g()) {
                    z2 = false;
                }
                Utilities.m84587f(z2);
                if (!eventRegistration.mo84111e().m84694f()) {
                    EventRegistration eventRegistrationMo84107a = eventRegistration.mo84107a(QuerySpec.m84689a(eventRegistration.mo84111e().m84693e()));
                    List list2 = (List) this.f90563a.get(eventRegistrationMo84107a);
                    if (list2 != null) {
                        for (int i4 = 0; i4 < list2.size(); i4++) {
                            if (list2.get(i4) == eventRegistration) {
                                list2.remove(i4);
                                break;
                            }
                        }
                        if (list2.isEmpty()) {
                            this.f90563a.remove(eventRegistrationMo84107a);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.firebase.database.core.EventRegistrationZombieListener
    /* JADX INFO: renamed from: a */
    public void mo84180a(EventRegistration eventRegistration) {
        m84451d(eventRegistration);
    }

    /* JADX INFO: renamed from: c */
    public void m84452c(EventRegistration eventRegistration) {
        synchronized (this.f90563a) {
            try {
                List arrayList = (List) this.f90563a.get(eventRegistration);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f90563a.put(eventRegistration, arrayList);
                }
                arrayList.add(eventRegistration);
                if (!eventRegistration.mo84111e().m84694f()) {
                    EventRegistration eventRegistrationMo84107a = eventRegistration.mo84107a(QuerySpec.m84689a(eventRegistration.mo84111e().m84693e()));
                    List arrayList2 = (List) this.f90563a.get(eventRegistrationMo84107a);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        this.f90563a.put(eventRegistrationMo84107a, arrayList2);
                    }
                    arrayList2.add(eventRegistration);
                }
                eventRegistration.m84177j(true);
                eventRegistration.m84178k(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m84453e(EventRegistration eventRegistration) {
        synchronized (this.f90563a) {
            try {
                List list = (List) this.f90563a.get(eventRegistration);
                if (list != null && !list.isEmpty()) {
                    if (eventRegistration.mo84111e().m84694f()) {
                        HashSet hashSet = new HashSet();
                        for (int size = list.size() - 1; size >= 0; size--) {
                            EventRegistration eventRegistration2 = (EventRegistration) list.get(size);
                            if (!hashSet.contains(eventRegistration2.mo84111e())) {
                                hashSet.add(eventRegistration2.mo84111e());
                                eventRegistration2.m84179l();
                            }
                        }
                    } else {
                        ((EventRegistration) list.get(0)).m84179l();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
