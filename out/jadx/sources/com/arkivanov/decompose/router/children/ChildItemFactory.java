package com.arkivanov.decompose.router.children;

import com.arkivanov.essenty.instancekeeper.InstanceKeeperDispatcher;
import com.arkivanov.essenty.statekeeper.SerializableContainer;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\n\b\u0001\u0010\u0003 \u0001*\u00020\u00012\u00020\u0001J<\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t2\u0006\u0010\u0004\u001a\u00028\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H¦\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/ChildItemFactory;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "configuration", "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "savedState", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "instanceKeeperDispatcher", "Lcom/arkivanov/decompose/router/children/ChildItem$Created;", "a", "(Ljava/lang/Object;Lcom/arkivanov/essenty/statekeeper/SerializableContainer;Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;)Lcom/arkivanov/decompose/router/children/ChildItem$Created;", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface ChildItemFactory<C, T> {

    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ ChildItem.Created m54897a(ChildItemFactory childItemFactory, Object obj, SerializableContainer serializableContainer, InstanceKeeperDispatcher instanceKeeperDispatcher, int i3, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i3 & 2) != 0) {
                serializableContainer = null;
            }
            if ((i3 & 4) != 0) {
                instanceKeeperDispatcher = null;
            }
            return childItemFactory.mo54896a(obj, serializableContainer, instanceKeeperDispatcher);
        }
    }

    /* JADX INFO: renamed from: a */
    ChildItem.Created mo54896a(Object configuration, SerializableContainer savedState, InstanceKeeperDispatcher instanceKeeperDispatcher);
}
