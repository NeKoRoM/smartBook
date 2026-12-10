package com.bykv.p040vk.openvk.preload.p054a.p056b.p057a;

import com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t;
import com.bykv.p040vk.openvk.preload.p054a.C5552f;
import com.bykv.p040vk.openvk.preload.p054a.C5564r;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import com.bykv.p040vk.openvk.preload.p054a.p061d.EnumC5548b;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.j */
/* JADX INFO: loaded from: classes10.dex */
public final class C5525j extends AbstractC5566t<Date> {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC5567u f62374a = new InterfaceC5567u() { // from class: com.bykv.vk.openvk.preload.a.b.a.j.1
        @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u
        /* JADX INFO: renamed from: a */
        public final <T> AbstractC5566t<T> mo55788a(C5552f c5552f, C5545a<T> c5545a) {
            if (c5545a.f62546b == Date.class) {
                return new C5525j();
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: b */
    private final DateFormat f62375b = new SimpleDateFormat("MMM d, yyyy");

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public synchronized void mo55775a(C5549c c5549c, Date date) throws IOException {
        c5549c.mo55824b(date == null ? null : this.f62375b.format((java.util.Date) date));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized Date mo55774a(C5547a c5547a) throws IOException {
        if (c5547a.mo55804f() == EnumC5548b.NULL) {
            c5547a.mo55809k();
            return null;
        }
        try {
            return new Date(this.f62375b.parse(c5547a.mo55807i()).getTime());
        } catch (ParseException e3) {
            throw new C5564r(e3);
        }
    }
}
