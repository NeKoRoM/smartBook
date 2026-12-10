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
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/lifecycle/ViewModel;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/lifecycle/ViewModel;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ViewModelLazyKt$viewModelForClass$3 extends Lambda implements Function0<ViewModel> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function0 f187246g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function0 f187247h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Fragment f187248i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ KClass f187249j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ String f187250k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ Qualifier f187251l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Function0 f187252m;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ViewModel invoke() {
        CreationExtras creationExtrasM164950a;
        Bundle bundle;
        ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) this.f187246g.invoke();
        ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
        Function0 function0 = this.f187247h;
        if (function0 == null || (bundle = (Bundle) function0.invoke()) == null || (creationExtrasM164950a = BundleExtKt.m164950a(bundle, viewModelStoreOwner)) == null) {
            creationExtrasM164950a = CreationExtras.Empty.f38531b;
        }
        return GetViewModelKt.m164894b(this.f187249j, viewModelStore, this.f187250k, creationExtrasM164950a, this.f187251l, AndroidKoinScopeExtKt.m164802a(this.f187248i), this.f187252m);
    }
}
