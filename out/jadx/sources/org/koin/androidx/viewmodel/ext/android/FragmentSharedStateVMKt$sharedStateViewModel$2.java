package org.koin.androidx.viewmodel.ext.android;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/lifecycle/ViewModel;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/lifecycle/ViewModel;"}, m150672k = 3, m150673mv = {1, 9, 0})
@SourceDebugExtension
public final class FragmentSharedStateVMKt$sharedStateViewModel$2 extends Lambda implements Function0<ViewModel> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Fragment f187196g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Qualifier f187197h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Function0 f187198i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function0 f187199j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ Function0 f187200k;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ViewModel invoke() {
        Fragment fragment = this.f187196g;
        Qualifier qualifier = this.f187197h;
        Function0 function0 = this.f187198i;
        Function0 function1 = this.f187199j;
        Function0 function2 = this.f187200k;
        ViewModelStore viewModelStore = ((ViewModelStoreOwner) function1.invoke()).getViewModelStore();
        CreationExtras creationExtrasM164950a = BundleExtKt.m164950a((Bundle) function0.invoke(), fragment);
        if (creationExtrasM164950a == null) {
            creationExtrasM164950a = fragment.getDefaultViewModelCreationExtras();
            Intrinsics.m151743i(creationExtrasM164950a, "<get-defaultViewModelCreationExtras>(...)");
        }
        CreationExtras creationExtras = creationExtrasM164950a;
        Scope scopeM164802a = AndroidKoinScopeExtKt.m164802a(fragment);
        Intrinsics.m151750p(4, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        return GetViewModelKt.m164894b(Reflection.m151767b(ViewModel.class), viewModelStore, (4 & 4) != 0 ? null : null, creationExtras, (4 & 16) != 0 ? null : qualifier, scopeM164802a, (4 & 64) != 0 ? null : function2);
    }
}
