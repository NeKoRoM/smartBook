package com.arkivanov.mvikotlin.main.store;

import com.arkivanov.mvikotlin.core.store.Bootstrapper;
import com.arkivanov.mvikotlin.core.store.Executor;
import com.arkivanov.mvikotlin.core.store.Reducer;
import com.arkivanov.mvikotlin.core.store.Store;
import com.arkivanov.mvikotlin.core.store.StoreFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J½\u0001\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0016\"\b\b\u0000\u0010\u0005*\u00020\u0004\"\b\b\u0001\u0010\u0006*\u00020\u0004\"\b\b\u0002\u0010\u0007*\u00020\u0004\"\b\b\u0003\u0010\b*\u00020\u0004\"\b\b\u0004\u0010\t*\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00028\u00032\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000f2*\u0010\u0013\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00040\u00120\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/main/store/DefaultStoreFactory;", "Lcom/arkivanov/mvikotlin/core/store/StoreFactory;", "<init>", "()V", "", "Intent", "Action", "Message", "State", "Label", "", "name", "", "autoInit", "initialState", "Lcom/arkivanov/mvikotlin/core/store/Bootstrapper;", "bootstrapper", "Lkotlin/Function0;", "Lcom/arkivanov/mvikotlin/core/store/Executor;", "executorFactory", "Lcom/arkivanov/mvikotlin/core/store/Reducer;", "reducer", "Lcom/arkivanov/mvikotlin/core/store/Store;", "a", "(Ljava/lang/String;ZLjava/lang/Object;Lcom/arkivanov/mvikotlin/core/store/Bootstrapper;Lkotlin/jvm/functions/Function0;Lcom/arkivanov/mvikotlin/core/store/Reducer;)Lcom/arkivanov/mvikotlin/core/store/Store;", "mvikotlin-main_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class DefaultStoreFactory implements StoreFactory {
    @Override // com.arkivanov.mvikotlin.core.store.StoreFactory
    /* JADX INFO: renamed from: a */
    public Store mo55248a(String name, boolean autoInit, Object initialState, Bootstrapper bootstrapper, Function0 executorFactory, Reducer reducer) {
        Intrinsics.m151744j(initialState, "initialState");
        Intrinsics.m151744j(executorFactory, "executorFactory");
        Intrinsics.m151744j(reducer, "reducer");
        DefaultStore defaultStore = new DefaultStore(initialState, bootstrapper, (Executor) executorFactory.invoke(), reducer);
        if (autoInit) {
            defaultStore.m55313i();
        }
        return defaultStore;
    }
}
