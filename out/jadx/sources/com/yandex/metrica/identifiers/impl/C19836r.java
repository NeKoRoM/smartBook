package com.yandex.metrica.identifiers.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.r */
/* JADX INFO: loaded from: classes13.dex */
public final class C19836r implements InterfaceC19827i {

    /* JADX INFO: renamed from: a */
    private final C19823e f144773a;

    public C19836r() {
        this(new C19823e(C19837s.f144774a, C19835q.f144772g, "huawei"));
    }

    public C19836r(C19823e connectionController) {
        Intrinsics.m151744j(connectionController, "connectionController");
        this.f144773a = connectionController;
    }

    @Override // com.yandex.metrica.identifiers.impl.InterfaceC19827i
    /* JADX INFO: renamed from: a */
    public C19825g mo130001a(Context context) {
        C19825g c19825g;
        C19825g c19825g2;
        C19823e c19823e;
        Intrinsics.m151744j(context, "context");
        try {
            try {
                try {
                    InterfaceC19840v interfaceC19840v = (InterfaceC19840v) this.f144773a.m129996a(context);
                    c19825g2 = new C19825g(EnumC19830l.f144765c, new C19824f("huawei", interfaceC19840v.mo130006a(), Boolean.valueOf(interfaceC19840v.mo130007c())), null, 4);
                    c19823e = this.f144773a;
                } catch (Throwable th) {
                    try {
                        this.f144773a.m129997b(context);
                    } catch (Throwable unused) {
                    }
                    throw th;
                }
            } catch (C19828j e3) {
                String errorMessage = e3.getMessage();
                if (errorMessage == null) {
                    errorMessage = "unknown exception during binding huawei services";
                }
                Intrinsics.m151744j(errorMessage, "errorMessage");
                c19825g = new C19825g(EnumC19830l.f144766d, null, errorMessage);
                c19825g2 = c19825g;
                c19823e = this.f144773a;
            } catch (Throwable th2) {
                String errorMessage2 = "exception while fetching hoaid: " + th2.getMessage();
                Intrinsics.m151744j(errorMessage2, "errorMessage");
                c19825g = new C19825g(EnumC19830l.f144766d, null, errorMessage2);
                c19825g2 = c19825g;
                c19823e = this.f144773a;
            }
            c19823e.m129997b(context);
        } catch (Throwable unused2) {
        }
        return c19825g2;
    }
}
