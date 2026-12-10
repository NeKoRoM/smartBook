package com.arkivanov.mvikotlin.core.instancekeeper;

import com.arkivanov.essenty.instancekeeper.InstanceKeeper;
import com.arkivanov.mvikotlin.core.store.Store;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0007\u001a\u00028\u0000\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/store/Store;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "", C14170v8.h.f104159W, "Lkotlin/Function0;", "factory", "a", "(Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Lcom/arkivanov/mvikotlin/core/store/Store;", "mvikotlin_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class InstanceKeeperExtKt {
    /* JADX INFO: renamed from: a */
    public static final Store m55210a(InstanceKeeper instanceKeeper, Object key, Function0 factory) {
        Intrinsics.m151744j(instanceKeeper, "<this>");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(factory, "factory");
        InstanceKeeper.Instance storeInstance = instanceKeeper.get(key);
        if (storeInstance == null) {
            storeInstance = new StoreInstance((Store) factory.invoke());
            instanceKeeper.mo55115a(key, storeInstance);
        }
        return ((StoreInstance) storeInstance).getStore();
    }
}
