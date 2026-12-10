package com.kursx.smartbook.settings.pronunciation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.shared.LanguageStorage;
import com.thoughtbot.expandablerecyclerview.viewholders.GroupViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/settings/pronunciation/VoicesGroupHolder;", "Lcom/thoughtbot/expandablerecyclerview/viewholders/GroupViewHolder;", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/settings/pronunciation/LanguageVoiceGroup;", "group", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "", "i", "(Lcom/kursx/smartbook/settings/pronunciation/LanguageVoiceGroup;Lcom/kursx/smartbook/shared/LanguageStorage;)V", "Landroid/widget/TextView;", "m", "Landroid/widget/TextView;", "language", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class VoicesGroupHolder extends GroupViewHolder {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final TextView language;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoicesGroupHolder(ViewGroup viewGroup) {
        super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f115438y, viewGroup, false));
        Intrinsics.m151744j(viewGroup, "viewGroup");
        View viewFindViewById = this.itemView.findViewById(R.id.f115330V);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.language = (TextView) viewFindViewById;
    }

    /* JADX INFO: renamed from: i */
    public final void m107426i(LanguageVoiceGroup group, LanguageStorage languageStorage) {
        Intrinsics.m151744j(group, "group");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        TextView textView = this.language;
        String title = group.getTitle();
        Intrinsics.m151743i(title, "getTitle(...)");
        textView.setText(languageStorage.mo104507a(title));
    }
}
