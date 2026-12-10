package com.kursx.smartbook.shared;

import androidx.p504lifecycle.ViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import dagger.assisted.AssistedFactory;
import dagger.assisted.AssistedInject;
import kotlin.Metadata;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/shared/SharedViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "h", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "c", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_swapDictionaryCursorFlow", "Lkotlinx/coroutines/flow/StateFlow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/flow/StateFlow;", "g", "()Lkotlinx/coroutines/flow/StateFlow;", "swapDictionaryCursorFlow", "Factory", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SharedViewModel extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableStateFlow _swapDictionaryCursorFlow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final StateFlow swapDictionaryCursorFlow;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m150671d2 = {"Lcom/kursx/smartbook/shared/SharedViewModel$Factory;", "Lcom/kursx/smartbook/shared/ViewModelFactory;", "Lcom/kursx/smartbook/shared/SharedViewModel;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @AssistedFactory
    public interface Factory extends ViewModelFactory<SharedViewModel> {
    }

    @AssistedInject
    public SharedViewModel() {
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(0);
        this._swapDictionaryCursorFlow = mutableStateFlowM159308a;
        this.swapDictionaryCursorFlow = FlowKt.m159099c(mutableStateFlowM159308a);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final StateFlow getSwapDictionaryCursorFlow() {
        return this.swapDictionaryCursorFlow;
    }

    /* JADX INFO: renamed from: h */
    public final void m108452h() {
        MutableStateFlow mutableStateFlow = this._swapDictionaryCursorFlow;
        mutableStateFlow.setValue(Integer.valueOf(((Number) mutableStateFlow.getValue()).intValue() + 1));
    }
}
