package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class q81 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final h32 f157211a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final t81 f157212b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final c91 f157213c;

    public /* synthetic */ q81(Context context, h32 h32Var) {
        this(context, h32Var, new t81(context), new c91());
    }

    public q81(@NotNull Context context, @NotNull h32 verificationNotExecutedListener, @NotNull t81 omSdkJsLoader, @NotNull c91 omSdkVerificationScriptResourceCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(verificationNotExecutedListener, "verificationNotExecutedListener");
        Intrinsics.m151744j(omSdkJsLoader, "omSdkJsLoader");
        Intrinsics.m151744j(omSdkVerificationScriptResourceCreator, "omSdkVerificationScriptResourceCreator");
        this.f157211a = verificationNotExecutedListener;
        this.f157212b = omSdkJsLoader;
        this.f157213c = omSdkVerificationScriptResourceCreator;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final qf2 m140003a(@NotNull List verifications) throws IllegalStateException {
        Intrinsics.m151744j(verifications, "verifications");
        List listC = CollectionsKt.m151031c();
        Iterator it = verifications.iterator();
        while (it.hasNext()) {
            f32 f32Var = (f32) it.next();
            try {
                this.f157213c.getClass();
                listC.add(c91.m134747a(f32Var));
            } catch (g32 e3) {
                this.f157211a.mo136896a(e3);
            } catch (Exception unused) {
                dl0.m135498c(new Object[0]);
            }
        }
        List listA = CollectionsKt.m151029a(listC);
        if (listA.isEmpty()) {
            return null;
        }
        return AbstractC22817y7.m143099a(C22877z7.m143515a(), C21252a8.m133854a(ha1.m136934a(), this.f157212b.m141031a(), listA));
    }
}
