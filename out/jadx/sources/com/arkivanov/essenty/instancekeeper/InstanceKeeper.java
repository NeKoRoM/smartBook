package com.arkivanov.essenty.instancekeeper;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.json.C14170v8;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0002\u000b\fJ\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0002\u001a\u00020\u0001H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0003H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0002\u001a\u00020\u0001H&¢\u0006\u0004\b\n\u0010\u0005¨\u0006\r"}, m150671d2 = {"Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "", C14170v8.h.f104159W, "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper$Instance;", "get", "(Ljava/lang/Object;)Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper$Instance;", C13467f5.f100128o, "", "a", "(Ljava/lang/Object;Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper$Instance;)V", "remove", "Instance", "SimpleInstance", "instance-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface InstanceKeeper {

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m150671d2 = {"Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper$Instance;", "", "onDestroy", "", "instance-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public interface Instance {

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
        public static final class DefaultImpls {
            /* JADX INFO: renamed from: a */
            public static void m55116a(Instance instance) {
            }
        }

        void onDestroy();
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002¨\u0006\u0003"}, m150671d2 = {"Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper$SimpleInstance;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper$Instance;", "instance-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class SimpleInstance<T> implements Instance {
        @Override // com.arkivanov.essenty.instancekeeper.InstanceKeeper.Instance
        public void onDestroy() {
            Instance.DefaultImpls.m55116a(this);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo55115a(Object key, Instance instance);

    Instance get(Object key);

    Instance remove(Object key);
}
