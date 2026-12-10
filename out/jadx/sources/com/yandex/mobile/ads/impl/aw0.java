package com.yandex.mobile.ads.impl;

import com.yandex.div.core.DivKit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class aw0 extends hw0 {

    /* JADX INFO: renamed from: a */
    private final boolean f150102a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final r32 f150103b;

    public /* synthetic */ aw0() {
        this(new r32());
    }

    public aw0(@NotNull r32 versionNameParser) {
        Intrinsics.m151744j(versionNameParser, "versionNameParser");
        this.f150102a = false;
        this.f150103b = versionNameParser;
    }

    @Override // com.yandex.mobile.ads.impl.hw0
    /* JADX INFO: renamed from: a */
    protected final void mo134103a(@NotNull Function1<? super nk0, Unit> onValidationFailed) {
        Intrinsics.m151744j(onValidationFailed, "onValidationFailed");
        try {
            r32 r32Var = this.f150103b;
            String strM120026b = DivKit.INSTANCE.m120026b();
            r32Var.getClass();
            q32 q32VarM140232a = r32.m140232a(strM120026b);
            this.f150103b.getClass();
            q32 q32VarM140232a2 = r32.m140232a("30.14.0");
            Integer numValueOf = q32VarM140232a2 != null ? Integer.valueOf(q32VarM140232a2.m139947a()) : null;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                if (q32VarM140232a == null || !(this.f150102a || q32VarM140232a.m139947a() == iIntValue)) {
                    String strM142272a = C22666w0.m142272a(new Object[]{numValueOf, q32VarM140232a != null ? Integer.valueOf(q32VarM140232a.m139947a()) : null}, 2, "Unsupported DivKit major version. Expected: %s. Actual: %s", "format(...)");
                    onValidationFailed.invoke(new nk0(strM142272a, strM142272a));
                    throw null;
                }
            }
        } catch (NoClassDefFoundError unused) {
            String strM142272a2 = C22666w0.m142272a(new Object[0], 0, "DivKit is unavailable. Please check your buildscripts for exclusion rules for 'com.yandex.div:div'", "format(...)");
            onValidationFailed.invoke(new nk0(strM142272a2, strM142272a2));
            throw null;
        }
    }
}
