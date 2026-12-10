package com.bykv.p040vk.openvk.preload.p054a;

import com.bykv.p040vk.openvk.preload.p054a.p056b.C5536e;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5541j;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.p058a.C5516a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import com.bykv.p040vk.openvk.preload.p054a.p061d.EnumC5548b;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C5507a extends AbstractC5566t<Date> {

    /* JADX INFO: renamed from: a */
    private final Class<? extends Date> f62325a;

    /* JADX INFO: renamed from: b */
    private final List<DateFormat> f62326b;

    public C5507a(Class<? extends Date> cls, int i3, int i4) {
        ArrayList arrayList = new ArrayList();
        this.f62326b = arrayList;
        this.f62325a = m55772a(cls);
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i3, i4, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i3, i4));
        }
        if (C5536e.m55887b()) {
            arrayList.add(C5541j.m55900a(i3, i4));
        }
    }

    public C5507a(Class<? extends Date> cls, String str) {
        ArrayList arrayList = new ArrayList();
        this.f62326b = arrayList;
        this.f62325a = m55772a(cls);
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    /* JADX INFO: renamed from: a */
    private static Class<? extends Date> m55772a(Class<? extends Date> cls) {
        if (cls == Date.class || cls == java.sql.Date.class || cls == Timestamp.class) {
            return cls;
        }
        throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + cls);
    }

    /* JADX INFO: renamed from: a */
    private Date m55773a(String str) {
        synchronized (this.f62326b) {
            Iterator<DateFormat> it = this.f62326b.iterator();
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
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Date mo55774a(C5547a c5547a) throws IOException {
        if (c5547a.mo55804f() == EnumC5548b.NULL) {
            c5547a.mo55809k();
            return null;
        }
        Date dateM55773a = m55773a(c5547a.mo55807i());
        Class<? extends Date> cls = this.f62325a;
        if (cls == Date.class) {
            return dateM55773a;
        }
        if (cls == Timestamp.class) {
            return new Timestamp(dateM55773a.getTime());
        }
        if (cls == java.sql.Date.class) {
            return new java.sql.Date(dateM55773a.getTime());
        }
        throw new AssertionError();
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void mo55775a(C5549c c5549c, Date date) throws IOException {
        Date date2 = date;
        if (date2 == null) {
            c5549c.mo55827e();
            return;
        }
        synchronized (this.f62326b) {
            c5549c.mo55824b(this.f62326b.get(0).format(date2));
        }
    }

    public final String toString() {
        DateFormat dateFormat = this.f62326b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }
}
