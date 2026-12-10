package com.yandex.mobile.ads.impl;

import com.google.android.gms.drive.MetadataChangeSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(m151440c = "com.monetization.ads.core.initializer.SdkInitializer", m151441f = "SdkInitializer.kt", m151442l = {MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES}, m151443m = "detectAdBlocker")
final class zo1 extends ContinuationImpl {

    /* JADX INFO: renamed from: b */
    C22874z4 f161977b;

    /* JADX INFO: renamed from: c */
    EnumC22809y4 f161978c;

    /* JADX INFO: renamed from: d */
    /* synthetic */ Object f161979d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ yo1 f161980e;

    /* JADX INFO: renamed from: f */
    int f161981f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zo1(yo1 yo1Var, Continuation<? super zo1> continuation) {
        super(continuation);
        this.f161980e = yo1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f161979d = obj;
        this.f161981f |= Integer.MIN_VALUE;
        return yo1.m143289a(this.f161980e, this);
    }
}
