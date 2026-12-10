package org.koin.androidx.viewmodel.dsl;

import androidx.p504lifecycle.ViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.error.ClosedScopeException;
import org.koin.core.error.NoBeanDefFoundException;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\u0006\b\u0001\u0010\u0002\u0018\u0001\"\u0006\b\u0002\u0010\u0003\u0018\u0001*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, m150671d2 = {"Landroidx/lifecycle/ViewModel;", "R", "T1", "T2", "Lorg/koin/core/scope/Scope;", "Lorg/koin/core/parameter/ParametersHolder;", "it", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/koin/core/scope/Scope;Lorg/koin/core/parameter/ParametersHolder;)Landroidx/lifecycle/ViewModel;"}, m150672k = 3, m150673mv = {1, 9, 0})
@SourceDebugExtension
public final class ScopeViewModelOfKt$viewModelOf$3 extends Lambda implements Function2<Scope, ParametersHolder, ViewModel> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function2 f187148g;

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ViewModel invoke(Scope viewModel, ParametersHolder it) throws ClosedScopeException, NoBeanDefFoundException {
        Intrinsics.m151744j(viewModel, "$this$viewModel");
        Intrinsics.m151744j(it, "it");
        Function2 function2 = this.f187148g;
        Intrinsics.m151750p(4, "T1");
        Object objM165188e = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T2");
        return (ViewModel) function2.invoke(objM165188e, viewModel.m165188e(Reflection.m151767b(Object.class), null, null));
    }
}
