package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class sv0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private static volatile qv0 f158507a;

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC22365rc m140882a() {
        qv0 qv0Var;
        qv0 qv0Var2 = f158507a;
        if (qv0Var2 != null) {
            return qv0Var2;
        }
        synchronized (qv0.f157462b) {
            qv0Var = f158507a;
            if (qv0Var == null) {
                int i3 = xn0.f161007f;
                qv0Var = new qv0(xn0.C22772a.m142805a().m142804c());
                f158507a = qv0Var;
            }
        }
        return qv0Var;
    }
}
