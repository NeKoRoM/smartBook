package com.bykv.p040vk.openvk.preload.p054a.p056b.p057a;

import com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t;
import com.bykv.p040vk.openvk.preload.p054a.C5552f;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5539h;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import com.bykv.p040vk.openvk.preload.p054a.p061d.EnumC5548b;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.h */
/* JADX INFO: loaded from: classes13.dex */
public final class C5523h extends AbstractC5566t<Object> {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC5567u f62354a = new InterfaceC5567u() { // from class: com.bykv.vk.openvk.preload.a.b.a.h.1
        @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u
        /* JADX INFO: renamed from: a */
        public final <T> AbstractC5566t<T> mo55788a(C5552f c5552f, C5545a<T> c5545a) {
            if (c5545a.f62546b == Object.class) {
                return new C5523h(c5552f);
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: b */
    private final C5552f f62355b;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.h$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f62356a;

        static {
            int[] iArr = new int[EnumC5548b.values().length];
            f62356a = iArr;
            try {
                iArr[EnumC5548b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62356a[EnumC5548b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62356a[EnumC5548b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62356a[EnumC5548b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62356a[EnumC5548b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f62356a[EnumC5548b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    C5523h(C5552f c5552f) {
        this.f62355b = c5552f;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a */
    public final Object mo55774a(C5547a c5547a) throws IOException {
        switch (AnonymousClass2.f62356a[c5547a.mo55804f().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                c5547a.mo55797a();
                while (c5547a.mo55803e()) {
                    arrayList.add(mo55774a(c5547a));
                }
                c5547a.mo55800b();
                return arrayList;
            case 2:
                C5539h c5539h = new C5539h();
                c5547a.mo55801c();
                while (c5547a.mo55803e()) {
                    c5539h.put(c5547a.mo55806h(), mo55774a(c5547a));
                }
                c5547a.mo55802d();
                return c5539h;
            case 3:
                return c5547a.mo55807i();
            case 4:
                return Double.valueOf(c5547a.mo55810l());
            case 5:
                return Boolean.valueOf(c5547a.mo55808j());
            case 6:
                c5547a.mo55809k();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a */
    public final void mo55775a(C5549c c5549c, Object obj) throws IOException {
        if (obj == null) {
            c5549c.mo55827e();
            return;
        }
        AbstractC5566t abstractC5566tM55952a = this.f62355b.m55952a((Class) obj.getClass());
        if (!(abstractC5566tM55952a instanceof C5523h)) {
            abstractC5566tM55952a.mo55775a(c5549c, obj);
        } else {
            c5549c.mo55825c();
            c5549c.mo55826d();
        }
    }
}
