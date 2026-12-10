package com.kursx.smartbook.settings.reader.colors;

import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.settings.subsettings.SubSettingItem;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/colors/ColorSettingsItem;", "Lcom/kursx/smartbook/settings/subsettings/SubSettingItem;", "", "color", "", "name", "Lkotlin/Function0;", "", "callback", "<init>", "(ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "c", "I", "()I", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ColorSettingsItem extends SubSettingItem {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int color;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorSettingsItem(int i3, String name, Function0 callback) {
        super(name, callback);
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(callback, "callback");
        this.color = i3;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getColor() {
        return this.color;
    }
}
