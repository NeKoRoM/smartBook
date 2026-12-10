package com.mbridge.msdk.newreward.function.p296c.p299c;

import android.text.TextUtils;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.c.a */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC16696a<Resource> implements InterfaceC16710o {

    /* JADX INFO: renamed from: b */
    private final C16686b f124564b;

    /* JADX INFO: renamed from: c */
    private final C16685a f124565c;

    /* JADX INFO: renamed from: d */
    private int f124566d = 0;

    /* JADX INFO: renamed from: e */
    private boolean f124567e = false;

    /* JADX INFO: renamed from: f */
    private boolean f124568f = false;

    /* JADX INFO: renamed from: a */
    protected boolean f124563a = false;

    public AbstractC16696a(C16686b c16686b, C16685a c16685a) {
        this.f124564b = c16686b;
        this.f124565c = c16685a;
    }

    /* JADX INFO: renamed from: a */
    public abstract Resource mo113955a();

    /* JADX INFO: renamed from: a */
    public final void m113956a(int i3) {
        this.f124566d = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m113957a(boolean z2) {
        this.f124563a = z2;
    }

    /* JADX INFO: renamed from: b */
    public final C16686b m113958b() {
        return this.f124564b;
    }

    /* JADX INFO: renamed from: b */
    public final void m113959b(boolean z2) {
        this.f124567e = z2;
    }

    /* JADX INFO: renamed from: c */
    public final C16685a m113960c() {
        return this.f124565c;
    }

    /* JADX INFO: renamed from: d */
    public boolean mo113961d() {
        return TextUtils.isEmpty(mo113972j()) || mo113966h() || this.f124567e;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo113962e() {
        return TextUtils.isEmpty(mo113972j()) || mo113970k() || this.f124568f;
    }

    /* JADX INFO: renamed from: f */
    public final int m113963f() {
        return this.f124566d;
    }
}
