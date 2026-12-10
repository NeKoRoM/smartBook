package com.yandex.metrica.identifiers.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C19833o implements InterfaceC19827i {

    /* JADX INFO: renamed from: a */
    private final C19823e f144770a;

    public C19833o() {
        this(new C19823e(C19834p.f144771a, C19832n.f144769g, "yandex"));
    }

    public C19833o(C19823e connectionController) {
        Intrinsics.m151744j(connectionController, "connectionController");
        this.f144770a = connectionController;
    }

    /* JADX INFO: renamed from: b */
    private final C19825g m130003b(Context context) {
        InterfaceC19821c interfaceC19821c = (InterfaceC19821c) this.f144770a.m129996a(context);
        String strMo129989b = interfaceC19821c.mo129989b();
        Intrinsics.m151743i(strMo129989b, "service.advId");
        return new C19825g(EnumC19830l.f144765c, new C19824f("yandex", strMo129989b, Boolean.valueOf(interfaceC19821c.mo129990d())), null, 4);
    }

    @Override // com.yandex.metrica.identifiers.impl.InterfaceC19827i
    /* JADX INFO: renamed from: a */
    public C19825g mo130001a(Context context) {
        C19825g c19825g;
        Intrinsics.m151744j(context, "context");
        try {
            try {
                try {
                    try {
                        C19825g c19825gM130003b = m130003b(context);
                        try {
                            this.f144770a.m129997b(context);
                            return c19825gM130003b;
                        } catch (Throwable unused) {
                            return c19825gM130003b;
                        }
                    } catch (Throwable th) {
                        c19825g = new C19825g(EnumC19830l.f144767f, null, "exception while fetching yandex adv_id: " + th.getMessage(), 2);
                        try {
                            this.f144770a.m129997b(context);
                        } catch (Throwable unused2) {
                        }
                        return c19825g;
                    }
                } catch (C19831m e3) {
                    String message = e3.getMessage();
                    if (message == null) {
                        message = "No yandex adv_id service";
                    }
                    c19825g = new C19825g(EnumC19830l.f144766d, null, message, 2);
                    this.f144770a.m129997b(context);
                    return c19825g;
                }
            } catch (Throwable th2) {
                try {
                    this.f144770a.m129997b(context);
                } catch (Throwable unused3) {
                }
                throw th2;
            }
        } catch (C19828j e4) {
            String message2 = e4.getMessage();
            if (message2 == null) {
                message2 = "unknown exception while binding yandex adv_id service";
            }
            c19825g = new C19825g(EnumC19830l.f144766d, null, message2, 2);
            this.f144770a.m129997b(context);
            return c19825g;
        }
    }
}
