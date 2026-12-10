package com.arkivanov.essenty.instancekeeper;

import com.json.C13467f5;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u0003R0\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/arkivanov/essenty/instancekeeper/DefaultInstanceKeeperDispatcher;", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "<init>", "()V", "", C14170v8.h.f104159W, "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper$Instance;", "get", "(Ljava/lang/Object;)Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper$Instance;", C13467f5.f100128o, "", "a", "(Ljava/lang/Object;Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper$Instance;)V", "remove", "destroy", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "map", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "isDestroyed", "instance-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DefaultInstanceKeeperDispatcher implements InstanceKeeperDispatcher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final HashMap map = new HashMap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isDestroyed;

    @Override // com.arkivanov.essenty.instancekeeper.InstanceKeeper
    /* JADX INFO: renamed from: a */
    public void mo55115a(Object key, InstanceKeeper.Instance instance) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(instance, "instance");
        if (this.map.containsKey(key)) {
            throw new IllegalStateException(("Another instance is already associated with the key: " + key).toString());
        }
        this.map.put(key, instance);
        if (this.isDestroyed) {
            instance.onDestroy();
        }
    }

    @Override // com.arkivanov.essenty.instancekeeper.InstanceKeeperDispatcher
    public void destroy() {
        if (this.isDestroyed) {
            return;
        }
        this.isDestroyed = true;
        Collection collectionValues = this.map.values();
        Intrinsics.m151743i(collectionValues, "<get-values>(...)");
        Iterator it = CollectionsKt.m151137o1(collectionValues).iterator();
        while (it.hasNext()) {
            ((InstanceKeeper.Instance) it.next()).onDestroy();
        }
    }

    @Override // com.arkivanov.essenty.instancekeeper.InstanceKeeper
    public InstanceKeeper.Instance get(Object key) {
        Intrinsics.m151744j(key, "key");
        return (InstanceKeeper.Instance) this.map.get(key);
    }

    @Override // com.arkivanov.essenty.instancekeeper.InstanceKeeper
    public InstanceKeeper.Instance remove(Object key) {
        Intrinsics.m151744j(key, "key");
        return (InstanceKeeper.Instance) this.map.remove(key);
    }
}
