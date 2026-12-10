package org.koin.androidx.viewmodel.ext.android;

import android.os.Bundle;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.view.ComponentActivity;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/lifecycle/ViewModel;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/lifecycle/ViewModel;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ViewModelLazyKt$viewModelForClass$1 extends Lambda implements Function0<ViewModel> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function0 f187237g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ViewModelStoreOwner f187238h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ ComponentActivity f187239i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ KClass f187240j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ ViewModelStore f187241k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ String f187242l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Qualifier f187243m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function0 f187244n;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ViewModel invoke() {
        CreationExtras creationExtrasM164950a;
        Bundle bundle;
        Function0 function0 = this.f187237g;
        if (function0 == null || (bundle = (Bundle) function0.invoke()) == null || (creationExtrasM164950a = BundleExtKt.m164950a(bundle, this.f187238h)) == null) {
            creationExtrasM164950a = CreationExtras.Empty.f38531b;
        }
        return GetViewModelKt.m164894b(this.f187240j, this.f187241k, this.f187242l, creationExtrasM164950a, this.f187243m, AndroidKoinScopeExtKt.m164802a(this.f187239i), this.f187244n);
    }
}
