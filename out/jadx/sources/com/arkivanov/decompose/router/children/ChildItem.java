package com.arkivanov.decompose.router.children;

import com.arkivanov.decompose.backhandler.ChildBackHandler;
import com.arkivanov.essenty.instancekeeper.InstanceKeeperDispatcher;
import com.arkivanov.essenty.lifecycle.LifecycleRegistry;
import com.arkivanov.essenty.statekeeper.SerializableContainer;
import com.arkivanov.essenty.statekeeper.StateKeeperDispatcher;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u0001*\n\b\u0001\u0010\u0003 \u0001*\u00020\u00012\u00020\u0001:\u0002\t\nR\u0014\u0010\u0006\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\b\u001a\u0004\u0018\u00018\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\u0082\u0001\u0002\u000b\f¨\u0006\r"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/ChildItem;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "a", "()Ljava/lang/Object;", "configuration", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C13467f5.f100128o, "Created", "Destroyed", "Lcom/arkivanov/decompose/router/children/ChildItem$Created;", "Lcom/arkivanov/decompose/router/children/ChildItem$Destroyed;", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface ChildItem<C, T> {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u0000*\n\b\u0002\u0010\u0002 \u0001*\u00020\u0001*\n\b\u0003\u0010\u0003 \u0001*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004B7\u0012\u0006\u0010\u0005\u001a\u00028\u0002\u0012\u0006\u0010\u0006\u001a\u00028\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00028\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001a\u0010\u0006\u001a\u00028\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b!\u0010'\u001a\u0004\b#\u0010(R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b%\u0010)\u001a\u0004\b\u001f\u0010*¨\u0006+"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/ChildItem$Created;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/router/children/ChildItem;", "configuration", C13467f5.f100128o, "Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;", "lifecycleRegistry", "Lcom/arkivanov/essenty/statekeeper/StateKeeperDispatcher;", "stateKeeperDispatcher", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "instanceKeeperDispatcher", "Lcom/arkivanov/decompose/backhandler/ChildBackHandler;", "backHandler", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;Lcom/arkivanov/essenty/statekeeper/StateKeeperDispatcher;Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;Lcom/arkivanov/decompose/backhandler/ChildBackHandler;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;", "e", "()Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/arkivanov/essenty/statekeeper/StateKeeperDispatcher;", "f", "()Lcom/arkivanov/essenty/statekeeper/StateKeeperDispatcher;", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "()Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "Lcom/arkivanov/decompose/backhandler/ChildBackHandler;", "()Lcom/arkivanov/decompose/backhandler/ChildBackHandler;", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final /* data */ class Created<C, T> implements ChildItem<C, T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Object configuration;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final Object instance;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final LifecycleRegistry lifecycleRegistry;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final StateKeeperDispatcher stateKeeperDispatcher;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final InstanceKeeperDispatcher instanceKeeperDispatcher;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final ChildBackHandler backHandler;

        public Created(Object configuration, Object instance, LifecycleRegistry lifecycleRegistry, StateKeeperDispatcher stateKeeperDispatcher, InstanceKeeperDispatcher instanceKeeperDispatcher, ChildBackHandler backHandler) {
            Intrinsics.m151744j(configuration, "configuration");
            Intrinsics.m151744j(instance, "instance");
            Intrinsics.m151744j(lifecycleRegistry, "lifecycleRegistry");
            Intrinsics.m151744j(stateKeeperDispatcher, "stateKeeperDispatcher");
            Intrinsics.m151744j(instanceKeeperDispatcher, "instanceKeeperDispatcher");
            Intrinsics.m151744j(backHandler, "backHandler");
            this.configuration = configuration;
            this.instance = instance;
            this.lifecycleRegistry = lifecycleRegistry;
            this.stateKeeperDispatcher = stateKeeperDispatcher;
            this.instanceKeeperDispatcher = instanceKeeperDispatcher;
            this.backHandler = backHandler;
        }

        @Override // com.arkivanov.decompose.router.children.ChildItem
        /* JADX INFO: renamed from: a, reason: from getter */
        public Object getConfiguration() {
            return this.configuration;
        }

        @Override // com.arkivanov.decompose.router.children.ChildItem
        /* JADX INFO: renamed from: b, reason: from getter */
        public Object getInstance() {
            return this.instance;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ChildBackHandler getBackHandler() {
            return this.backHandler;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final InstanceKeeperDispatcher getInstanceKeeperDispatcher() {
            return this.instanceKeeperDispatcher;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final LifecycleRegistry getLifecycleRegistry() {
            return this.lifecycleRegistry;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Created)) {
                return false;
            }
            Created created = (Created) other;
            return Intrinsics.m151739e(this.configuration, created.configuration) && Intrinsics.m151739e(this.instance, created.instance) && Intrinsics.m151739e(this.lifecycleRegistry, created.lifecycleRegistry) && Intrinsics.m151739e(this.stateKeeperDispatcher, created.stateKeeperDispatcher) && Intrinsics.m151739e(this.instanceKeeperDispatcher, created.instanceKeeperDispatcher) && Intrinsics.m151739e(this.backHandler, created.backHandler);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final StateKeeperDispatcher getStateKeeperDispatcher() {
            return this.stateKeeperDispatcher;
        }

        public int hashCode() {
            return (((((((((this.configuration.hashCode() * 31) + this.instance.hashCode()) * 31) + this.lifecycleRegistry.hashCode()) * 31) + this.stateKeeperDispatcher.hashCode()) * 31) + this.instanceKeeperDispatcher.hashCode()) * 31) + this.backHandler.hashCode();
        }

        public String toString() {
            return "Created(configuration=" + this.configuration + ", instance=" + this.instance + ", lifecycleRegistry=" + this.lifecycleRegistry + ", stateKeeperDispatcher=" + this.stateKeeperDispatcher + ", instanceKeeperDispatcher=" + this.instanceKeeperDispatcher + ", backHandler=" + this.backHandler + ')';
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u0000*\n\b\u0002\u0010\u0002 \u0001*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u00040\u0003B\u001b\u0012\u0006\u0010\u0005\u001a\u00028\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00028\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/ChildItem$Destroyed;", "", "C", "Lcom/arkivanov/decompose/router/children/ChildItem;", "", "configuration", "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "savedState", "<init>", "(Ljava/lang/Object;Lcom/arkivanov/essenty/statekeeper/SerializableContainer;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "c", "Ljava/lang/Void;", "()Ljava/lang/Void;", C13467f5.f100128o, "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final /* data */ class Destroyed<C> implements ChildItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Object configuration;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final SerializableContainer savedState;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Void instance;

        public Destroyed(Object configuration, SerializableContainer serializableContainer) {
            Intrinsics.m151744j(configuration, "configuration");
            this.configuration = configuration;
            this.savedState = serializableContainer;
        }

        public /* synthetic */ Destroyed(Object obj, SerializableContainer serializableContainer, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i3 & 2) != 0 ? null : serializableContainer);
        }

        @Override // com.arkivanov.decompose.router.children.ChildItem
        /* JADX INFO: renamed from: a, reason: from getter */
        public Object getConfiguration() {
            return this.configuration;
        }

        @Override // com.arkivanov.decompose.router.children.ChildItem
        /* JADX INFO: renamed from: c, reason: from getter */
        public Void getInstance() {
            return this.instance;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final SerializableContainer getSavedState() {
            return this.savedState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Destroyed)) {
                return false;
            }
            Destroyed destroyed = (Destroyed) other;
            return Intrinsics.m151739e(this.configuration, destroyed.configuration) && Intrinsics.m151739e(this.savedState, destroyed.savedState);
        }

        public int hashCode() {
            int iHashCode = this.configuration.hashCode() * 31;
            SerializableContainer serializableContainer = this.savedState;
            return iHashCode + (serializableContainer == null ? 0 : serializableContainer.hashCode());
        }

        public String toString() {
            return "Destroyed(configuration=" + this.configuration + ", savedState=" + this.savedState + ')';
        }
    }

    /* JADX INFO: renamed from: a */
    Object getConfiguration();

    /* JADX INFO: renamed from: b */
    Object getInstance();
}
