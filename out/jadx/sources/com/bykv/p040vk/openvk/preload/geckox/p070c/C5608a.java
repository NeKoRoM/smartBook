package com.bykv.p040vk.openvk.preload.geckox.p070c;

import com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t;
import com.bykv.p040vk.openvk.preload.p054a.C5561o;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import com.bykv.p040vk.openvk.preload.p054a.p061d.EnumC5548b;
import java.io.IOException;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.c.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C5608a extends AbstractC5566t<Boolean> {

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.c.a$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f62765a;

        static {
            int[] iArr = new int[EnumC5548b.values().length];
            f62765a = iArr;
            try {
                iArr[EnumC5548b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62765a[EnumC5548b.NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62765a[EnumC5548b.NUMBER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Boolean mo55774a(C5547a c5547a) throws IOException {
        EnumC5548b enumC5548bMo55804f = c5547a.mo55804f();
        int i3 = AnonymousClass1.f62765a[enumC5548bMo55804f.ordinal()];
        if (i3 == 1) {
            return Boolean.valueOf(c5547a.mo55808j());
        }
        if (i3 == 2) {
            c5547a.mo55809k();
            return null;
        }
        if (i3 == 3) {
            return Boolean.valueOf(c5547a.mo55812n() != 0);
        }
        throw new C5561o("Expected BOOLEAN or NUMBER but was ".concat(String.valueOf(enumC5548bMo55804f)));
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void mo55775a(C5549c c5549c, Boolean bool) throws IOException {
        Boolean bool2 = bool;
        if (bool2 == null) {
            c5549c.mo55827e();
        } else {
            c5549c.mo55819a(bool2);
        }
    }
}
