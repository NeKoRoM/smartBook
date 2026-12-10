package com.kursx.smartbook.home.adapter.holder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.home.R;
import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.home.adapter.holder.BookExampleHolder;
import com.kursx.smartbook.home.databinding.ItemBookRecommendationBinding;
import com.kursx.smartbook.p211db.ThumbnailDrawer;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.model.C15665SB;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/holder/BookExampleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/db/ThumbnailDrawer;", "thumbnailDrawer", "Lkotlin/Function1;", "", "", "deleteRecommendation", "openRecommendation", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/db/ThumbnailDrawer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$BookExample;", "item", "", "langVisible", "j", "(Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$BookExample;Z)V", "l", "Lcom/kursx/smartbook/db/ThumbnailDrawer;", "m", "Lkotlin/jvm/functions/Function1;", C13832nb.f102296q, "Lcom/kursx/smartbook/home/databinding/ItemBookRecommendationBinding;", "o", "Lcom/kursx/smartbook/home/databinding/ItemBookRecommendationBinding;", "binding", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BookExampleHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ThumbnailDrawer thumbnailDrawer;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Function1 deleteRecommendation;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Function1 openRecommendation;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ItemBookRecommendationBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookExampleHolder(ViewGroup parent, ThumbnailDrawer thumbnailDrawer, Function1 deleteRecommendation, Function1 openRecommendation) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f109773d));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(thumbnailDrawer, "thumbnailDrawer");
        Intrinsics.m151744j(deleteRecommendation, "deleteRecommendation");
        Intrinsics.m151744j(openRecommendation, "openRecommendation");
        this.thumbnailDrawer = thumbnailDrawer;
        this.deleteRecommendation = deleteRecommendation;
        this.openRecommendation = openRecommendation;
        ItemBookRecommendationBinding itemBookRecommendationBindingM103251a = ItemBookRecommendationBinding.m103251a(this.itemView);
        Intrinsics.m151743i(itemBookRecommendationBindingM103251a, "bind(...)");
        this.binding = itemBookRecommendationBindingM103251a;
        itemBookRecommendationBindingM103251a.f109963h.setOnClickListener(new View.OnClickListener() { // from class: n0.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BookExampleHolder.m103190h(this.f183482b, view);
            }
        });
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: n0.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BookExampleHolder.m103191i(this.f183483b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m103190h(BookExampleHolder bookExampleHolder, View view) {
        Function1 function1 = bookExampleHolder.deleteRecommendation;
        Integer numM108801v = ViewExtensionsKt.m108801v(bookExampleHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m103191i(BookExampleHolder bookExampleHolder, View view) {
        Function1 function1 = bookExampleHolder.openRecommendation;
        Integer numM108801v = ViewExtensionsKt.m108801v(bookExampleHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m103192j(HomeAdapterItem.BookExample item, boolean langVisible) {
        Intrinsics.m151744j(item, "item");
        C15665SB sb = item.getSb();
        String string = ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117907x2);
        Intrinsics.m151743i(string, "getString(...)");
        String strM108867h = sb.m108867h(string);
        C15665SB sb2 = item.getSb();
        String string2 = ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117907x2);
        Intrinsics.m151743i(string2, "getString(...)");
        String strM108862c = sb2.m108862c(string2);
        TextView bookItemFlag = this.binding.f109959d;
        Intrinsics.m151743i(bookItemFlag, "bookItemFlag");
        bookItemFlag.setVisibility(langVisible ? 0 : 8);
        this.binding.f109960e.setText(strM108867h);
        TextView bookItemAuthor = this.binding.f109957b;
        Intrinsics.m151743i(bookItemAuthor, "bookItemAuthor");
        bookItemAuthor.setVisibility(!Intrinsics.m151739e(strM108862c, "Smart Book") ? 0 : 8);
        this.binding.f109957b.setText(strM108862c);
        this.binding.f109964i.setText(item.getSb().getLevel());
        this.binding.f109959d.setText(StringsKt.m157963J(item.getSb().m108860a().getFrom(), "_", "-", false, 4, null));
        this.binding.f109965j.setText(this.itemView.getContext().getString(com.kursx.smartbook.shared.R.string.f117721c7, NumberFormat.getNumberInstance(Locale.FRENCH).format(Integer.valueOf(item.getSb().getSize()))));
        TextView size = this.binding.f109965j;
        Intrinsics.m151743i(size, "size");
        size.setVisibility(item.getSb().getSize() > 0 ? 0 : 8);
        ThumbnailDrawer thumbnailDrawer = this.thumbnailDrawer;
        String strM108881w = item.getSb().m108881w();
        String hash = item.getSb().getHash();
        ImageView bookPreviewThumbnail = this.binding.f109961f;
        Intrinsics.m151743i(bookPreviewThumbnail, "bookPreviewThumbnail");
        thumbnailDrawer.mo100568b(strM108881w, hash, false, bookPreviewThumbnail);
    }
}
