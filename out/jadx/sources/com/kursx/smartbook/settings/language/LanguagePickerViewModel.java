package com.kursx.smartbook.settings.language;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.p504lifecycle.ViewModel;
import com.kursx.smartbook.shared.ViewModelFactory;
import dagger.assisted.AssistedFactory;
import dagger.assisted.AssistedInject;
import kotlin.Metadata;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/language/LanguagePickerViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Lkotlinx/coroutines/channels/Channel;", "", "c", "Lkotlinx/coroutines/channels/Channel;", "g", "()Lkotlinx/coroutines/channels/Channel;", "language", "Factory", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class LanguagePickerViewModel extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Channel language = ChannelKt.m158891b(0, null, null, 7, null);

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m150671d2 = {"Lcom/kursx/smartbook/settings/language/LanguagePickerViewModel$Factory;", "Lcom/kursx/smartbook/shared/ViewModelFactory;", "Lcom/kursx/smartbook/settings/language/LanguagePickerViewModel;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @AssistedFactory
    public interface Factory extends ViewModelFactory<LanguagePickerViewModel> {
    }

    @AssistedInject
    public LanguagePickerViewModel() {
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Channel getLanguage() {
        return this.language;
    }
}
