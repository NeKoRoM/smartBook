package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o1 */
/* JADX INFO: loaded from: classes.dex */
public class C20875o1 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20399W6 f148291a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20580d3 f148292b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20093K f148293c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C19943E f148294d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final List<InterfaceC19971F2> f148295e;

    public C20875o1(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(C20345U2.m131417a(21) ? new C20424X6(context) : new C20449Y6(), new C20580d3(context, interfaceExecutorC21005sn), new C20093K(context, interfaceExecutorC21005sn), new C19943E());
    }

    @VisibleForTesting
    C20875o1(@NonNull InterfaceC20399W6 interfaceC20399W6, @NonNull C20580d3 c20580d3, @NonNull C20093K c20093k, @NonNull C19943E c19943e) {
        ArrayList arrayList = new ArrayList();
        this.f148295e = arrayList;
        this.f148291a = interfaceC20399W6;
        arrayList.add(interfaceC20399W6);
        this.f148292b = c20580d3;
        arrayList.add(c20580d3);
        this.f148293c = c20093k;
        arrayList.add(c20093k);
        this.f148294d = c19943e;
        arrayList.add(c19943e);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C19943E m132690a() {
        return this.f148294d;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m132691a(@NonNull InterfaceC19971F2 interfaceC19971F2) {
        this.f148295e.add(interfaceC19971F2);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C20093K m132692b() {
        return this.f148293c;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public InterfaceC20399W6 m132693c() {
        return this.f148291a;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public C20580d3 m132694d() {
        return this.f148292b;
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m132695e() {
        Iterator<InterfaceC19971F2> it = this.f148295e.iterator();
        while (it.hasNext()) {
            it.next().mo130194a();
        }
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m132696f() {
        Iterator<InterfaceC19971F2> it = this.f148295e.iterator();
        while (it.hasNext()) {
            it.next().mo130196b();
        }
    }
}
