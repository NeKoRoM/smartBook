package com.arkivanov.mvikotlin.core.store;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
final /* synthetic */ class StoreFactoryExtKt$create$1 extends FunctionReferenceImpl implements Function0<BypassExecutor<Object, Object>> {

    /* JADX INFO: renamed from: b */
    public static final StoreFactoryExtKt$create$1 f61880b = new StoreFactoryExtKt$create$1();

    StoreFactoryExtKt$create$1() {
        super(0, BypassExecutor.class, "<init>", "<init>()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final BypassExecutor invoke() {
        return new BypassExecutor();
    }
}
