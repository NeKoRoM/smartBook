package com.kursx.smartbook.news;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u00020\b2\n\u0010\u0005\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/news/Version3Adapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/news/Version3Adapter$ViewHolder;", "<init>", "()V", "holder", "", C14170v8.h.f104147L, "", "i", "(Lcom/kursx/smartbook/news/Version3Adapter$ViewHolder;I)V", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "j", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/news/Version3Adapter$ViewHolder;", "", "[Ljava/lang/Integer;", "strings", "ViewHolder", "news_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Version3Adapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Integer[] strings = {Integer.valueOf(R.string.f111374p), Integer.valueOf(R.string.f111329A), Integer.valueOf(R.string.f111330B), Integer.valueOf(R.string.f111331C), Integer.valueOf(R.string.f111332D), Integer.valueOf(R.string.f111333E), Integer.valueOf(R.string.f111334F), Integer.valueOf(R.string.f111384z), Integer.valueOf(R.string.f111335G), Integer.valueOf(R.string.f111336H), Integer.valueOf(R.string.f111375q), Integer.valueOf(R.string.f111376r), Integer.valueOf(R.string.f111377s), Integer.valueOf(R.string.f111378t), Integer.valueOf(R.string.f111379u), Integer.valueOf(R.string.f111380v), Integer.valueOf(R.string.f111381w), Integer.valueOf(R.string.f111382x), Integer.valueOf(R.string.f111383y)};

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/news/Version3Adapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/kursx/smartbook/news/Version3Adapter;Landroid/view/ViewGroup;)V", "", C14170v8.h.f104147L, "", "f", "(I)V", "news_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: l */
        final /* synthetic */ Version3Adapter f111495l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(Version3Adapter version3Adapter, ViewGroup parent) {
            super(new TextView(parent.getContext()));
            Intrinsics.m151744j(parent, "parent");
            this.f111495l = version3Adapter;
            int iM108240b = DisplayManager.f117298a.m108240b(4);
            View view = this.itemView;
            Intrinsics.m151742h(view, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) view;
            textView.setPadding(iM108240b, iM108240b, iM108240b, iM108240b);
            textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            textView.setGravity(17);
        }

        /* JADX INFO: renamed from: f */
        public final void m104180f(int position) {
            View view = this.itemView;
            Intrinsics.m151742h(view, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) view;
            textView.setText(ViewExtensionsKt.m108793n(textView, this.f111495l.strings[position].intValue()));
            int i3 = position % 2;
            if (i3 + ((((i3 ^ 2) & ((-i3) | i3)) >> 31) & 2) == 0) {
                textView.setTextColor(ContextCompat.getColor(textView.getContext(), com.kursx.smartbook.res.R.color.f114189a));
            } else {
                textView.setTextColor(ContextCompat.getColor(textView.getContext(), com.kursx.smartbook.res.R.color.f114208t));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.strings.length;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        holder.m104180f(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return new ViewHolder(this, parent);
    }
}
