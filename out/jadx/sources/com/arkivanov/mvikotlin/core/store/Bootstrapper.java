package com.arkivanov.mvikotlin.core.store;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0001J#\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003H'¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004H¦\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/store/Bootstrapper;", "", "Action", "Lkotlin/Function1;", "", "actionConsumer", "a", "(Lkotlin/jvm/functions/Function1;)V", "invoke", "()V", "dispose", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface Bootstrapper<Action> {
    /* JADX INFO: renamed from: a */
    void mo55237a(Function1 actionConsumer);

    void dispose();

    void invoke();
}
