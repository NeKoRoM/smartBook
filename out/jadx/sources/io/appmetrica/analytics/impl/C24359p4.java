package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.p4 */
/* JADX INFO: loaded from: classes13.dex */
public final class C24359p4 {

    /* JADX INFO: renamed from: a */
    public final Object f165506a;

    /* JADX INFO: renamed from: b */
    public final C24282m5 f165507b;

    /* JADX INFO: renamed from: c */
    public final HashMap f165508c;

    /* JADX INFO: renamed from: d */
    public final C24287ma f165509d;

    /* JADX INFO: renamed from: e */
    public final Context f165510e;

    /* JADX INFO: renamed from: f */
    public final C24541w4 f165511f;

    public C24359p4(Context context, C24282m5 c24282m5) {
        this(context, c24282m5, new C24541w4());
    }

    public C24359p4(Context context, C24282m5 c24282m5, C24541w4 c24541w4) {
        this.f165506a = new Object();
        this.f165508c = new HashMap();
        this.f165509d = new C24287ma();
        this.f165510e = context.getApplicationContext();
        this.f165507b = c24282m5;
        this.f165511f = c24541w4;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC24463t4 m145655a(C24068e4 c24068e4, C23409D4 c23409d4) {
        InterfaceC24463t4 interfaceC24463t4Mo144033a;
        synchronized (this.f165506a) {
            try {
                interfaceC24463t4Mo144033a = (InterfaceC24463t4) this.f165508c.get(c24068e4);
                if (interfaceC24463t4Mo144033a == null) {
                    this.f165511f.getClass();
                    interfaceC24463t4Mo144033a = C24541w4.m145924a(c24068e4).mo144033a(this.f165510e, this.f165507b, c24068e4, c23409d4);
                    this.f165508c.put(c24068e4, interfaceC24463t4Mo144033a);
                    this.f165509d.m145459a(new C24333o4(c24068e4.f164638b, c24068e4.f164639c, c24068e4.f164640d), c24068e4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC24463t4Mo144033a;
    }

    /* JADX INFO: renamed from: a */
    public final void m145656a(int i3, String str, String str2) {
        Integer numValueOf = Integer.valueOf(i3);
        synchronized (this.f165506a) {
            try {
                C24287ma c24287ma = this.f165509d;
                Collection collection = (Collection) c24287ma.f165318a.remove(new C24333o4(str, numValueOf, str2));
                if (!AbstractC24168hn.m145266a(collection)) {
                    collection.size();
                    ArrayList arrayList = new ArrayList(collection.size());
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        arrayList.add((InterfaceC24463t4) this.f165508c.remove((C24068e4) it.next()));
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC24463t4) it2.next()).mo144236a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
