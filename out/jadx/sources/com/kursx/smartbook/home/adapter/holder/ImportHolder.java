package com.kursx.smartbook.home.adapter.holder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.home.R;
import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.home.adapter.holder.ImportHolder;
import com.kursx.smartbook.home.databinding.ItemImportBinding;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.BookSitesInitializer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/holder/ImportHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/shared/interfaces/BookSitesInitializer;", "bookSitesInitializer", "Lkotlin/Function1;", "", "", "onImportFile", "onClose", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/shared/interfaces/BookSitesInitializer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Import;", "item", "j", "(Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Import;)V", "Lcom/kursx/smartbook/home/databinding/ItemImportBinding;", "l", "Lcom/kursx/smartbook/home/databinding/ItemImportBinding;", "binding", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ImportHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemImportBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImportHolder(ViewGroup parent, BookSitesInitializer bookSitesInitializer, final Function1 onImportFile, final Function1 onClose) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f109776g));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(bookSitesInitializer, "bookSitesInitializer");
        Intrinsics.m151744j(onImportFile, "onImportFile");
        Intrinsics.m151744j(onClose, "onClose");
        ItemImportBinding itemImportBindingM103256a = ItemImportBinding.m103256a(this.itemView);
        Intrinsics.m151743i(itemImportBindingM103256a, "bind(...)");
        this.binding = itemImportBindingM103256a;
        itemImportBindingM103256a.f109981f.setOnClickListener(new View.OnClickListener() { // from class: n0.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImportHolder.m103206h(onImportFile, this, view);
            }
        });
        itemImportBindingM103256a.f109977b.setOnClickListener(new View.OnClickListener() { // from class: n0.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImportHolder.m103207i(onClose, this, view);
            }
        });
        TextView smartBook = itemImportBindingM103256a.f109985j;
        Intrinsics.m151743i(smartBook, "smartBook");
        TextView gutenberg = itemImportBindingM103256a.f109979d;
        Intrinsics.m151743i(gutenberg, "gutenberg");
        TextView royalllib = itemImportBindingM103256a.f109982g;
        Intrinsics.m151743i(royalllib, "royalllib");
        bookSitesInitializer.mo100397a(smartBook, gutenberg, royalllib);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m103206h(Function1 function1, ImportHolder importHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(importHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m103207i(Function1 function1, ImportHolder importHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(importHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m103208j(HomeAdapterItem.Import item) {
        Intrinsics.m151744j(item, "item");
        ImageView close = this.binding.f109977b;
        Intrinsics.m151743i(close, "close");
        close.setVisibility(item.getClosable() ? 0 : 8);
    }
}
