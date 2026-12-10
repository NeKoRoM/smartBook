package com.bykv.p040vk.openvk.preload.p054a.p056b.p057a;

import com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t;
import com.bykv.p040vk.openvk.preload.p054a.C5552f;
import com.bykv.p040vk.openvk.preload.p054a.C5564r;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5536e;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5541j;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.p058a.C5516a;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import com.bykv.p040vk.openvk.preload.p054a.p061d.EnumC5548b;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.c */
/* JADX INFO: loaded from: classes10.dex */
public final class C5518c extends AbstractC5566t<Date> {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC5567u f62334a = new InterfaceC5567u() { // from class: com.bykv.vk.openvk.preload.a.b.a.c.1
        @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u
        /* JADX INFO: renamed from: a */
        public final <T> AbstractC5566t<T> mo55788a(C5552f c5552f, C5545a<T> c5545a) {
            if (c5545a.f62546b == Date.class) {
                return new C5518c();
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: b */
    private final List<DateFormat> f62335b;

    public C5518c() {
        ArrayList arrayList = new ArrayList();
        this.f62335b = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (C5536e.m55887b()) {
            arrayList.add(C5541j.m55900a(2, 2));
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized Date m55793a(String str) {
        Iterator<DateFormat> it = this.f62335b.iterator();
        while (it.hasNext()) {
            try {
                return it.next().parse(str);
            } catch (ParseException unused) {
            }
        }
        try {
            return C5516a.m55791a(str, new ParsePosition(0));
        } catch (ParseException e3) {
            throw new C5564r(str, e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public synchronized void mo55775a(C5549c c5549c, Date date) throws IOException {
        try {
            if (date == null) {
                c5549c.mo55827e();
            } else {
                c5549c.mo55824b(this.f62335b.get(0).format(date));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Date mo55774a(C5547a c5547a) throws IOException {
        if (c5547a.mo55804f() != EnumC5548b.NULL) {
            return m55793a(c5547a.mo55807i());
        }
        c5547a.mo55809k();
        return null;
    }
}
