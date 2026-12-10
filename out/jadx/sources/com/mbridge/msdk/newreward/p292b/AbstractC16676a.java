package com.mbridge.msdk.newreward.p292b;

import com.mbridge.msdk.newreward.function.command.AbstractC16722a;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.p300a.C16723a;
import com.mbridge.msdk.newreward.p288a.C16672d;
import com.mbridge.msdk.newreward.p288a.InterfaceC16670c;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.b.a */
/* JADX INFO: loaded from: classes6.dex */
abstract class AbstractC16676a {

    /* JADX INFO: renamed from: a */
    protected C16727c f124432a;

    /* JADX INFO: renamed from: b */
    protected InterfaceC16670c f124433b;

    /* JADX INFO: renamed from: c */
    protected C16677b f124434c;

    public AbstractC16676a(int i3, String str, String str2, boolean z2) {
        this.f124434c = new C16677b(str2, str, i3, z2);
        C16727c c16727c = new C16727c();
        this.f124432a = c16727c;
        c16727c.m113996a((AbstractC16722a) new C16723a());
        this.f124433b = new C16672d();
        mo113771a();
    }

    /* JADX INFO: renamed from: a */
    abstract void mo113771a();
}
