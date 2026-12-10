package com.kursx.smartbook.settings.adapter;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.DiffUtil;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0011R$\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/settings/adapter/SettingsDiffUtil;", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/settings/adapter/SettingItem;", "Lkotlin/collections/ArrayList;", "old", "new", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "", "e", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "oldItemPosition", "newItemPosition", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)Z", "a", "Ljava/util/ArrayList;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SettingsDiffUtil extends DiffUtil.Callback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ArrayList old;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ArrayList new;

    public SettingsDiffUtil(ArrayList old, ArrayList arrayList) {
        Intrinsics.m151744j(old, "old");
        Intrinsics.m151744j(arrayList, "new");
        this.old = old;
        this.new = arrayList;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    /* JADX INFO: renamed from: a */
    public boolean mo39594a(int oldItemPosition, int newItemPosition) {
        return Intrinsics.m151739e(((SettingItem) this.old.get(oldItemPosition)).getId(), ((SettingItem) this.new.get(newItemPosition)).getId());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    /* JADX INFO: renamed from: b */
    public boolean mo39595b(int oldItemPosition, int newItemPosition) {
        return Intrinsics.m151739e(((SettingItem) this.old.get(oldItemPosition)).getId(), ((SettingItem) this.new.get(newItemPosition)).getId());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    /* JADX INFO: renamed from: d */
    public int mo39597d() {
        return this.new.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    /* JADX INFO: renamed from: e */
    public int mo39598e() {
        return this.old.size();
    }
}
