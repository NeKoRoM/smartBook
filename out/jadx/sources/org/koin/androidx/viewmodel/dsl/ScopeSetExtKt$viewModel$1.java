package org.koin.androidx.viewmodel.dsl;

import androidx.p504lifecycle.ViewModel;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.instance.InstanceBuilderKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"Landroidx/lifecycle/ViewModel;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lorg/koin/core/scope/Scope;", "Lorg/koin/core/parameter/ParametersHolder;", "it", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/koin/core/scope/Scope;Lorg/koin/core/parameter/ParametersHolder;)Landroidx/lifecycle/ViewModel;"}, m150672k = 3, m150673mv = {1, 9, 0})
@SourceDebugExtension
public final class ScopeSetExtKt$viewModel$1 extends Lambda implements Function2<Scope, ParametersHolder, ViewModel> {

    /* JADX INFO: renamed from: g */
    public static final ScopeSetExtKt$viewModel$1 f187131g;

    static {
        Intrinsics.m151749o();
        f187131g = new ScopeSetExtKt$viewModel$1();
    }

    public ScopeSetExtKt$viewModel$1() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ViewModel invoke(Scope factory, ParametersHolder it) {
        Intrinsics.m151744j(factory, "$this$factory");
        Intrinsics.m151744j(it, "it");
        Intrinsics.m151750p(4, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        return (ViewModel) InstanceBuilderKt.m165024c(factory, Reflection.m151767b(Object.class), it);
    }
}
