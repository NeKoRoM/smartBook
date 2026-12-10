package com.arkivanov.essenty.statekeeper;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002$%B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\t\u001a\u0004\u0018\u00010\u0002\"\b\b\u0000\u0010\u0007*\u00020\u0006*\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u0017\u001a\u00020\u0016\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR8\u0010#\u001a&\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0 j\u0012\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b`!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"¨\u0006&"}, m150671d2 = {"Lcom/arkivanov/essenty/statekeeper/DefaultStateKeeperDispatcher;", "Lcom/arkivanov/essenty/statekeeper/StateKeeperDispatcher;", "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "savedState", "<init>", "(Lcom/arkivanov/essenty/statekeeper/SerializableContainer;)V", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/essenty/statekeeper/DefaultStateKeeperDispatcher$Supplier;", "f", "(Lcom/arkivanov/essenty/statekeeper/DefaultStateKeeperDispatcher$Supplier;)Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "e", "()Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "", C14170v8.h.f104159W, "Lkotlinx/serialization/DeserializationStrategy;", "strategy", "a", "(Ljava/lang/String;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "Lkotlinx/serialization/SerializationStrategy;", "Lkotlin/Function0;", "supplier", "", "c", "(Ljava/lang/String;Lkotlinx/serialization/SerializationStrategy;Lkotlin/jvm/functions/Function0;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Z", "", "Ljava/util/Map;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "suppliers", "SavedState", "Supplier", "state-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DefaultStateKeeperDispatcher implements StateKeeperDispatcher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map savedState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HashMap suppliers;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B1\b\u0011\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010HÁ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m150671d2 = {"Lcom/arkivanov/essenty/statekeeper/DefaultStateKeeperDispatcher$SavedState;", "", "", "", "Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "map", "<init>", "(Ljava/util/Map;)V", "", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/arkivanov/essenty/statekeeper/DefaultStateKeeperDispatcher$SavedState;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "Ljava/util/Map;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Map;", "Companion", "$serializer", "state-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @Serializable
    static final class SavedState {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b */
        private static final KSerializer[] f61815b = {new LinkedHashMapSerializer(StringSerializer.f182747a, SerializableContainer.Serializer.f61833a)};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Map map;

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, m150671d2 = {"Lcom/arkivanov/essenty/statekeeper/DefaultStateKeeperDispatcher$SavedState$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/arkivanov/essenty/statekeeper/DefaultStateKeeperDispatcher$SavedState;", "state-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final KSerializer<SavedState> serializer() {
                return DefaultStateKeeperDispatcher$SavedState$$serializer.f61817a;
            }
        }

        public /* synthetic */ SavedState(int i3, Map map, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i3 & 1)) {
                PluginExceptionsKt.m160228a(i3, 1, DefaultStateKeeperDispatcher$SavedState$$serializer.f61817a.getDescriptor());
            }
            this.map = map;
        }

        public SavedState(Map map) {
            Intrinsics.m151744j(map, "map");
            this.map = map;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Map getMap() {
            return this.map;
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/arkivanov/essenty/statekeeper/DefaultStateKeeperDispatcher$Supplier;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/SerializationStrategy;", "strategy", "Lkotlin/Function0;", "supplier", "<init>", "(Lkotlinx/serialization/SerializationStrategy;Lkotlin/jvm/functions/Function0;)V", "a", "Lkotlinx/serialization/SerializationStrategy;", "()Lkotlinx/serialization/SerializationStrategy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "state-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    private static final class Supplier<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SerializationStrategy strategy;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Function0 supplier;

        public Supplier(SerializationStrategy strategy, Function0 supplier) {
            Intrinsics.m151744j(strategy, "strategy");
            Intrinsics.m151744j(supplier, "supplier");
            this.strategy = strategy;
            this.supplier = supplier;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SerializationStrategy getStrategy() {
            return this.strategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Function0 getSupplier() {
            return this.supplier;
        }
    }

    public DefaultStateKeeperDispatcher(SerializableContainer serializableContainer) {
        SavedState savedState;
        this.savedState = (serializableContainer == null || (savedState = (SavedState) serializableContainer.m55178c(SavedState.INSTANCE.serializer())) == null) ? null : savedState.getMap();
        this.suppliers = new HashMap();
    }

    /* JADX INFO: renamed from: f */
    private final SerializableContainer m55151f(Supplier supplier) {
        Object objInvoke = supplier.getSupplier().invoke();
        if (objInvoke != null) {
            return SerializableContainerKt.m55185a(objInvoke, supplier.getStrategy());
        }
        return null;
    }

    @Override // com.arkivanov.essenty.statekeeper.StateKeeper
    /* JADX INFO: renamed from: a */
    public Object mo55152a(String key, DeserializationStrategy strategy) {
        SerializableContainer serializableContainer;
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(strategy, "strategy");
        Map map = this.savedState;
        if (map == null || (serializableContainer = (SerializableContainer) map.remove(key)) == null) {
            return null;
        }
        return serializableContainer.m55178c(strategy);
    }

    @Override // com.arkivanov.essenty.statekeeper.StateKeeper
    /* JADX INFO: renamed from: b */
    public void mo55153b(String key) {
        Intrinsics.m151744j(key, "key");
        if (m55155d(key)) {
            this.suppliers.remove(key);
            return;
        }
        throw new IllegalStateException(("No supplier is registered with the key: " + key).toString());
    }

    @Override // com.arkivanov.essenty.statekeeper.StateKeeper
    /* JADX INFO: renamed from: c */
    public void mo55154c(String key, SerializationStrategy strategy, Function0 supplier) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(strategy, "strategy");
        Intrinsics.m151744j(supplier, "supplier");
        if (!m55155d(key)) {
            this.suppliers.put(key, new Supplier(strategy, supplier));
            return;
        }
        throw new IllegalStateException(("Another supplier is already registered with the key: " + key).toString());
    }

    /* JADX INFO: renamed from: d */
    public boolean m55155d(String key) {
        Intrinsics.m151744j(key, "key");
        return this.suppliers.containsKey(key);
    }

    @Override // com.arkivanov.essenty.statekeeper.StateKeeperDispatcher
    /* JADX INFO: renamed from: e */
    public SerializableContainer mo55156e() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.suppliers.entrySet()) {
            String str = (String) entry.getKey();
            SerializableContainer serializableContainerM55151f = m55151f((Supplier) entry.getValue());
            if (serializableContainerM55151f != null) {
                map.put(str, serializableContainerM55151f);
            }
        }
        return SerializableContainerKt.m55185a(new SavedState(map), SavedState.INSTANCE.serializer());
    }
}
