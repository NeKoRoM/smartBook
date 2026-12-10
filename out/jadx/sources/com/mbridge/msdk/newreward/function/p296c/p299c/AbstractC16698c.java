package com.mbridge.msdk.newreward.function.p296c.p299c;

import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.c.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC16698c extends AbstractC16699d<String> {

    /* JADX INFO: renamed from: b */
    protected Boolean f124570b;

    /* JADX INFO: renamed from: c */
    private String f124571c;

    public AbstractC16698c(C16686b c16686b, C16685a c16685a) {
        super(c16686b, c16685a);
        this.f124570b = null;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16696a
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo113955a() {
        return this.f124571c;
    }

    /* JADX INFO: renamed from: a */
    public final void m113967a(String str) {
        this.f124571c = str;
    }

    /* JADX INFO: renamed from: a_ */
    protected abstract boolean mo113968a_();

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16699d
    /* JADX INFO: renamed from: g */
    public final boolean mo113965g() {
        return false;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: h */
    public final boolean mo113966h() {
        Boolean bool = this.f124570b;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zMo113968a_ = mo113968a_();
        this.f124570b = Boolean.valueOf(zMo113968a_);
        return zMo113968a_;
    }

    /* JADX INFO: renamed from: i */
    public final String m113969i() {
        return this.f124571c;
    }
}
