package com.fingerprintjs.android.fingerprint.tools;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function0;", "code", "defaultValue", "a", "(Lkotlin/jvm/functions/Function0;Ljava/lang/Object;)Ljava/lang/Object;", "fingerprint_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ExceptionSafeExecutorKt {
    /* JADX INFO: renamed from: a */
    public static final Object m66378a(Function0 code, Object obj) {
        Intrinsics.m151744j(code, "code");
        try {
            return code.invoke();
        } catch (Exception unused) {
            return obj;
        }
    }
}
