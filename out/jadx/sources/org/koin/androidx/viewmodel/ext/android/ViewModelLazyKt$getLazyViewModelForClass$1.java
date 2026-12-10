package org.koin.androidx.viewmodel.ext.android;

import android.os.Bundle;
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
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/lifecycle/ViewModel;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/lifecycle/ViewModel;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ViewModelLazyKt$getLazyViewModelForClass$1 extends Lambda implements Function0<ViewModel> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function0 f187229g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ViewModelStoreOwner f187230h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ KClass f187231i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ ViewModelStore f187232j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ String f187233k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ Qualifier f187234l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Scope f187235m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function0 f187236n;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ViewModel invoke() {
        CreationExtras creationExtrasM164950a;
        Bundle bundle;
        Function0 function0 = this.f187229g;
        if (function0 == null || (bundle = (Bundle) function0.invoke()) == null || (creationExtrasM164950a = BundleExtKt.m164950a(bundle, this.f187230h)) == null) {
            creationExtrasM164950a = CreationExtras.Empty.f38531b;
        }
        return GetViewModelKt.m164894b(this.f187231i, this.f187232j, this.f187233k, creationExtrasM164950a, this.f187234l, this.f187235m, this.f187236n);
    }
}
