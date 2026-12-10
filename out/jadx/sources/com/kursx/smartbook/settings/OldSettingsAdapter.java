package com.kursx.smartbook.settings;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.databinding.ItemSwitchBinding;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002)*B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\u001a2\n\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!R\"\u0010(\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b#\u0010'¨\u0006+"}, m150671d2 = {"Lcom/kursx/smartbook/settings/OldSettingsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/settings/OldSettingsAdapter$ViewHolder;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", "Lcom/kursx/smartbook/settings/OldSettingsAdapter$Setting;", "items", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Ljava/util/List;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/shared/preferences/Colors;)V", "", C14170v8.h.f104147L, CampaignEx.JSON_KEY_AD_K, "(I)Lcom/kursx/smartbook/settings/OldSettingsAdapter$Setting;", "Landroid/view/ViewGroup;", "parent", "viewType", "m", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/settings/OldSettingsAdapter$ViewHolder;", "getItemCount", "()I", "holder", "", "l", "(Lcom/kursx/smartbook/settings/OldSettingsAdapter$ViewHolder;I)V", "j", "Lcom/kursx/smartbook/prefs/Preferences;", "Ljava/util/List;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/kursx/smartbook/shared/preferences/Colors;", "", C13832nb.f102296q, "Z", "getSettingsChanged", "()Z", "(Z)V", "settingsChanged", "ViewHolder", "Setting", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OldSettingsAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final List items;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean settingsChanged;

    /* JADX INFO: loaded from: classes8.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001BY\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0010\u0010\u001bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001f¨\u0006\""}, m150671d2 = {"Lcom/kursx/smartbook/settings/OldSettingsAdapter$Setting;", "Ljava/io/Serializable;", "Lcom/kursx/smartbook/prefs/KeyValue;", "", "keyValue", "", "nameId", "annotationId", "Lkotlin/Function1;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "annotation", "name", "<init>", "(Lcom/kursx/smartbook/prefs/KeyValue;IILkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/prefs/KeyValue;", "a", "()Lcom/kursx/smartbook/prefs/KeyValue;", "c", "I", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getAnnotationId", "f", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "g", "Ljava/lang/String;", "getAnnotation", "()Ljava/lang/String;", "h", "getName", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Setting implements Serializable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final KeyValue keyValue;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int nameId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int annotationId;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final Function1 listener;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final String annotation;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final String name;

        public Setting(KeyValue keyValue, int i3, int i4, Function1 function1, String str, String str2) {
            Intrinsics.m151744j(keyValue, "keyValue");
            this.keyValue = keyValue;
            this.nameId = i3;
            this.annotationId = i4;
            this.listener = function1;
            this.annotation = str;
            this.name = str2;
        }

        public /* synthetic */ Setting(KeyValue keyValue, int i3, int i4, Function1 function1, String str, String str2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(keyValue, i3, (i5 & 4) != 0 ? 0 : i4, (i5 & 8) != 0 ? null : function1, (i5 & 16) != 0 ? null : str, (i5 & 32) != 0 ? null : str2);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final KeyValue getKeyValue() {
            return this.keyValue;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Function1 getListener() {
            return this.listener;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getNameId() {
            return this.nameId;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/settings/OldSettingsAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/settings/databinding/ItemSwitchBinding;", "binding", "<init>", "(Lcom/kursx/smartbook/settings/OldSettingsAdapter;Landroid/view/ViewGroup;Lcom/kursx/smartbook/settings/databinding/ItemSwitchBinding;)V", "Lcom/kursx/smartbook/settings/OldSettingsAdapter$Setting;", "setting", "", "l", "(Lcom/kursx/smartbook/settings/OldSettingsAdapter$Setting;)V", "Lcom/kursx/smartbook/settings/databinding/ItemSwitchBinding;", "", "m", "Z", "bindingProcess", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private final ItemSwitchBinding binding;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private boolean bindingProcess;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ OldSettingsAdapter f115249n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(final OldSettingsAdapter oldSettingsAdapter, ViewGroup parent, ItemSwitchBinding binding) {
            super(binding.getRoot());
            Intrinsics.m151744j(parent, "parent");
            Intrinsics.m151744j(binding, "binding");
            this.f115249n = oldSettingsAdapter;
            this.binding = binding;
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OldSettingsAdapter.ViewHolder.m106649i(this.f116011b, view);
                }
            });
            binding.f116124c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OldSettingsAdapter.ViewHolder.m106650j(this.f116012b, view);
                }
            });
            binding.f116125d.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.settings.e
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                    OldSettingsAdapter.ViewHolder.m106651k(this.f116148a, oldSettingsAdapter, compoundButton, z2);
                }
            });
            Colors colors = oldSettingsAdapter.colors;
            if (colors != null) {
                binding.f116124c.setTextColor(colors.m108900d(ViewExtensionsKt.m108792m(this)));
            }
        }

        public /* synthetic */ ViewHolder(OldSettingsAdapter oldSettingsAdapter, ViewGroup viewGroup, ItemSwitchBinding itemSwitchBinding, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(oldSettingsAdapter, viewGroup, (i3 & 2) != 0 ? ItemSwitchBinding.m107241c(LayoutInflater.from(viewGroup.getContext())) : itemSwitchBinding);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final void m106649i(ViewHolder viewHolder, View view) {
            SwitchCompat switchCompat = viewHolder.binding.f116125d;
            switchCompat.setChecked(!switchCompat.isChecked());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static final void m106650j(ViewHolder viewHolder, View view) {
            SwitchCompat switchCompat = viewHolder.binding.f116125d;
            switchCompat.setChecked(!switchCompat.isChecked());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final void m106651k(ViewHolder viewHolder, OldSettingsAdapter oldSettingsAdapter, CompoundButton compoundButton, boolean z2) {
            Integer numM108801v;
            if (viewHolder.bindingProcess || (numM108801v = ViewExtensionsKt.m108801v(viewHolder)) == null) {
                return;
            }
            Setting settingM106639k = oldSettingsAdapter.m106639k(numM108801v.intValue());
            oldSettingsAdapter.prefs.m104963z(settingM106639k.getKeyValue(), z2);
            Function1 listener = settingM106639k.getListener();
            if (listener != null) {
                BuildersKt__Builders_commonKt.m158294d(oldSettingsAdapter.scope, Dispatchers.m158455c(), null, new OldSettingsAdapter$ViewHolder$3$1$1(listener, z2, null), 2, null);
            }
            oldSettingsAdapter.m106642n(true);
        }

        /* JADX INFO: renamed from: l */
        public final void m106652l(Setting setting) {
            Intrinsics.m151744j(setting, "setting");
            this.bindingProcess = true;
            TextView textView = this.binding.f116124c;
            String name = setting.getName();
            if (name == null) {
                name = ViewExtensionsKt.m108792m(this).getString(setting.getNameId());
                Intrinsics.m151743i(name, "getString(...)");
            }
            textView.setText(name);
            this.binding.f116125d.setChecked(this.f115249n.prefs.m104949j(setting.getKeyValue()));
            this.bindingProcess = false;
        }
    }

    public OldSettingsAdapter(Preferences prefs, List items, CoroutineScope scope, Colors colors) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(scope, "scope");
        this.prefs = prefs;
        this.items = items;
        this.scope = scope;
        this.colors = colors;
    }

    public /* synthetic */ OldSettingsAdapter(Preferences preferences, List list, CoroutineScope coroutineScope, Colors colors, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(preferences, list, coroutineScope, (i3 & 8) != 0 ? null : colors);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    /* JADX INFO: renamed from: k */
    public final Setting m106639k(int position) {
        return (Setting) this.items.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        holder.m106652l(m106639k(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return new ViewHolder(this, parent, null, 2, null);
    }

    /* JADX INFO: renamed from: n */
    public final void m106642n(boolean z2) {
        this.settingsChanged = z2;
    }
}
