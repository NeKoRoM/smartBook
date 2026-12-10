package org.koin.androidx.viewmodel.ext.android;

import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.ViewModel;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/lifecycle/ViewModel;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/lifecycle/ViewModel;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class FragmentSharedStateVMKt$sharedStateViewModel$4 extends Lambda implements Function0<ViewModel> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Fragment f187202g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Qualifier f187203h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Function0 f187204i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function0 f187205j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ KClass f187206k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ Function0 f187207l;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ViewModel invoke() {
        return FragmentSharedStateVMKt.m164954a(this.f187202g, this.f187203h, this.f187204i, this.f187205j, this.f187206k, this.f187207l);
    }
}
