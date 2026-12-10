package com.arkivanov.decompose.statekeeper;

import com.arkivanov.essenty.statekeeper.SerializableContainer;
import com.arkivanov.essenty.statekeeper.StateKeeperDispatcher;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
final /* synthetic */ class ChildStateKeeperKt$child$2 extends FunctionReferenceImpl implements Function0<SerializableContainer> {
    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final SerializableContainer invoke() {
        return ((StateKeeperDispatcher) this.receiver).mo55156e();
    }
}
