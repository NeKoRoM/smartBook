package com.kursx.smartbook.home.adapter.holder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.home.R;
import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.home.adapter.holder.BookmarkHolder;
import com.kursx.smartbook.home.databinding.ItemBookmarkBinding;
import com.kursx.smartbook.p211db.ThumbnailDrawer;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/holder/BookmarkHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/db/ThumbnailDrawer;", "thumbnailDrawer", "Lkotlin/Function1;", "", "", "onClick", "onRead", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/db/ThumbnailDrawer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$BookmarkItem;", "item", "", "langVisible", "j", "(Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$BookmarkItem;Z)V", "l", "Lcom/kursx/smartbook/db/ThumbnailDrawer;", "Lcom/kursx/smartbook/home/databinding/ItemBookmarkBinding;", "m", "Lcom/kursx/smartbook/home/databinding/ItemBookmarkBinding;", "binding", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BookmarkHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ThumbnailDrawer thumbnailDrawer;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ItemBookmarkBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookmarkHolder(ViewGroup parent, ThumbnailDrawer thumbnailDrawer, final Function1 onClick, final Function1 onRead) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f109774e));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(thumbnailDrawer, "thumbnailDrawer");
        Intrinsics.m151744j(onClick, "onClick");
        Intrinsics.m151744j(onRead, "onRead");
        this.thumbnailDrawer = thumbnailDrawer;
        ItemBookmarkBinding itemBookmarkBindingM103253a = ItemBookmarkBinding.m103253a(this.itemView);
        Intrinsics.m151743i(itemBookmarkBindingM103253a, "bind(...)");
        this.binding = itemBookmarkBindingM103253a;
        itemBookmarkBindingM103253a.f109974i.setOnClickListener(new View.OnClickListener() { // from class: n0.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BookmarkHolder.m103195h(onRead, this, view);
            }
        });
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: n0.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BookmarkHolder.m103196i(onClick, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m103195h(Function1 function1, BookmarkHolder bookmarkHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(bookmarkHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m103196i(Function1 function1, BookmarkHolder bookmarkHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(bookmarkHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007d  */
    /* JADX INFO: renamed from: j */
    public final void m103197j(HomeAdapterItem.BookmarkItem item, boolean langVisible) {
        String str;
        Intrinsics.m151744j(item, "item");
        TextView bookItemFlag = this.binding.f109969d;
        Intrinsics.m151743i(bookItemFlag, "bookItemFlag");
        bookItemFlag.setVisibility(langVisible ? 0 : 8);
        this.binding.f109970e.setText(item.getName());
        this.binding.f109967b.setText(item.getAuthor());
        TextView bookItemAuthor = this.binding.f109967b;
        Intrinsics.m151743i(bookItemAuthor, "bookItemAuthor");
        bookItemAuthor.setVisibility(item.getAuthor().length() > 0 ? 0 : 8);
        this.binding.f109969d.setText(item.getLanguage());
        TextView textView = this.binding.f109973h;
        Integer num = item.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String();
        if (num != null) {
            str = num.intValue() + "%";
            if (str == null) {
                str = "  ";
            }
        } else {
            str = "  ";
        }
        textView.setText(str);
        TextView progress = this.binding.f109973h;
        Intrinsics.m151743i(progress, "progress");
        progress.setVisibility(KotlinExtensionsKt.m108753h(item.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String()) > 0 ? 0 : 8);
        ThumbnailDrawer thumbnailDrawer = this.thumbnailDrawer;
        String thumbnail = item.getThumbnail();
        String hash = item.getHash();
        ImageView bookPreviewThumbnail = this.binding.f109971f;
        Intrinsics.m151743i(bookPreviewThumbnail, "bookPreviewThumbnail");
        thumbnailDrawer.mo100568b(thumbnail, hash, false, bookPreviewThumbnail);
    }
}
