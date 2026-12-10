package io.appmetrica.analytics.impl;

import java.util.LinkedList;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.j9 */
/* JADX INFO: loaded from: classes11.dex */
public final class C24208j9 extends AbstractC23779Se {

    /* JADX INFO: renamed from: a */
    public final C23494Gg f165095a;

    /* JADX INFO: renamed from: b */
    public final C23542Ig f165096b;

    /* JADX INFO: renamed from: c */
    public final C24501ug f165097c;

    public C24208j9(C24123g5 c24123g5) {
        this.f165095a = new C23494Gg(c24123g5);
        this.f165096b = new C23542Ig(c24123g5);
        this.f165097c = new C24501ug(c24123g5);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23779Se
    /* JADX INFO: renamed from: a */
    public final AbstractC23821U8 mo144490a(int i3) {
        LinkedList linkedList = new LinkedList();
        int iOrdinal = EnumC23871Wa.m144697a(i3).ordinal();
        if (iOrdinal == 1) {
            linkedList.add(this.f165095a);
        } else if (iOrdinal == 3) {
            linkedList.add(this.f165097c);
        } else if (iOrdinal == 27) {
            linkedList.add(this.f165096b);
            linkedList.add(this.f165095a);
        }
        return new C23797T8(linkedList);
    }
}
