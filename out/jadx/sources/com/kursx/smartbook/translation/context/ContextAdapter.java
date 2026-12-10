package com.kursx.smartbook.translation.context;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.preferences.TextPreferencesKt;
import com.kursx.smartbook.translation.context.ContextAdapter;
import com.kursx.smartbook.translation.holder.WordHeaderHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u0004\u0018\u00010%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u0004\u0018\u00010%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010'R'\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00100*j\b\u0012\u0004\u0012\u00020\u0010`+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, m150671d2 = {"Lcom/kursx/smartbook/translation/context/ContextAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "language", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/shared/IFonts;", "fonts", "", "recolor", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "<init>", "(Ljava/lang/String;Landroid/content/Context;Lcom/kursx/smartbook/shared/IFonts;ZLcom/kursx/smartbook/shared/preferences/Colors;)V", "", "Lcom/kursx/smartbook/translation/context/ContextItem;", "list", "", "l", "(Ljava/util/List;Z)V", "", C14170v8.h.f104147L, "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "type", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "j", "Lcom/kursx/smartbook/shared/preferences/Colors;", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "sourceTextPreferences", "translationTextPreferences", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "m", "Ljava/util/ArrayList;", "getList", "()Ljava/util/ArrayList;", C13832nb.f102296q, "Z", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ContextAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final TextPreferences sourceTextPreferences;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final TextPreferences translationTextPreferences;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ArrayList list;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean recolor;

    public ContextAdapter(String language, Context context, IFonts fonts, boolean z2, Colors colors) {
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(fonts, "fonts");
        Intrinsics.m151744j(colors, "colors");
        this.colors = colors;
        this.sourceTextPreferences = z2 ? new TextPreferences(fonts.mo107257b(language), Integer.valueOf(colors.m108900d(context)), null, 4, null) : null;
        this.translationTextPreferences = z2 ? new TextPreferences(fonts.mo107257b(language), Integer.valueOf(colors.m108900d(context)), null, 4, null) : null;
        this.list = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final boolean m110218j(ContextHolder contextHolder, ContextAdapter contextAdapter, View view) {
        int absoluteAdapterPosition = contextHolder.getAbsoluteAdapterPosition();
        if (absoluteAdapterPosition == -1) {
            return true;
        }
        Util util = Util.f118038a;
        Context context = contextHolder.getSource().getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        util.m108588c(context, ((ContextItem) contextAdapter.list.get(absoluteAdapterPosition)).getSource());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m110219k(ContextHolder contextHolder, ContextAdapter contextAdapter, View view) {
        int absoluteAdapterPosition = contextHolder.getAbsoluteAdapterPosition();
        if (absoluteAdapterPosition == -1) {
            return true;
        }
        Util util = Util.f118038a;
        Context context = contextHolder.getTarget().getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        util.m108588c(context, ((ContextItem) contextAdapter.list.get(absoluteAdapterPosition)).getTarget());
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !((ContextItem) this.list.get(position)).getIsParent() ? 1 : 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m110220l(List list, boolean recolor) {
        Intrinsics.m151744j(list, "list");
        this.list.clear();
        this.list.addAll(list);
        this.recolor = recolor;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        WordHeaderHolder wordHeaderHolder = holder instanceof WordHeaderHolder ? (WordHeaderHolder) holder : null;
        if (wordHeaderHolder != null) {
            wordHeaderHolder.m110525f(((ContextItem) this.list.get(position)).getSource(), ((ContextItem) this.list.get(position)).getTarget());
        }
        ContextHolder contextHolder = holder instanceof ContextHolder ? (ContextHolder) holder : null;
        if (contextHolder != null) {
            Object obj = this.list.get(position);
            Intrinsics.m151743i(obj, "get(...)");
            contextHolder.m110221f((ContextItem) obj);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int type) {
        Intrinsics.m151744j(parent, "parent");
        if (type == 0) {
            return new WordHeaderHolder(parent, this.sourceTextPreferences, this.translationTextPreferences);
        }
        final ContextHolder contextHolder = new ContextHolder(this.colors, this.recolor, parent);
        contextHolder.getSource().setOnLongClickListener(new View.OnLongClickListener() { // from class: c1.a
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return ContextAdapter.m110218j(contextHolder, this, view);
            }
        });
        TextPreferencesKt.m108915a(contextHolder.getSource(), this.sourceTextPreferences);
        contextHolder.getTarget().setOnLongClickListener(new View.OnLongClickListener() { // from class: c1.b
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return ContextAdapter.m110219k(contextHolder, this, view);
            }
        });
        TextPreferencesKt.m108915a(contextHolder.getTarget(), this.translationTextPreferences);
        return contextHolder;
    }
}
