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
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.k */
/* JADX INFO: loaded from: classes.dex */
public final class C5526k extends AbstractC5566t<Time> {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC5567u f62376a = new InterfaceC5567u() { // from class: com.bykv.vk.openvk.preload.a.b.a.k.1
        @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u
        /* JADX INFO: renamed from: a */
        public final <T> AbstractC5566t<T> mo55788a(C5552f c5552f, C5545a<T> c5545a) {
            if (c5545a.f62546b == Time.class) {
                return new C5526k();
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: b */
    private final DateFormat f62377b = new SimpleDateFormat("hh:mm:ss a");

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public synchronized void mo55775a(C5549c c5549c, Time time) throws IOException {
        c5549c.mo55824b(time == null ? null : this.f62377b.format((Date) time));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized Time mo55774a(C5547a c5547a) throws IOException {
        if (c5547a.mo55804f() == EnumC5548b.NULL) {
            c5547a.mo55809k();
            return null;
        }
        try {
            return new Time(this.f62377b.parse(c5547a.mo55807i()).getTime());
        } catch (ParseException e3) {
            throw new C5564r(e3);
        }
    }
}
