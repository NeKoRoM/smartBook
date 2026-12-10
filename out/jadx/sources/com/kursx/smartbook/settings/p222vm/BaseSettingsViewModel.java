package com.kursx.smartbook.settings.p222vm;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.p504lifecycle.ViewModelKt;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.adapter.SettingItem;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.settings.p222vm.effect.SettingsUiEffect;
import com.kursx.smartbook.settings.p222vm.event.SettingsUiEvent;
import com.kursx.smartbook.shared.BaseViewModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u0010H$¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0015H$¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0001¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/BaseSettingsViewModel;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "Event", "Lcom/kursx/smartbook/settings/vm/effect/SettingsUiEffect;", "Effect", "Lcom/kursx/smartbook/shared/BaseViewModel;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "adapter", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;)V", "", C14170v8.h.f104147L, "", "value", "", "u", "(ILjava/lang/Object;)V", "Lcom/kursx/smartbook/prefs/SBKey;", "sbKey", "", "v", "(Lcom/kursx/smartbook/prefs/SBKey;Ljava/lang/String;)V", "", TtmlNode.TAG_P, "(Lcom/kursx/smartbook/prefs/SBKey;F)V", "r", "(Lcom/kursx/smartbook/prefs/SBKey;I)V", "", C13832nb.f102296q, "(Lcom/kursx/smartbook/prefs/SBKey;Z)V", "checked", "w", "(IZ)V", "o", "t", "()V", "link", "s", "(Ljava/lang/String;)V", NotificationCompat.CATEGORY_EVENT, CampaignEx.JSON_KEY_AD_Q, "(Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;)V", "g", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class BaseSettingsViewModel<Event extends SettingsUiEvent, Effect extends SettingsUiEffect> extends BaseViewModel<Event, Effect> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final SettingsAdapter adapter;

    public BaseSettingsViewModel(Preferences prefs, SettingsAdapter adapter) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(adapter, "adapter");
        this.prefs = prefs;
        this.adapter = adapter;
    }

    /* JADX INFO: renamed from: n */
    private final void m108078n(SBKey sbKey, boolean value) {
        this.prefs.m104932D(sbKey, value);
    }

    /* JADX INFO: renamed from: o */
    private final void m108079o(int position, boolean checked) {
        Object obj = this.adapter.getData().get(position);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.CollapsableRadio");
        SettingItem.CollapsableRadio collapsableRadio = (SettingItem.CollapsableRadio) obj;
        if (checked) {
            this.prefs.m104931C(collapsableRadio.getSbKey(), collapsableRadio.getDefault());
            collapsableRadio.getCallback().invoke(collapsableRadio.getDefault());
        } else {
            if (collapsableRadio.getDisabled() == null) {
                this.prefs.m104937I(collapsableRadio.getSbKey());
            } else {
                this.prefs.m104931C(collapsableRadio.getSbKey(), collapsableRadio.getDisabled());
            }
            collapsableRadio.getCallback().invoke(collapsableRadio.getDisabled());
        }
        mo107007t();
    }

    /* JADX INFO: renamed from: p */
    private final void m108080p(SBKey sbKey, float value) {
        this.prefs.m104931C(sbKey, String.valueOf(value));
    }

    /* JADX INFO: renamed from: r */
    private final void m108081r(SBKey sbKey, int value) {
        this.prefs.m104929A(sbKey, value);
    }

    /* JADX INFO: renamed from: u */
    private final void m108082u(int position, Object value) {
        ArrayList data = this.adapter.getData();
        Object obj = this.adapter.getData().get(position);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.ValueItem");
        data.set(position, ((SettingItem.ValueItem) obj).mo106790a(value));
        this.adapter.notifyItemChanged(position);
    }

    /* JADX INFO: renamed from: v */
    private final void m108083v(SBKey sbKey, String value) {
        this.prefs.m104931C(sbKey, value);
    }

    /* JADX INFO: renamed from: w */
    private final void m108084w(int position, boolean checked) {
        Object obj = this.adapter.getData().get(position);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.Switch");
        SettingItem.Switch r2 = (SettingItem.Switch) obj;
        this.prefs.m104963z(r2.getKeyValue(), checked);
        m108082u(position, Boolean.valueOf(checked));
        Function1 listener = r2.getListener();
        if (listener != null) {
            BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), Dispatchers.m158455c(), null, new BaseSettingsViewModel$switchItemChanged$1$1(listener, checked, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m108085q(SettingsUiEvent event) {
        Intrinsics.m151744j(event, "event");
        if (event instanceof SettingsUiEvent.Refresh) {
            mo107007t();
            return;
        }
        if (event instanceof SettingsUiEvent.OpenLink) {
            mo107006s(((SettingsUiEvent.OpenLink) event).getLink());
            return;
        }
        if (event instanceof SettingsUiEvent.StringPreferenceChanged) {
            SettingsUiEvent.StringPreferenceChanged stringPreferenceChanged = (SettingsUiEvent.StringPreferenceChanged) event;
            m108083v(stringPreferenceChanged.getSbKey(), stringPreferenceChanged.getValue());
            return;
        }
        if (event instanceof SettingsUiEvent.IntPreferenceChanged) {
            SettingsUiEvent.IntPreferenceChanged intPreferenceChanged = (SettingsUiEvent.IntPreferenceChanged) event;
            m108081r(intPreferenceChanged.getSbKey(), intPreferenceChanged.getValue());
            return;
        }
        if (event instanceof SettingsUiEvent.FloatPreferenceChanged) {
            SettingsUiEvent.FloatPreferenceChanged floatPreferenceChanged = (SettingsUiEvent.FloatPreferenceChanged) event;
            m108080p(floatPreferenceChanged.getSbKey(), floatPreferenceChanged.getValue());
            return;
        }
        if (event instanceof SettingsUiEvent.SwitchItemChanged) {
            SettingsUiEvent.SwitchItemChanged switchItemChanged = (SettingsUiEvent.SwitchItemChanged) event;
            m108084w(switchItemChanged.getCom.ironsource.v8.h.L java.lang.String(), switchItemChanged.getChecked());
            return;
        }
        if (event instanceof SettingsUiEvent.BooleanPreferenceChanged) {
            SettingsUiEvent.BooleanPreferenceChanged booleanPreferenceChanged = (SettingsUiEvent.BooleanPreferenceChanged) event;
            m108078n(booleanPreferenceChanged.getSbKey(), booleanPreferenceChanged.getValue());
        } else if (event instanceof SettingsUiEvent.ItemChanged) {
            SettingsUiEvent.ItemChanged itemChanged = (SettingsUiEvent.ItemChanged) event;
            m108082u(itemChanged.getCom.ironsource.v8.h.L java.lang.String(), itemChanged.getValue());
        } else if (!(event instanceof SettingsUiEvent.CollapsableRadioCheckedChanged)) {
            mo103456j(event);
        } else {
            SettingsUiEvent.CollapsableRadioCheckedChanged collapsableRadioCheckedChanged = (SettingsUiEvent.CollapsableRadioCheckedChanged) event;
            m108079o(collapsableRadioCheckedChanged.getCom.ironsource.v8.h.L java.lang.String(), collapsableRadioCheckedChanged.getChecked());
        }
    }

    /* JADX INFO: renamed from: s */
    protected abstract void mo107006s(String link);

    /* JADX INFO: renamed from: t */
    protected abstract void mo107007t();
}
