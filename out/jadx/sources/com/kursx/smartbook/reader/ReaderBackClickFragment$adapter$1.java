package com.kursx.smartbook.reader;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.smartbook.shared.extensions.ColorInt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.view.RecyclerViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"com/kursx/smartbook/reader/ReaderBackClickFragment$adapter$1", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/shared/view/RecyclerViewHolder;", "", C14170v8.h.f104147L, "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "j", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/shared/view/RecyclerViewHolder;", "holder", "", "i", "(Lcom/kursx/smartbook/shared/view/RecyclerViewHolder;I)V", "getItemCount", "()I", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ReaderBackClickFragment$adapter$1 extends RecyclerView.Adapter<RecyclerViewHolder> {

    /* JADX INFO: renamed from: j */
    final /* synthetic */ ReaderBackClickFragment f112988j;

    ReaderBackClickFragment$adapter$1(ReaderBackClickFragment readerBackClickFragment) {
        this.f112988j = readerBackClickFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m105187k(ReaderBackClickFragment.Holder holder, ReaderBackClickFragment readerBackClickFragment, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(holder);
        if (numM108801v != null) {
            int iIntValue = numM108801v.intValue();
            List list = readerBackClickFragment.data;
            if (list == null) {
                Intrinsics.m151734B("data");
                list = null;
            }
            ((ReaderBackClickFragment.Item) list.get(iIntValue)).getAction().invoke();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 9;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        List list = this.f112988j.data;
        if (list == null) {
            Intrinsics.m151734B("data");
            list = null;
        }
        return ((ReaderBackClickFragment.Item) list.get(position)).getKey().length() == 0 ? R.layout.f112860f : R.layout.f112859e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(RecyclerViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        if (holder instanceof ReaderBackClickFragment.Holder) {
            ReaderBackClickFragment.Holder holder2 = (ReaderBackClickFragment.Holder) holder;
            TextView textView = holder2.getBinding().f113329c;
            Context contextRequireContext = this.f112988j.requireContext();
            List list = this.f112988j.data;
            List list2 = null;
            if (list == null) {
                Intrinsics.m151734B("data");
                list = null;
            }
            textView.setText(contextRequireContext.getString(((ReaderBackClickFragment.Item) list.get(position)).getTitle()));
            ImageView imageView = holder2.getBinding().f113328b;
            List list3 = this.f112988j.data;
            if (list3 == null) {
                Intrinsics.m151734B("data");
            } else {
                list2 = list3;
            }
            imageView.setImageResource(((ReaderBackClickFragment.Item) list2.get(position)).getImage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public RecyclerViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        if (viewType == R.layout.f112860f) {
            return new RecyclerViewHolder(parent, R.layout.f112860f);
        }
        final ReaderBackClickFragment.Holder holder = new ReaderBackClickFragment.Holder(parent);
        final ReaderBackClickFragment readerBackClickFragment = this.f112988j;
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReaderBackClickFragment$adapter$1.m105187k(holder, readerBackClickFragment, view);
            }
        });
        ReaderBackClickFragment readerBackClickFragment2 = this.f112988j;
        TextView textView = holder.getBinding().f113329c;
        Colors colorsM105176h0 = readerBackClickFragment2.m105176h0();
        Context contextRequireContext = readerBackClickFragment2.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        textView.setTextColor(colorsM105176h0.m108900d(contextRequireContext));
        ImageView image = holder.getBinding().f113328b;
        Intrinsics.m151743i(image, "image");
        Colors colorsM105176h1 = readerBackClickFragment2.m105176h0();
        Context contextRequireContext2 = readerBackClickFragment2.requireContext();
        Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
        ViewExtensionsKt.m108804y(image, ColorInt.m108714a(colorsM105176h1.m108899c(contextRequireContext2)));
        return holder;
    }
}
