package org.koin.androidx.viewmodel;

import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/lifecycle/ViewModel;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/lifecycle/ViewModel;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class GetViewModelKt$lazyResolveViewModel$1 extends Lambda implements Function0<ViewModel> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ KClass f187119g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function0 f187120h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ String f187121i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function0 f187122j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ Qualifier f187123k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ Scope f187124l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Function0 f187125m;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ViewModel invoke() {
        return GetViewModelKt.m164894b(this.f187119g, (ViewModelStore) this.f187120h.invoke(), this.f187121i, (CreationExtras) this.f187122j.invoke(), this.f187123k, this.f187124l, this.f187125m);
    }
}
