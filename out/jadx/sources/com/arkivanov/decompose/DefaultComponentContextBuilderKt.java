package com.arkivanov.decompose;

import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p509savedstate.SavedStateRegistryOwner;
import androidx.view.OnBackPressedDispatcher;
import com.arkivanov.essenty.backhandler.AndroidBackHandlerKt;
import com.arkivanov.essenty.backhandler.BackHandler;
import com.arkivanov.essenty.statekeeper.AndroidExtKt;
import com.arkivanov.essenty.statekeeper.StateKeeper;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u0007*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\t\u001aE\u0010\u0010\u001a\u00020\u0007\"\u0010\b\u0000\u0010\r*\u00020\n*\u00020\u000b*\u00020\f*\u00028\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Landroidx/fragment/app/Fragment;", "Landroidx/activity/OnBackPressedDispatcher;", "onBackPressedDispatcher", "", "discardSavedState", "Lkotlin/Function0;", "isStateSavingAllowed", "Lcom/arkivanov/decompose/DefaultComponentContext;", "a", "(Landroidx/fragment/app/Fragment;Landroidx/activity/OnBackPressedDispatcher;ZLkotlin/jvm/functions/Function0;)Lcom/arkivanov/decompose/DefaultComponentContext;", "Landroidx/savedstate/SavedStateRegistryOwner;", "Landroidx/lifecycle/ViewModelStoreOwner;", "Landroidx/lifecycle/LifecycleOwner;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/essenty/backhandler/BackHandler;", "backHandler", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/savedstate/SavedStateRegistryOwner;Lcom/arkivanov/essenty/backhandler/BackHandler;ZLkotlin/jvm/functions/Function0;)Lcom/arkivanov/decompose/DefaultComponentContext;", "decompose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DefaultComponentContextBuilderKt {
    /* JADX INFO: renamed from: a */
    public static final DefaultComponentContext m54622a(Fragment fragment, OnBackPressedDispatcher onBackPressedDispatcher, boolean z2, Function0 isStateSavingAllowed) {
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(isStateSavingAllowed, "isStateSavingAllowed");
        return m54623b(fragment, onBackPressedDispatcher != null ? AndroidBackHandlerKt.m55084b(onBackPressedDispatcher, fragment) : null, z2, isStateSavingAllowed);
    }

    /* JADX INFO: renamed from: b */
    private static final DefaultComponentContext m54623b(SavedStateRegistryOwner savedStateRegistryOwner, BackHandler backHandler, boolean z2, Function0 function0) {
        StateKeeper stateKeeperM55145d = AndroidExtKt.m55145d(savedStateRegistryOwner, z2, function0);
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str = (String) stateKeeperM55145d.mo55152a("DefaultComponentContext_state_marker", BuiltinSerializersKt.m159894I(stringCompanionObject));
        stateKeeperM55145d.mo55154c("DefaultComponentContext_state_marker", BuiltinSerializersKt.m159894I(stringCompanionObject), new Function0<String>() { // from class: com.arkivanov.decompose.DefaultComponentContextBuilderKt$defaultComponentContext$7
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "marker";
            }
        });
        return new DefaultComponentContext(com.arkivanov.essenty.lifecycle.AndroidExtKt.m55121b(savedStateRegistryOwner.getLifecycle()), stateKeeperM55145d, com.arkivanov.essenty.instancekeeper.AndroidExtKt.m55114b((ViewModelStoreOwner) savedStateRegistryOwner, str == null), backHandler);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ DefaultComponentContext m54624c(Fragment fragment, OnBackPressedDispatcher onBackPressedDispatcher, boolean z2, Function0 function0, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        if ((i3 & 4) != 0) {
            function0 = new Function0<Boolean>() { // from class: com.arkivanov.decompose.DefaultComponentContextBuilderKt$defaultComponentContext$5
                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.TRUE;
                }
            };
        }
        return m54622a(fragment, onBackPressedDispatcher, z2, function0);
    }
}
