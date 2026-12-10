package com.arkivanov.essenty.statekeeper;

import android.os.Bundle;
import androidx.p509savedstate.SavedStateRegistry;
import androidx.p509savedstate.SavedStateRegistryOwner;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\n\u001a\u00020\u0006*\u00020\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Landroidx/savedstate/SavedStateRegistry;", "savedStateRegistry", "", "discardSavedState", "Lkotlin/Function0;", "isSavingAllowed", "Lcom/arkivanov/essenty/statekeeper/StateKeeper;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/savedstate/SavedStateRegistry;ZLkotlin/jvm/functions/Function0;)Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "Landroidx/savedstate/SavedStateRegistryOwner;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/savedstate/SavedStateRegistryOwner;ZLkotlin/jvm/functions/Function0;)Lcom/arkivanov/essenty/statekeeper/StateKeeper;", "state-keeper_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidExtKt {
    /* JADX INFO: renamed from: b */
    public static final StateKeeper m55143b(SavedStateRegistry savedStateRegistry, boolean z2, final Function0 isSavingAllowed) {
        SerializableContainer serializableContainerM55147b;
        Intrinsics.m151744j(savedStateRegistry, "savedStateRegistry");
        Intrinsics.m151744j(isSavingAllowed, "isSavingAllowed");
        Bundle bundleM40651b = savedStateRegistry.m40651b("STATE_KEEPER_STATE");
        SerializableContainer serializableContainer = null;
        if (bundleM40651b != null && (serializableContainerM55147b = BundleExtKt.m55147b(bundleM40651b, "STATE_KEEPER_STATE")) != null && !z2) {
            serializableContainer = serializableContainerM55147b;
        }
        final StateKeeperDispatcher stateKeeperDispatcherM55187a = StateKeeperDispatcherKt.m55187a(serializableContainer);
        savedStateRegistry.m40656h("STATE_KEEPER_STATE", new SavedStateRegistry.SavedStateProvider() { // from class: com.arkivanov.essenty.statekeeper.a
            @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
            /* JADX INFO: renamed from: d */
            public final Bundle mo354d() {
                return AndroidExtKt.m55144c(isSavingAllowed, stateKeeperDispatcherM55187a);
            }
        });
        return stateKeeperDispatcherM55187a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Bundle m55144c(Function0 isSavingAllowed, StateKeeperDispatcher dispatcher) {
        Intrinsics.m151744j(isSavingAllowed, "$isSavingAllowed");
        Intrinsics.m151744j(dispatcher, "$dispatcher");
        Bundle bundle = new Bundle();
        if (((Boolean) isSavingAllowed.invoke()).booleanValue()) {
            BundleExtKt.m55149d(bundle, "STATE_KEEPER_STATE", dispatcher.mo55156e());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    public static final StateKeeper m55145d(SavedStateRegistryOwner savedStateRegistryOwner, boolean z2, Function0 isSavingAllowed) {
        Intrinsics.m151744j(savedStateRegistryOwner, "<this>");
        Intrinsics.m151744j(isSavingAllowed, "isSavingAllowed");
        return m55143b(savedStateRegistryOwner.getSavedStateRegistry(), z2, isSavingAllowed);
    }
}
