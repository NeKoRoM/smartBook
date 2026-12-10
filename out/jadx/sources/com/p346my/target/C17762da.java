package com.p346my.target;

import com.json.C14170v8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.my.target.da */
/* JADX INFO: loaded from: classes12.dex */
public final class C17762da {

    /* JADX INFO: renamed from: a */
    public final Set f127997a = new HashSet();

    /* JADX INFO: renamed from: b */
    public final Set f127998b = new HashSet();

    /* JADX INFO: renamed from: c */
    public final Set f127999c = new HashSet();

    /* JADX INFO: renamed from: d */
    public final Set f128000d = new HashSet();

    /* JADX INFO: renamed from: e */
    public final List f128001e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final List f128002f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final Comparator f128003g = new Comparator() { // from class: com.my.target.tb
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return AbstractC18020s1.m117868a(((C18059u7) obj2).m118037f(), ((C18059u7) obj).m118037f());
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m116679a(C17724b8 c17724b8, C17724b8 c17724b9) {
        return (int) (c17724b9.m116515e() - c17724b8.m116515e());
    }

    /* JADX INFO: renamed from: c */
    public static C17762da m116681c() {
        return new C17762da();
    }

    /* JADX INFO: renamed from: a */
    public ArrayList m116682a(int i3) {
        ArrayList arrayList = new ArrayList();
        for (C17700a6 c17700a6 : this.f128002f) {
            if (c17700a6.m116464d() == i3) {
                arrayList.add(c17700a6);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public List m116683a(String str) {
        return new ArrayList(str.equals(C14170v8.h.f104131D) ? this.f127999c : this.f128000d);
    }

    /* JADX INFO: renamed from: a */
    public Set m116684a() {
        return new HashSet(this.f127998b);
    }

    /* JADX INFO: renamed from: a */
    public void m116685a(C17743ca c17743ca) {
        if (c17743ca instanceof C18043t7) {
            String strM117970d = ((C18043t7) c17743ca).m117970d();
            if (C14170v8.h.f104129C.equals(strM117970d)) {
                this.f128000d.add(c17743ca);
                return;
            } else {
                if (C14170v8.h.f104131D.equals(strM117970d)) {
                    this.f127999c.add(c17743ca);
                    return;
                }
                return;
            }
        }
        if (c17743ca instanceof C17724b8) {
            this.f127998b.add((C17724b8) c17743ca);
            return;
        }
        if (!(c17743ca instanceof C18059u7)) {
            if (c17743ca instanceof C17700a6) {
                this.f128002f.add((C17700a6) c17743ca);
                return;
            } else {
                this.f127997a.add(c17743ca);
                return;
            }
        }
        C18059u7 c18059u7 = (C18059u7) c17743ca;
        int iBinarySearch = Collections.binarySearch(this.f128001e, c18059u7, this.f128003g);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f128001e.add(iBinarySearch, c18059u7);
    }

    /* JADX INFO: renamed from: a */
    public void m116686a(C17762da c17762da, float f3) {
        this.f127997a.addAll(c17762da.f127997a);
        this.f128002f.addAll(c17762da.f128002f);
        this.f127999c.addAll(c17762da.f127999c);
        this.f128000d.addAll(c17762da.f128000d);
        if (f3 <= 0.0f) {
            this.f127998b.addAll(c17762da.f127998b);
            this.f128001e.addAll(c17762da.f128001e);
            return;
        }
        for (C17724b8 c17724b8 : c17762da.f127998b) {
            float fM116514d = c17724b8.m116514d();
            if (fM116514d >= 0.0f) {
                c17724b8.m116513b((fM116514d * f3) / 100.0f);
                c17724b8.m116512a(-1.0f);
            }
            m116685a(c17724b8);
        }
        for (C18059u7 c18059u7 : c17762da.f128001e) {
            float fM118036e = c18059u7.m118036e();
            if (fM118036e >= 0.0f) {
                c18059u7.m118034b((fM118036e * f3) / 100.0f);
                c18059u7.m118033a(-1.0f);
            }
            m116685a(c18059u7);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m116687a(ArrayList arrayList) {
        this.f127998b.addAll(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public void m116688a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m116685a((C17743ca) it.next());
        }
    }

    /* JADX INFO: renamed from: b */
    public ArrayList m116689b(int i3) {
        ArrayList arrayList = new ArrayList();
        for (C18059u7 c18059u7 : this.f128001e) {
            if (c18059u7.m116464d() == i3) {
                arrayList.add(c18059u7);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public ArrayList m116690b(String str) {
        ArrayList arrayList = new ArrayList();
        for (C17743ca c17743ca : this.f127997a) {
            if (str.equals(c17743ca.m116621a())) {
                arrayList.add(c17743ca);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public void m116691b(C17762da c17762da, float f3) {
        this.f127997a.addAll(c17762da.m116690b("playbackStarted"));
        this.f127997a.addAll(c17762da.m116690b("playbackResumed"));
        this.f127997a.addAll(c17762da.m116690b("playbackPaused"));
        this.f127997a.addAll(c17762da.m116690b("playbackStopped"));
        this.f127997a.addAll(c17762da.m116690b("playbackCompleted"));
        this.f127997a.addAll(c17762da.m116690b("playbackError"));
        this.f127997a.addAll(c17762da.m116690b("volumeOn"));
        this.f127997a.addAll(c17762da.m116690b("volumeOff"));
        this.f127997a.addAll(c17762da.m116690b("fullscreenOn"));
        this.f127997a.addAll(c17762da.m116690b("fullscreenOff"));
        this.f127997a.addAll(c17762da.m116690b("error"));
        this.f127997a.addAll(c17762da.m116690b("playbackTimeout"));
        this.f128002f.addAll(c17762da.m116682a(2));
        if (f3 <= 0.0f) {
            this.f127998b.addAll(c17762da.f127998b);
            this.f128001e.addAll(c17762da.m116689b(2));
            return;
        }
        for (C17724b8 c17724b8 : c17762da.f127998b) {
            float fM116514d = c17724b8.m116514d();
            if (fM116514d >= 0.0f) {
                c17724b8.m116513b((fM116514d * f3) / 100.0f);
                c17724b8.m116512a(-1.0f);
            }
            m116685a(c17724b8);
        }
        for (C18059u7 c18059u7 : c17762da.m116689b(2)) {
            float fM118036e = c18059u7.m118036e();
            if (fM118036e >= 0.0f) {
                c18059u7.m118034b((fM118036e * f3) / 100.0f);
                c18059u7.m118033a(-1.0f);
            }
            m116685a(c18059u7);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m116692b(List list) {
        list.addAll(this.f127998b);
        Collections.sort(list, new Comparator() { // from class: com.my.target.sb
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C17762da.m116679a((C17724b8) obj, (C17724b8) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public boolean m116693b() {
        return (this.f127997a.isEmpty() && this.f127998b.isEmpty() && this.f128001e.isEmpty() && this.f128002f.isEmpty() && this.f128000d.isEmpty() && this.f127999c.isEmpty()) ? false : true;
    }
}
