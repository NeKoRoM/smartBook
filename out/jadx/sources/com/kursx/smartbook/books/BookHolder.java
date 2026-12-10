package com.kursx.smartbook.books;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.C13832nb;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.view.SwipeLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010 \u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010#\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u0017\u0010&\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001dR\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u00104\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b3\u0010\u001b\u001a\u0004\b!\u0010\u001dR\u0017\u00107\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b5\u0010\u0016\u001a\u0004\b6\u0010\u0018¨\u00068"}, m150671d2 = {"Lcom/kursx/smartbook/books/BookHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/books/BooksAdapter;", "adapter", "Lcom/kursx/smartbook/books/BooksMvpPresenter;", "Lcom/kursx/smartbook/books/BooksMvpView;", "presenter", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/books/BooksAdapter;Lcom/kursx/smartbook/books/BooksMvpPresenter;)V", "Lcom/kursx/smartbook/books/BookItem;", "book", "", "o", "(Lcom/kursx/smartbook/books/BookItem;)V", "l", "Lcom/kursx/smartbook/books/BooksAdapter;", "m", "Lcom/kursx/smartbook/books/BooksMvpPresenter;", "Landroid/widget/ImageView;", C13832nb.f102296q, "Landroid/widget/ImageView;", TtmlNode.TAG_P, "()Landroid/widget/ImageView;", "imageView", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "getName", "()Landroid/widget/TextView;", "name", "getAuthor", "author", CampaignEx.JSON_KEY_AD_Q, "getSize", "size", "r", "getFlag", "flag", "Lcom/kursx/smartbook/shared/view/SwipeLayout;", "s", "Lcom/kursx/smartbook/shared/view/SwipeLayout;", "getSwipeLayout", "()Lcom/kursx/smartbook/shared/view/SwipeLayout;", "swipeLayout", "Landroid/view/View;", "t", "Landroid/view/View;", "getCard", "()Landroid/view/View;", "card", "u", AppLovinEventTypes.USER_COMPLETED_LEVEL, "v", "getDone", "done", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BookHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final BooksAdapter adapter;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final BooksMvpPresenter presenter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ImageView imageView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final TextView name;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final TextView author;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final TextView size;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final TextView flag;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final SwipeLayout swipeLayout;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final View card;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final TextView level;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final ImageView done;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookHolder(ViewGroup parent, BooksAdapter adapter, BooksMvpPresenter presenter) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f106296d, parent, false));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(presenter, "presenter");
        this.adapter = adapter;
        this.presenter = presenter;
        View viewFindViewById = this.itemView.findViewById(R.id.f106280n);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.imageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f106278l);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        this.name = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.f106273g);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        this.author = (TextView) viewFindViewById3;
        View viewFindViewById4 = this.itemView.findViewById(R.id.f106264O);
        Intrinsics.m151743i(viewFindViewById4, "findViewById(...)");
        this.size = (TextView) viewFindViewById4;
        View viewFindViewById5 = this.itemView.findViewById(R.id.f106277k);
        Intrinsics.m151743i(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        this.flag = textView;
        View viewFindViewById6 = this.itemView.findViewById(R.id.f106279m);
        Intrinsics.m151743i(viewFindViewById6, "findViewById(...)");
        this.swipeLayout = (SwipeLayout) viewFindViewById6;
        View itemView = this.itemView;
        Intrinsics.m151743i(itemView, "itemView");
        View viewM108791l = ViewExtensionsKt.m108791l(itemView, R.id.f106274h);
        this.card = viewM108791l;
        View viewFindViewById7 = this.itemView.findViewById(R.id.f106257H);
        Intrinsics.m151743i(viewFindViewById7, "findViewById(...)");
        this.level = (TextView) viewFindViewById7;
        View viewFindViewById8 = this.itemView.findViewById(R.id.f106276j);
        Intrinsics.m151743i(viewFindViewById8, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById8;
        this.done = imageView;
        if (!adapter.getIsLangVisible()) {
            ViewExtensionsKt.m108795p(textView);
        }
        View itemView2 = this.itemView;
        Intrinsics.m151743i(itemView2, "itemView");
        ViewExtensionsKt.m108791l(itemView2, R.id.f106275i).setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.books.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BookHolder.m100380k(this.f106307b, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.books.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BookHolder.m100381l(this.f106309b, view);
            }
        });
        viewM108791l.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.books.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BookHolder.m100382m(this.f106312b, view);
            }
        });
        viewM108791l.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.kursx.smartbook.books.d
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return BookHolder.m100383n(this.f106315b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m100380k(final BookHolder bookHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(bookHolder);
        if (numM108801v != null) {
            final int iIntValue = numM108801v.intValue();
            bookHolder.presenter.mo100535r(iIntValue, ViewExtensionsKt.m108792m(bookHolder), new Function0() { // from class: com.kursx.smartbook.books.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BookHolder.m100384r(this.f106338b, iIntValue);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m100381l(BookHolder bookHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(bookHolder);
        if (numM108801v != null) {
            bookHolder.presenter.mo100536t(numM108801v.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m100382m(BookHolder bookHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(bookHolder);
        if (numM108801v != null) {
            bookHolder.presenter.mo100530a(numM108801v.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m100383n(BookHolder bookHolder, View view) {
        bookHolder.swipeLayout.m109015I(SwipeLayout.DragEdge.Right);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Unit m100384r(BookHolder bookHolder, int i3) {
        bookHolder.adapter.notifyItemRemoved(i3);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: o */
    public final void m100385o(BookItem book) {
        Intrinsics.m151744j(book, "book");
        TextView textView = this.author;
        BookEntity bookEntity = book.getBookEntity();
        String string = ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117907x2);
        Intrinsics.m151743i(string, "getString(...)");
        textView.setText(bookEntity.m101696b(string));
        this.flag.setText(StringsKt.m157963J(book.getBookEntity().m101715t(), "_", "-", false, 4, null));
        TextView textView2 = this.name;
        BookEntity bookEntity2 = book.getBookEntity();
        String string2 = ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117907x2);
        Intrinsics.m151743i(string2, "getString(...)");
        textView2.setText(bookEntity2.m101709n(string2));
        this.swipeLayout.m109019m();
        boolean z2 = true;
        this.size.setText(this.itemView.getContext().getString(com.kursx.smartbook.shared.R.string.f117721c7, NumberFormat.getNumberInstance(Locale.FRENCH).format(Integer.valueOf(book.getSize()))));
        this.size.setVisibility(book.getSize() > 0 ? 0 : 8);
        this.level.setText(book.getBookEntity().getCom.applovin.sdk.AppLovinEventTypes.USER_COMPLETED_LEVEL java.lang.String());
        TextView textView3 = this.level;
        String str = book.getBookEntity().getCom.applovin.sdk.AppLovinEventTypes.USER_COMPLETED_LEVEL java.lang.String();
        if (str != null && str.length() != 0) {
            z2 = false;
        }
        textView3.setVisibility(!z2 ? 0 : 8);
        this.done.setVisibility(book.getFinished() ? 8 : 0);
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final ImageView getImageView() {
        return this.imageView;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final TextView getLevel() {
        return this.level;
    }
}
