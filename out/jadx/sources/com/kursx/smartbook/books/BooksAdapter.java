package com.kursx.smartbook.books;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.p211db.ThumbnailDrawer;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.usecase.BookLevelUseCase;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.scopes.ActivityScoped;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00018BA\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001f\u001a\u00020\u001e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0012H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010,R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\"\u00107\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b(\u00104\"\u0004\b5\u00106¨\u00069"}, m150671d2 = {"Lcom/kursx/smartbook/books/BooksAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/ThumbnailDrawer;", "thumbnailDrawer", "Lcom/kursx/smartbook/books/BooksMvpPresenter;", "Lcom/kursx/smartbook/books/BooksMvpView;", "presenter", "Lcom/kursx/smartbook/server/usecase/BookLevelUseCase;", "bookLevel", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/ThumbnailDrawer;Lcom/kursx/smartbook/books/BooksMvpPresenter;Lcom/kursx/smartbook/server/usecase/BookLevelUseCase;Lcom/kursx/smartbook/db/dao/BooksDao;Lkotlinx/coroutines/CoroutineScope;)V", "", C14170v8.h.f104147L, "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lcom/kursx/smartbook/books/BookItem;", "bookEntities", "", "m", "(Ljava/util/List;)V", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "j", "Lcom/kursx/smartbook/prefs/Preferences;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/db/ThumbnailDrawer;", "l", "Lcom/kursx/smartbook/books/BooksMvpPresenter;", "Lcom/kursx/smartbook/server/usecase/BookLevelUseCase;", C13832nb.f102296q, "Lcom/kursx/smartbook/db/dao/BooksDao;", "o", "Lkotlinx/coroutines/CoroutineScope;", "", TtmlNode.TAG_P, "Z", "()Z", "setLangVisible", "(Z)V", "isLangVisible", "Type", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@ActivityScoped
@SourceDebugExtension
public final class BooksAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ThumbnailDrawer thumbnailDrawer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final BooksMvpPresenter presenter;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final BookLevelUseCase bookLevel;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean isLangVisible;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\t\nB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0002\u000b\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/books/BooksAdapter$Type;", "", "", "id", "<init>", "(I)V", "a", "I", "()I", "Header", "Book", "Lcom/kursx/smartbook/books/BooksAdapter$Type$Book;", "Lcom/kursx/smartbook/books/BooksAdapter$Type$Header;", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static abstract class Type {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int id;

        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/books/BooksAdapter$Type$Book;", "Lcom/kursx/smartbook/books/BooksAdapter$Type;", "<init>", "()V", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Book extends Type {

            /* JADX INFO: renamed from: b */
            public static final Book f106192b = new Book();

            private Book() {
                super(R.layout.f106296d, null);
            }
        }

        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/books/BooksAdapter$Type$Header;", "Lcom/kursx/smartbook/books/BooksAdapter$Type;", "<init>", "()V", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Header extends Type {

            /* JADX INFO: renamed from: b */
            public static final Header f106193b = new Header();

            private Header() {
                super(R.layout.f106297e, null);
            }
        }

        private Type(int i3) {
            this.id = i3;
        }

        public /* synthetic */ Type(int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i3);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getId() {
            return this.id;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.books.BooksAdapter$onBindViewHolder$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.books.BooksAdapter$onBindViewHolder$1", m151441f = "BooksAdapter.kt", m151442l = {66, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C144431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f106194l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ BookItem f106196n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ RecyclerView.ViewHolder f106197o;

        /* JADX INFO: renamed from: com.kursx.smartbook.books.BooksAdapter$onBindViewHolder$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "com.kursx.smartbook.books.BooksAdapter$onBindViewHolder$1$1", m151441f = "BooksAdapter.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f106198l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ BooksAdapter f106199m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ BookItem f106200n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ String f106201o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(BooksAdapter booksAdapter, BookItem bookItem, String str, Continuation continuation) {
                super(2, continuation);
                this.f106199m = booksAdapter;
                this.f106200n = bookItem;
                this.f106201o = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.f106199m, this.f106200n, this.f106201o, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f106198l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                this.f106199m.booksDao.mo101450p(this.f106200n.getBookEntity().getFilename(), this.f106201o);
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C144431(BookItem bookItem, RecyclerView.ViewHolder viewHolder, Continuation continuation) {
            super(2, continuation);
            this.f106196n = bookItem;
            this.f106197o = viewHolder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BooksAdapter.this.new C144431(this.f106196n, this.f106197o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C144431) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f106194l;
            boolean z2 = true;
            if (i3 != 0) {
                if (i3 == 1) {
                    ResultKt.m150695b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            BookLevelUseCase bookLevelUseCase = BooksAdapter.this.bookLevel;
            String name = this.f106196n.getBookEntity().getName();
            String author = this.f106196n.getBookEntity().getAuthor();
            String strM101715t = this.f106196n.getBookEntity().m101715t();
            this.f106194l = 1;
            obj = bookLevelUseCase.mo2346z(name, author, strM101715t, this);
            if (obj == objF) {
                return objF;
            }
            String str = (String) obj;
            ((BookHolder) this.f106197o).getLevel().setText(str);
            TextView level = ((BookHolder) this.f106197o).getLevel();
            if (str != null && str.length() != 0) {
                z2 = false;
            }
            level.setVisibility(z2 ? 8 : 0);
            if (str != null && str.length() != 0) {
                CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(BooksAdapter.this, this.f106196n, str, null);
                this.f106194l = 2;
                if (BuildersKt.m158288g(coroutineDispatcherM158454b, anonymousClass1, this) == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
    }

    public BooksAdapter(Preferences prefs, ThumbnailDrawer thumbnailDrawer, BooksMvpPresenter presenter, BookLevelUseCase bookLevel, BooksDao booksDao, CoroutineScope coroutineScope) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(thumbnailDrawer, "thumbnailDrawer");
        Intrinsics.m151744j(presenter, "presenter");
        Intrinsics.m151744j(bookLevel, "bookLevel");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        this.prefs = prefs;
        this.thumbnailDrawer = thumbnailDrawer;
        this.presenter = presenter;
        this.bookLevel = bookLevel;
        this.booksDao = booksDao;
        this.coroutineScope = coroutineScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m100524l(BooksAdapter booksAdapter, View view) {
        booksAdapter.presenter.mo100537u(true);
        booksAdapter.prefs.m104963z(KeyValue.INSTANCE.m104924x(), true);
        booksAdapter.notifyItemRemoved(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int size = this.presenter.mo100533e().size();
        return !this.presenter.mo100534h() ? size + 1 : size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return (this.presenter.mo100534h() || position != 0) ? Type.Book.f106192b.getId() : Type.Header.f106193b.getId();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsLangVisible() {
        return this.isLangVisible;
    }

    /* JADX INFO: renamed from: m */
    public final void m100526m(List bookEntities) {
        Intrinsics.m151744j(bookEntities, "bookEntities");
        HashSet hashSet = new HashSet();
        Iterator it = bookEntities.iterator();
        while (it.hasNext()) {
            hashSet.add(((BookItem) it.next()).getBookEntity().m101715t());
        }
        this.isLangVisible = hashSet.size() > 1;
        this.presenter.mo100531b(bookEntities);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        if (holder instanceof BookHolder) {
            BookItem bookItemMo100532d = this.presenter.mo100532d(position);
            BookHolder bookHolder = (BookHolder) holder;
            bookHolder.m100385o(bookItemMo100532d);
            this.thumbnailDrawer.mo100567a(bookItemMo100532d.getBookEntity(), bookHolder.getImageView());
            if (bookItemMo100532d.getBookEntity().getCom.applovin.sdk.AppLovinEventTypes.USER_COMPLETED_LEVEL java.lang.String() != null || bookItemMo100532d.getBookEntity().m101676I()) {
                return;
            }
            BuildersKt__Builders_commonKt.m158294d(this.coroutineScope, Dispatchers.m158455c(), null, new C144431(bookItemMo100532d, holder, null), 2, null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        if (viewType == R.layout.f106297e) {
            BooksHeaderHolder booksHeaderHolder = new BooksHeaderHolder(parent);
            booksHeaderHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.books.g0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BooksAdapter.m100524l(this.f106344b, view);
                }
            });
            return booksHeaderHolder;
        }
        if (viewType == R.layout.f106296d) {
            return new BookHolder(parent, this, this.presenter);
        }
        throw new IllegalArgumentException("Unknown view type");
    }
}
