package org.koin.androidx.viewmodel.dsl;

import androidx.p504lifecycle.ViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.error.ClosedScopeException;
import org.koin.core.error.NoBeanDefFoundException;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u001b\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\u0006\b\u0001\u0010\u0002\u0018\u0001\"\u0006\b\u0002\u0010\u0003\u0018\u0001\"\u0006\b\u0003\u0010\u0004\u0018\u0001\"\u0006\b\u0004\u0010\u0005\u0018\u0001\"\u0006\b\u0005\u0010\u0006\u0018\u0001\"\u0006\b\u0006\u0010\u0007\u0018\u0001\"\u0006\b\u0007\u0010\b\u0018\u0001\"\u0006\b\b\u0010\t\u0018\u0001\"\u0006\b\t\u0010\n\u0018\u0001\"\u0006\b\n\u0010\u000b\u0018\u0001\"\u0006\b\u000b\u0010\f\u0018\u0001\"\u0006\b\f\u0010\r\u0018\u0001\"\u0006\b\r\u0010\u000e\u0018\u0001\"\u0006\b\u000e\u0010\u000f\u0018\u0001\"\u0006\b\u000f\u0010\u0010\u0018\u0001\"\u0006\b\u0010\u0010\u0011\u0018\u0001\"\u0006\b\u0011\u0010\u0012\u0018\u0001\"\u0006\b\u0012\u0010\u0013\u0018\u0001\"\u0006\b\u0013\u0010\u0014\u0018\u0001\"\u0006\b\u0014\u0010\u0015\u0018\u0001\"\u0006\b\u0015\u0010\u0016\u0018\u0001\"\u0006\b\u0016\u0010\u0017\u0018\u0001*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0019H\n¢\u0006\u0004\b\u001b\u0010\u001c"}, m150671d2 = {"Landroidx/lifecycle/ViewModel;", "R", "T1", "T2", "T3", "T4", "T5", "T6", "T7", "T8", "T9", "T10", "T11", "T12", "T13", "T14", "T15", "T16", "T17", "T18", "T19", "T20", "T21", "T22", "Lorg/koin/core/scope/Scope;", "Lorg/koin/core/parameter/ParametersHolder;", "it", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/koin/core/scope/Scope;Lorg/koin/core/parameter/ParametersHolder;)Landroidx/lifecycle/ViewModel;"}, m150672k = 3, m150673mv = {1, 9, 0})
@SourceDebugExtension
public final class ScopeViewModelOfKt$viewModelOf$23 extends Lambda implements Function2<Scope, ParametersHolder, ViewModel> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function22 f187147g;

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ViewModel invoke(Scope viewModel, ParametersHolder it) throws ClosedScopeException, NoBeanDefFoundException {
        Intrinsics.m151744j(viewModel, "$this$viewModel");
        Intrinsics.m151744j(it, "it");
        Function22 function22 = this.f187147g;
        Intrinsics.m151750p(4, "T1");
        Object objM165188e = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T2");
        Object objM165188e2 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T3");
        Object objM165188e3 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T4");
        Object objM165188e4 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T5");
        Object objM165188e5 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T6");
        Object objM165188e6 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T7");
        Object objM165188e7 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T8");
        Object objM165188e8 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T9");
        Object objM165188e9 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T10");
        Object objM165188e10 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T11");
        Object objM165188e11 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T12");
        Object objM165188e12 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T13");
        Object objM165188e13 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T14");
        Object objM165188e14 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T15");
        Object objM165188e15 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T16");
        Object objM165188e16 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T17");
        Object objM165188e17 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T18");
        Object objM165188e18 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T19");
        Object objM165188e19 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T20");
        Object objM165188e20 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T21");
        Object objM165188e21 = viewModel.m165188e(Reflection.m151767b(Object.class), null, null);
        Intrinsics.m151750p(4, "T22");
        return (ViewModel) function22.mo151695D(objM165188e, objM165188e2, objM165188e3, objM165188e4, objM165188e5, objM165188e6, objM165188e7, objM165188e8, objM165188e9, objM165188e10, objM165188e11, objM165188e12, objM165188e13, objM165188e14, objM165188e15, objM165188e16, objM165188e17, objM165188e18, objM165188e19, objM165188e20, objM165188e21, viewModel.m165188e(Reflection.m151767b(Object.class), null, null));
    }
}
