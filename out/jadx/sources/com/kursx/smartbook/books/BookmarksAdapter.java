package com.kursx.smartbook.books;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.github.lzyzsd.circleprogress.DonutProgress;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.SwipeLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001)B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u00132\n\u0010\u001c\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0018H\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010'¨\u0006*"}, m150671d2 = {"Lcom/kursx/smartbook/books/BookmarksAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/books/BookmarksAdapter$ViewHolder;", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "<init>", "(Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/shared/routing/Router;)V", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Landroid/widget/TextView;", "chapterLabel", "Lcom/github/lzyzsd/circleprogress/DonutProgress;", "progressBar", "", "m", "(Lcom/kursx/smartbook/db/table/Bookmark;Lcom/kursx/smartbook/db/table/BookEntity;Landroid/widget/TextView;Lcom/github/lzyzsd/circleprogress/DonutProgress;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "l", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/books/BookmarksAdapter$ViewHolder;", "holder", C14170v8.h.f104147L, CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/books/BookmarksAdapter$ViewHolder;I)V", "getItemCount", "()I", "j", "Lcom/kursx/smartbook/db/dao/BooksDao;", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "Lcom/kursx/smartbook/shared/routing/Router;", "Ljava/util/ArrayList;", "Ljava/util/ArrayList;", "bookmarks", "ViewHolder", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookmarksAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final BookmarksDao bookmarksDao;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private ArrayList bookmarks;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\f\u0010\nR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/books/BookmarksAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Lcom/kursx/smartbook/books/BookmarksAdapter;Landroid/view/View;)V", "Landroid/widget/TextView;", "l", "Landroid/widget/TextView;", "o", "()Landroid/widget/TextView;", "name", "m", C13832nb.f102296q, "chapter", "author", "Lcom/github/lzyzsd/circleprogress/DonutProgress;", "Lcom/github/lzyzsd/circleprogress/DonutProgress;", TtmlNode.TAG_P, "()Lcom/github/lzyzsd/circleprogress/DonutProgress;", "progressBar", "Lcom/kursx/smartbook/shared/view/SwipeLayout;", "Lcom/kursx/smartbook/shared/view/SwipeLayout;", CampaignEx.JSON_KEY_AD_Q, "()Lcom/kursx/smartbook/shared/view/SwipeLayout;", "swipeLayout", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private final TextView name;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private final TextView chapter;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private final TextView author;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private final DonutProgress progressBar;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        private final SwipeLayout swipeLayout;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ BookmarksAdapter f106124q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(final BookmarksAdapter bookmarksAdapter, View view) {
            super(view);
            Intrinsics.m151744j(view, "view");
            this.f106124q = bookmarksAdapter;
            View viewFindViewById = view.findViewById(R.id.f106286t);
            Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
            this.name = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.f106285s);
            Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
            this.chapter = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.f106281o);
            Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
            this.author = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.f106284r);
            Intrinsics.m151743i(viewFindViewById4, "findViewById(...)");
            this.progressBar = (DonutProgress) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.f106287u);
            Intrinsics.m151743i(viewFindViewById5, "findViewById(...)");
            SwipeLayout swipeLayout = (SwipeLayout) viewFindViewById5;
            this.swipeLayout = swipeLayout;
            View itemView = this.itemView;
            Intrinsics.m151743i(itemView, "itemView");
            ViewExtensionsKt.m108799t(itemView, R.id.f106282p, new Function1() { // from class: com.kursx.smartbook.books.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookmarksAdapter.ViewHolder.m100418j(this.f106352b, bookmarksAdapter, (View) obj);
                }
            });
            ViewExtensionsKt.m108791l(view, R.id.f106283q).setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.books.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BookmarksAdapter.ViewHolder.m100419k(this.f106358b, bookmarksAdapter, view2);
                }
            });
            View surfaceView = swipeLayout.getSurfaceView();
            Intrinsics.m151741g(surfaceView);
            surfaceView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.kursx.smartbook.books.k
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    return BookmarksAdapter.ViewHolder.m100420l(this.f106362b, view2);
                }
            });
            swipeLayout.m109018k(SwipeLayout.DragEdge.Right, swipeLayout.findViewById(R.id.f106283q));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static final Unit m100418j(ViewHolder viewHolder, BookmarksAdapter bookmarksAdapter, View it) {
            Intrinsics.m151744j(it, "it");
            Integer numM108801v = ViewExtensionsKt.m108801v(viewHolder);
            if (numM108801v == null) {
                return Unit.f175455a;
            }
            Object obj = bookmarksAdapter.bookmarks.get(numM108801v.intValue());
            Intrinsics.m151743i(obj, "get(...)");
            Bookmark bookmark = (Bookmark) obj;
            ArrayList arrayList = new ArrayList();
            for (String str : StringsKt.m157995O0(bookmark.getChapterPath(), new String[]{UnityAdsConstants.DefaultUrls.AD_ASSET_PATH}, false, 0, 6, null)) {
                if (str.length() > 0) {
                    arrayList.add(Integer.valueOf(Integer.parseInt(str)));
                }
            }
            Router.DefaultImpls.m108932a(bookmarksAdapter.router, bookmark.getBookFilename(), false, true, arrayList, null, 16, null);
            return Unit.f175455a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final void m100419k(ViewHolder viewHolder, final BookmarksAdapter bookmarksAdapter, View view) {
            final int absoluteAdapterPosition = viewHolder.getAbsoluteAdapterPosition();
            if (absoluteAdapterPosition == -1) {
                return;
            }
            MaterialDialog.m43401q(MaterialDialog.m43403v(MaterialDialog.m43400o(DialogBuilder.f117290a.m108233d(ViewExtensionsKt.m108792m(viewHolder)), null, ViewExtensionsKt.m108792m(viewHolder).getString(com.kursx.smartbook.shared.R.string.f117887v0) + "?", null, 5, null), Integer.valueOf(android.R.string.ok), null, new Function1() { // from class: com.kursx.smartbook.books.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BookmarksAdapter.ViewHolder.m100421r(bookmarksAdapter, absoluteAdapterPosition, (MaterialDialog) obj);
                }
            }, 2, null), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117621S), null, null, 6, null).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public static final boolean m100420l(ViewHolder viewHolder, View view) {
            viewHolder.swipeLayout.m109015I(SwipeLayout.DragEdge.Right);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public static final Unit m100421r(BookmarksAdapter bookmarksAdapter, int i3, MaterialDialog it) {
            Intrinsics.m151744j(it, "it");
            BookmarksDao bookmarksDao = bookmarksAdapter.bookmarksDao;
            Object obj = bookmarksAdapter.bookmarks.get(i3);
            Intrinsics.m151743i(obj, "get(...)");
            bookmarksDao.mo101412g((Bookmark) obj);
            bookmarksAdapter.bookmarks.remove(i3);
            bookmarksAdapter.notifyDataSetChanged();
            return Unit.f175455a;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final TextView getAuthor() {
            return this.author;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final TextView getChapter() {
            return this.chapter;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final TextView getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final DonutProgress getProgressBar() {
            return this.progressBar;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final SwipeLayout getSwipeLayout() {
            return this.swipeLayout;
        }
    }

    public BookmarksAdapter(BooksDao booksDao, BookmarksDao bookmarksDao, Router router) {
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(router, "router");
        this.booksDao = booksDao;
        this.bookmarksDao = bookmarksDao;
        this.router = router;
        this.bookmarks = bookmarksDao.mo101421p();
    }

    /* JADX INFO: renamed from: m */
    private final void m100411m(Bookmark bookmark, BookEntity bookEntity, TextView chapterLabel, DonutProgress progressBar) {
        ArrayList arrayListM108742n = ExtensionsKt.m108742n(bookmark.m101751d());
        if (bookEntity == null || arrayListM108742n.isEmpty()) {
            ViewExtensionsKt.m108795p(progressBar);
            return;
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayListM108742n.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                ArrayList arrayList = new ArrayList();
                if (i3 >= 0) {
                    int i4 = 0;
                    while (true) {
                        arrayList.add(arrayListM108742n.get(i4));
                        if (i4 == i3) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
                sb.append(bookEntity.m101702e(arrayList));
                if (i3 != arrayListM108742n.size() - 1) {
                    sb.append(" -> ");
                }
                try {
                    chapterLabel.setText(sb.toString());
                    int iM101716u = bookEntity.m101716u(arrayListM108742n);
                    if (iM101716u == 0) {
                        ViewExtensionsKt.m108795p(progressBar);
                        return;
                    }
                    int iM101752e = 100;
                    if (bookmark.getCom.ironsource.v8.h.L java.lang.String() + 1 != iM101716u) {
                        iM101752e = ((bookmark.getCom.ironsource.v8.h.L java.lang.String() + 1) * 100) / iM101716u;
                    }
                    try {
                        progressBar.setProgress(iM101752e);
                        if (bookmark.getCom.ironsource.v8.h.L java.lang.String() + 1 == iM101716u && !bookmark.getIsLast()) {
                            BookmarksDao.DefaultImpls.m101424b(this.bookmarksDao, bookmark, bookmark.getCom.ironsource.v8.h.L java.lang.String(), true, 0L, 8, null);
                        }
                    } catch (Exception e3) {
                        e = e3;
                        LoggerKt.m108355b(e, bookEntity.getFilename() + " " + bookmark.m101751d());
                        this.bookmarksDao.mo101410e(bookmark);
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            } catch (Exception e5) {
                e = e5;
            }
            LoggerKt.m108355b(e, bookEntity.getFilename() + " " + bookmark.m101751d());
            this.bookmarksDao.mo101410e(bookmark);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.bookmarks.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        Object obj = this.bookmarks.get(position);
        Intrinsics.m151743i(obj, "get(...)");
        Bookmark bookmark = (Bookmark) obj;
        holder.getSwipeLayout().m109019m();
        TextView name = holder.getName();
        BookEntity bookEntityM101748a = bookmark.m101748a(this.booksDao);
        String string = ViewExtensionsKt.m108792m(holder).getString(com.kursx.smartbook.shared.R.string.f117907x2);
        Intrinsics.m151743i(string, "getString(...)");
        name.setText(bookEntityM101748a.m101709n(string));
        TextView author = holder.getAuthor();
        BookEntity bookEntityM101748a2 = bookmark.m101748a(this.booksDao);
        String string2 = ViewExtensionsKt.m108792m(holder).getString(com.kursx.smartbook.shared.R.string.f117907x2);
        Intrinsics.m151743i(string2, "getString(...)");
        author.setText(bookEntityM101748a2.m101696b(string2));
        ViewExtensionsKt.m108797r(holder.getProgressBar());
        m100411m(bookmark, bookmark.m101748a(this.booksDao), holder.getChapter(), holder.getProgressBar());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f106298f, parent, false);
        Intrinsics.m151743i(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }
}
