package com.kursx.smartbook.settings.reader.fonts;

import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.res.R;
import com.kursx.smartbook.shared.DisplayManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/fonts/FontHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/widget/TextView;", "<init>", "(Landroid/widget/TextView;)V", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FontHolder extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FontHolder(TextView itemView) {
        super(itemView);
        Intrinsics.m151744j(itemView, "itemView");
        int iM108239a = DisplayManager.f117298a.m108239a(5.0d);
        itemView.setPadding(iM108239a, iM108239a, iM108239a, iM108239a);
        itemView.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.f114189a));
    }
}
