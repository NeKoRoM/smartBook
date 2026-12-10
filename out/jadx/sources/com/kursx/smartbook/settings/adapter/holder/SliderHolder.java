package com.kursx.smartbook.settings.adapter.holder;

import android.os.Build;
import android.view.ViewGroup;
import android.widget.SeekBar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.adapter.SettingItem;
import com.kursx.smartbook.settings.databinding.ViewSeekBarBinding;
import com.kursx.smartbook.settings.p222vm.event.SettingsUiEvent;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.SeekBarListener;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/adapter/holder/SliderHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/settings/adapter/SettingItem$Slider;", "item", "", "f", "(Lcom/kursx/smartbook/settings/adapter/SettingItem$Slider;)V", "Lcom/kursx/smartbook/settings/databinding/ViewSeekBarBinding;", "l", "Lcom/kursx/smartbook/settings/databinding/ViewSeekBarBinding;", "binding", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SliderHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ViewSeekBarBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderHolder(ViewGroup parent) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f115412I));
        Intrinsics.m151744j(parent, "parent");
        ViewSeekBarBinding viewSeekBarBindingM107252a = ViewSeekBarBinding.m107252a(this.itemView);
        Intrinsics.m151743i(viewSeekBarBindingM107252a, "bind(...)");
        this.binding = viewSeekBarBindingM107252a;
    }

    /* JADX INFO: renamed from: f */
    public final void m106913f(final SettingItem.Slider item) {
        Intrinsics.m151744j(item, "item");
        this.binding.f116146c.setText(item.getNameId());
        this.binding.f116145b.setMax(item.getMax());
        if (Build.VERSION.SDK_INT >= 26) {
            this.binding.f116145b.setMin(item.getMin());
        }
        this.binding.f116145b.setOnSeekBarChangeListener(null);
        this.binding.f116145b.setProgress(item.getValue());
        this.binding.f116145b.setOnSeekBarChangeListener(new SeekBarListener() { // from class: com.kursx.smartbook.settings.adapter.holder.SliderHolder$bind$1
            @Override // com.kursx.smartbook.shared.interfaces.SeekBarListener, android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                Intrinsics.m151744j(seekBar, "seekBar");
                Function1 onEvent = item.getOnEvent();
                SBKey sBKey = item.getKeyValue().getCom.ironsource.v8.h.W java.lang.String();
                if (progress < item.getMin()) {
                    progress = item.getMin();
                }
                onEvent.invoke(new SettingsUiEvent.IntPreferenceChanged(sBKey, progress));
            }
        });
    }
}
